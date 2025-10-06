package com.praktikum.whitebox.model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.praktikum.whitebox.model.Produk;

import static org.junit.jupiter.api.Assertions.*;


@DisplayName("Test Class Produk - White Box Testing")
public class ProdukTest {
    private Produk produk;
    @BeforeEach
    void setUp() {
        produk = new Produk("PROD001",
                "Laptop Gaming",
                "Elektronik",
                15000000,
                10,
                5);
    }
    @Test
    @DisplayName("Test status stok - stok aman")
    void testStokAman() {
        produk.setStok(10);
        produk.setStokMinimum(5);
        assertTrue(produk.isStokAman());
        assertFalse(produk.isStokMenipis());
        assertFalse(produk.isStokHabis());
    }
    @Test
    @DisplayName("Test status stok - stok menipis")
    void testStokMenipis() {
        produk.setStok(5);
        produk.setStokMinimum(5);
        assertFalse(produk.isStokAman());
        assertTrue(produk.isStokMenipis());
        assertFalse(produk.isStokHabis());
    }
    @Test
    @DisplayName("Test status stok - stok habis")
    void testStokHabis() {
        produk.setStok(0);
        produk.setStokMinimum(5);
        assertFalse(produk.isStokAman());
        assertFalse(produk.isStokMenipis());

        assertTrue(produk.isStokHabis());
    }
    //Anotasi untuk menjalankan tes dengan berbagai parameter
    @ParameterizedTest
    @DisplayName("Test kurangi stok dengan berbagai nilai")
//Anotasi untuk menyediakan data parameterized test dari sumber CSV
    @CsvSource({
            "5, 5", // kurangi 5 dari 10, sisa 5
            "3, 7", // kurangi 3 dari 10, sisa 7
            "10, 0" // kurangi semua stok
    })
    void testKurangiStokValid(int jumlah, int expectedStok) {
        produk.kurangiStok(jumlah);
        assertEquals(expectedStok, produk.getStok());
    }
    @Test
    @DisplayName("Test kurangi stok - jumlah negatif")
    void testKurangiStokNegatif() {
        Exception exception =
                assertThrows(IllegalArgumentException.class, () -> {
                    produk.kurangiStok(-5);
                });
        assertEquals("Jumlah harus positif", exception.getMessage());
    }
    @Test
    @DisplayName("Test kurangi stok - stok tidak mencukupi")
    void testKurangiStokTidakMencukupi() {
        Exception exception =
                assertThrows(IllegalArgumentException.class, () -> {
                    produk.kurangiStok(15);
                });
        assertEquals("Stok tidak mencukupi", exception.getMessage());
    }
    @Test
    @DisplayName("Test tambah stok valid")
    void testTambahStokValid() {
        produk.tambahStok(5);
        assertEquals(15, produk.getStok());
    }
    @Test
    @DisplayName("Test tambah stok - jumlah negatif")
    void testTambahStokNegatif() {
        Exception exception =
                assertThrows(IllegalArgumentException.class, () -> {
                    produk.tambahStok(-5);
                });
        assertEquals("Jumlah harus positif", exception.getMessage());
    }
    //Anotasi untuk menjalankan tes dengan berbagai parameter
    @ParameterizedTest
    @DisplayName("Test hitung total harga")
//Anotasi untuk menyediakan data parameterized test dari sumber CSV
    @CsvSource({
            "1, 15000000",
            "2, 30000000",


            "5, 75000000"
    })
    void testHitungTotalHarga(int jumlah, double expectedTotal) {
        double total = produk.hitungTotalHarga(jumlah);
        assertEquals(expectedTotal, total, 0.001);
    }
    @Test
    @DisplayName("Test hitung total harga - jumlah negatif")
    void testHitungTotalHargaNegatif() {
        Exception exception =
                assertThrows(IllegalArgumentException.class, () -> {
                    produk.hitungTotalHarga(-1);
                });
        assertEquals("Jumlah harus positif", exception.getMessage());
    }
    @Test
    @DisplayName("Test equals dan hashCode")
    void testEqualsAndHashCode() {
        Produk produk1 = new Produk("PROD001", "Laptop", "Elektronik",
                1000000, 5, 2);
        Produk produk2 = new Produk("PROD001", "Laptop Baru",
                "Elektronik", 1200000, 3, 1);
        Produk produk3 = new Produk("PROD002", "Mouse", "Elektronik",
                50000, 10, 5);
        assertEquals(produk1, produk2); // kode sama
        assertNotEquals(produk1, produk3); // kode berbeda
        assertEquals(produk1.hashCode(), produk2.hashCode());
    }
    // ==================== TEST SETTER METHODS YANG BELUM DI-COVER ====================

