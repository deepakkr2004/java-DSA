class Cashier {
    int n;
    int discount;
    HashMap<Integer, Integer> map;
    int cus_num = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        map = new HashMap<>();

        for(int i=0; i<products.length; i++){

            int id = products[i];
            int price = prices[i];

            map.put(id, price);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        cus_num++;
        double bill = 0;
        for(int i=0; i<product.length; i++){
            int id = product[i];
            int count = amount[i];
            bill += map.get(id) * count;
        }
        if(cus_num == n){
            cus_num = 0;
            bill = bill * ((100.0 - discount) / 100.0);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */