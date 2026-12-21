function initCategoryButtons() {
	const categoryButtons = document.querySelector(".category-buttons")
	
	const productCards = document.querySelectorAll(".product-card")
	
	const categories = new Set()
	
	for (const productCard of productCards) {
		categories.add(productCard.dataset.category)
	}
	
	for (const category of categories) {
		const btn = document.createElement("button")
		btn.type = "button"
		btn.className = "category-button"
		btn.textContent = category
		
		btn.dataset.category = category
		categoryButtons.appendChild(btn)
	}
}

function initCategoryEvents(){
	const btns = document.querySelectorAll(".category-button")
	
	for (const btn of btns) {
		btn.addEventListener("click", () => {
			filterProducts(btn.dataset.category)
		})
		
	}
}

function filterProducts(category) {
	const products = document.querySelectorAll(".product-card")
	

	
	for (const product of products) {
		if (category === "all" || category == product.dataset.category) {
			product.style.display=""
		}
		else  {
			product.style.display="none"
		}
	}
}

initCategoryButtons()
initCategoryEvents()