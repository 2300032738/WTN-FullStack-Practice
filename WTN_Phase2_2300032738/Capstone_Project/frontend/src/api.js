export async function api(path, { method = 'GET', body, blob } = {}) {
  const form = body instanceof FormData;
  const headers = {};
  const token = sessionStorage.getItem('token');
  if (token) headers.Authorization = 'Bearer ' + token;
  if (body && !form) headers['Content-Type'] = 'application/json';
  const r = await fetch('/api' + path, { method, headers, body: form ? body : body && JSON.stringify(body) });
  if (!r.ok) { const e = await r.json().catch(() => ({})); throw new Error(e.message || 'Request failed (' + r.status + ')'); }
  if (blob) return r.blob();
  const t = await r.text();
  return t ? JSON.parse(t) : null;
}
export const openFile = async path => { location.assign(URL.createObjectURL(await api(path, { blob: true }))); };
export const run = fn => async (...a) => { try { await fn(...a); } catch (e) { alert(e.message); } };
export const fields = e => { e.preventDefault(); return Object.fromEntries(new FormData(e.target)); };
