document.addEventListener("DOMContentLoaded", async () => {

    // --------------------------------------------------
    // 1) URL에서 companyId 추출 (/openwave/company/detail/7)
    // --------------------------------------------------
    const pathSegments = window.location.pathname.split("/");
    const companyId = pathSegments[pathSegments.length - 1];   // ← 절대 변경 X

    // --------------------------------------------------
    // 2) 상세 API 요청 (기존 로직 영향 X)
    // --------------------------------------------------
    const detail = await loadCompanyDetail(companyId);
    if (!detail) return;

    // --------------------------------------------------
    // 3) 공통 정보 렌더링
    // --------------------------------------------------
    renderCommon(detail.company);

    // --------------------------------------------------
    // 4) 스타트업 / 투자사 렌더링
    // --------------------------------------------------
    if (detail.company.companyType === "STARTUP") {
        renderStartup(detail.startup, detail.tags, detail.services);
    }

    if (detail.company.companyType === "INVESTOR") {
        renderInvestor(detail.investor, detail.tags);
    }

    // --------------------------------------------------
    // 5) 투자 내역 렌더링
    // --------------------------------------------------
    renderInvestment(detail.investments);


    // --------------------------------------------------
    // 6) 자료 요청 버튼 (중간 영역) ← 기존 코드 유지
    // --------------------------------------------------
    const requestBtn = document.getElementById("requestDataBtn");
    if (requestBtn) {
        requestBtn.addEventListener("click", () => {
            window.location.href = `/openwave/material/request/${companyId}`;
        });
    }

    // --------------------------------------------------
    // 7) 제안 보내기 버튼 (맨 하단) ← 기존 코드 유지
    // --------------------------------------------------
    const proposalBtn = document.getElementById("proposalBtn");
    if (proposalBtn) {
        proposalBtn.addEventListener("click", () => {
            window.location.href = `/openwave/proposal/write/${companyId}`;
        });
    }

});

/* ======================================================
    API 호출
====================================================== */
async function loadCompanyDetail(companyId) {
    try {
        const res = await fetch(`/api/company/detail/${companyId}`);
        if (!res.ok) {
            console.error("상세 조회 실패");
            return null;
        }
        return await res.json();
    } catch (err) {
        console.error(err);
        return null;
    }
}



/* ======================================================
    공통 정보 렌더링
====================================================== */
function renderCommon(c) {

    document.getElementById("cover-file").src = `/files/${c.coverFileId}`;
    document.getElementById("logo-file").src = `/files/${c.logoFileId}`;

    document.getElementById("company-name").textContent = c.companyName;

    const homepage = document.getElementById("homepage");
    homepage.textContent = c.homepage;
    homepage.href = c.homepage;

    document.getElementById("short-intro").textContent = c.shortIntro;
    document.getElementById("region").textContent = c.region;
    document.getElementById("established-at").textContent = formatDate(c.establishedAt);
    document.getElementById("description").textContent = c.description;
}



/* ======================================================
    스타트업 렌더링
====================================================== */
function renderStartup(startup, tags, services) {

    document.getElementById("startup-section").style.display = "block";

    // 태그
    renderTagList("startup-business-fields", tags.domain);
    renderTagList("startup-tech-stack", tags.tech);

    // 투자 관련
    document.getElementById("startup-invest-stage").textContent = startup.investStage;
    document.getElementById("startup-hope-amount").textContent = `${startup.hopeAmount}억`;

    // IR 파일
    const irLink = document.getElementById("startup-ir-file");
    if (startup.irFileId) {
        irLink.href = `/files/${startup.irFileId}`;
        irLink.textContent = "IR 자료 다운로드";
    } else {
        irLink.textContent = "IR 자료 없음";
        irLink.classList.add("disabled");
    }

    // 서비스 목록
    renderServices(services);
}



/* ======================================================
    투자사 렌더링
====================================================== */
function renderInvestor(investor, tags) {

    document.getElementById("investor-section").style.display = "block";

    renderTagList("investor-prefer-fields", tags.domain);

    document.getElementById("investor-prefer-stage").textContent = investor.preferStage;
    document.getElementById("investor-scale").textContent = investor.scale;
}



/* ======================================================
    투자내역 렌더링
====================================================== */
function renderInvestment(list) {

    const box = document.getElementById("investment-list");
    box.innerHTML = "";

    if (!list || list.length === 0) {
        box.textContent = "투자 내역 없음";
        return;
    }

    list.forEach(inv => {
        const div = document.createElement("div");
        div.className = "investment-item";
        div.innerHTML = `
            <span class="round">${inv.finalRound}</span>
            <span class="amount">${inv.finalAmount}억</span>
            <span class="date">${formatDate(inv.confirmedAt)}</span>
            <span class="investor">투자사: ${inv.investorName}</span>
        `;
        box.appendChild(div);
    });
}



/* ======================================================
    태그 렌더링
====================================================== */
function renderTagList(elId, tags) {
    const el = document.getElementById(elId);
    el.innerHTML = "";

    tags.forEach(t => {
        const tag = document.createElement("span");
        tag.className = "tag";
        tag.textContent = t;
        el.appendChild(tag);
    });
}



/* ======================================================
    서비스 렌더링
====================================================== */
function renderServices(services) {

    const container = document.getElementById("startup-services");
    container.innerHTML = "";

    services.forEach(s => {

        const div = document.createElement("div");
        div.className = "service-card";

        div.innerHTML = `
            <img src="/files/${s.serviceImageFileId}" class="service-img">
            <h4>${s.serviceName}</h4>
            <p>${s.serviceDesc}</p>
        `;

        container.appendChild(div);
    });
}



/* ======================================================
    날짜 포매터
====================================================== */
function formatDate(d) {
    if (!d) return "-";
    return d.split("T")[0];
}
