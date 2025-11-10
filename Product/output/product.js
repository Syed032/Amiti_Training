"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
class Products {
    name;
    price;
    pId;
    constructor(name, price, pId) {
        this.name = name;
        this.price = price;
        this.pId = pId;
    }
}
var product = new Products("samsung", 12000, 1001);
