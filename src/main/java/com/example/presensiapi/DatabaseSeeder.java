package com.example.presensiapi;

import com.example.presensiapi.entity.Presensi;
import com.example.presensiapi.repository.PresensiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private PresensiRepository repository;

    @Override
    public void run(String... args) throws Exception {
        // Cek apakah tabel sudah ada isinya?
        if (repository.count() == 0) {
            System.out.println("Tabel Presensi kosong. Sedang men-generate 200 data dummy...");

            List<Presensi> dummyDataList = new ArrayList<>();
            Random random = new Random();

            String[] namaMk = {"Mobile Programming", "Web Programming", "Database System", "Software Engineering"};
            String[] kodeMk = {"TRPL205", "TRPL201", "TRPL203", "TRPL204"};
            String[] dosenList = {"Bpk. Budi", "Ibu Rina", "Bpk. Andi", "Ibu Siti"};
            String[] statusOpsi = {"Present", "Present", "Present", "Absent", "Late"};

            LocalDate startDate = LocalDate.of(2024, 1, 1);

            // Generate 200 data untuk NIM kamu
            for (int i = 1; i <= 200; i++) {
                Presensi p = new Presensi();
                
                int mkIndex = random.nextInt(namaMk.length);
                p.setKodeMk(kodeMk[mkIndex]);
                p.setCourse(namaMk[mkIndex]);
                p.setDosenPengampu(dosenList[mkIndex]);
                
                // Tanggal acak (maju terus)
                startDate = startDate.plusDays(random.nextInt(3));
                p.setDate(startDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

                // Jam acak antara 07:00 - 09:00
                int jam = 7 + random.nextInt(3);
                int menit = random.nextInt(60);
                p.setJamPresensi(String.format("%02d:%02d:00", jam, menit));

                p.setStatus(statusOpsi[random.nextInt(statusOpsi.length)]);
                p.setNimMhs("0325260031"); // GANTI dengan NIM kamu
                p.setRuangan("Lab Komputer " + (1 + random.nextInt(3)));
                p.setPertemuanKe((i % 14) + 1);

                dummyDataList.add(p);
            }

            repository.saveAll(dummyDataList);
            System.out.println("Berhasil menyimpan 200 data dummy ke SQLite!");
        } else {
            System.out.println("Data sudah ada, melewati proses Seeding.");
        }
    }
}