document.addEventListener('DOMContentLoaded', () => {

  const form = document.getElementById('signup-form');
  const usernameInput = document.getElementById('username');
  const passwordInput = document.getElementById('password');
  const passwordConfirmInput = document.getElementById('passwordConfirm');

  // 1) 폼 제출 시
  form.addEventListener('submit', async (e) => {
    e.preventDefault();

    if (!validateSignupForm()) return;

    await submitSignup();
  });
  
  // 2) 비밀번호 실시간 확인
  passwordConfirmInput.addEventListener('keyup', checkPasswordMatch);

  // 3) 아이디 중복확인 버튼
  document.getElementById('btn-check-username')
            .addEventListener('click', checkUsernameDuplicate);
});

  /* ===============================
      1. 회원가입 제출 함수 (fetch)
  ================================ */
  async function submitSignup() {

    const formData = {
      username: document.getElementById('username').value.trim(),
      password: document.getElementById('password').value,
      passwordConfirm: document.getElementById('passwordConfirm').value,
      name: document.getElementById('name').value.trim(),
      email: document.getElementById('email').value.trim(),
      phone: document.getElementById('phone').value.trim(),
      birth: document.getElementById('birth').value
    };

    const res = await fetch('/api/member/signup', {
      method: 'POST',
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(formData)
    });

    const data = await res.json();

    if (data.result) {
      alert("회원가입 완료!");
      window.location.href = "/openwave/member/login";
    } else {
      alert(data.message || "회원가입 실패");
    }
  }
  
  /* ===============================
      2. 유효성 검사 함수
  ================================ */
  function validateSignupForm() {

    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value;
    const passwordConfirm = document.getElementById('passwordConfirm').value;
    const email = document.getElementById('email').value.trim();

    // 아이디 검사
    if (username.length < 4) {
      setMessage("msg-username", "아이디는 4자 이상이어야 합니다.");
      return false;
    }

    // 비밀번호 글자수 검사
    if (password.length < 6) {
      setMessage("msg-password", "비밀번호는 6자 이상이어야 합니다.");
      return false;
    }

    // 비밀번호 일치 검사
    if (password !== passwordConfirm) {
      setMessage("msg-password-confirm", "비밀번호가 일치하지 않습니다.");
      return false;
    }

    // 이메일 형식 검사
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(email)) {
      setMessage("msg-email", "이메일 형식이 올바르지 않습니다.");
      return false;
    }

    clearMessages();
    return true;
  }
  
  /* ===============================
      3. 비밀번호 실시간 체크 함수
  ================================ */
  function checkPasswordMatch() {
    const pw = document.getElementById('password').value;
    const pwc = document.getElementById('passwordConfirm').value;

    if (pwc.length === 0) {
      setMessage("msg-password-confirm", "");
      return;
    }

    if (pw === pwc) {
      setMessage("msg-password-confirm", "비밀번호 일치", "success");
    } else {
      setMessage("msg-password-confirm", "비밀번호가 다릅니다", "error");
    }
  }
  
  /* ===============================
      4. 아이디 중복확인 함수
  ================================ */
  async function checkUsernameDuplicate() {

    const username = document.getElementById('username').value.trim();

    if (username.length < 4) {
      setMessage("msg-username", "아이디는 4자 이상이어야 합니다.");
      return;
    }

    const res = await fetch(`/api/member/check-username?username=${username}`);
    const data = await res.json();

    if (data.available) {
      setMessage("msg-username", "사용 가능한 아이디입니다.", "success");
    } else {
      setMessage("msg-username", "이미 사용 중인 아이디입니다.", "error");
    }
  }
  
  /* ===============================
      메시지 보여주는 공통 함수
  ================================ */
  function setMessage(id, msg, type) {
    const el = document.getElementById(id);
    el.textContent = msg;

    if (type === "success") {
      el.style.color = "#147814";
    } else if (type === "error") {
      el.style.color = "#d62828";
    } else {
      el.style.color = "#444";
    }
  }

  function clearMessages() {
    document.querySelectorAll(".input-message").forEach(el => el.textContent = "");
  }

  
  
  
  