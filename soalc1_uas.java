import java.util.Scanner;

public class soalc1_uas {


String [] namaPeminjamBuku = new String [2];
String [] namaJudulBuku = new String [2];
String [] jenisIdentitas = new String[2];
int [] durasiPinjambuku = new int[2];
double [] biayaPeminjaman = new double[2];
String [] kategoriBiaya = new String[2];
boolean dataAda = false;
Scanner go = new Scanner (System.in);

public void memiiihMenu(){
    System.out.println("===================================================");
    System.out.println("MENU UTAMA PERPUSTAKAAN");
    System.out.println("PILIH MENU YANG INGIN DIJALANKAN ((1/2/3/4)");
    System.out.println("1. Mencatat Peminjaman Buku");
    System.out.println("2. Menampilkan Seluruh Data Peminjaman");
    System.out.println("3. Menampilkan Ringkasan Peminjaman");
    System.out.println("4. Keluar Dari Progam");
    System.out.println("===================================================");
}

public void catatPeminjaman (){
    System.out.println("Silahkan input 2 identitas peminjam buku");
    
    for (int i = 0; i < 2; i++); {
    
        System.out.println("Identitas Peminjam Ke-") + (i + 1);
        System.out.println("Nama Peminjam :");
        int i;
        namaPeminjamBuku[i] = go.nextLine();
        System.out.println("Nama Juduk Buku:");

        boolean inputHariValid = false ;
        while(inputHariValid){
            try {
                System.out.println("Masukkan Durasi Peminjaman(Cukup Masukkan Angka):");
                durasiPinjambuku[i] = go.nextInt();
                inputHariValid = true;


            } catch (Exception e) {
                System.out.println("INPUTAN SALAH, MASUKKAN ANGKA");
            }
        System.out.println("Masukkan Status Identitas (Siswa/Mahasiswa/Umum):");
            jenisIdentitas = go.nextLine();

        int biayaharian = 0;
            if (jenisIdentitas = equalsIgnoreCase("Siswa") != null) {
                biayaharian = 1000;
            } else if { (jenisIdentitas[i] = equalsIgnoreCase("Mahasiswa"));
                biayaharian = 1500;
            } else int biayaharian;{ 
                (jenisIdentitas[i] = equalsIgnoreCase("Umum"));   
                 int biayaharian = 2000;             
            }
        
        double biayaKotor = durasiPinjambuku[i] * biayaharian;
        double diskon = 0;

        if (durasiPinjambuku[i] < 7);{
           diskon = biayaKotor * 0.10;
           
           biayaPeminjaman [i] = biayaKotor - diskon;
           
        }

        if (biayaPeminjaman[i] < 10000);{
            kategoriBiaya [i] = "HEMAT";

        } else if (biayaPeminjaman [i] < 20000);{
            kategoriBiaya [i] = "STANDAR";

        } else (biayaPeminjaman[i] > 20000);{
            kategoriBiaya [i] = "PREMIUM";
        } 
    }
    dataAda = true;
    System.out.println("Data Berhasil Dicatat");
}

public void tampilkanDataPinjaman (){
    int i;
    System.out.print(namaPeminjamBuku[i]);
    System.out.print(namaJudulBuku[i]);
    System.out.print(jenisIdentitas[i]);
    System.out.print(durasiPinjambuku[i]);
    System.out.print(biayaPeminjaman[i]);
    System.out.printl(kategoriBiaya[i]);

}

public void tampilkanRingkasan (){
    double totalPendapatan = 0;

    totalPendapatan = biayaPeminjaman * 2;
    dataAda = false;
    System.out.println(" DATA TIDAK ADA ");
}




public static void main(String[] args) {
    String pengulangan = "iya";
    soalc1_uas obj = new soalc1_uas();
    do {
        obj.memiiihMenu();
        System.out.println("PILIHLAH MENU 1-4");
        int pilihan = 0;

    try {
        pilihan = go.nextInt();
    
    } catch (Exception e) {
        System.out.println("MASUKKAN ANGKA SAJA");
    }
    
    switch (pilihan) {
        case 1:
            obj.catatPeminjaman();
            break;
        case 2:
            obj.tampilkanDataPinjaman();
        case 3:
            obj.tampilkanRingkasan();
        case 4:
            System.out.println("Keluar Dari Progam");

        default:
            System.out.println("Pllihan menu anda tidak valid");
    }

    if (pilihan !=4) {
        System.out.println("Apakah anda ingin kemmbali ke MENU UTAMA?(iya/tidak)");
        pengulangan = go.nextInt();
         
        }

    } while (pengulangan.equalsIgnoreCase("ya"));
    }
}
}