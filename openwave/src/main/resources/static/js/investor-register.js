// ============================
// 1. 페이지 로드 시 태그 불러오기
// ============================
document.addEventListener("DOMContentLoaded", async () => {

    // 태그 조회
    const tags = await loadTags();

    // 트리 구조 만들기
    const tree = buildTagTree(tags);

    // 화면에 렌더링
    renderTagTree(tree);

    // 등록 버튼 이벤트
    document.getElementById("investorRegisterForm")
        .addEventListener("submit", submitInvestor);
});


// ============================
// 2. 태그 가져오기
// ============================
async function loadTags() {
    try {
        const res = await fetch("/api/company/tags");

        if (!res.ok) throw new Error("태그 조회 실패");
        return await res.json();   // tagId, parentId, tagName, tagLevel ...
    } catch (err) {
        console.error(err);
        return [];
    }
}


// ============================
// 3. 트리 구조로 변환 (level=1 → 부모)
// ============================
function buildTagTree(list) {
    const parents = list.filter(t => t.tagLevel === 1);

    parents.forEach(parent => {
        parent.children = list.filter(t => t.parentId === parent.tagId);
    });

    return parents;
}


// ============================
// 4. 태그 렌더링 (체크박스 UI)
// ============================
function renderTagTree(roots) {
    const container = document.getElementById("tagTree");

    if (!container) {
        console.error("#tagTree not found");
        return;
    }

    container.innerHTML = "";

    roots.forEach(parent => {
        const parentBox = document.createElement("div");
        parentBox.className = "tag-parent";
        parentBox.style.padding = "10px";
        parentBox.style.border = "1px solid #ddd";
        parentBox.style.marginBottom = "10px";

        parentBox.innerHTML = `
            <label>
                <input type="checkbox" value="${parent.tagId}">
                <strong>${parent.tagName}</strong>
            </label>
        `;

        const childWrap = document.createElement("div");
        childWrap.className = "tag-children";
        childWrap.style.marginLeft = "20px";
        childWrap.style.marginTop = "6px";

        parent.children.forEach(child => {
            const el = document.createElement("label");
            el.className = "tag-child";
            el.style.display = "block";
            el.innerHTML = `
                <input type="checkbox" value="${child.tagId}">
                ${child.tagName}
            `;
            childWrap.appendChild(el);
        });

        parentBox.appendChild(childWrap);
        container.appendChild(parentBox);
    });
}


// ============================
// 5. 등록 요청
// ============================
async function submitInvestor(e) {
    e.preventDefault();

    const form = document.getElementById("investorRegisterForm");
    const formData = new FormData(form);

    // 체크된 태그들 추출
    const checkedTags = Array.from(
        document.querySelectorAll("#tagTree input[type='checkbox']:checked")
    ).map(chk => chk.value);

    checkedTags.forEach(tagId => {
        formData.append("tagIds", tagId);
    });

    try {
        const res = await fetch("/api/company/investor/register", {
            method: "POST",
            body: formData
        });

        if (!res.ok) throw new Error("등록 실패");

        alert("등록 완료!");
        location.href = "/openwave/mypage";

    } catch (err) {
        console.error(err);
        alert("등록 중 오류 발생");
    }
}