    @Test
    @DisplayName("Test setKode dengan berbagai nilai boundary")
    void testSetKodeBoundaryValues() {
        // Test setKode yang belum ter-cover
        produk.setKode("PROD002");
        assertEquals("PROD002", produk.getKode());

        produk.setKode(null);
        assertNull(produk.getKode());

        produk.setKode("");
        assertEquals("", produk.getKode());

        produk.setKode("   ");
        assertEquals("   ", produk.getKode());
    }

    @Test
    @DisplayName("Test setNama dengan berbagai nilai boundary")
    void testSetNamaBoundaryValues() {
        // Test setNama yang belum ter-cover
        produk.setNama("Mouse Gaming");
        assertEquals("Mouse Gaming", produk.getNama());

        produk.setNama(null);
        assertNull(produk.getNama());

        produk.setNama("");
        assertEquals("", produk.getNama());
    }

    @Test
    @DisplayName("Test setKategori dengan berbagai nilai boundary")
    void testSetKategoriBoundaryValues() {
        // Test setKategori yang belum ter-cover
        produk.setKategori("Fashion");
        assertEquals("Fashion", produk.getKategori());

        produk.setKategori(null);
        assertNull(produk.getKategori());

        produk.setKategori("");
        assertEquals("", produk.getKategori());
    }

    @Test
    @DisplayName("Test setHarga dengan berbagai nilai boundary")
    void testSetHargaBoundaryValues() {
        // Test setHarga yang belum ter-cover
        produk.setHarga(20000000.0);
        assertEquals(20000000.0, produk.getHarga(), 0.001);

        produk.setHarga(0.0);
        assertEquals(0.0, produk.getHarga(), 0.001);

        produk.setHarga(-50000.0);
        assertEquals(-50000.0, produk.getHarga(), 0.001);

        produk.setHarga(999999999.99);
        assertEquals(999999999.99, produk.getHarga(), 0.001);
    }

    @Test
    @DisplayName("Test setStok dengan berbagai nilai boundary")
    void testSetStokBoundaryValues() {
        // Test setStok dengan nilai boundary
        produk.setStok(0);
        assertEquals(0, produk.getStok());

        produk.setStok(100);
        assertEquals(100, produk.getStok());

        produk.setStok(-5);
        assertEquals(-5, produk.getStok());
    }

    @Test
    @DisplayName("Test setStokMinimum dengan berbagai nilai boundary")
    void testSetStokMinimumBoundaryValues() {
        // Test setStokMinimum dengan nilai boundary
        produk.setStokMinimum(0);
        assertEquals(0, produk.getStokMinimum());

        produk.setStokMinimum(10);
        assertEquals(10, produk.getStokMinimum());

        produk.setStokMinimum(-2);
        assertEquals(-2, produk.getStokMinimum());
    }

    @Test
    @DisplayName("Test setAktif dengan berbagai nilai")
    void testSetAktif() {
        // Test setAktif
        produk.setAktif(false);
        assertFalse(produk.isAktif());

        produk.setAktif(true);
        assertTrue(produk.isAktif());
    }

    // ==================== TEST KONSTRUKTOR DEFAULT ====================

