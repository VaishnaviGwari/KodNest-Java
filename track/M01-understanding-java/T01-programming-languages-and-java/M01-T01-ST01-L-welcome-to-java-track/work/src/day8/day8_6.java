package day8;

public class day8_6 {
    public static void main(String agrs[]) {
        int i = 1;
        do {
            if (i == 6) {
                i++;
                continue;
            }
            System.out.println(i);
            i++;
        } while (i <= 10);
    }

}
