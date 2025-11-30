// OpenWave main page interactions

document.addEventListener('DOMContentLoaded', () => {
  /** Map UI elements to their navigation targets */
  const navTargets = [
    { id: 'signupBtn',   href: '/member/signup',   label: '회원가입' },
    { id: 'loginBtn',    href: '/member/login',    label: '로그인' },
    { id: 'startupBtn',  href: '/startup/list',    label: '스타트업' },
    { id: 'investorBtn', href: '/investor/list',   label: '투자사' },
    { id: 'noticeBtn',   href: '/notice',          label: '공지사항' },
  ];

  /**
   * Attach click listeners that navigate to the configured routes.
   * Also logs a clear message to the console for traceability.
   */
  navTargets.forEach(({ id, href, label }) => {
    const el = document.getElementById(id);
    if (!el) return;
    el.addEventListener('click', (e) => {
      // Allow natural navigation, but also set explicitly for clarity
      // If needed, uncomment the next line to prevent default link behavior
      // e.preventDefault();
      console.log(`[Main] Navigating to ${label}: ${href}`);
      window.location.href = href;
    });
  });
});

