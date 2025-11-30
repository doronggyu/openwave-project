document.addEventListener("DOMContentLoaded", () => {
  const logoutBtn = document.querySelector(".btn-logout");

  if (logoutBtn) {
    logoutBtn.addEventListener("click", async (e) => {
      e.preventDefault();

      try {
        const res = await fetch("/api/member/logout", {
          method: "POST",
          credentials: "include"
        });

        if (res.ok) {
          alert("로그아웃되었습니다.");
          window.location.href = "/openwave";
        } else {
          alert("로그아웃 중 오류가 발생했습니다.");
        }
      } catch (err) {
        console.error(err);
        alert("서버 오류가 발생했습니다.");
      }
    });
  }
});