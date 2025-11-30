const PAGE_SIZE = 6;
const PAGE_GROUP_SIZE = 5;

document.addEventListener("DOMContentLoaded", () => {
    initCompanyListPage();
});

function initCompanyListPage() {
    const params = new URLSearchParams(window.location.search);
    const type = params.get("type") || "STARTUP";
    const page = parseInt(params.get("page") || "1", 10);

    loadCompanyList(type, page);
}

async function loadCompanyList(type, page) {
    try {
        const res = await fetch(`/api/company/list?type=${type}&page=${page}&size=${PAGE_SIZE}`);

        if (!res.ok) {
            console.error("기업 리스트 로드 실패");
            return;
        }

        const data = await res.json();
        renderCompanyList(data.list);
        renderPagination(data.page, data.totalCount, PAGE_SIZE, type);
    } catch (err) {
        console.error("리스트 요청 오류:", err);
    }
}

function renderCompanyList(list) {
    const container = document.getElementById("company-list");
    container.innerHTML = "";

    if (!list || list.length === 0) {
        container.innerHTML = "<p class=\"empty-message\">등록된 기업이 없습니다.</p>";
        return;
    }

    list.forEach(company => {
        const coverMarkup = company.coverUrl
            ? `<img src="${company.coverUrl}" alt="커버 이미지" class="company-cover">`
            : `<div class="cover-placeholder">이미지 없음</div>`;

        const nameSource = (company.companyName || "O").trim();
        const logoInitial = nameSource ? nameSource.charAt(0).toUpperCase() : "O";

        const logoMarkup = company.logoUrl
            ? `<img src="${company.logoUrl}" alt="로고" class="company-logo">`
            : `<div class="company-logo logo-placeholder">${logoInitial}</div>`;

        const shortIntro = company.shortIntro
            ? `<p class="short-desc">${company.shortIntro}</p>`
            : "";

        const region = company.region
            ? `<p><strong>지역</strong> ${company.region}</p>`
            : "";

        const companyType = company.companyType
            ? `<p><strong>분류</strong> ${company.companyType}</p>`
            : "";

        const card = `
            <div class="company-card" data-id="${company.companyId}">
                <div class="cover-wrapper">
                    ${coverMarkup}
                </div>
                <div class="card-body">
                    ${logoMarkup}
                    <h3>${company.companyName || "이름 미정"}</h3>
                    ${shortIntro}
                    ${region}
                    ${companyType}
                </div>
            </div>
        `;

        container.insertAdjacentHTML("beforeend", card);
    });

    document.querySelectorAll(".company-card").forEach(card => {
        card.addEventListener("click", () => {
            const companyId = card.getAttribute("data-id");
            if (!companyId) return;
            window.location.href = `/openwave/company/detail/${companyId}`;
        });
    });
}

function renderPagination(page, totalCount, size, type) {
    const container = document.getElementById("pagination");
    container.innerHTML = "";

    const totalPage = Math.ceil(totalCount / size);
    if (totalPage <= 1) return;

    const startPage = Math.floor((page - 1) / PAGE_GROUP_SIZE) * PAGE_GROUP_SIZE + 1;
    const endPage = Math.min(startPage + PAGE_GROUP_SIZE - 1, totalPage);

    container.innerHTML += `
        <a href="/openwave/company/list?type=${type}&page=${Math.max(page - 1, 1)}"
           class="page-btn${page === 1 ? " disabled" : ""}">이전</a>
    `;

    for (let i = startPage; i <= endPage; i++) {
        container.innerHTML += `
            <a href="/openwave/company/list?type=${type}&page=${i}"
               class="page-btn ${i === page ? "active" : ""}">
                ${i}
            </a>
        `;
    }

    container.innerHTML += `
        <a href="/openwave/company/list?type=${type}&page=${Math.min(page + 1, totalPage)}"
           class="page-btn${page === totalPage ? " disabled" : ""}">다음</a>
    `;
}
