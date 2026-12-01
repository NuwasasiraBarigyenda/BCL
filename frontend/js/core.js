/* Shared helpers: h() builds DOM safely (text is never parsed as HTML), api() talks to Spring Boot. */
function h(tag, attrs, ...kids) {
  const el = document.createElement(tag);
  for (const [k, v] of Object.entries(attrs || {})) {
    if (v === null || v === undefined || v === false) continue;
    if (k === 'class') el.className = v;
    else if (k === 'text') el.textContent = v;
    else if (k.startsWith('on') && typeof v === 'function') el.addEventListener(k.slice(2), v);
    else if (k === 'value' || k === 'checked' || k === 'selected' || k === 'disabled' || k === 'hidden') el[k] = v;
    else el.setAttribute(k, v === true ? '' : v);
  }
  const add = (kid) => {
    if (kid === null || kid === undefined || kid === false) return;
    if (Array.isArray(kid)) kid.forEach(add);
    else el.append(kid instanceof Node ? kid : document.createTextNode(String(kid)));
  };
  kids.forEach(add);
  return el;
}

/* Only our own image paths are ever used as <img src>. */
function safeImg(path, alt, cls) {
  if (typeof path !== 'string' || !/^\/(images|media)\/[A-Za-z0-9._-]+$/.test(path)) return null;
  return h('img', { src: path, alt: alt || '', loading: 'lazy', class: cls || null });
}

/* JSON/form requests. Non-GET calls (except the anonymous public form) first fetch a CSRF token. */
async function api(path, opts = {}) {
  const method = (opts.method || 'GET').toUpperCase();
  const headers = { Accept: 'application/json' };
  let body = opts.body;
  if (opts.form) body = new URLSearchParams(opts.form);
  else if (body !== undefined && !(body instanceof FormData)) { headers['Content-Type'] = 'application/json'; body = JSON.stringify(body); }
  if (method !== 'GET' && !path.startsWith('/api/public/')) {
    const t = await (await fetch('/api/csrf', { credentials: 'same-origin' })).json();
    headers[t.headerName] = t.token;
  }
  const res = await fetch(path, { method, headers, body, credentials: 'same-origin' });
  const text = await res.text();
  let data = null;
  if (text) { try { data = JSON.parse(text); } catch { data = null; } }
  if (!res.ok) {
    const err = new Error((data && data.error) || 'Request failed');
    err.status = res.status; err.fields = data && data.fields;
    throw err;
  }
  return data;
}
