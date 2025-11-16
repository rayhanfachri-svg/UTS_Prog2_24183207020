import java.util.ArrayList;
import java.util.Scanner;

//main program
public class MainProgram{
    public static void main(String[]args){
        //variabel lokal
        Scanner input = new Scanner(System.in); //scanner untuk input
        ArrayList<Buku> daftarBuku = new ArrayList<>(); //menyimpan objek buku
        
        int pilihan;
        //menu
        do{
            System.out.println("1.Tambah Data Buku");
            System.out.println("2.Tampilkan Semua Data Buku");
            System.out.println("3.Keluar");
            System.out.println("Pilih menu (1-3): ");
            pilihan = input.nextInt();
            input.nextLine(); //membersihkan buffer
            
            switch(pilihan){
                case 1: //menambah data buku
                    System.out.println("\n---Tambah Data Buku---");
                    System.out.println("Nama Pengarang: ");
                    String nama = input.nextLine();
                    System.out.println("Judul Buku: ");
                    String judul = input.nextLine();
                    System.out.println("Tahun Terbit: ");
                    int tahun = input.nextInt();
                    System.out.println("Cetakan Yang Ke: ");
                    int cetakan = input.nextInt();
                    System.out.println("Harga Jual: ");
                    double harga = input.nextDouble();
                    input.nextLine();//bersihkan buffer
                
                    //membuat objek buku baru
                Buku bukuBaru = new Buku(nama, judul, tahun, cetakan, harga);
                daftarBuku.add(bukuBaru);
                
                System.out.println("Data buku berhasil ditambahkan!");
                break;
                case 2: //menampilkan semua data buku
                    System.out.println("\n---Daftar Buku---");
                    if
                    (daftarBuku.isEmpty()){
                        System.out.println("Belum ada data buku.");
                    }else{
                        for(Buku b: daftarBuku){
                            b.tampilkanData();
                        }
                    }
                    break;
                case 3: //keluar program
                    System.out.println("Terimakasih! Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Coba lagi.");
            }
        }while (pilihan !=3); //ulang sampai pilih keluar
    }
}

