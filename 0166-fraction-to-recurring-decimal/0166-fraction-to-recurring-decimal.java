class Solution {
    public String fractionToDecimal(int numerator, int denominator) {

        if (numerator == 0) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        Map<Long, Integer> map = new HashMap<>();

        long n = numerator;
        long d = denominator;

        if ((numerator < 0) ^ (denominator < 0)) {
            sb.append("-");
        }

        n = Math.abs(n);
        d = Math.abs(d);

        sb.append(n / d);

        long remaining = n % d;

        if (remaining == 0) {
            return sb.toString();
        }

        sb.append(".");

        while (remaining != 0) {
            if (map.containsKey(remaining)) {
                sb.insert(map.get(remaining), "(");
                sb.append(")");
                break;
            }

            map.put(remaining, sb.length());

            remaining *= 10;
            sb.append(remaining / d);
            remaining %= d;
        }

        return sb.toString();
    }
}