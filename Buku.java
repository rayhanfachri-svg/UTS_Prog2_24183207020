public class Buku{
    //variabel global(atribut)
    private String namaPengarang;
    private String judulBuku;
    private int tahunTerbit;
    private int cetakanYangKe;
    private double hargaJual;
    
    //konstruktor berparameter
    public Buku(){
        this.namaPengarang = "anonimous";
        this.judulBuku = "belum ada judul";
        this.tahunTerbit = 0;
        this.cetakanYangKe = 0;
        this.hargaJual = 0.0;
        
    //default konstruktor    
    public Buku(String namaPengarang, String judulBuku, int tahunTerbit, int cetakanYangKe, double hargaJual){
        this.namaPengarang = namaPengarang;
        this.judulBuku = judulBuku;
        this.tahunTerbit = tahunTerbit;
        this.cetakanYangKe = cetakanYangKe;
        this.hargaJual = hargaJual;
    }
    
    //method set dan get
    public void setNamaPengarang(String namaPengarang){
    this.namaPengarang = namaPengarang;
    }
    public String getNamaPengarang(){
        return namaPengarang;
    }
    public void setJudulBuku(String judulBuku){
    this.judulBuku = judulBuku;
    }
    public String getJudulBuku(){
        return judulBuku;
    }
    public void setTahunTerbit(int tahunTerbit){
    this.tahunTerbit = tahunTerbit;
    }
    public int getTahunTerbit(){
        return tahunTerbit;
    }
    public void setCetakanYangKe(int cetakanYangKe){
    this.cetakanYangKe = cetakanYangKe;
    }
    public int getCetakanYangKe(){
        return cetakanYangKe;
    }
    public void setHargaJual(double hargaJual){
    this.hargaJual = hargaJual;
    }
    public double getHargaJual(){
        return hargaJual;
    }
    
    //method tambah data
    public void tampilkanData(){
        System.out.println("------------------------------------");
        System.out.println("Judul Buku        : "+ judulBuku);
        System.out.println("Nama Pengarang    : "+ namaPengarang);
        System.out.println("Tahun Terbit      : "+ tahunTerbit);
        System.out.println("Cetakan Yang Ke   : "+ cetakanYangKe);
        System.out.println("Harga Jual        : "+ hargaJual);
        System.out.println("------------------------------------");
    }
}