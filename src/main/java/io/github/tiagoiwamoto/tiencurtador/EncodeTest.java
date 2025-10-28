package io.github.tiagoiwamoto.tiencurtador;

public class EncodeTest {

    static void main() {
        IO.println(encode(123456789L));
    }

    public static String encode(long num) {
        final char[] ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();
        if (num == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            int rem = (int)(num % 62);
            sb.append(ALPHABET[rem]);
            num /= 62;
        }
        return sb.reverse().toString();
    }

}
