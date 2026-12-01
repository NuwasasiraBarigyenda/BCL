/* Admin dashboard (vanilla JS). All server text is inserted with textContent via h(), never innerHTML. */
(async function () {
  const
      panel = document.getElementById('panel'),
      tabsEl = document.getElementById('tabs');
  const
      toLogin = () => location.replace('/admin/login.html');

  let
      me;
  try
  { me = await api('/api/admin/me'); }
  catch { toLogin();
    return;
  }
  document.getElementById('who').textContent = me.username;
  document.getElementById('banner').hidden = !me.mustChange;
  document.getElementById('logout').addEventListener('click',
      async () => { try { await api('/api/logout',
          { method: 'POST' }); } catch {} toLogin(); });

  const
      BUILTIN = ['hero-roads', 'bridge', 'drainage', 'earthworks', 'steel', 'design-build', 'villa', 'solar', 'water-drilling', 'network']
    .map((n) => '/images/' + n + '.jpg');
  const
      CATS = [['civil', 'Civil works'], ['design', 'Design & planning'], ['energy', 'Energy & water'], ['ict', 'ICT systems']];
  const
      STATUSES = [['ONGOING', 'Ongoing'], ['COMPLETED', 'Completed'], ['FEATURED', 'Featured work']];

  const RES = {
    services: { label: 'Services', path: '/api/admin/services',
      cols: [['title', 'Title'], ['sortOrder', 'Order'], ['published', 'Published']],
      fields: [
        { n: 'title', l: 'Title', t: 'text', req: 1, max: 120 }, { n: 'summary', l: 'Short summary', t: 'text', max: 300 },
        { n: 'details', l: 'Details (one bullet per line)', t: 'area', max: 2000 }, { n: 'image', l: 'Image', t: 'image' },
        { n: 'sortOrder', l: 'Display order', t: 'number' }, { n: 'published', l: 'Show on website', t: 'check', def: true }] },
    projects: { label: 'Projects', path: '/api/admin/projects',
      cols: [['title', 'Title'], ['client', 'Client'], ['status', 'Status'], ['category', 'Category'], ['published', 'Published']],
      fields: [
        { n: 'title', l: 'Title', t: 'text', req: 1, max: 150 }, { n: 'client', l: 'Client', t: 'text', max: 150 },
        { n: 'category', l: 'Category', t: 'select', opts: CATS, req: 1 }, { n: 'status', l: 'Status', t: 'select', opts: STATUSES, req: 1 },
        { n: 'description', l: 'Description', t: 'area', max: 2000 }, { n: 'image', l: 'Image', t: 'image' },
        { n: 'sortOrder', l: 'Display order', t: 'number' }, { n: 'published', l: 'Show on website', t: 'check', def: true }] },
    team: { label: 'Key people', path: '/api/admin/team',
      cols: [['name', 'Name'], ['role', 'Role'], ['sortOrder', 'Order']],
      fields: [{ n: 'name', l: 'Full name', t: 'text', req: 1, max: 120 }, { n: 'role', l: 'Role', t: 'text', req: 1, max: 120 }, { n: 'sortOrder', l: 'Display order', t: 'number' }] },
    credentials: { label: 'Certifications', path: '/api/admin/credentials',
      cols: [['label', 'Label'], ['value', 'Value'], ['sortOrder', 'Order']],
      fields: [{ n: 'label', l: 'Label (e.g. NSSF registration no.)', t: 'text', req: 1, max: 120 }, { n: 'value', l: 'Value', t: 'text', req: 1, max: 150 }, { n: 'sortOrder', l: 'Display order', t: 'number' }] },
  };
  const COMPANY_FIELDS = [
    { n: 'name', l: 'Company name', t: 'text', req: 1, max: 150 }, { n: 'tagline', l: 'Tagline', t: 'text', max: 200 },
    { n: 'established', l: 'Established', t: 'text', max: 60 }, { n: 'address', l: 'Address', t: 'text', max: 250 },
    { n: 'poBox', l: 'P.O. Box', t: 'text', max: 100 }, { n: 'phone1', l: 'Phone 1', t: 'text', max: 40 }, { n: 'phone2', l: 'Phone 2', t: 'text', max: 40 },
    { n: 'email', l: 'Email', t: 'email', max: 150 }, { n: 'website', l: 'Website', t: 'text', max: 150 },
    { n: 'about', l: 'About / company profile', t: 'area', max: 2000 }, { n: 'mission', l: 'Mission (one paragraph per line)', t: 'area', max: 2000 }];

  const notice = (msg, bad) => h('p', { class: 'notice show' + (bad ? ' error' : ''), role: 'status', text: msg });
  const fmt = (v) => (v === true ? 'Yes' : v === false ? 'No' : v == null ? '' : String(v));
  const fail = (e) => { if (e.status === 401 || e.status === 403) { toLogin(); return; } panel.replaceChildren(notice(e.message || 'Something went wrong', true)); };

  async function imageField(current) {
    let uploaded = [];
    try { const m = await api('/api/admin/media'); if (Array.isArray(m)) uploaded = m; } catch { /* ignore */ }
    const opts = ['', ...BUILTIN, ...uploaded];
    if (current && !opts.includes(current)) opts.push(current);
    const sel = h('select', {}, opts.map((o) => h('option', { value: o, selected: o === (current || ''), text: o || '(no image)' })));
    const status = h('small', { class: 'meta' });
    const file = h('input', { type: 'file', accept: 'image/jpeg,image/png,image/webp', onchange: async () => {
      if (!file.files[0]) return;
      const fd = new FormData(); fd.append('file', file.files[0]);
      try {
        const r = await api('/api/admin/media', { method: 'POST', body: fd });
        sel.append(h('option', { value: r.url, text: r.url })); sel.value = r.url; status.textContent = 'Uploaded.';
      } catch (e) { status.textContent = e.message; }
    } });
    return { el: h('div', {}, sel, h('label', { text: 'Or upload a new image (JPG, PNG, WebP, max 2 MB)' }), file, status), get: () => sel.value };
  }

  async function buildForm(fields, row, onSave, onCancel) {
    const getters = {}, note = h('div');
    const rows = [];
    for (const f of fields) {
      const id = 'f_' + f.n, val = row ? row[f.n] : f.def;
      let input;
      if (f.t === 'image') { const im = await imageField(val); getters[f.n] = im.get; rows.push(h('div', {}, h('label', { text: f.l }), im.el)); continue; }
      if (f.t === 'area') input = h('textarea', { id, rows: 5, maxlength: f.max, value: val || '' });
      else if (f.t === 'select') input = h('select', { id, required: !!f.req }, f.opts.map((o) => h('option', { value: o[0], selected: o[0] === val, text: o[1] })));
      else if (f.t === 'check') input = h('input', { id, type: 'checkbox', checked: val !== false && (val === true || !!val) });
      else input = h('input', { id, type: f.t === 'number' ? 'number' : f.t, maxlength: f.max, value: val == null ? '' : val, required: !!f.req });
      getters[f.n] = () => f.t === 'check' ? input.checked : f.t === 'number' ? (input.value === '' ? 0 : Number(input.value)) : input.value;
      rows.push(f.t === 'check' ? h('div', { class: 'check' }, input, h('label', { for: id, text: f.l })) : h('div', {}, h('label', { for: id, text: f.l }), input));
    }
    const form = h('form', { novalidate: true }, rows, h('div', { class: 'btn-row' },
      h('button', { class: 'btn', type: 'submit' }, 'Save'),
      onCancel ? h('button', { class: 'btn ghost cancel', type: 'button', onclick: onCancel }, 'Cancel') : null), note);
    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      if (!form.checkValidity()) { form.reportValidity(); return; }
      const data = {}; fields.forEach((f) => { data[f.n] = getters[f.n](); });
      try { await onSave(data); } catch (err) {
        if (err.status === 401 || err.status === 403) { toLogin(); return; }
        note.replaceChildren(notice(err.fields ? 'Please check: ' + Object.keys(err.fields).join(', ') : err.message, true));
      }
    });
    return form;
  }

  async function renderResource(key) {
    const cfg = RES[key];
    panel.replaceChildren(h('p', { text: 'Loading...' }));
    let rows; try { rows = await api(cfg.path); } catch (e) { fail(e); return; }
    const formBox = h('div');
    const open = async (row) => {
      const form = await buildForm(cfg.fields, row, async (data) => {
        await api(row ? cfg.path + '/' + row.id : cfg.path, { method: row ? 'PUT' : 'POST', body: data });
        renderResource(key);
      }, () => formBox.replaceChildren());
      formBox.replaceChildren(h('div', { class: 'formbox' }, h('h3', { text: row ? 'Edit' : 'Add new' }), form));
      formBox.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
    };
    const del = async (row) => {
      if (!confirm('Delete this item? This cannot be undone.')) return;
      try { await api(cfg.path + '/' + row.id, { method: 'DELETE' }); renderResource(key); } catch (e) { fail(e); }
    };
    panel.replaceChildren(
      h('h2', { text: cfg.label }),
      h('button', { class: 'btn', type: 'button', onclick: () => open(null) }, 'Add new'),
      formBox,
      h('div', { class: 'tablewrap' }, h('table', {},
        h('thead', {}, h('tr', {}, cfg.cols.map((c) => h('th', { text: c[1] })), h('th', { text: 'Actions' }))),
        h('tbody', {}, rows.map((r) => h('tr', {}, cfg.cols.map((c) => h('td', { text: fmt(r[c[0]]) })),
          h('td', {}, h('button', { class: 'sm', type: 'button', onclick: () => open(r) }, 'Edit'),
            h('button', { class: 'sm danger', type: 'button', onclick: () => del(r) }, 'Delete'))))))));
  }

  async function renderCompany() {
    let c; try { c = await api('/api/admin/company'); } catch (e) { fail(e); return; }
    const ok = h('div');
    const form = await buildForm(COMPANY_FIELDS, c, async (data) => {
      await api('/api/admin/company', { method: 'PUT', body: data });
      ok.replaceChildren(notice('Saved. The website now shows the new details.'));
    });
    panel.replaceChildren(h('h2', { text: 'Company profile and contact details' }), form, ok);
  }

  async function renderInquiries() {
    const list = h('div');
    const sel = h('select', { onchange: () => load() }, [['', 'All'], ['NEW', 'New'], ['REVIEWED', 'Reviewed'], ['ARCHIVED', 'Archived']].map((o) => h('option', { value: o[0], text: o[1] })));
    async function load() {
      let rows; try { rows = await api('/api/admin/inquiries' + (sel.value ? '?status=' + sel.value : '')); } catch (e) { fail(e); return; }
      list.replaceChildren(...(rows.length ? rows.map(card) : [h('p', { text: 'No inquiries yet.' })]));
    }
    const card = (r) => h('article', { class: 'inq ' + r.status.toLowerCase() },
      h('h3', { text: r.name + (r.organisation ? ' (' + r.organisation + ')' : '') }),
      h('p', { class: 'meta', text: (r.kind === 'QUOTE' ? 'Quote request' : 'Inquiry') + ' - ' + new Date(r.createdAt).toLocaleString() }),
      h('p', {}, h('a', { href: 'tel:' + r.phone.replace(/[^+\d]/g, ''), text: r.phone }), ' | ', h('a', { href: 'mailto:' + r.email, text: r.email })),
      [r.service && 'Service: ' + r.service, r.location && 'Location: ' + r.location, r.timeline && 'Timeline: ' + r.timeline, r.subject && 'Subject: ' + r.subject]
        .filter(Boolean).map((t) => h('p', { class: 'meta', text: t })),
      h('p', { class: 'msg', text: r.message }),
      h('div', { class: 'row' },
        h('label', { text: 'Status' }),
        h('select', { onchange: async (e) => { try { await api('/api/admin/inquiries/' + r.id, { method: 'PATCH', body: { status: e.target.value } }); load(); } catch (x) { fail(x); } } },
          ['NEW', 'REVIEWED', 'ARCHIVED'].map((s) => h('option', { value: s, selected: s === r.status, text: s.charAt(0) + s.slice(1).toLowerCase() }))),
        h('button', { class: 'sm danger', type: 'button', onclick: async () => {
          if (!confirm('Delete this inquiry permanently?')) return;
          try { await api('/api/admin/inquiries/' + r.id, { method: 'DELETE' }); load(); } catch (x) { fail(x); } } }, 'Delete')));
    panel.replaceChildren(h('h2', { text: 'Inquiries and quote requests' }), h('div', { class: 'row' }, h('label', { text: 'Show' }), sel), list);
    load();
  }

  function renderAccount() {
    const note = h('div');
    const form = h('form', { novalidate: true },
      h('div', {}, h('label', { for: 'cur', text: 'Current password' }), h('input', { id: 'cur', type: 'password', required: true, autocomplete: 'current-password' })),
      h('div', {}, h('label', { for: 'nw', text: 'New password (at least 12 characters)' }), h('input', { id: 'nw', type: 'password', required: true, minlength: 12, maxlength: 72, autocomplete: 'new-password' })),
      h('div', {}, h('label', { for: 'nw2', text: 'Repeat new password' }), h('input', { id: 'nw2', type: 'password', required: true, autocomplete: 'new-password' })),
      h('button', { class: 'btn', type: 'submit' }, 'Change password'), note);
    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      if (!form.checkValidity()) { form.reportValidity(); return; }
      if (form.nw.value !== form.nw2.value) { note.replaceChildren(notice('The new passwords do not match.', true)); return; }
      try {
        await api('/api/admin/password', { method: 'POST', body: { current: form.cur.value, next: form.nw.value } });
        form.reset(); document.getElementById('banner').hidden = true;
        note.replaceChildren(notice('Password changed.'));
      } catch (err) { note.replaceChildren(notice(err.fields ? 'New password must be 12 to 72 characters.' : err.message, true)); }
    });
    panel.replaceChildren(h('h2', { text: 'Account' }), form);
  }

  const TABS = [['inquiries', 'Inquiries', renderInquiries], ['services', 'Services', () => renderResource('services')],
    ['projects', 'Projects', () => renderResource('projects')], ['team', 'Key people', () => renderResource('team')],
    ['credentials', 'Certifications', () => renderResource('credentials')], ['company', 'Company & contact', renderCompany], ['account', 'Account', renderAccount]];
  function show(id) {
    tabsEl.querySelectorAll('button').forEach((b) => b.setAttribute('aria-current', String(b.dataset.id === id)));
    TABS.find((t) => t[0] === id)[2]();
  }
  tabsEl.replaceChildren(...TABS.map((t) => h('button', { type: 'button', 'data-id': t[0], onclick: () => show(t[0]) }, t[1])));
  show('inquiries');
})();
