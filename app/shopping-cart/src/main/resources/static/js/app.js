let cart = [];

function addToCart(name, price) {

    const existingProduct = cart.find(
        item => item.name === name
    );

    if (existingProduct) {
        existingProduct.quantity++;
    } else {
        cart.push({
            name: name,
            price: price,
            quantity: 1
        });
    }

    updateCart();

    alert(name + " added to cart!");
}

function updateCart() {

    let totalItems = 0;
    let totalPrice = 0;

    cart.forEach(item => {
        totalItems += item.quantity;
        totalPrice += item.price * item.quantity;
    });

    document.getElementById("cart-count").innerText =
        totalItems;

    document.getElementById("cart-total").innerText =
        "₹" + totalPrice.toLocaleString("en-IN");
}

function searchProducts() {

    const searchValue =
        document.getElementById("search").value.toLowerCase();

    const products =
        document.querySelectorAll(".product-card");

    products.forEach(product => {

        const productName =
            product.querySelector("h3").innerText.toLowerCase();

        product.style.display =
            productName.includes(searchValue) ? "block" : "none";
    });
}
