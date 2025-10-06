package com.praktikum.whitebox.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.praktikum.whitebox.model.Kategori;
import org.praktikum.whitebox.model.Produk;
import org.praktikum.whitebox.util.ValidationUtils;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test Class ValidationUtils - White Box Testing")
public class ValidationUtilsTest {


    // Method source untuk string panjang
    static Stream<String> provideLongNames() {
        return Stream.of(
                "A".repeat(100),
                "A".repeat(50),
                "Test Product Name ".repeat(5)
        );
    }

    static Stream<String> provideInvalidLongNames() {
        return Stream.of(
                "A".repeat(101),
                "A".repeat(150),
                "Very Long Name ".repeat(10)
        );
    }

    // ==================== TEST isValidKodeProduk ====================

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "AB", "A", "ABCDEFGHIJKLMNOP"})
    @DisplayName("Test isValidKodeProduk - invalid cases")
    void testIsValidKodeProdukInvalid(String kode) {
        assertFalse(ValidationUtils.isValidKodeProduk(kode));
    }

    @ParameterizedTest
    @ValueSource(strings = {"ABC", "ABC123", "PROD001", "ABCDEFGHIJ", "1234567890", "A1B2C3"})
    @DisplayName("Test isValidKodeProduk - valid cases")
    void testIsValidKodeProdukValid(String kode) {
        assertTrue(ValidationUtils.isValidKodeProduk(kode));
    }

    // ==================== TEST isValidNama ====================

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "A", "AB"})
    @DisplayName("Test isValidNama - invalid cases (basic)")
    void testIsValidNamaInvalidBasic(String nama) {
        assertFalse(ValidationUtils.isValidNama(nama));
    }

    @ParameterizedTest
    @MethodSource("provideInvalidLongNames")
    @DisplayName("Test isValidNama - invalid cases (long names)")
    void testIsValidNamaInvalidLong(String nama) {
        assertFalse(ValidationUtils.isValidNama(nama));
    }

    @ParameterizedTest
    @ValueSource(strings = {"ABC", "Product Name", "Laptop Gaming"})
    @DisplayName("Test isValidNama - valid cases (basic)")
    void testIsValidNamaValidBasic(String nama) {
        assertTrue(ValidationUtils.isValidNama(nama));
    }

    @ParameterizedTest
    @MethodSource("provideLongNames")
    @DisplayName("Test isValidNama - valid cases (long names)")
    void testIsValidNamaValidLong(String nama) {
        assertTrue(ValidationUtils.isValidNama(nama));
    }

    @Test
    @DisplayName("Test isValidNama - boundary values")
    void testIsValidNamaBoundary() {
        // Boundary: 2 characters (invalid)
        assertFalse(ValidationUtils.isValidNama("AB"));
        // Boundary: 3 characters (valid)
        assertTrue(ValidationUtils.isValidNama("ABC"));
        // Boundary: 100 characters (valid)
        assertTrue(ValidationUtils.isValidNama("A".repeat(100)));
        // Boundary: 101 characters (invalid)
        assertFalse(ValidationUtils.isValidNama("A".repeat(101)));
    }

    // ==================== TEST isValidHarga ====================

    @Test
    @DisplayName("Test isValidHarga - invalid cases")
    void testIsValidHargaInvalid() {
        assertFalse(ValidationUtils.isValidHarga(0));
        assertFalse(ValidationUtils.isValidHarga(-1000));
        assertFalse(ValidationUtils.isValidHarga(-0.01));
    }

    @Test
    @DisplayName("Test isValidHarga - valid cases")
    void testIsValidHargaValid() {
        assertTrue(ValidationUtils.isValidHarga(0.01));
        assertTrue(ValidationUtils.isValidHarga(1000));
        assertTrue(ValidationUtils.isValidHarga(9999999.99));
    }

    // ==================== TEST isValidStok ====================

    @Test
    @DisplayName("Test isValidStok - invalid cases")
    void testIsValidStokInvalid() {
        assertFalse(ValidationUtils.isValidStok(-1));
        assertFalse(ValidationUtils.isValidStok(-100));
    }

    @Test
    @DisplayName("Test isValidStok - valid cases")
    void testIsValidStokValid() {
        assertTrue(ValidationUtils.isValidStok(0));
        assertTrue(ValidationUtils.isValidStok(1));
        assertTrue(ValidationUtils.isValidStok(100));
    }

    // ==================== TEST isValidStokMinimum ====================

    @Test
    @DisplayName("Test isValidStokMinimum - invalid cases")
    void testIsValidStokMinimumInvalid() {
        assertFalse(ValidationUtils.isValidStokMinimum(-1));
        assertFalse(ValidationUtils.isValidStokMinimum(-50));
    }

    @Test
    @DisplayName("Test isValidStokMinimum - valid cases")
    void testIsValidStokMinimumValid() {
        assertTrue(ValidationUtils.isValidStokMinimum(0));
        assertTrue(ValidationUtils.isValidStokMinimum(1));
        assertTrue(ValidationUtils.isValidStokMinimum(10));
    }

    // ==================== TEST isValidProduk ====================

    @Test
    @DisplayName("Test isValidProduk - null case")
    void testIsValidProdukNull() {
        assertFalse(ValidationUtils.isValidProduk(null));
    }

    @Test
    @DisplayName("Test isValidProduk - invalid kode")
    void testIsValidProdukInvalidKode() {
        Produk produk = new Produk("AB", "Laptop Gaming", "Elektronik", 15000000, 10, 5);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("Test isValidProduk - invalid nama")
    void testIsValidProdukInvalidNama() {
        Produk produk = new Produk("PROD001", "A", "Elektronik", 15000000, 10, 5);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("Test isValidProduk - invalid kategori")
    void testIsValidProdukInvalidKategori() {
        Produk produk = new Produk("PROD001", "Laptop Gaming", "A", 15000000, 10, 5);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("Test isValidProduk - invalid harga")
    void testIsValidProdukInvalidHarga() {
        Produk produk = new Produk("PROD001", "Laptop Gaming", "Elektronik", 0, 10, 5);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("Test isValidProduk - invalid stok")
    void testIsValidProdukInvalidStok() {
        Produk produk = new Produk("PROD001", "Laptop Gaming", "Elektronik", 15000000, -1, 5);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("Test isValidProduk - invalid stokMinimum")
    void testIsValidProdukInvalidStokMinimum() {
        Produk produk = new Produk("PROD001", "Laptop Gaming", "Elektronik", 15000000, 10, -1);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("Test isValidProduk - valid product")
    void testIsValidProdukValid() {
        Produk produk = new Produk("PROD001", "Laptop Gaming", "Elektronik", 15000000, 10, 5);
        assertTrue(ValidationUtils.isValidProduk(produk));
    }

    // ==================== TEST isValidKategori ====================

    @Test
    @DisplayName("Test isValidKategori - null case")
    void testIsValidKategoriNull() {
        assertFalse(ValidationUtils.isValidKategori(null));
    }

    @Test
    @DisplayName("Test isValidKategori - invalid kode")
    void testIsValidKategoriInvalidKode() {
        Kategori kategori = new Kategori("AB", "Elektronik", "Deskripsi kategori");
        assertFalse(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("Test isValidKategori - invalid nama")
    void testIsValidKategoriInvalidNama() {
        Kategori kategori = new Kategori("KAT001", "A", "Deskripsi kategori");
        assertFalse(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("Test isValidKategori - deskripsi terlalu panjang")
    void testIsValidKategoriDeskripsiTooLong() {
        String longDescription = "A".repeat(501);
        Kategori kategori = new Kategori("KAT001", "Elektronik", longDescription);
        assertFalse(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("Test isValidKategori - deskripsi null (should be valid)")
    void testIsValidKategoriDeskripsiNull() {
        Kategori kategori = new Kategori("KAT001", "Elektronik", null);
        assertTrue(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("Test isValidKategori - valid kategori")
    void testIsValidKategoriValid() {
        Kategori kategori = new Kategori("KAT001", "Elektronik", "Kategori untuk produk elektronik");
        assertTrue(ValidationUtils.isValidKategori(kategori));
    }

    // ==================== TEST isValidPersentase ====================

    @Test
    @DisplayName("Test isValidPersentase - invalid cases")
    void testIsValidPersentaseInvalid() {
        assertFalse(ValidationUtils.isValidPersentase(-0.1));
        assertFalse(ValidationUtils.isValidPersentase(-50));
        assertFalse(ValidationUtils.isValidPersentase(100.1));
        assertFalse(ValidationUtils.isValidPersentase(150));
    }

    @Test
    @DisplayName("Test isValidPersentase - valid cases")
    void testIsValidPersentaseValid() {
        assertTrue(ValidationUtils.isValidPersentase(0));
        assertTrue(ValidationUtils.isValidPersentase(50));
        assertTrue(ValidationUtils.isValidPersentase(100));
        assertTrue(ValidationUtils.isValidPersentase(75.5));
    }

    // ==================== TEST isValidKuantitas ====================

    @Test
    @DisplayName("Test isValidKuantitas - invalid cases")
    void testIsValidKuantitasInvalid() {
        assertFalse(ValidationUtils.isValidKuantitas(0));
        assertFalse(ValidationUtils.isValidKuantitas(-1));
        assertFalse(ValidationUtils.isValidKuantitas(-100));
    }

    @Test
    @DisplayName("Test isValidKuantitas - valid cases")
    void testIsValidKuantitasValid() {
        assertTrue(ValidationUtils.isValidKuantitas(1));
        assertTrue(ValidationUtils.isValidKuantitas(10));
        assertTrue(ValidationUtils.isValidKuantitas(1000));
    }

    // ==================== COMPREHENSIVE TESTS ====================

    @Test
    @DisplayName("Test comprehensive - semua validasi produk")
    void testComprehensiveProdukValidation() {
        Produk validProduk = new Produk("PROD001", "Laptop Gaming", "Elektronik", 15000000, 10, 5);
        assertTrue(ValidationUtils.isValidProduk(validProduk));

        Produk invalidProduk = new Produk("P1", "A", "B", -1000, -5, -2);
        assertFalse(ValidationUtils.isValidProduk(invalidProduk));
    }

    @Test
    @DisplayName("Test comprehensive - semua validasi kategori")
    void testComprehensiveKategoriValidation() {
        Kategori validKategori = new Kategori("KAT001", "Elektronik", "Deskripsi yang valid");
        assertTrue(ValidationUtils.isValidKategori(validKategori));

        Kategori invalidKategori = new Kategori("K1", "A", "A".repeat(600));
        assertFalse(ValidationUtils.isValidKategori(invalidKategori));
    }

    @ParameterizedTest
    @CsvSource({
            "PROD001, Laptop, Elektronik, 1000000, 10, 5, true",
            "P1, Laptop, Elektronik, 1000000, 10, 5, false",
            "PROD001, A, Elektronik, 1000000, 10, 5, false",
            "PROD001, Laptop, A, 1000000, 10, 5, false",
            "PROD001, Laptop, Elektronik, 0, 10, 5, false",
            "PROD001, Laptop, Elektronik, 1000000, -1, 5, false",
            "PROD001, Laptop, Elektronik, 1000000, 10, -1, false"
    })
    @DisplayName("Test comprehensive - parameterized produk validation")
    void testComprehensiveProdukParameterized(String kode, String nama, String kategori,
                                              double harga, int stok, int stokMinimum, boolean expected) {
        Produk produk = new Produk(kode, nama, kategori, harga, stok, stokMinimum);
        assertEquals(expected, ValidationUtils.isValidProduk(produk));
    }

    // ==================== EDGE CASES ====================

    @Test
    @DisplayName("Test edge case - kode dengan karakter khusus")
    void testEdgeCaseKodeKarakterKhusus() {
        assertFalse(ValidationUtils.isValidKodeProduk("PROD-001"));
        assertFalse(ValidationUtils.isValidKodeProduk("PROD_001"));
        assertFalse(ValidationUtils.isValidKodeProduk("PROD 001"));
        assertFalse(ValidationUtils.isValidKodeProduk("PROD.001"));
    }

    @Test
    @DisplayName("Test edge case - persentase dengan nilai desimal")
    void testEdgeCasePersentaseDesimal() {
        assertTrue(ValidationUtils.isValidPersentase(99.999));
        assertTrue(ValidationUtils.isValidPersentase(0.001));
        assertFalse(ValidationUtils.isValidPersentase(100.001));
        assertFalse(ValidationUtils.isValidPersentase(-0.001));
    }

    @Test
    @DisplayName("Test edge case - kuantitas sangat besar")
    void testEdgeCaseKuantitasSangatBesar() {
        assertTrue(ValidationUtils.isValidKuantitas(Integer.MAX_VALUE));
        assertFalse(ValidationUtils.isValidKuantitas(Integer.MIN_VALUE));
    }
}