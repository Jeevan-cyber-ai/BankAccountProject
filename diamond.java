import java.util.*;


class diamond{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        int n = ch - 'A';

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j < n-i; j++) {
                System.out.print(" ");
            }
            System.out.print((char)('A' + i));
          if(i>0){
            for (int j = 0; j < 2 * i - 1; j++)
                System.out.print(" ");
            System.out.print((char)('A' + i));
          }
            System.out.println();
        }
        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }
            System.out.print((char)('A' + i));
          if(i>0){
            for (int j = 0; j < 2 * i - 1; j++)
                System.out.print(" ");
            System.out.print((char)('A' + i));
          }
            System.out.println();
        }
        sc.close();
    }
}