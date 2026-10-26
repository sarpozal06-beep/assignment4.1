/** BracketBalancedDemo.java */
public class BracketBalancedDemo {
    public static void main(String[] args) {
        String[] expressions = {
                "[{()}]",
                "[()()]{}",
                "([]",
                "([{]})",
                "abc{defg(ijk)l[mn]op}qr",
                "a(bc)def]"
        };

        System.out.println("========== BALANCED BRACKET TEST ==========");
        for (String expression : expressions) {
            System.out.println("Input: " + expression + " -> Output: "
                    + BalancedBrackets.isBalanced(expression));
        }
    }
}
