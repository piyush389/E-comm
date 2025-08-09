let cart=JSON.parse(localStorage.getItem("cart")) || [];  //item get karo local storage se agar nhi hai to empty array dedo

function loadCart(){
    let cart=JSON.parse(localStorage.getItem("cart")) || []; 
    let cartItems=document.getElementById("cart-items");
    let totalAmount=0;
    cartItems.innerHTML="";

    cart.forEach((item,index) => {
        let itemTotal=item.price * item.quantity;
        totalAmount+=itemTotal;
        
               cartItems.innerHTML +=`

            <tr>
                <td><img src="${item.imageUrl}" width="50"></td>
                <td>${item.name}</td>
                <td>${item.price}</td>
                <td>
                    <button class="btn btn-sm btn-secondary" onclick="changeQuantity(${index},-1)">-</button>
                    ${item.quantity}
                    <button class="btn btn-sm btn-secondary" onclick="changeQuantity(${index},1)">+</button>
                </td>
                <td>₹ ${itemTotal}</td>
                <td><button class="btn btn-danger btn-sm" onclick="removeFromCart(${index})">X</button></td>
            </tr>
        `;
    });

    document.getElementById("total-amount").innerText=totalAmount;
        
    
}
function addToCart(id,name,price,imageUrl)
{
    console.log("Adding product to cart:",id,name,price,imageUrl);

    price=parseFloat(price);
    let itemIndex=cart.findIndex((item)=> item.id===id) //this is a findindex method in which it is finding the id of the product 
                                                       // if we found id of the product then store in itemIndex if not able to find
                                                       // Itemindex will be -1
    if(itemIndex!==-1){  //if we are not able to find the itemIndex will -1 in java script we are not able to find the value will be -1 
        cart[itemIndex].quantity+=1;  //if it the itemIndex in not -1 that mens itemIndex is able to find the id and it will just 
                                    //increase the quntity by 1
    }
    else{
        cart.push({                 //if itemIndex not able to find the id then we have to add the product into the cart
            id:id,  //fast tracking
            name:name,
            price:price,
            imageUrl:imageUrl,
            quantity:1
        });
    }

    localStorage.setItem("cart",JSON.stringify(cart))
    updateCartCounter(); //--> this method is home work
}
 function updateCartCounter(){
    document.querySelector(".cart-badge").innerText=cart.length
 }

 function changeQuantity(index,change)
 {
    let cart=JSON.parse(localStorage.getItem("cart")) || [];
    cart[index].quantity+=change;
    if(cart[index].quantity<0) cart.splice(index,1);    //splice is a inbuilt method in javascript which are 
                                                        // add delete update element in array
    localStorage.setItem("cart",JSON.stringify(cart));  //stringify method converts javascript object or array in json format
    loadCart();  
    updateCartCounter();
 }  
 function removeFromCart(index)
 {
    let cart=JSON.parse(localStorage.getItem("cart")) || [];
    cart.splice(index,1);                               //splice is a inbuilt method in javascript which are 
                                                        // add delete update element in array
    localStorage.setItem("cart",JSON.stringify(cart));  //stringify method converts javascript object or array in json format
    loadCart();  
    updateCartCounter();
 }


{
     let cart=JSON.parse(localStorage.getItem("cart")) || [];
}

 document.addEventListener("DOMContentLoaded",loadCart)