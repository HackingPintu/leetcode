class Cashier {

    private Cashier obj;
    private int n;
    private int discount;
    private int[] products;
    private int[] prices;
    private int count = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
    }

    public double getBill(int[] product, int[] amount) {
        this.count++;
        int n = product.length;
        double total = 0.0;

        for (int i = 0; i < n; i++){
            int pos = finder(product[i], this.products);
            total += (amount[i] * this.prices[pos]);
        }
        if (count % this.n == 0){
            return total * (100 - this.discount)/100;
        }

        return total;

    }

    private int finder(int value, int arr[]){
        int pos = 0;
        for (int i = 0; i < arr.length; i++){
            if (arr[i] == value){
                pos = i;
                break;
            }
        }
        return pos;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */