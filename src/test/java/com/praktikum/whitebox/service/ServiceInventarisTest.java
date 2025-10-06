package com.praktikum.whitebox.service;
import org.praktikum.whitebox.model.Produk;
import org.praktikum.whitebox.repository.RepositoryProduk;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.praktikum.whitebox.service.ServiceInventaris;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
@DisplayName("Test Service Inventaris dengan Mocking")
public class ServiceInventarisTest {
    @Mock
    private RepositoryProduk mockRepositoryProduk;
    private ServiceInventaris serviceInventaris;
    private Produk produkTest;
    @BeforeEach
    void setUp() {
        serviceInventaris = new ServiceInventaris(mockRepositoryProduk);
        produkTest = new Produk("PROD001", "Laptop Gaming", "Elektronik",
                15000000, 10, 5);
    }
    @Test
    @DisplayName("Tambah produk berhasil - semua kondisi valid")
    void testTambahProdukBerhasil() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());
        when(mockRepositoryProduk.simpan(produkTest)).thenReturn(true);
// Act
        boolean hasil = serviceInventaris.tambahProduk(produkTest);
// Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).cariByKode("PROD001");
        verify(mockRepositoryProduk).simpan(produkTest);
    }
    @Test
    @DisplayName("Tambah produk gagal - produk sudah ada")
    void testTambahProdukGagalSudahAda() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));


// Act
        boolean hasil = serviceInventaris.tambahProduk(produkTest);
// Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk).cariByKode("PROD001");
        verify(mockRepositoryProduk, never()).simpan(any(Produk.class));
    }
    @Test
    @DisplayName("Keluar stok berhasil - stok mencukupi")
    void testKeluarStokBerhasil() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 5)).thenReturn(true);
// Act
        boolean hasil = serviceInventaris.keluarStok("PROD001", 5);
// Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 5);
    }
    @Test
    @DisplayName("Keluar stok gagal - stok tidak mencukupi")
    void testKeluarStokGagalStokTidakMencukupi() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
// Act
        boolean hasil = serviceInventaris.keluarStok("PROD001", 15);
// Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(),
                anyInt());
    }
    @Test
    @DisplayName("Hitung total nilai inventaris")
    void testHitungTotalNilaiInventaris() {
// Arrange
        Produk produk1 = new Produk("PROD001", "Laptop", "Elektronik",
                10000000, 2, 1);
        Produk produk2 = new Produk("PROD002", "Mouse", "Elektronik",
                500000, 5, 2);
        Produk produkNonAktif = new Produk("PROD003", "Keyboard",
                "Elektronik", 300000, 3, 1);
        produkNonAktif.setAktif(false);
        List<Produk> semuaProduk = Arrays.asList(produk1, produk2,
                produkNonAktif);
        when(mockRepositoryProduk.cariSemua()).thenReturn(semuaProduk);



// Act
        double totalNilai =
                serviceInventaris.hitungTotalNilaiInventaris();
// Assert
        double expected = (10000000 * 2) + (500000 * 5); // hanya produk aktif
        assertEquals(expected, totalNilai, 0.001);
        verify(mockRepositoryProduk).cariSemua();
    }
    @Test
    @DisplayName("Get produk stok menipis")
    void testGetProdukStokMenipis() {
// Arrange
        Produk produkStokAman = new Produk("PROD001", "Laptop",
                "Elektronik", 10000000, 10, 5);
        Produk produkStokMenipis = new Produk("PROD002", "Mouse",
                "Elektronik", 500000, 3, 5);
        List<Produk> produkMenipis =
                Collections.singletonList(produkStokMenipis);
        when(mockRepositoryProduk.cariProdukStokMenipis()).thenReturn(produkMenipis);
// Act
        List<Produk> hasil = serviceInventaris.getProdukStokMenipis();
// Assert
        assertEquals(1, hasil.size());
        assertEquals("PROD002", hasil.get(0).getKode());
        verify(mockRepositoryProduk).cariProdukStokMenipis();
    }

    //tambahan
