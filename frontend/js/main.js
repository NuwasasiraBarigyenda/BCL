/* Mobile menu */
const menuBtn = document.querySelector('.menu-btn');
const menuEl = document.getElementById('menu');
if (menuBtn && menuEl) {
  menuBtn.addEventListener('click', () => {
    const open = menuEl.classList.toggle('open');
    menuBtn.setAttribute('aria-expanded', String(open));
  });
}
/* Partner logos: duplicate the set once for a seamless loop */
const track = document.querySelector('.partner-grid');
if (track) {
  [...track.children].forEach((item) => {
    const copy = item.cloneNode(true);
    copy.setAttribute('aria-hidden', 'true');
    const img = copy.querySelector('img');
    img.alt = '';
    img.loading = 'eager';
    track.append(copy);
  });
}