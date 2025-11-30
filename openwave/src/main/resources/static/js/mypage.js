document.addEventListener("DOMContentLoaded", () => {
    loadMyPageData();
});

async function loadMyPageData() {
    try {
        const res = await fetch("/api/mypage/data", { credentials: "include" });
        if (!res.ok) {
            console.error("마이페이지 데이터 로드 실패");
            return;
        }

        const data = await res.json();

        // 1. 회원 정보 렌더링
        renderMemberInfo(data.member);

        // -------------------------------------
        // 회사 존재 여부 판별
        // -------------------------------------
        const hasCompany =
            data.company &&
            typeof data.company === "object" &&
            data.company.companyId &&
            data.company.companyName;

        // -------------------------------------
        // 회사 없음 → 등록 섹션만 보이고 나머지는 숨김
        // -------------------------------------
        if (!hasCompany) {
            document.getElementById("companyInfoSection").style.display = "none";
            document.getElementById("proposalSection").style.display = "none";
            document.getElementById("investmentRequestSection").style.display = "none";
            document.getElementById("investmentSection").style.display = "none";

            document.getElementById("companyRegisterSection").style.display = "block";

            document.getElementById("startupRegisterBtn").onclick = () => {
                window.location.href = "/openwave/company/startup/register";
            };
            document.getElementById("investorRegisterBtn").onclick = () => {
                window.location.href = "/openwave/company/investor/register";
            };

            return;
        }

        // -------------------------------------
        // 회사 있음 → 모든 섹션 표시 + 내용 렌더링
        // -------------------------------------
        document.getElementById("companyInfoSection").style.display = "block";
        document.getElementById("proposalSection").style.display = "block";
        document.getElementById("investmentRequestSection").style.display = "block";
        document.getElementById("investmentSection").style.display = "block";
        document.getElementById("companyRegisterSection").style.display = "none";

        renderCompanyInfo(data.company);
        renderProposalSummary(data.proposalSummary);
        renderInvestmentRequestSummary(data.investmentRequestSummary);
        renderInvestmentSummary(data.investmentSummary);

    } catch (err) {
        console.error("마이페이지 요청 중 오류:", err);
    }
}

//
// ----------------------
// 1. 개인정보
// ----------------------
function renderMemberInfo(m) {
    document.getElementById("member-username").innerText = m.username;
    document.getElementById("member-name").innerText = m.name;
    document.getElementById("member-email").innerText = m.email;
    document.getElementById("member-phone").innerText = m.phone;
    document.getElementById("member-role").innerText = m.role;
    document.getElementById("member-createdAt").innerText = m.createdAt;

    document.getElementById("memberEditBtn").onclick = () => {
        window.location.href = "/member/edit";
    };
}

//
// ----------------------
// 2. 회사 정보
// ----------------------
function renderCompanyInfo(c) {
    document.getElementById("company-name").innerText = c.companyName;
    const homepage = document.getElementById("company-homepage");
    homepage.innerText = c.homepage;
    homepage.href = c.homepage;

    document.getElementById("company-shortIntro").innerText = c.shortIntro;
    document.getElementById("company-type").innerText = c.companyType;
    document.getElementById("company-region").innerText = c.region;
    document.getElementById("company-businessNumber").innerText = c.businessNumber;
    document.getElementById("company-establishedAt").innerText = c.establishedAt;

    document.getElementById("companyDetailBtn").onclick = () => {
        window.location.href = `/company/${c.companyId}`;
    };
    document.getElementById("companyEditBtn").onclick = () => {
        window.location.href = `/company/${c.companyId}/edit`;
    };
}

//
// ----------------------
// 공통 템플릿 복제
// ----------------------
function cloneTemplate(id) {
    return document.getElementById(id).content.cloneNode(true);
}

//
// ----------------------
// 슬라이드 토글
// ----------------------
function bindSlide(node) {
    const header = node.querySelector(".slide-header");
    const body = node.querySelector(".slide-body");
    header.addEventListener("click", () => {
        body.style.display = body.style.display === "block" ? "none" : "block";
    });
}

//
// ------------------------
// 3. 최근 제안
// ------------------------
function renderProposalSummary(list) {
    const container = document.getElementById("proposalSummary");
    container.innerHTML = "";

    list?.forEach(item => {
        const node = cloneTemplate("proposalItemTemplate");

        node.querySelector(".title").innerText = item.title;
        node.querySelector(".date").innerText = item.createdAt;
        node.querySelector(".summary").innerText =
            `${item.type === "SENT" ? "보낸 제안" : "받은 제안"} | ${item.senderCompanyName} → ${item.receiverCompanyName}`;
        node.querySelector(".content").innerText = item.contentPreview;

        bindSlide(node);
        container.appendChild(node);
    });

    document.getElementById("proposalMoreBtn").onclick = () => {
        window.location.href = "/openwave/proposal/list";
    };
}

//
// ------------------------
// 4. 최근 투자 요청
// ------------------------
function renderInvestmentRequestSummary(list) {
    const container = document.getElementById("investmentRequestSummary");
    container.innerHTML = "";

    list?.forEach(item => {
        const node = cloneTemplate("investmentRequestTemplate");

        node.querySelector(".title").innerText = item.title;
        node.querySelector(".date").innerText = item.createdAt;
        node.querySelector(".summary").innerText =
            `${item.type === "SENT" ? "보낸 요청" : "받은 요청"} | ${item.senderCompanyName} → ${item.receiverCompanyName} | 상태: ${item.state}`;

        node.querySelector(".amount").innerText = item.amount.toLocaleString();
        node.querySelector(".round").innerText = item.round;
        node.querySelector(".content").innerText = item.contentPreview;

        bindSlide(node);
        container.appendChild(node);
    });

    document.getElementById("investmentRequestMoreBtn").onclick = () => {
        window.location.href = "/investment/request/list";
    };
}

//
// ------------------------
// 5. 최근 투자 내역
// ------------------------
function renderInvestmentSummary(list) {
    const container = document.getElementById("investmentSummary");
    container.innerHTML = "";

    list?.forEach(item => {
        const node = cloneTemplate("investmentItemTemplate");

        node.querySelector(".title").innerText = item.title;
        node.querySelector(".date").innerText = item.confirmedAt;
        node.querySelector(".summary").innerText =
            `${item.type === "SENT" ? "내가 투자함" : "내가 투자받음"} | ${item.investorCompanyName} → ${item.startupCompanyName}`;

        node.querySelector(".finalAmount").innerText = item.finalAmount.toLocaleString();
        node.querySelector(".finalRound").innerText = item.finalRound;

        bindSlide(node);
        container.appendChild(node);
    });

    document.getElementById("investmentMoreBtn").onclick = () => {
        window.location.href = "/investment/list";
    };
}