// Test cases tambahan untuk method yang belum di-cover

    @Test
    @DisplayName("Masuk stok berhasil - menambah stok")
    void testMasukStokBerhasil() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 15)).thenReturn(true);

        // Act
        boolean hasil = serviceInventaris.masukStok("PROD001", 5);

        // Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 15);
    }

    @Test
    @DisplayName("Masuk stok gagal - produk tidak ditemukan")
    void testMasukStokGagalProdukTidakDitemukan() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());

        // Act
        boolean hasil = serviceInventaris.masukStok("PROD001", 5);

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }

    @Test
    @DisplayName("Masuk stok gagal - produk tidak aktif")
    void testMasukStokGagalProdukTidakAktif() {
        // Arrange
        produkTest.setAktif(false);
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));

        // Act
        boolean hasil = serviceInventaris.masukStok("PROD001", 5);

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }

    @Test
    @DisplayName("Masuk stok gagal - jumlah tidak valid")
    void testMasukStokGagalJumlahTidakValid() {
        // Act & Assert
        boolean hasil = serviceInventaris.masukStok("PROD001", 0);
        assertFalse(hasil);

        boolean hasil2 = serviceInventaris.masukStok("PROD001", -5);
        assertFalse(hasil2);
    }

    @Test
    @DisplayName("Update stok berhasil - stok valid")
    void testUpdateStokBerhasil() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 20)).thenReturn(true);

        // Act
        boolean hasil = serviceInventaris.updateStok("PROD001", 20);

        // Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 20);
    }

    @Test
    @DisplayName("Update stok gagal - produk tidak ditemukan")
    void testUpdateStokGagalProdukTidakDitemukan() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());

        // Act
        boolean hasil = serviceInventaris.updateStok("PROD001", 20);

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }

    @Test
    @DisplayName("Update stok gagal - stok negatif")
    void testUpdateStokGagalStokNegatif() {
        // Act
        boolean hasil = serviceInventaris.updateStok("PROD001", -5);

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }

    @Test
    @DisplayName("Hapus produk berhasil - stok nol")
    void testHapusProdukBerhasil() {
        // Arrange
        Produk produkStokNol = new Produk("PROD002", "Keyboard", "Elektronik", 500000, 0, 2);
        when(mockRepositoryProduk.cariByKode("PROD002")).thenReturn(Optional.of(produkStokNol));
        when(mockRepositoryProduk.hapus("PROD002")).thenReturn(true);

        // Act
        boolean hasil = serviceInventaris.hapusProduk("PROD002");

        // Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).hapus("PROD002");
    }

    @Test
    @DisplayName("Hapus produk gagal - stok masih ada")
    void testHapusProdukGagalStokMasihAda() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));

        // Act
        boolean hasil = serviceInventaris.hapusProduk("PROD001");

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).hapus(anyString());
    }

    @Test
    @DisplayName("Hapus produk gagal - produk tidak ditemukan")
    void testHapusProdukGagalProdukTidakDitemukan() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());

        // Act
        boolean hasil = serviceInventaris.hapusProduk("PROD001");

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).hapus(anyString());
    }

    @Test
    @DisplayName("Cari produk by kode - ditemukan")
    void testCariProdukByKodeDitemukan() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));

        // Act
        Optional<Produk> hasil = serviceInventaris.cariProdukByKode("PROD001");

        // Assert
        assertTrue(hasil.isPresent());
        assertEquals("PROD001", hasil.get().getKode());
        verify(mockRepositoryProduk).cariByKode("PROD001");
    }

    @Test
    @DisplayName("Cari produk by kode - tidak ditemukan")
    void testCariProdukByKodeTidakDitemukan() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());

        // Act
        Optional<Produk> hasil = serviceInventaris.cariProdukByKode("PROD001");

        // Assert
        assertFalse(hasil.isPresent());
        verify(mockRepositoryProduk).cariByKode("PROD001");
    }

    @Test
    @DisplayName("Cari produk by nama - ditemukan")
    void testCariProdukByNamaDitemukan() {
        // Arrange
        List<Produk> expectedProduk = Arrays.asList(produkTest);
        when(mockRepositoryProduk.cariByNama("Laptop")).thenReturn(expectedProduk);

        // Act
        List<Produk> hasil = serviceInventaris.cariProdukByNama("Laptop");

        // Assert
        assertEquals(1, hasil.size());
        assertEquals("Laptop Gaming", hasil.get(0).getNama());
        verify(mockRepositoryProduk).cariByNama("Laptop");
    }

    @Test
    @DisplayName("Cari produk by nama - tidak ditemukan")
    void testCariProdukByNamaTidakDitemukan() {
        // Arrange
        when(mockRepositoryProduk.cariByNama("Monitor")).thenReturn(Collections.emptyList());

        // Act
        List<Produk> hasil = serviceInventaris.cariProdukByNama("Monitor");

        // Assert
        assertTrue(hasil.isEmpty());
        verify(mockRepositoryProduk).cariByNama("Monitor");
    }

    @Test
    @DisplayName("Cari produk by kategori - ditemukan")
    void testCariProdukByKategoriDitemukan() {
        // Arrange
        List<Produk> expectedProduk = Arrays.asList(produkTest);
        when(mockRepositoryProduk.cariByKategori("Elektronik")).thenReturn(expectedProduk);

        // Act
        List<Produk> hasil = serviceInventaris.cariProdukByKategori("Elektronik");

        // Assert
        assertEquals(1, hasil.size());
        assertEquals("Elektronik", hasil.get(0).getKategori());
        verify(mockRepositoryProduk).cariByKategori("Elektronik");
    }

    @Test
    @DisplayName("Cari produk by kategori - tidak ditemukan")
    void testCariProdukByKategoriTidakDitemukan() {
        // Arrange
        when(mockRepositoryProduk.cariByKategori("Furniture")).thenReturn(Collections.emptyList());

        // Act
        List<Produk> hasil = serviceInventaris.cariProdukByKategori("Furniture");

        // Assert
        assertTrue(hasil.isEmpty());
        verify(mockRepositoryProduk).cariByKategori("Furniture");
    }

    @Test
    @DisplayName("Get produk stok habis")
    void testGetProdukStokHabis() {
        // Arrange
        Produk produkStokHabis = new Produk("PROD002", "Mouse", "Elektronik", 500000, 0, 5);
        List<Produk> expectedProduk = Arrays.asList(produkStokHabis);
        when(mockRepositoryProduk.cariProdukStokHabis()).thenReturn(expectedProduk);

        // Act
        List<Produk> hasil = serviceInventaris.getProdukStokHabis();

        // Assert
        assertEquals(1, hasil.size());
        assertEquals(0, hasil.get(0).getStok());
        verify(mockRepositoryProduk).cariProdukStokHabis();
    }

    @Test
    @DisplayName("Hitung total stok")
    void testHitungTotalStok() {
        // Arrange
        Produk produk1 = new Produk("PROD001", "Laptop", "Elektronik", 10000000, 2, 1);
        Produk produk2 = new Produk("PROD002", "Mouse", "Elektronik", 500000, 5, 2);
        List<Produk> semuaProduk = Arrays.asList(produk1, produk2);
        when(mockRepositoryProduk.cariSemua()).thenReturn(semuaProduk);

        // Act
        int totalStok = serviceInventaris.hitungTotalStok();

        // Assert
        assertEquals(7, totalStok); // 2 + 5
        verify(mockRepositoryProduk).cariSemua();
    }

    @Test
    @DisplayName("Hitung total stok - dengan produk non aktif")
    void testHitungTotalStokDenganNonAktif() {
        // Arrange
        Produk produk1 = new Produk("PROD001", "Laptop", "Elektronik", 10000000, 2, 1);
        Produk produk2 = new Produk("PROD002", "Mouse", "Elektronik", 500000, 5, 2);
        Produk produkNonAktif = new Produk("PROD003", "Keyboard", "Elektronik", 300000, 3, 1);
        produkNonAktif.setAktif(false);
        List<Produk> semuaProduk = Arrays.asList(produk1, produk2, produkNonAktif);
        when(mockRepositoryProduk.cariSemua()).thenReturn(semuaProduk);

        // Act
        int totalStok = serviceInventaris.hitungTotalStok();

        // Assert
        assertEquals(7, totalStok); // hanya 2 + 5 (produk aktif)
        verify(mockRepositoryProduk).cariSemua();
    }

    // Boundary Value Analysis Tests
    @Test
    @DisplayName("Keluar stok boundary - jumlah tepat sama dengan stok")
    void testKeluarStokBoundaryExactStock() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 0)).thenReturn(true);

        // Act - stok saat ini 10, keluar 10
        boolean hasil = serviceInventaris.keluarStok("PROD001", 10);

        // Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 0);
    }

    @Test
    @DisplayName("Keluar stok boundary - jumlah melebihi stok 1")
    void testKeluarStokBoundaryExceedStock() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));

        // Act - stok saat ini 10, keluar 11
        boolean hasil = serviceInventaris.keluarStok("PROD001", 11);

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }

    @Test
    @DisplayName("Masuk stok boundary - jumlah minimum 1")
    void testMasukStokBoundaryMinimum() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 11)).thenReturn(true);

        // Act
        boolean hasil = serviceInventaris.masukStok("PROD001", 1);

        // Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 11);
    }

    @Test
    @DisplayName("Update stok boundary - stok nol")
    void testUpdateStokBoundaryZero() {
        // Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 0)).thenReturn(true);

        // Act
        boolean hasil = serviceInventaris.updateStok("PROD001", 0);

        // Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 0);
    }

    // Exception Handling Tests untuk validasi
    @Test
    @DisplayName("Tambah produk gagal - validasi produk gagal")
    void testTambahProdukGagalValidasi() {
        // Arrange - produk dengan kode null (invalid)
        Produk produkInvalid = new Produk(null, "Laptop", "Elektronik", 15000000, 10, 5);

        // Act
        boolean hasil = serviceInventaris.tambahProduk(produkInvalid);

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).cariByKode(anyString());
        verify(mockRepositoryProduk, never()).simpan(any(Produk.class));
    }

    @Test
    @DisplayName("Cari produk by kode - kode tidak valid")
    void testCariProdukByKodeKodeTidakValid() {
        // Act
        Optional<Produk> hasil = serviceInventaris.cariProdukByKode(null);

        // Assert
        assertFalse(hasil.isPresent());
        verify(mockRepositoryProduk, never()).cariByKode(anyString());
    }

    @Test
    @DisplayName("Hapus produk - kode tidak valid")
    void testHapusProdukKodeTidakValid() {
        // Act
        boolean hasil = serviceInventaris.hapusProduk(null);

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).cariByKode(anyString());
    }

    @Test
    @DisplayName("Keluar stok - kode tidak valid")
    void testKeluarStokKodeTidakValid() {
        // Act
        boolean hasil = serviceInventaris.keluarStok(null, 5);

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).cariByKode(anyString());
    }

    @Test
    @DisplayName("Keluar stok - jumlah tidak valid")
    void testKeluarStokJumlahTidakValid() {
        // Act
        boolean hasil1 = serviceInventaris.keluarStok("PROD001", 0);
        boolean hasil2 = serviceInventaris.keluarStok("PROD001", -5);

        // Assert
        assertFalse(hasil1);
        assertFalse(hasil2);
        verify(mockRepositoryProduk, never()).cariByKode(anyString());
    }

    @Test
    @DisplayName("Keluar stok - produk tidak aktif")
    void testKeluarStokProdukTidakAktif() {
        // Arrange
        produkTest.setAktif(false);
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));

        // Act
        boolean hasil = serviceInventaris.keluarStok("PROD001", 5);

        // Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }

    // Path Coverage Tests
    @Test
    @DisplayName("Hitung total stok - repository kosong")
    void testHitungTotalStokRepositoryKosong() {
        // Arrange
        when(mockRepositoryProduk.cariSemua()).thenReturn(Collections.emptyList());

        // Act
        int totalStok = serviceInventaris.hitungTotalStok();

        // Assert
        assertEquals(0, totalStok);
        verify(mockRepositoryProduk).cariSemua();
    }

    @Test
    @DisplayName("Get produk stok habis - empty list")
    void testGetProdukStokHabisEmpty() {
        // Arrange
        when(mockRepositoryProduk.cariProdukStokHabis()).thenReturn(Collections.emptyList());

        // Act
        List<Produk> hasil = serviceInventaris.getProdukStokHabis();

        // Assert
        assertTrue(hasil.isEmpty());
        verify(mockRepositoryProduk).cariProdukStokHabis();
    }

    @Test
    @DisplayName("Get produk stok menipis - empty list")
    void testGetProdukStokMenipisEmpty() {
        // Arrange
        when(mockRepositoryProduk.cariProdukStokMenipis()).thenReturn(Collections.emptyList());

        // Act
        List<Produk> hasil = serviceInventaris.getProdukStokMenipis();

        // Assert
        assertTrue(hasil.isEmpty());
        verify(mockRepositoryProduk).cariProdukStokMenipis();
    }
}