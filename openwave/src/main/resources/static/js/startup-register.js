document.addEventListener("DOMContentLoaded", async () => {

    // ---------------------------------------------------
    // 1) 태그 목록 로드
    // ---------------------------------------------------
    const tags = await loadTagData();

    renderMultiSelect("businessFields", tags.domain);
    renderMultiSelect("techStack", tags.tech);
    renderSelect("investStage", tags.stage);

    // ---------------------------------------------------
    // 2) 서비스 추가 버튼 기능
    // ---------------------------------------------------
    document.getElementById("btnAddService").addEventListener("click", addServiceItem);

    // ---------------------------------------------------
    // 3) 등록 제출
    // ---------------------------------------------------
    document.getElementById("startupRegisterForm")
        .addEventListener("submit", submitStartup);
});


// ======================================================
// 태그 API 호출
// ======================================================
async function loadTagData() {
    try {
        const res = await fetch("/api/company/tags");
        if (!res.ok) throw new Error("태그 불러오기 실패");
        return await res.json();
    } catch (e) {
        console.error(e);
        alert("태그 불러오기 중 오류 발생");
        return { domain: [], tech: [], stage: [] };
    }
}


// ======================================================
// Select 렌더링
// ======================================================
function renderMultiSelect(id, list) {
    const el = document.getElementById(id);
    el.innerHTML = "";

    list.forEach(tag => {
        const opt = document.createElement("option");
        opt.value = tag.tagId;
        opt.textContent = tag.fieldName;
        el.appendChild(opt);
    });
}

function renderSelect(id, list) {
    const el = document.getElementById(id);
    el.innerHTML = "<option disabled selected>선택</option>";

    list.forEach(tag => {
        const opt = document.createElement("option");
        opt.value = tag.fieldName;
        opt.textContent = tag.fieldName;
        el.appendChild(opt);
    });
}


// ======================================================
// 서비스 추가 UI 생성
// ======================================================
let serviceIndex = 0;
function addServiceItem() {
    const container = document.getElementById("serviceList");

    const div = document.createElement("div");
    div.className = "service-item";
    div.dataset.index = serviceIndex;

    div.innerHTML = `
        <input type="text" name="serviceName_${serviceIndex}" placeholder="서비스명" required>
        <input type="text" name="serviceDesc_${serviceIndex}" placeholder="설명" required>
        <input type="file" name="serviceImage_${serviceIndex}" accept="image/*">
        <button type="button" class="btn-remove">X</button>
    `;

    // 삭제 기능
    div.querySelector(".btn-remove").addEventListener("click", () => {
        container.removeChild(div);
    });

    container.appendChild(div);
    serviceIndex++;
}


// ======================================================
// 스타트업 등록 제출
// ======================================================
async function submitStartup(e) {
    e.preventDefault();

    const form = document.getElementById("startupRegisterForm");
    const formData = new FormData(form);

    try {
        const res = await fetch("/api/company/startup/register", {
            method: "POST",
            body: formData
        });

        if (!res.ok) throw new Error("등록 실패");

        alert("등록 완료!");
        window.location.href = "/openwave/mypage";

    } catch (err) {
        console.error(err);
        alert("등록 중 오류 발생");
    }
}
