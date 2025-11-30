document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("login-form");
  const usernameInput = document.getElementById("username");
  const passwordInput = document.getElementById("password");

  const msgUsername = document.getElementById("msg-username");
  const msgPassword = document.getElementById("msg-password");

  // 입력 초기화
  function clearMessage() {
    msgUsername.textContent = "";
    msgPassword.textContent = "";
  }

  // 간단한 유효성 검사
  function validate() {
    clearMessage();

    let ok = true;

    if (usernameInput.value.trim().length === 0) {
      msgUsername.textContent = "아이디를 입력하세요.";
      ok = false;
    }

    if (passwordInput.value.trim().length === 0) {
      msgPassword.textContent = "비밀번호를 입력하세요.";
      ok = false;
    }

    return ok;
  }

  // 로그인 요청
  async function doLogin(event) {
    event.preventDefault();
    if (!validate()) return;

    const body = {
      username: usernameInput.value.trim(),
      password: passwordInput.value.trim()
    };

    try {
      const res = await fetch("/api/member/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        credentials: "include",  // 세션 유지
        body: JSON.stringify(body)
      });

      if (!res.ok) {
        const errorData = await res.json().catch(() => ({}));
        msgPassword.textContent = errorData.message || "로그인 실패";
        return;
      }
		
      // 성공 → 메인으로 이동
	  alert("로그인에 성공했습니다!");
      window.location.href = "/openwave";
    } catch (err) {
      console.error(err);
      msgPassword.textContent = "서버 오류가 발생했습니다.";
    }
  }

  form.addEventListener("submit", doLogin);
});