function renderPagination(currentPage, totalPages, pageGroupSize, onChangePage) {
    const pagination = document.getElementById("pagination")
    pagination.innerHTML = ""

    const startPage = Math.floor((currentPage - 1) / pageGroupSize) * pageGroupSize + 1
    const endPage = Math.min(startPage + pageGroupSize - 1, totalPages)

    if (startPage > 1) {
        createPageButton("❮❮", 1, false, pagination, onChangePage)
        createPageButton("❮", startPage - 1, false, pagination, onChangePage)
    }

    for (let i = startPage;i <= endPage;i++) {
        createPageButton(i, i, i === currentPage ? true : false, pagination, onChangePage)
    }

    if (endPage < totalPages) {
        createPageButton("❯", endPage + 1, false, pagination, onChangePage)
        createPageButton("❯❯", totalPages, false, pagination, onChangePage)
    }

}

function createPageButton(label, targetPage, isActive, pagination, onChangePage) {
    const btn = document.createElement("button")
    btn.textContent = label
    btn.addEventListener("click", () => onChangePage(targetPage))
    if (isActive) {
        btn.classList.add("active")
    }
    pagination.appendChild(btn)
}

function changePage(params, baseUrl, restoreFromUrl) {
    if (window.location.search !== "?" + params) {
        history.pushState(null, "", baseUrl + "?" + params)
    }

    restoreFromUrl()
}