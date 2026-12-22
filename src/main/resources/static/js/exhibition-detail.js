async function loadProducts(params) {
    try {
        const response = await fetch(
            "/api/exhibitions/detail/products?" + params
        )

        if (!response.ok) {
            const error = new Error("상품 조회 실패")
            error.status = response.status
            throw error
        }

        const data = await response.json()

        renderProducts(data.items)
        renderPagination(
            data.currentPage,
            data.totalPages,
            10,
            changeDetailPage
        )

    } catch (error) {
        switch (error.status) {
            case 400:
                renderProductError("잘못된 요청입니다.")
                break
            case 404:
                renderProductError("요청한 페이지를 찾을 수 없습니다.")
                break
            default:
                renderProductError("상품 조회 중 오류가 발생했습니다.")
                break
        }
    }
}

function renderProducts(items) {
    const products = document.querySelector(".product-cards")
    products.innerHTML = ""

    if (items.length === 0) {
        const emptyMsg = document.createElement("p")
        emptyMsg.className = "product-empty"
        emptyMsg.textContent = "해당하는 상품이 없습니다."
        products.appendChild(emptyMsg)
        return
    }

    for (const item of items) {
        const card = document.createElement("div")
        card.className = "product-card"

        const img = document.createElement("img")
        img.className = "product-image"
        img.src = item.prdImg
        img.alt = item.prdName
        card.appendChild(img)

        const brand = document.createElement("p")
        brand.className = "product-brand"
        brand.textContent = item.prdBr
        card.appendChild(brand)

        const name = document.createElement("p")
        name.className = "product-name"
        name.textContent = item.prdName
        card.appendChild(name)

        const price = document.createElement("p")
        price.className = "product-price"
        price.textContent =
            Number(item.prdPrc).toLocaleString("ko-KR") + "원"
        card.appendChild(price)

        products.appendChild(card)
    }
}

function renderProductError(message) {
    const products = document.querySelector(".product-cards")
    products.innerHTML = ""

    const errorMsg = document.createElement("p")
    errorMsg.className = "product-error"
    errorMsg.textContent = message

    products.appendChild(errorMsg)

    document.getElementById("pagination").innerHTML = ""
}

function changeDetailPage(page = 1) {
    const params = new URLSearchParams(window.location.search)

    params.set("page", page)

    changePage(params, "/exhibitions/detail", restoreUrl)
}

function changeCategory(category) {
    const params = new URLSearchParams(window.location.search)

    params.set("category", category)
    params.set("page", 1)

    changePage(params, "/exhibitions/detail", restoreUrl)
}

function initCategoryEvents() {
    const buttons = document.querySelectorAll(".category-button")

    for (const button of buttons) {
        button.addEventListener("click", () => {
            changeCategory(button.dataset.category)
        })
    }
}

function restoreUrl() {
    const params = new URLSearchParams(window.location.search)
    const category = params.get("category") ?? ""

    const buttons = document.querySelectorAll(".category-button")

    for (const button of buttons) {
        button.classList.toggle(
            "active",
            button.dataset.category === category
        )
    }

    loadProducts(params)
}

window.addEventListener("popstate", restoreUrl)

initCategoryEvents()
restoreUrl()