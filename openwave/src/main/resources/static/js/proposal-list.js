document.addEventListener("DOMContentLoaded", () => {
    loadProposalList();
});

async function loadProposalList() {
    try {
        const res = await fetch("/api/proposal/list/data");
        if (!res.ok) throw new Error("제안 목록 조회 실패");
        const proposals = await res.json();

        renderProposalList(proposals);

    } catch (err) {
        console.error(err);
        alert("제안 목록을 불러오는 중 오류 발생");
    }
}

function renderProposalList(list) {
    const container = document.getElementById("proposalList");
    const tmpl = document.getElementById("proposalItemTemplate");

    if (!tmpl) {
        console.error("proposalItemTemplate 템플릿 없음");
        return;
    }

    container.innerHTML = "";

    if (list.length === 0) {
        container.innerHTML = "<p>제안이 없습니다.</p>";
        return;
    }

    list.forEach(item => {
        const clone = tmpl.content.cloneNode(true);

        clone.querySelector(".title").textContent = item.title;
        clone.querySelector(".date").textContent = item.createdAt;
        clone.querySelector(".summary").textContent =
            `${item.senderCompanyName} → ${item.receiverCompanyName}`;
        clone.querySelector(".content").textContent = item.content || "";

        container.appendChild(clone);
    });
}