    @Test
    @DisplayName("Test konstruktor default")
    void testKonstruktorDefault() {
        // Test konstruktor default yang belum ter-cover
        Produk produkDefault = new Produk();

        assertNull(produkDefault.getKode());
        assertNull(produkDefault.getNama());
        assertNull(produkDefault.getKategori());
        assertEquals(0.0, produkDefault.getHarga(), 0.001);
        assertEquals(0, produkDefault.getStok());
        assertEquals(0, produkDefault.getStokMinimum());
        assertFalse(produkDefault.isAktif());
    }

    // ==================== TEST TOSTRING METHOD ====================

    @Test
    @DisplayName("Test toString method")
    void testToString() {
        // Test toString yang belum ter-cover
        String result = produk.toString();

        assertTrue(result.contains("kode='PROD001'"));
        assertTrue(result.contains("nama='Laptop Gaming'"));
        assertTrue(result.contains("kategori='Elektronik'"));
        assertTrue(result.contains("harga=15000000.0"));
        assertTrue(result.contains("stok=10"));
        assertTrue(result.contains("stokMinimum=5"));
        assertTrue(result.contains("aktif=true"));
    }

    @Test
    @DisplayName("Test toString dengan produk tidak aktif")
    void testToStringTidakAktif() {
        produk.setAktif(false);
        String result = produk.toString();
        assertTrue(result.contains("aktif=false"));
    }

    @Test
    @DisplayName("Test toString dengan nilai null")
    void testToStringDenganNull() {
        Produk produkNull = new Produk();
        String result = produkNull.toString();

        assertTrue(result.contains("kode='null'"));
        assertTrue(result.contains("nama='null'"));
        assertTrue(result.contains("kategori='null'"));
        assertTrue(result.contains("harga=0.0"));
        assertTrue(result.contains("stok=0"));
        assertTrue(result.contains("stokMinimum=0"));
        assertTrue(result.contains("aktif=false"));
    }

    // ==================== TEST EQUALS METHOD UNTUK MENINGKATKAN COVERAGE ====================

    @Test
    @DisplayName("Test equals dengan objek null")
    void testEqualsWithNull() {
        // Test branch: if (o == null) return false;
        assertFalse(produk.equals(null));
    }

    @Test
    @DisplayName("Test equals dengan class berbeda")
    void testEqualsWithDifferentClass() {
        // Test branch: if (getClass() != o.getClass()) return false;
        assertFalse(produk.equals("Bukan Produk"));
    }

    @Test
    @DisplayName("Test equals dengan kode null")
    void testEqualsWithKodeNull() {
        Produk produk1 = new Produk();
        Produk produk2 = new Produk();

        // Test ketika kedua kode null
        assertTrue(produk1.equals(produk2));

        // Test ketika satu kode null, satu tidak
        Produk produk3 = new Produk("PROD001", "Test", "Kategori", 1000, 5, 2);
        assertFalse(produk1.equals(produk3));
        assertFalse(produk3.equals(produk1));
    }

    @Test
    @DisplayName("Test equals dengan objek yang sama")
    void testEqualsWithSameObject() {
        // Test branch: if (this == o) return true;
        assertTrue(produk.equals(produk));
    }

    // ==================== TEST HASHCODE METHOD ====================

    @Test
    @DisplayName("Test hashCode dengan kode null")
    void testHashCodeWithKodeNull() {
        Produk produkNullKode = new Produk();
        // Test hashCode ketika kode null
        assertEquals(0, produkNullKode.hashCode()); // Objects.hash(null) = 0
    }

    // ==================== TEST BUSINESS LOGIC UNTUK COVERAGE TAMBAHAN ====================

    @Test
    @DisplayName("Test isStokMenipis boundary values - stok 0")
    void testIsStokMenipisStokNol() {
        produk.setStok(0);
        produk.setStokMinimum(5);
        // Stok 0 tidak boleh dianggap menipis
        assertFalse(produk.isStokMenipis());
    }

