class Q02_MoneyCalculator {

    // Convert rupees into paise
    static long toPaise(String amount) {
        String[] parts = amount.split("\\.");

        long rupees = Long.parseLong(parts[0]);
        long paise = 0;

        if (parts.length > 1) {
            String decimal = parts[1];

            if (decimal.length() > 2) {
                throw new IllegalArgumentException(
                    "Only two decimal places are allowed");
            }

            if (decimal.length() == 1) {
                decimal = decimal + "0";
            }

            paise = Long.parseLong(decimal);
        }

        return Math.addExact(
            Math.multiplyExact(rupees, 100), paise);
    }

    // Calculate percentage with rounding
    static long percentage(long amount, int rate) {
        long product = Math.multiplyExact(amount, rate);
        return Math.addExact(product, 50) / 100;
    }

    public static void main(String[] args) {

        long price1 = toPaise("100.00");
        long price2 = toPaise("200.00");
        long price3 = toPaise("300.00");

        long total = Math.addExact(
            Math.addExact(price1, price2), price3);

        long discount = percentage(total, 12);
        long afterDiscount = total - discount;

        long gst = percentage(afterDiscount, 18);
        long finalAmount = Math.addExact(afterDiscount, gst);

        System.out.println("Total Amount: Rs. " + total / 100.0);
        System.out.println("Discount: Rs. " + discount / 100.0);
        System.out.println("After Discount: Rs. " + afterDiscount / 100.0);
        System.out.println("GST: Rs. " + gst / 100.0);
        System.out.println("Final Amount: Rs. " + finalAmount / 100.0);
    }
}