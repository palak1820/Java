let products = [
    {
      "id": 1,
      "title": "Essence Mascara Lash Princess",
      "price": 9.99,
      "rating": 2.56,
      "brand": "Essence",
      "image": "https://cdn.dummyjson.com/product-images/beauty/essence-mascara-lash-princess/1.webp"
    },
    {
      "id": 2,
      "title": "Eyeshadow Palette with Mirror",
      "price": 19.99,
      "rating": 2.86,
      "brand": "Glamour Beauty",
      "image": "https://cdn.dummyjson.com/product-images/beauty/eyeshadow-palette-with-mirror/1.webp"
    },
    {
      "id": 3,
      "title": "Powder Canister",
      "price": 14.99,
      "rating": 4.64,
      "brand": "Velvet Touch",
      "image": "https://cdn.dummyjson.com/product-images/beauty/powder-canister/1.webp"
    },
    {
      "id": 4,
      "title": "Red Lipstick",
      "price": 12.99,
      "rating": 4.36,
      "brand": "Chic Cosmetics",
      "image": "https://cdn.dummyjson.com/product-images/beauty/red-lipstick/1.webp"
    },
    {
      "id": 5,
      "title": "Red Nail Polish",
      "price": 8.99,
      "rating": 4.32,
      "brand": "Nail Couture",
      "image": "https://cdn.dummyjson.com/product-images/beauty/red-nail-polish/1.webp"
    },
    {
      "id": 6,
      "title": "Essence Mascara Lash Princess",
      "price": 9.99,
      "rating": 2.56,
      "brand": "Essence",
      "image": "https://cdn.dummyjson.com/product-images/beauty/essence-mascara-lash-princess/1.webp"
    },
    {
      "id": 7,
      "title": "Eyeshadow Palette with Mirror",
      "price": 19.99,
      "rating": 2.86,
      "brand": "Glamour Beauty",
      "image": "https://cdn.dummyjson.com/product-images/beauty/eyeshadow-palette-with-mirror/1.webp"
    },
    {
      "id": 8,
      "title": "Powder Canister",
      "price": 14.99,
      "rating": 4.64,
      "brand": "Velvet Touch",
      "image": "https://cdn.dummyjson.com/product-images/beauty/powder-canister/1.webp"
    },
    {
      "id": 9,
      "title": "Red Lipstick",
      "price": 12.99,
      "rating": 4.36,
      "brand": "Chic Cosmetics",
      "image": "https://cdn.dummyjson.com/product-images/beauty/red-lipstick/1.webp"
    },
    {
      "id": 10,
      "title": "Red Nail Polish",
      "price": 8.99,
      "rating": 4.32,
      "brand": "Nail Couture",
      "image": "https://cdn.dummyjson.com/product-images/beauty/red-nail-polish/1.webp"
    }
]

for(let i=1;i<products.length;i++){
let div= document.createElement("div")
div.classList.add("card")

let img=document.createElement("img");
img.src=products[1].image

let title = document.createElement("h2");
title.innerText=products[1].title;


let price = document.createElement("h2");
price.innerText=products[1].price

div.appendChild(img);
div.appendChild(title)
div.appendChild(price)

document.getElementsByClassName("box")[1].appendChild(div)}
