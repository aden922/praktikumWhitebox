package com.praktikum.whitebox.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import org.praktikum.whitebox.model.Kategori;
import java.util.stream.Stream;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test Class Kategori - White Box Testing")
public class KategoriTest {

    private Kategori kategori;

    @BeforeEach
    void setUp() {
        kategori = new Kategori("KAT001", "Elektronik", "Kategori untuk produk elektronik");
    }

    // Method source untuk string panjang
    static Stream<String> provideLongStrings() {
        return Stream.of(
                "A".repeat(500),
                "A".repeat(501),
                "Test deskripsi yang sangat panjang ".repeat(20)
        );
    }

    // ==================== TEST KONSTRUKTOR DAN GETTER/SETTER ====================

    @Test
    @DisplayName("Test konstruktor default")
    void testKonstruktorDefault() {
        Kategori kategoriDefault = new Kategori();

        assertNull(kategoriDefault.getKode());
        assertNull(kategoriDefault.getNama());
        assertNull(kategoriDefault.getDeskripsi());
        assertFalse(kategoriDefault.isAktif());
    }

    @Test
    @DisplayName("Test konstruktor berparameter")
    void testKonstruktorBerparameter() {
        assertEquals("KAT001", kategori.getKode());
        assertEquals("Elektronik", kategori.getNama());
        assertEquals("Kategori untuk produk elektronik", kategori.getDeskripsi());
        assertTrue(kategori.isAktif());
    }

