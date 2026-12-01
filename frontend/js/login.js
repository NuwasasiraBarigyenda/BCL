document.getElementById('login').addEventListener('submit', async (e) => {
  e.preventDefault();
  const f = e.target, msg = document.getElementById('msg');
  msg.classList.remove('show');
  if (!f.checkValidity()) { f.reportValidity(); return; }
  try {
    await api('/api/login', { method: 'POST', form: { username: f.username.value, password: f.password.value } });
    location.replace('/admin/index.html');
  } catch (err) {
    msg.textContent = err.status === 429 ? err.message : 'Invalid username or password, or too many attempts. Try again later.';
    msg.classList.add('show');
    msg.focus();
  }
});
