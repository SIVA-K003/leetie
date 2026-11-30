// ──────────────────────────────────────────────────
// Problem  : 1357. Apply Discount Every n Orders
// Difficulty: Medium
// Tags     : Array, Hash Table, Design
// Link     : https://leetcode.com/problems/apply-discount-every-n-orders/
// Runtime  : 126 ms (beats 43%)
// Memory   : 85564000 (beats 82%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Cashier {
    private int n;
    private int discount;
    private int count;
    private int[] priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.priceMap = new int[201];
        for (int i = 0; i < products.length; i++) {
            this.priceMap[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        long subtotal = 0;
        for (int j = 0; j < product.length; j++) {
            subtotal += (long) amount[j] * priceMap[product[j]];
        }

        double total = subtotal;
        if (count % n == 0) {
            total = subtotal * ((100.0 - discount) / 100.0);
        }
        return total;
    }
}