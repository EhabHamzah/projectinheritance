package Muzik;

public class Lagu {
    private String id;
    private String judul;
    private String artis;
    private int tahunRilis;
    private String genre;

    public Lagu() {
        this.id = "RAPPER001";
        this.judul = "WHEN I'M GONE";
        this.artis = "EMINEM";
        this.tahunRilis = 2005;
        this.genre = "HIP HOP HARDCORE";
    }

    public Lagu(String id, String judul, String artis) {
        this.id = id;
        this.judul = judul;
        this.artis = artis;
        this.tahunRilis = 1999;
        this.genre = "Hip Hop FUNK";
    }

    public Lagu(String id, String judul, String artis, int tahunRilis, String genre) {
        this.id = id;
        this.judul = judul;
        this.artis = artis;
        this.tahunRilis = tahunRilis;
        this.genre = genre;
    }

    public void create() {
        System.out.println("INSERT INTO lagu (id, judul, artis, tahun_rilis, genre) VALUES ('"
                + id + "', '" + judul + "', '" + artis + "', " + tahunRilis + ", '" + genre + "');");
    }

    public void read() {
        System.out.println("SELECT * FROM lagu;");
    }

    public void update() {
        System.out.println("UPDATE lagu SET judul='" + judul + "', artis='" + artis
                + "', tahun_rilis=" + tahunRilis + ", genre='" + genre + "' WHERE id='" + id + "';");
    }

    public void delete() {
        System.out.println("DELETE FROM lagu WHERE id='" + id + "';");
    }

    public String getId() {
        return id;
    }

    public String getJudul() {
        return judul;
    }

    public String getArtis() {
        return artis;
    }

    public int getTahunRilis() {
        return tahunRilis;
    }

    public String getGenre() {
        return genre;
    }

    public void tampilInfo() {
        System.out.println("ID         : " + id);
        System.out.println("Judul      : " + judul);
        System.out.println("Artis      : " + artis);
        System.out.println("Tahun Rilis: " + tahunRilis);
        System.out.println("Genre      : " + genre);
    }
}