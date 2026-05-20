package Muzik;

public class AlbumLagu extends Lagu {
    private String namaAlbum;
    private String label;

    public AlbumLagu() {
        super();
        this.namaAlbum = "CURTAIN CALL/Greatest Hits";
        this.label = "AFTERMATH RECORDS";
    }

    public AlbumLagu(String namaAlbum, String label) {
        super();
        this.namaAlbum = namaAlbum;
        this.label = label;
    }

    public AlbumLagu(String id, String judul, String artis, int tahunRilis, String genre, String namaAlbum, String label) {
        super(id, judul, artis, tahunRilis, genre);
        this.namaAlbum = namaAlbum;
        this.label = label;
    }

    public void tampilAlbum() {
        System.out.println("=== DATA ALBUM ===");
        tampilInfo();
        System.out.println("Nama Album : " + namaAlbum);
        System.out.println("Label      : " + label);
    }

    public double hitungNilaiAlbum() {
        return getTahunRilis() >= 2000 ? 9.0 : 10;
    }

    public void create() {
        System.out.println("INSERT INTO album_lagu (nama_album, label, lagu_id) VALUES ('"
                + namaAlbum + "', '" + label + "', '" + getId() + "');");
    }

    @Override
    public void update() {
        System.out.println("UPDATE album_lagu SET nama_album='" + namaAlbum + "', label='" + label
                + "' WHERE lagu_id='" + getId() + "';");
    }

    @Override
    public void delete() {
        System.out.println("DELETE FROM album_lagu WHERE lagu_id='" + getId() + "';");
    }
}