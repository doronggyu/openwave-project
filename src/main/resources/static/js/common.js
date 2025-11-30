// OpenWave common JavaScript
// Global helpers only. No page-specific logic.

document.addEventListener('DOMContentLoaded', () => {
  /**
   * Toggle the visibility of the primary navigation menu.
   * - Looks for an element with the class '.header-nav'
   * - Toggles the 'open' class for responsive layouts
   */
  function toggleMenu() {
    const nav = document.querySelector('.header-nav');
    if (!nav) return;
    nav.classList.toggle('open');
  }
  // Expose globally for inline handlers or other modules
  window.toggleMenu = toggleMenu;

  /**
   * Smoothly scroll to an element by id if present.
   * @param {string} id - The element id to scroll into view
   */
  function scrollToId(id) {
    const el = document.getElementById(id);
    if (!el) return;
    el.scrollIntoView({ behavior: 'smooth', block: 'start' });
  }
  window.scrollToId = scrollToId;

  /**
   * Show a simple global message (console-based placeholder for future UI).
   * @param {string} message - Message to log globally
   */
  function showGlobalMessage(message) {
    // In production, this could render a toast/snackbar component.
    console.log('[OpenWave]', message);
  }
  window.showGlobalMessage = showGlobalMessage;

  // Wire the menu toggle button if present
  const toggleBtn = document.getElementById('menuToggle');
  if (toggleBtn) {
    toggleBtn.addEventListener('click', toggleMenu);
  }
});

