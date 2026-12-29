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
            case 500:
                renderProductError("서버에서 오류가 발생했습니다.")
                break
            default:
                renderProductError("상품 조회 중 오류가 발생했습니다.")
                break
        }
    }
}

function renderProducts(items) {
    const productContainer = clearContainer("product-cards")

    if (items.length === 0) {
        const emptyMsg = document.createElement("p")
        emptyMsg.className = "product-empty"
        emptyMsg.textContent = "해당하는 상품이 없습니다."
        productContainer.appendChild(emptyMsg)
        return
    }

    for (const item of items) {
        const cardContainer = document.createElement("div")
        cardContainer.className = "product-card"

        const imgContainer = document.createElement("img")
        imgContainer.className = "product-image"
        imgContainer.src = item.prdImg
        imgContainer.alt = item.prdName
        cardContainer.appendChild(imgContainer)

        const brandContainer = document.createElement("p")
        brandContainer.className = "product-brand"
        brandContainer.textContent = item.prdBr
        cardContainer.appendChild(brandContainer)

        const nameContainer = document.createElement("p")
        nameContainer.className = "product-name"
        nameContainer.textContent = item.prdName
        cardContainer.appendChild(nameContainer)

        const priceContainer = document.createElement("div")
        priceContainer.className = "product-price"
		
		if (item.saleRate > 0) {
		    const originalPriceContainer = document.createElement("p")
		    originalPriceContainer.className = "product-original-price"
		    originalPriceContainer.textContent =
		        Number(item.prdPrc).toLocaleString("ko-KR") + "원"

		    priceContainer.appendChild(originalPriceContainer)

		    const saleRateContainer = document.createElement("span")
		    saleRateContainer.className = "product-sale-rate"
		    saleRateContainer.textContent = item.saleRate + "%"

		    priceContainer.appendChild(saleRateContainer)
		}

		const salePriceContainer = document.createElement("span")
		salePriceContainer.className = "product-sale-price"
		salePriceContainer.textContent =
		    Number(item.salePrc).toLocaleString("ko-KR") + "원"

		priceContainer.appendChild(salePriceContainer)

		cardContainer.appendChild(priceContainer)

		productContainer.appendChild(cardContainer)
    }
}

function renderProductError(message) {
    const productContainer = clearContainer("product-cards")

    const errorMsg = document.createElement("p")
    errorMsg.className = "product-error"
    errorMsg.textContent = message

    productContainer.appendChild(errorMsg)

    clearContainer("pagination")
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

function clearContainer(id) {
    const container = document.getElementById(id)
    container.innerHTML = ""

    return container
}

window.addEventListener("popstate", restoreUrl)

initCategoryEvents()
restoreUrl()