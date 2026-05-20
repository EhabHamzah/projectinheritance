package com.mycompany.projecttipedatamusik;

import Muzik.Lagu;
import Muzik.AlbumLagu;

public class ProjectTipeDataMusik {
    public static void main(String[] args) {
        System.out.println("=== PROGRAM TIPEDATA MUSIK ===\n");

        Lagu lagu1 = new Lagu();
        Lagu lagu2 = new Lagu("RAPPER002", "STILL DRE", "DR. DRE X SNOOP DOGG");
        Lagu lagu3 = new Lagu("RAPPER003", "NY STATE OF MIND", "NAS", 1994, "Old School Hip Hop");

        System.out.println("=== OBJECT LAGU 1 ===");
        lagu1.read();
        lagu1.create();
        lagu1.update();
        lagu1.delete();
        System.out.println();

        System.out.println("=== OBJECT LAGU 2 ===");
        lagu2.read();
        lagu2.create();
        lagu2.update();
        lagu2.delete();
        System.out.println();

        System.out.println("=== OBJECT LAGU 3 ===");
        lagu3.read();
        lagu3.create();
        lagu3.update();
        lagu3.delete();
        System.out.println();

        AlbumLagu album1 = new AlbumLagu(
                "RAPPER001",
                "WHEN I'M GONE",
                "EMINEM",
                2005,
                "HIP HOP HARDCORE",
                "CURTAIN CALL/Greatest Hits",
                "AFTERMATH RECORDS"
        );

        AlbumLagu album2 = new AlbumLagu(
                "RAPPER002",
                "STILL DRE",
                "DR. DRE X SNOOP DOGG",
                1999,
                "Hip Hop FUNK",
                "2001",
                "AFTERMATH RECORDS"
        );

        AlbumLagu album3 = new AlbumLagu(
                "RAPPER003",
                "NY STATE OF MIND",
                "NAS",
                1994,
                "Old School Hip Hop",
                "ILLMATIC",
                "COLUMBIA RECORDS"
        );

        System.out.println("=== OBJECT ALBUM 1 ===");
        album1.tampilAlbum();
        System.out.println("Nilai Album: " + album1.hitungNilaiAlbum());
        album1.create();
        album1.update();
        album1.delete();
        System.out.println();

        System.out.println("=== OBJECT ALBUM 2 ===");
        album2.tampilAlbum();
        System.out.println("Nilai Album: " + album2.hitungNilaiAlbum());
        album2.create();
        album2.update();
        album2.delete();
        System.out.println();

        System.out.println("=== OBJECT ALBUM 3 ===");
        album3.tampilAlbum();
        System.out.println("Nilai Album: " + album3.hitungNilaiAlbum());
        album3.create();
        album3.update();
        album3.delete();
    }
}