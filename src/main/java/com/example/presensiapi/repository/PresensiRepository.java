package com.example.presensiapi.repository;

import com.example.presensiapi.entity.Presensi;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PresensiRepository extends JpaRepository<Presensi, Long> {

    // Ubah findByNim menjadi findByNimMhs agar sesuai dengan field di Entity
    Page<Presensi> findByNimMhs(String nimMhs, Pageable pageable);

}