    // ==================== BOUNDARY VALUE ANALYSIS ====================

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    @DisplayName("Test boundary values untuk setKode - nilai null, empty, dan blank")
    void testBoundaryValuesSetKode(String kodeInput) {
        kategori.setKode(kodeInput);
        assertEquals(kodeInput, kategori.getKode());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    @DisplayName("Test boundary values untuk setNama - nilai null, empty, dan blank")
    void testBoundaryValuesSetNama(String namaInput) {
        kategori.setNama(namaInput);
        assertEquals(namaInput, kategori.getNama());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    @DisplayName("Test boundary values untuk setDeskripsi - nilai dasar")
    void testBoundaryValuesSetDeskripsiBasic(String deskripsiInput) {
        kategori.setDeskripsi(deskripsiInput);
        assertEquals(deskripsiInput, kategori.getDeskripsi());
    }

    @ParameterizedTest
    @MethodSource("provideLongStrings")
    @DisplayName("Test boundary values untuk setDeskripsi - string panjang")
    void testBoundaryValuesSetDeskripsiLong(String deskripsiInput) {
        kategori.setDeskripsi(deskripsiInput);
        assertEquals(deskripsiInput, kategori.getDeskripsi());
    }

    @Test
    @DisplayName("Test boundary values untuk deskripsi sangat panjang")
    void testBoundaryValuesDeskripsiSangatPanjang() {
        String deskripsiPanjang = "A".repeat(1000);
        kategori.setDeskripsi(deskripsiPanjang);
        assertEquals(deskripsiPanjang, kategori.getDeskripsi());
    }

    // ==================== PATH COVERAGE - EQUALS METHOD ====================

    @Test
    @DisplayName("Test equals - objek sama (same instance)")
    void testEqualsSameInstance() {
        assertTrue(kategori.equals(kategori));
    }

    @Test
    @DisplayName("Test equals - objek null")
    void testEqualsNull() {
        assertFalse(kategori.equals(null));
    }

    @Test
    @DisplayName("Test equals - class berbeda")
    void testEqualsDifferentClass() {
        assertFalse(kategori.equals("Bukan Kategori"));
    }

    @Test
    @DisplayName("Test equals - kode sama")
    void testEqualsKodeSama() {
        Kategori kategori1 = new Kategori("KAT001", "Elektronik", "Deskripsi 1");
        Kategori kategori2 = new Kategori("KAT001", "Fashion", "Deskripsi 2");

        assertTrue(kategori1.equals(kategori2));
        assertTrue(kategori2.equals(kategori1));
    }

    @Test
    @DisplayName("Test equals - kode berbeda")
    void testEqualsKodeBerbeda() {
        Kategori kategori1 = new Kategori("KAT001", "Elektronik", "Deskripsi");
        Kategori kategori2 = new Kategori("KAT002", "Elektronik", "Deskripsi");

        assertFalse(kategori1.equals(kategori2));
        assertFalse(kategori2.equals(kategori1));
    }

    @Test
    @DisplayName("Test equals - kedua kode null")
    void testEqualsKeduanyaKodeNull() {
        Kategori kategori1 = new Kategori();
        Kategori kategori2 = new Kategori();

        assertTrue(kategori1.equals(kategori2));
        assertTrue(kategori2.equals(kategori1));
    }

    @Test
    @DisplayName("Test equals - satu kode null, satu tidak")
    void testEqualsSatuKodeNull() {
        Kategori kategoriKodeNull = new Kategori();
        Kategori kategoriKodeAda = new Kategori("KAT001", "Elektronik", "Deskripsi");

        assertFalse(kategoriKodeNull.equals(kategoriKodeAda));
        assertFalse(kategoriKodeAda.equals(kategoriKodeNull));
    }

    // ==================== PATH COVERAGE - HASHCODE METHOD ====================

    @Test
    @DisplayName("Test hashCode - kode sama menghasilkan hashCode sama")
    void testHashCodeKodeSama() {
        Kategori kategori1 = new Kategori("KAT001", "Elektronik", "Deskripsi 1");
        Kategori kategori2 = new Kategori("KAT001", "Fashion", "Deskripsi 2");

        assertEquals(kategori1.hashCode(), kategori2.hashCode());
    }

    @Test
    @DisplayName("Test hashCode - kode berbeda menghasilkan hashCode berbeda")
    void testHashCodeKodeBerbeda() {
        Kategori kategori1 = new Kategori("KAT001", "Elektronik", "Deskripsi");
        Kategori kategori2 = new Kategori("KAT002", "Elektronik", "Deskripsi");

        assertNotEquals(kategori1.hashCode(), kategori2.hashCode());
    }

    @Test
    @DisplayName("Test hashCode - kode null")
    void testHashCodeKodeNull() {
        Kategori kategoriNullKode = new Kategori();
        assertEquals(Objects.hash(null), kategoriNullKode.hashCode());
    }

    // ==================== PATH COVERAGE - TOSTRING METHOD ====================

    @Test
    @DisplayName("Test toString - kategori aktif")
    void testToStringAktif() {
        String result = kategori.toString();
        assertTrue(result.contains("kode='KAT001'"));
        assertTrue(result.contains("nama='Elektronik'"));
        assertTrue(result.contains("deskripsi='Kategori untuk produk elektronik'"));
        assertTrue(result.contains("aktif=true"));
        assertTrue(result.startsWith("Kategori{"));
        assertTrue(result.endsWith("}"));
    }

    @Test
    @DisplayName("Test toString - kategori tidak aktif")
    void testToStringTidakAktif() {
        kategori.setAktif(false);
        String result = kategori.toString();
        assertTrue(result.contains("aktif=false"));
    }

    @Test
    @DisplayName("Test toString - dengan nilai null")
    void testToStringDenganNull() {
        Kategori kategoriNull = new Kategori();
        String result = kategoriNull.toString();

        assertTrue(result.contains("kode='null'"));
        assertTrue(result.contains("nama='null'"));
        assertTrue(result.contains("deskripsi='null'"));
        assertTrue(result.contains("aktif=false"));
    }

    // ==================== PARAMETERIZED TESTS ====================

    @ParameterizedTest
    @CsvSource({
            "KAT001, KAT001, true",
            "KAT001, KAT002, false",
            "KAT001, '', false",
            "'', '', true",
            "'', KAT001, false"
    })
    @DisplayName("Test parameterized equals dengan berbagai kombinasi kode")
    void testParameterizedEquals(String kode1, String kode2, boolean expected) {
        Kategori kategori1 = new Kategori(kode1, "Nama", "Deskripsi");
        Kategori kategori2 = new Kategori(kode2, "Nama Lain", "Deskripsi Lain");

        assertEquals(expected, kategori1.equals(kategori2));
    }

    @ParameterizedTest
    @CsvSource({
            "KAT001, Elektronik, 'Deskripsi pendek', true",
            "KAT002, Fashion, '', true",
            "KAT003, Makanan, null, true"
    })
    @DisplayName("Test parameterized konstruktor dengan berbagai kombinasi parameter")
    void testParameterizedKonstruktor(String kode, String nama, String deskripsi, boolean expectedAktif) {
        Kategori kategoriParam = new Kategori(kode, nama, deskripsi);

        assertEquals(kode, kategoriParam.getKode());
        assertEquals(nama, kategoriParam.getNama());
        assertEquals(deskripsi, kategoriParam.getDeskripsi());
        assertEquals(expectedAktif, kategoriParam.isAktif());
    }

    // ==================== BASIC GETTER/SETTER TESTS ====================

    @Test
    @DisplayName("Test setter dan getter untuk kode")
    void testSetterGetterKode() {
        kategori.setKode("KAT002");
        assertEquals("KAT002", kategori.getKode());
    }

    @Test
    @DisplayName("Test setter dan getter untuk nama")
    void testSetterGetterNama() {
        kategori.setNama("Fashion");
        assertEquals("Fashion", kategori.getNama());
    }

    @Test
    @DisplayName("Test setter dan getter untuk deskripsi")
    void testSetterGetterDeskripsi() {
        kategori.setDeskripsi("Deskripsi baru");
        assertEquals("Deskripsi baru", kategori.getDeskripsi());
    }

    @Test
    @DisplayName("Test setter dan getter untuk status aktif")
    void testSetterGetterAktif() {
        kategori.setAktif(false);
        assertFalse(kategori.isAktif());

        kategori.setAktif(true);
        assertTrue(kategori.isAktif());
    }

    // ==================== COMPREHENSIVE SCENARIOS ====================

    @Test
    @DisplayName("Test comprehensive - perubahan status aktif mempengaruhi bisnis logic")
    void testComprehensiveStatusAktif() {
        assertTrue(kategori.isAktif());

        kategori.setAktif(false);
        assertFalse(kategori.isAktif());

        kategori.setAktif(true);
        assertTrue(kategori.isAktif());
    }

    @Test
    @DisplayName("Test comprehensive - equals dan hashCode consistency")
    void testComprehensiveEqualsHashCodeConsistency() {
        Kategori kategori1 = new Kategori("KAT001", "Elektronik", "Deskripsi");
        Kategori kategori2 = new Kategori("KAT001", "Fashion", "Deskripsi Lain");

        if (kategori1.equals(kategori2)) {
            assertEquals(kategori1.hashCode(), kategori2.hashCode());
        }

        int hashCode1 = kategori1.hashCode();
        int hashCode2 = kategori1.hashCode();
        assertEquals(hashCode1, hashCode2);
    }

    // ==================== EDGE CASES ====================

    @Test
    @DisplayName("Test edge case - kode dengan karakter khusus")
    void testEdgeCaseKodeKarakterKhusus() {
        kategori.setKode("KAT-001_Test");
        assertEquals("KAT-001_Test", kategori.getKode());
    }

    @Test
    @DisplayName("Test edge case - nama dengan unicode characters")
    void testEdgeCaseNamaUnicode() {
        kategori.setNama("Kategori 📱 Elektronik");
        assertEquals("Kategori 📱 Elektronik", kategori.getNama());
    }

    @Test
    @DisplayName("Test edge case - deskripsi dengan newline dan tab")
    void testEdgeCaseDeskripsiSpecialCharacters() {
        String deskripsi = "Deskripsi dengan\nbaris baru\tdan tab";
        kategori.setDeskripsi(deskripsi);
        assertEquals(deskripsi, kategori.getDeskripsi());
    }
}