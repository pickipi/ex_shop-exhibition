async function loadExhibitions(params) {
    try {
        const response = await fetch("/api/exhibitions?" + params)

        if (!response.ok) {
            const error = new Error("기획전 조회 실패")
            error.status = response.status
            throw error
        }

        const data = await response.json()
       	
		const errorList = document.getElementById("error-container")
		errorList.innerHTML = ""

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

function renderExhibitionError(title) {
    const list = document.getElementById("error-container")
    list.innerHTML = ""
	
	const exhibitionList = document.getElementById("exhibition-list")
	exhibitionList.innerHTML = ""
	const pagination = document.getElementById("pagination")
	pagination.innerHTML = ""

    const errorHeadMsag = document.createElement("h1")
    errorHeadMsag.textContent = title

    const errorMsg = document.createElement("h3")
    errorMsg.textContent = "기획전을 불러오지 못했습니다."

    list.appendChild(errorHeadMsag)
    list.appendChild(errorMsg)

    const backBtn = document.createElement("button")
    backBtn.textContent = "기획전 목록으로 돌아가기"

    backBtn.addEventListener("click", () => window.location.href = "/exhibitions")

    list.appendChild(backBtn)
}

function changeListPage(page = 1) {
    const brand = document.getElementById("brand").value
    const theme = document.getElementById("theme").value

    const params = new URLSearchParams({ brand, theme, page })

    changePage(params, "/exhibitions", restoreFromUrl)
}

function renderExhibitions(items) {
    const list = document.getElementById("exhibition-list")
    list.innerHTML = ""

    if (items.length === 0) {
        const emptyMsg = document.createElement("p")
        emptyMsg.className = "exhibition-empty"
        emptyMsg.textContent = "선택된 필터에 해당하는 기획전이 없습니다."

        list.appendChild(emptyMsg)
        return
    }

    for (const item of items) {
        const card = document.createElement("a")
        card.className = "exhibition-card"
        card.href = "/exhibitions/detail?prdgrIdx=" + item.id

        const img = document.createElement("img")
        img.src = item.image

        card.appendChild(img)

        const brand = document.createElement("h4")
        brand.textContent = item.brand

        card.appendChild(brand)

        const title = document.createElement("p")
        title.textContent = item.name

        card.appendChild(title)

        list.append(card)
    }
}

function restoreFromUrl() {
    const params = new URLSearchParams(window.location.search)

    document.getElementById("brand").value = params.get("brand") ?? ""
    document.getElementById("theme").value = params.get("theme") ?? ""

    loadExhibitions(params)
}

window.addEventListener("popstate", restoreFromUrl)

document.getElementById("brand").addEventListener("change", () => changeListPage(1))

document.getElementById("theme").addEventListener("change", () => changeListPage(1))

restoreFromUrl()