const API_BASE = import.meta.env.VITE_API_BASE || 'http://localhost:8080/api';

async function request(path, opts = {}) {
  const res = await fetch(`${API_BASE}${path}`, {
    headers: { 'Content-Type': 'application/json', ...(opts.headers || {}) },
    ...opts
  });
  if (!res.ok) {
    const txt = await res.text();
    throw new Error(`API error ${res.status}: ${txt}`);
  }
  return res.status === 204 ? null : res.json();
}

export const api = {
  getProjects: () => request('/projects'),
  getProject: (id) => request(`/projects/${id}`),
  createProject: (project, adminToken) => request('/projects', { method:'POST', headers: { 'X-ADMIN-TOKEN': adminToken }, body: JSON.stringify(project)}),
  getBlogs: () => request('/blogs'),
  createBlog: (b, adminToken) => request('/blogs', { method:'POST', headers: { 'X-ADMIN-TOKEN': adminToken }, body: JSON.stringify(b)}),
  sendContact: (c) => request('/contact', { method:'POST', body: JSON.stringify(c)}),
};
