document.addEventListener("DOMContentLoaded", async () => {

    // -------------------------------------
    // 1) URL PathVariable로 receiverId 추출
    // -------------------------------------
    const segments = window.location.pathname.split("/");
    const receiverId = segments[segments.length - 1];
    document.getElementById("receiver-company-id").value = receiverId;

    // -------------------------------------
    // 2) 내 회사 정보 조회 (/api/company/my)
    // -------------------------------------
    try {
        const senderRes = await fetch("/api/company/my");

        if (!senderRes.ok) {
            alert("내 회사 정보를 불러올 수 없습니다.");
            return;
        }

        const senderData = await senderRes.json();

        document.getElementById("sender-company-id").value = senderData.companyId;
        document.getElementById("sender-company-name").textContent = senderData.companyName;

    } catch (err) {
        console.error("내 회사 정보 조회 오류:", err);
    }

    // -------------------------------------
    // 3) 상대 회사 정보 조회 (/api/company/{receiverId})
    // -------------------------------------
    try {
        const receiverRes = await fetch(`/api/company/${receiverId}`);

        if (!receiverRes.ok) {
            alert("대상 회사 정보를 불러올 수 없습니다.");
            return;
        }

        const receiverData = await receiverRes.json();

        document.getElementById("receiver-company-name").textContent = receiverData.companyName;

    } catch (err) {
        console.error("대상 회사 정보 조회 오류:", err);
    }


    // -------------------------------------
    // 4) 제안 제출
    // -------------------------------------
    const submitBtn = document.getElementById("submit-proposal-btn");

    submitBtn.addEventListener("click", async () => {

        const title = document.getElementById("proposal-title").value.trim();
        const content = document.getElementById("proposal-content").value.trim();
        const senderId = document.getElementById("sender-company-id").value;
        const receiverId2 = document.getElementById("receiver-company-id").value;
        const fileInput = document.getElementById("proposal-files");   // 단일 파일 input

        if (!title || !content) {
            alert("제목과 내용을 입력하세요.");
            return;
        }

        const formData = new FormData();
        formData.append("senderCompanyId", senderId);
        formData.append("receiverCompanyId", receiverId2);
        formData.append("title", title);
        formData.append("content", content);

        // ⭐ 단일 파일 업로드
        if (fileInput && fileInput.files.length > 0) {
            formData.append("file", fileInput.files[0]);   // 딱 한 개
        }

        try {
            const res = await fetch("/api/proposal/create", {
                method: "POST",
                body: formData
            });

            if (!res.ok) {
                alert("제안 등록 실패");
                return;
            }

            alert("제안이 성공적으로 등록되었습니다.");
            window.location.href = `/openwave/company/detail/${receiverId2}`;

        } catch (err) {
            console.error("제안 제출 오류:", err);
        }

    });

});