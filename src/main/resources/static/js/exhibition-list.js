async function loadExhibitions(params) {
    try {
        const response = await fetch("/api/exhibitions?" + params)

        if (!response.ok) {
            const error = new Error("기획전 조회 실패")
            error.status = response.status
            throw error
        }

        const data = await response.json()
       	
		clearContainer("error-container")
		
        renderExhibitions(data.items)
        renderPagination(data.currentPage, data.totalPages, 10, changeListPage)

        window.scrollTo({
            top: 0,
            behavior: "instant"
        })
    }
    catch (error) {
        switch (error.status) {
            case 400:
                renderExhibitionError("잘못된 요청입니다.")
                break

            case 404:
                renderExhibitionError("요청한 페이지를 찾을 수 없습니다.")
                break

            case 500:
                renderExhibitionError("서버에서 오류가 발생했습니다.")
                break

            default:
                renderExhibitionError("기획전 조회 중 오류가 발생했습니다.")
                break
        }
    }
}

function renderExhibitions(items) {
	const exhibitionListContainer = clearContainer("exhibition-list")

    if (items.length === 0) {
        const emptyMsg = document.createElement("p")
        emptyMsg.className = "exhibition-empty"
        emptyMsg.textContent = "선택된 필터에 해당하는 기획전이 없습니다."

        exhibitionListContainer.appendChild(emptyMsg)
        return
    }

    for (const item of items) {
        const cardContainer = document.createElement("a")
        cardContainer.className = "exhibition-card"
        cardContainer.href = "/exhibitions/detail?prdgrIdx=" + item.id

        const imgContainer = document.createElement("img")
        imgContainer.src = item.image

        cardContainer.appendChild(imgContainer)

        const brandConatiner = document.createElement("h4")
        brandConatiner.textContent = item.brand

        cardContainer.appendChild(brandConatiner)

        const titleConatiner = document.createElement("p")
        titleConatiner.textContent = item.name

        cardContainer.appendChild(titleConatiner)

        exhibitionListContainer.append(cardContainer)
    }
}

function renderExhibitionError(title) {
	const errorContainer = clearContainer("error-container")
	clearContainer("exhibition-list")
	clearContainer("pagination")

    const errorTitleContainer = document.createElement("h1")
    errorTitleContainer.textContent = title

    const errorMsgContainer = document.createElement("h3")
    errorMsgContainer.textContent = "기획전을 불러오지 못했습니다."

    errorContainer.appendChild(errorTitleContainer)
    errorContainer.appendChild(errorMsgContainer)

    const backButtonContainer = document.createElement("button")
    backButtonContainer.textContent = "기획전 목록으로 돌아가기"

    backButtonContainer.addEventListener("click", () => window.location.href = "/exhibitions")

    errorContainer.appendChild(backButtonContainer)
}

function restoreFromUrl() {
    const params = new URLSearchParams(window.location.search)

    document.getElementById("brand").value = params.get("brand") ?? ""
    document.getElementById("theme").value = params.get("theme") ?? ""

    loadExhibitions(params)
}

function changeListPage(page = 1) {
    const brand = document.getElementById("brand").value
    const theme = document.getElementById("theme").value

    const params = new URLSearchParams({ brand, theme, page })

    changePage(params, "/exhibitions", restoreFromUrl)
}

function clearContainer(id) {
	const container = document.getElementById(id)
	container.innerHTML = ""
	
	return container
}


window.addEventListener("popstate", restoreFromUrl)

document.getElementById("brand").addEventListener("change", () => changeListPage(1))

document.getElementById("theme").addEventListener("change", () => changeListPage(1))

restoreFromUrl()