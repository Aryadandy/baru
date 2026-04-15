import java.util.Scanner;

public class looping {
    public static void main(String[] args) {
        
        int poin = 0 , total = 0;

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 5 ; i++) {
        
        System.out.println("Data ke = " +i);
        System.out.print("Nama Kegiatan = ");
        String namaKeg = sc.nextLine(); 
        System.out.print("Poin SSKM = ");
        poin = sc.nextInt();
        sc.nextLine();
        
        total += poin;

        }

        System.out.println("Total = "+total);

        sc.close();
        
        }
}
