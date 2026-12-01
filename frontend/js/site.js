/* Public site: loads published content from the Spring Boot API and handles the contact/quote forms. */
(function () {
  const STATUS = { ONGOING: 'Ongoing', COMPLETED: 'Completed', FEATURED: 'Featured work' };
  const $ = (s) => document.querySelector(s);
  const lines = (t) => (t || '').split('\n').map((x) => x.trim()).filter(Boolean);

  function fillCompany(c) {
    document.querySelectorAll('[data-co]').forEach((el) => { if (c[el.dataset.co]) el.textContent = c[el.dataset.co]; });
    document.querySelectorAll('[data-co-link]').forEach((el) => {
      const key = el.dataset.coLink, v = c[key];
      if (!v) return;
      el.textContent = v;
      if (key === 'email') el.href = 'mailto:' + v;
      else if (key.startsWith('phone')) el.href = 'tel:' + v.replace(/[^+\d]/g, '');
    });
    const wa = $('[data-whatsapp]');
    if (wa && c.phone1) wa.href = 'https://wa.me/' + c.phone1.replace(/\D/g, '');
  }

  function serviceCard(s, short) {
    return h('article', { class: 'card' },
      short ? null : safeImg(s.image, s.title, 'card-img'),
      h('h3', { text: s.title }),
      s.summary ? h('p', { text: s.summary }) : null,
      short ? null : h('ul', {}, lines(s.details).map((l) => h('li', { text: l }))));
  }

  function projectCard(p) {
    return h('article', { class: 'proj', 'data-cat': p.category },
      safeImg(p.image, p.title, 'proj-img') || h('div', { class: 'proj-ph', 'aria-hidden': 'true' }),
      h('div', { class: 'proj-body' },
        h('span', { class: 'badge ' + p.status.toLowerCase(), text: STATUS[p.status] || p.status }),
        h('h3', { text: p.title }),
        p.client ? h('p', { class: 'meta', text: p.client }) : null,
        p.description ? h('p', { text: p.description }) : null));
  }

  function render(site) {
    fillCompany(site.company);

    const sg = $('#services-grid');
    if (sg) {
      const short = sg.dataset.short === '1', limit = Number(sg.dataset.limit) || 99;
      sg.replaceChildren(...site.services.slice(0, limit).map((s) => serviceCard(s, short)));
    }

    const hc = $('#home-clients');
    if (hc) {
      hc.replaceChildren(...site.projects.filter((p) => p.client).slice(0, Number(hc.dataset.limit) || 4)
        .map((p) => h('li', {}, h('strong', { text: p.client }), h('span', { text: p.title }))));
    }

    const about = $('#about-text'), mission = $('#mission-text');
    if (about) about.replaceChildren(...lines(site.company.about).map((t) => h('p', { text: t })));
    if (mission) mission.replaceChildren(...lines(site.company.mission).map((t) => h('p', { text: t })));

    const team = $('#team-grid');
    if (team) team.replaceChildren(...site.team.map((m) => h('article', { class: 'card' }, h('h3', { text: m.name }), h('p', { text: m.role }))));

    const cred = $('#credentials-grid');
    if (cred) cred.replaceChildren(...site.credentials.map((c) => h('article', { class: 'card' }, h('h3', { text: c.label }), h('p', { text: c.value }))));

    const gal = $('#projects-gallery');
    if (gal) {
      gal.replaceChildren(...site.projects.map(projectCard));
      document.querySelectorAll('.filters button').forEach((b) => b.addEventListener('click', () => {
        document.querySelectorAll('.filters button').forEach((x) => x.setAttribute('aria-pressed', String(x === b)));
        gal.querySelectorAll('.proj').forEach((card) => { card.hidden = !(b.dataset.filter === 'all' || card.dataset.cat === b.dataset.filter); });
      }));
    }

    const sel = $('#service-select');
    if (sel) {
      site.services.forEach((s) => sel.append(h('option', { value: s.title, text: s.title })));
      sel.append(h('option', { value: 'Other', text: 'Other / not sure' }));
    }
  }

  async function init() {
    if (document.querySelector('[data-co],[data-co-link],#services-grid,#home-clients,#about-text,#team-grid,#credentials-grid,#projects-gallery,#service-select')) {
      try { render(await api('/api/public/site')); }
      catch { const m = $('#load-error'); if (m) m.hidden = false; }
    }
  }
  init();

  // Contact and quote forms -> POST /api/public/inquiries (saved in the database, visible in the admin dashboard)
  document.querySelectorAll('form[data-kind]').forEach((form) => {
    const note = form.querySelector('.notice'), btn = form.querySelector('button[type=submit]');
    const show = (msg, bad) => { note.textContent = msg; note.classList.toggle('error', !!bad); note.classList.add('show'); note.focus(); };
    form.addEventListener('submit', async (e) => {
      e.preventDefault();
      if (!form.checkValidity()) { form.reportValidity(); return; }
      const data = Object.fromEntries(new FormData(form).entries());
      data.kind = form.dataset.kind;
      btn.disabled = true;
      try {
        await api('/api/public/inquiries', { method: 'POST', body: data });
        form.reset();
        show('Thank you. We have received your request and will contact you shortly.');
      } catch (err) {
        show(err.status === 429 ? err.message
          : err.status === 400 ? 'Please check your details (a valid phone number and email are required) and try again.'
          : 'Sorry, we could not send your request. Please call +256 772 015366.', true);
      } finally { btn.disabled = false; }
    });
  });
})();
