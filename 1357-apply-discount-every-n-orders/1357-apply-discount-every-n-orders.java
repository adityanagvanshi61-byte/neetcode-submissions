class Cashier {
    int n, discount, count;
    HashMap<Integer, Integer> map = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        double sum = 0;

        for (int i = 0; i < product.length; i++) {
            sum += map.get(product[i]) * amount[i];
        }

        if (count % n == 0) {
            sum = sum * (100 - discount) / 100.0;
        }

        return sum;
    }
}