import java.net.InetAddress;
import java.util.Scanner;

public class deteksiIP {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== PROGRAM DETEKSI IP DARI URL ===");
        System.out.print("Masukkan URL: ");
        String url = sc.nextLine();

        try {
            // ambil IP dari URL
            InetAddress inet = InetAddress.getByName(url);
            String ip = inet.getHostAddress();

            System.out.println("IP Address dari URL : " + ip);

            String[] bagian = ip.split("\\.");

            int o1 = Integer.parseInt(bagian[0]);
            int o2 = Integer.parseInt(bagian[1]);
            int o3 = Integer.parseInt(bagian[2]);
            int o4 = Integer.parseInt(bagian[3]);

            String kelas = "";
            String netID = "";
            String hostID = "";

            // menentukan kelas berdasarkan oktet pertama
            if (o1 >= 1 && o1 <= 126) {
                kelas = "A";
                netID = o1 + ".0.0.0";
                hostID = "0." + o2 + "." + o3 + "." + o4;
            }
            else if (o1 >= 128 && o1 <= 191) {
                kelas = "B";
                netID = o1 + "." + o2 + ".0.0";
                hostID = "0.0." + o3 + "." + o4;
            }
            else if (o1 >= 192 && o1 <= 223) {
                kelas = "C";
                netID = o1 + "." + o2 + "." + o3 + ".0";
                hostID = "0.0.0." + o4;
            }
            else {
                kelas = "D atau E (tidak digunakan untuk host)";
            }

            System.out.println("\n=== HASIL DETEKSI ===");
            System.out.println("Kelas IP  : " + kelas);
            System.out.println("Network ID: " + netID);
            System.out.println("Host ID   : " + hostID);

            System.out.println("\nBiner Network ID:");
            tampilBiner(netID);

            System.out.println("Biner Host ID:");
            tampilBiner(hostID);

        } catch (Exception e) {
            System.out.println("URL tidak valid atau tidak bisa diakses.");
        }
    }

    // method konversi ke biner 8 bit
    public static void tampilBiner(String ipPart) {

        String[] bagian = ipPart.split("\\.");

        for (int i = 0; i < bagian.length; i++) {
            int angka = Integer.parseInt(bagian[i]);
            String biner = Integer.toBinaryString(angka);

            while (biner.length() < 8) {
                biner = "0" + biner;
            }

            System.out.print(biner + " ");
        }

        System.out.println();
    }
}