    @Test
    @DisplayName("Test isStokMenipis boundary values - stok 1")
    void testIsStokMenipisStokSatu() {
        produk.setStok(1);
        produk.setStokMinimum(5);
        // Stok 1 (kurang dari minimum) harus dianggap menipis
        assertTrue(produk.isStokMenipis());
    }

    @Test
    @DisplayName("Test isStokAman boundary values - stok 6")
    void testIsStokAmanStokEnam() {
        produk.setStok(6);
        produk.setStokMinimum(5);
        // Stok 6 (lebih dari minimum) harus dianggap aman
        assertTrue(produk.isStokAman());
    }

    // ==================== TEST COMPREHENSIVE SCENARIOS ====================

    @Test
    @DisplayName("Test comprehensive - semua setter methods")
    void testComprehensiveAllSetters() {
        Produk produkTest = new Produk();

        // Test semua setter methods yang belum ter-cover
        produkTest.setKode("COMP001");
        produkTest.setNama("Produk Comprehensive");
        produkTest.setKategori("Test Kategori");
        produkTest.setHarga(500000.0);
        produkTest.setStok(25);
        produkTest.setStokMinimum(5);
        produkTest.setAktif(false);

        // Verifikasi semua nilai
        assertEquals("COMP001", produkTest.getKode());
        assertEquals("Produk Comprehensive", produkTest.getNama());
        assertEquals("Test Kategori", produkTest.getKategori());
        assertEquals(500000.0, produkTest.getHarga(), 0.001);
        assertEquals(25, produkTest.getStok());
        assertEquals(5, produkTest.getStokMinimum());
        assertFalse(produkTest.isAktif());
    }

    @Test
    @DisplayName("Test comprehensive - status stok semua scenario")
    void testComprehensiveStatusStok() {
        produk.setStokMinimum(5);

        // Scenario 1: Stok habis
        produk.setStok(0);
        assertTrue(produk.isStokHabis());
        assertFalse(produk.isStokMenipis());
        assertFalse(produk.isStokAman());

        // Scenario 2: Stok menipis (di bawah minimum)
        produk.setStok(3);
        assertFalse(produk.isStokHabis());
        assertTrue(produk.isStokMenipis());
        assertFalse(produk.isStokAman());

        // Scenario 3: Stok tepat minimum
        produk.setStok(5);
        assertFalse(produk.isStokHabis());
        assertTrue(produk.isStokMenipis());
        assertFalse(produk.isStokAman());

        // Scenario 4: Stok aman
        produk.setStok(10);
        assertFalse(produk.isStokHabis());
        assertFalse(produk.isStokMenipis());
        assertTrue(produk.isStokAman());
    }

    // ==================== TEST GETTER METHODS ====================

    @Test
    @DisplayName("Test semua getter methods")
    void testAllGetterMethods() {
        // Test semua getter methods
        assertEquals("PROD001", produk.getKode());
        assertEquals("Laptop Gaming", produk.getNama());
        assertEquals("Elektronik", produk.getKategori());
        assertEquals(15000000, produk.getHarga(), 0.001);
        assertEquals(10, produk.getStok());
        assertEquals(5, produk.getStokMinimum());
        assertTrue(produk.isAktif());
    }

    // ==================== TEST EDGE CASES ====================

    @Test
    @DisplayName("Test edge case - harga sangat besar")
    void testEdgeCaseHargaSangatBesar() {
        produk.setHarga(Double.MAX_VALUE);
        assertEquals(Double.MAX_VALUE, produk.getHarga(), 0.001);
    }

    @Test
    @DisplayName("Test edge case - stok sangat besar")
    void testEdgeCaseStokSangatBesar() {
        produk.setStok(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, produk.getStok());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "   ", "A", "AB", "ABC", "ABCDEFGHIJKLMNOP"})
    @DisplayName("Test edge case - kode dengan berbagai panjang")
    void testEdgeCaseKodeVariousLengths(String kode) {
        produk.setKode(kode);
        assertEquals(kode, produk.getKode());
    }
}