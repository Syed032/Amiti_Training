var Products = /** @class */ (function () {
    function Products(name, price, pId) {
        this.inCart = false;
        this.isOrdered = false;
        this.name = name;
        this.price = price;
        this.pId = pId;
    }
    Products.prototype.addToCart = function () {
        this.inCart = true;
    };
    Products.prototype.buyProduct = function () {
        if (this.inCart) {
            return "product ".concat(this.name, " is ordered with the price ").concat(this.price);
        }
        else {
            return "no item added to cart";
        }
    };
    return Products;
}());
var product = new Products("samsung", 12000, 1001);
product.addToCart();
console.log(product.buyProduct());
