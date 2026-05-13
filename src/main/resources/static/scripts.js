const URL = "http://localhost:4000/api/products";

// ================= CREATE =================
const productName = document.getElementById("productName");
const productDescription = document.getElementById("productDescription");
const productBasePrice = document.getElementById("productBasePrice");
const productDiscount = document.getElementById("productDiscount");
const productStock = document.getElementById("productStock");
const categorySelect = document.getElementById("categorySelect");
const clearFormBtn = document.getElementById("clearFormBtn");


// ================= SEARCH =================
const searchName = document.getElementById("searchName");
const searchCategory = document.getElementById("searchCategory");
const searchBtn = document.getElementById("searchBtn");
const clearSearchBtn = document.getElementById("clearSearchBtn");

// ================= EDIT =================
const editId = document.getElementById("editId");
const editName = document.getElementById("editName");
const editDescription = document.getElementById("editDescription");
const editBasePrice = document.getElementById("editBasePrice");
const editDiscount = document.getElementById("editDiscount");
const editStock = document.getElementById("editStock");
const editCategorySelect = document.getElementById("editCategorySelect");
const editForm = document.getElementById("editForm");
const editTitle = document.getElementById("editTitle");

// ================= LIST =================
const productList = document.getElementById("productList");

// ================= BUTTONS =================
document.getElementById("createBtn").addEventListener("click", createProduct);
document.getElementById("listBtn").addEventListener("click", listProducts);
document.getElementById("updateBtn").addEventListener("click", updateProduct);
searchBtn.addEventListener("click", searchProducts);
clearFormBtn.addEventListener("click", clearFormInputs)
clearSearchBtn.addEventListener("click", clearSearch);

window.addEventListener("load", loadCategories);

// ======================================================
// CREATE
// ======================================================
function createProduct() {

   if (!productName.value.trim()) {
       alert("El nombre es obligatorio");
       return;
   }

   if (!productBasePrice.value || Number(productBasePrice.value) <= 0) {
       alert("El precio debe ser mayor que 0");
       return;
   }

   if (!productStock.value || Number(productStock.value) < 0) {
       alert("El stock no puede ser negativo");
       return;
   }

   if (!categorySelect.value) {
       alert("Selecciona una categoría");
       return;
   }

    const product = {
        name: productName.value.trim(),
        description: productDescription.value.trim(),
        basePrice: Number(productBasePrice.value),
        discount: Number(productDiscount.value),
        stock: Number(productStock.value),
        category: {
            id: Number(categorySelect.value)
        }
    };

    fetch(URL, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(product)
    })
    .then(() => {
        listProducts();
        clearInputs();
    });
}

// ======================================================
// READ
// ======================================================
function listProducts() {

    fetch(URL)
        .then(res => res.json())
        .then(renderProducts);
}

// ======================================================
// SEARCH
// ======================================================
function searchProducts() {

    const name = searchName.value.trim();
    const category = searchCategory.value;

    let url = URL + "/search?";

    if (name) {
        url += `name=${name}`;
    } else if (category) {
        url = `http://localhost:4000/api/products/category/${category}`;
    } else url = `http://localhost:4000/api/products`;

    fetch(url)
        .then(res => res.json())
        .then(renderProducts);
}

// ======================================================
// RENDER SAFE (IMPORTANTE PARA TU ERROR)
// ======================================================
function renderProducts(products) {

    productList.innerHTML = "";

    products.forEach(p => {

        const categoryName = p.category?.name ?? "Sin categoría";

        const li = document.createElement("li");

        li.innerHTML = `
            <strong>${p.name}</strong> - ${p.basePrice}€
            (Final: ${p.finalPrice})
            | Stock: ${p.stock}
            | ${categoryName}
            <br></br>
            <button onclick="loadProduct(${p.id})">Editar</button>
            <button onclick="deleteProduct(${p.id})">Eliminar</button>
        `;

        productList.appendChild(li);
    });
}

// ======================================================
// CATEGORIES
// ======================================================
function loadCategories() {

    fetch("http://localhost:4000/api/categories")
        .then(res => res.json())
        .then(categories => {
            categorySelect.innerHTML = `
               <option value="" disabled selected>Selecciona una categoría</option>
                `;

            const empty = document.createElement("option");
            editCategorySelect.innerHTML = "";
            searchCategory.innerHTML = "";

            empty.value = "";
            empty.textContent = "Todas las categorías";
            searchCategory.appendChild(empty);

            categories.forEach(cat => {

                const opt1 = new Option(cat.name, cat.id);
                const opt2 = new Option(cat.name, cat.id);
                const opt3 = new Option(cat.name, cat.name);

                categorySelect.appendChild(opt1);
                editCategorySelect.appendChild(opt2);
                searchCategory.appendChild(opt3);
            });
        });
}

// ======================================================
// LOAD PRODUCT
// ======================================================
function loadProduct(id) {

    fetch(`${URL}/${id}`)
        .then(res => res.json())
        .then(p => {

            editForm.style.display = "block";
            editTitle.style.display = "block";

            editId.value = p.id;
            editName.value = p.name;
            editDescription.value = p.description;
            editBasePrice.value = p.basePrice;
            editDiscount.value = p.discount;
            editStock.value = p.stock;
            editCategorySelect.value = p.category?.id;
        });
}

// ======================================================
// UPDATE
// ======================================================
function updateProduct() {

    const id = editId.value;

    const product = {
        name: editName.value.trim(),
        description: editDescription.value.trim(),
        basePrice: Number(editBasePrice.value),
        discount: Number(editDiscount.value),
        stock: Number(editStock.value),
        category: {
            id: Number(editCategorySelect.value)
        }
    };

    fetch(`${URL}/${id}`, {
        method: "PUT",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(product)
    })
    .then(() => {
        listProducts();
        editForm.style.display = "none";
        editTitle.style.display = "none";
    });
}

// ======================================================
// DELETE
// ======================================================
function deleteProduct(id) {

    fetch(`${URL}/${id}`, { method: "DELETE" })
        .then(() => listProducts());
}

// ======================================================
// UTILS
// ======================================================
function clearFormInputs() {
    productName.value = "";
    productDescription.value = "";
    productBasePrice.value = "";
    productDiscount.value = "";
    productStock.value = "";
    categorySelect.value = ""
}

function clearSearch() {
    searchName.value= "";
    searchCategory.value = "";
    productList.innerHTML = "";
}