public class MethodOverridingPractice {
    public static void main(String[] args) {
        System.out.println("=== BASIC METHOD OVERRIDING ===");

        Mahasiswa m1 = new Mahasiswa("2024001", "Budi", "Informatika", 3.75);
        System.out.println(m1); // toString()

        Mahasiswa m2 = new Mahasiswa("2024001", "Budi Santoso", "Informatika", 3.60);

        System.out.println("m1.equals(m2): " + m1.equals(m2));
        System.out.println("m1 == m2: " + (m1 == m2));

        System.out.println("\n=== OVERRIDING WITH SUPER ===");

        Dosen d1 = new Dosen("198901001", "Dr. Sarah", "Informatika", "PBO", 10);
        d1.displayInfo();

        System.out.println("\n=== CHAIN OF OVERRIDING ===");

        DosenProfessor prof = new DosenProfessor("197712345", "Prof. Andi", "Teknik Komputer", "AI", 20);
        prof.displayInfo();

        System.out.println("\n=== COVARIANT RETURN TYPES ===");

        Dosen clonedDosen = d1.clone(); // covariant return type -> Dosen
        System.out.println("Clone berhasil dengan type yang lebih spesifik");
        System.out.println("original != clone : " + (d1 != clonedDosen));
        System.out.println("original.equals(clone): " + d1.equals(clonedDosen));

        System.out.println("\n=== OVERRIDING RULES (CATATAN) ===");
        System.out.println("Widening access modifier: ALLOWED (misal protected -> public)");
        System.out.println("Narrowing access modifier: NOT ALLOWED (public -> protected) -> COMPILE ERROR jika dipaksakan");
        System.out.println("Same return type: VALID");
        System.out.println("Covariant return type: VALID");
        System.out.println("Unrelated return type: COMPILE ERROR");
        System.out.println("Cannot override final method: COMPILE ERROR (contoh: jika method final di parent, child tidak boleh override)");
    }
}

// ============================
// CLASS MAHASISWA
// ============================
class Mahasiswa {
    private String nim;
    private String nama;
    private String jurusan;
    private double ipk;

    public Mahasiswa(String nim, String nama, String jurusan, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    @Override
    public String toString() {
        return "Mahasiswa{nim='" + nim + "', nama='" + nama + "', jurusan='" + jurusan + "', ipk=" + ipk + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Mahasiswa)) return false;
        Mahasiswa other = (Mahasiswa) obj;
        return this.nim != null && this.nim.equals(other.nim);
    }
}

// ============================
// CLASS PEGAWAI (PARENT)
// ============================
class Pegawai {
    protected String nip;
    protected String nama;
    protected String jurusan;

    public Pegawai(String nip, String nama, String jurusan) {
        System.out.println("Pegawai constructor called");
        this.nip = nip;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    public void displayInfo() {
        System.out.println("=== Info Pegawai ===");
        System.out.println("NIP: " + nip);
        System.out.println("Nama: " + nama);
        System.out.println("Jurusan: " + jurusan);
    }

    // clone() dengan return type Pegawai di parent
    public Pegawai clone() {
        return new Pegawai(this.nip, this.nama, this.jurusan);
    }

    // final method -> tidak boleh dioverride di child (demonstrasi konsep)
    public final void identitasTetap() {
        System.out.println("Setiap pegawai memiliki identitas tetap di sistem.");
    }

    // override equals agar dapat membandingkan isi (berguna untuk clone equality check)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Pegawai)) return false;
        Pegawai other = (Pegawai) obj;
        return this.nip != null && this.nip.equals(other.nip)
                && this.nama != null && this.nama.equals(other.nama)
                && this.jurusan != null && this.jurusan.equals(other.jurusan);
    }
}

// ============================
// CLASS DOSEN (CHILD OF PEGAWAI)
// ============================
class Dosen extends Pegawai {
    private String mataKuliah;
    private int pengalamanMengajar;

    public Dosen(String nip, String nama, String jurusan, String mataKuliah, int pengalamanMengajar) {
        super(nip, nama, jurusan);
        System.out.println("Dosen constructor called");
        this.mataKuliah = mataKuliah;
        this.pengalamanMengajar = pengalamanMengajar;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mata Kuliah: " + mataKuliah);
        System.out.println("Pengalaman: " + pengalamanMengajar + " tahun");
    }

    // Covariant return type: override clone() dan kembalikan Dosen (lebih spesifik)
    @Override
    public Dosen clone() {
        return new Dosen(this.nip, this.nama, this.jurusan, this.mataKuliah, this.pengalamanMengajar);
    }

    // JANGAN meng-override identitasTetap() karena method di parent final.
    // Jika ingin mendemonstrasikan overriding terhadap method non-final, buat method berbeda di parent.
}

// ============================
// CLASS DOSEN PROFESSOR (CHILD OF DOSEN)
// ============================
class DosenProfessor extends Dosen {
    public DosenProfessor(String nip, String nama, String jurusan, String mataKuliah, int pengalamanMengajar) {
        super(nip, nama, jurusan, mataKuliah, pengalamanMengajar);
        System.out.println("DosenProfessor constructor called");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Gelar: Profesor");
    }
}
