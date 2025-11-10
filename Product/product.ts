class Products{
    name:string;
    price:number;
    pId:number;
    inCart=false;
    isOrdered=false;

    constructor(name:string,price:number,pId:number)
    {
        this.name=name;
        this.price=price;
        this.pId=pId;
    }

    addToCart()
    {
        this.inCart=true;
    }

    buyProduct()
    {
        if(this.inCart)
        {
            return `product ${this.name} is ordered with the price ${this.price}`;
        }
        else
        {
            return "no item added to cart";
        }
    }
}

var product=new Products("samsung",12000,1001);

product.addToCart();

console.log(product.buyProduct());