/* Mobile menu */
const menuBtn = document.querySelector('.menu-btn');
const menuEl = document.getElementById('menu');
if (menuBtn && menuEl) {
  menuBtn.addEventListener('click', () => {
    const open = menuEl.classList.toggle('open');
    menuBtn.setAttribute('aria-expanded', String(open));
  });
}
