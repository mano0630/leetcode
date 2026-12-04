class Solution {
    public String discountPrices(String sentence, int discount) {

        String[] words = sentence.split(" ");
        String ans = "";

        for (String word : words) {

            if (word.charAt(0) == '$' &&
                word.length() > 1 &&
                word.substring(1).matches("[0-9]+")) {

                double price = Double.parseDouble(word.substring(1));

                price = price * (100 - discount) / 100.0;

                ans += "$" + String.format("%.2f", price);
            }
            else {
                ans += word;
            }

            ans += " ";
        }

        return ans.trim();
    }
}
