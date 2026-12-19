
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import java.util.Set;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.Map;

public class Materi7FX {

    // =====================================
    // 1. LIST
    // =====================================

    public static void contohList(StringBuilder hasil) {

        // ArrayList
        List<String> arrayList = new ArrayList<>();

        arrayList.add("PT TLL");
        arrayList.add("Tambak Nunkurus");
        arrayList.add("PT TLL");

        hasil.append("A. LIST\n");
        hasil.append("-----------------------------\n");
        hasil.append("1. ArrayList\n");
        hasil.append(arrayList);
        hasil.append("\nData duplikat diperbolehkan.\n\n");

        // LinkedList
        List<String> linkedList = new LinkedList<>();

        linkedList.add("Produksi Garam");
        linkedList.add("Panen Garam");
        linkedList.add("Stok Garam");

        hasil.append("2. LinkedList\n");
        hasil.append(linkedList);
        hasil.append("\nData dapat ditambah dan dihapus.\n\n");
    }

    // =====================================
    // 2. SET
    // =====================================

    public static void contohSet(StringBuilder hasil) {

        hasil.append("B. SET\n");
        hasil.append("-----------------------------\n");

        // HashSet
        Set<String> hashSet = new HashSet<>();

        hashSet.add("Garam Konsumsi");
        hashSet.add("Garam Industri");
        hashSet.add("Garam Konsumsi");

        hasil.append("1. HashSet\n");
        hasil.append(hashSet);
        hasil.append("\nTidak menyimpan data duplikat.\n\n");

        // LinkedHashSet
        Set<String> linkedHashSet = new LinkedHashSet<>();

        linkedHashSet.add("Garam Konsumsi");
        linkedHashSet.add("Garam Industri");
        linkedHashSet.add("Garam Krosok");

        hasil.append("2. LinkedHashSet\n");
        hasil.append(linkedHashSet);
        hasil.append("\nMempertahankan urutan penambahan.\n\n");

        // TreeSet
        Set<String> treeSet = new TreeSet<>();

        treeSet.add("Garam Krosok");
        treeSet.add("Garam Konsumsi");
        treeSet.add("Garam Industri");

        hasil.append("3. TreeSet\n");
        hasil.append(treeSet);
        hasil.append("\nMengurutkan data secara otomatis.\n\n");
    }

    // =====================================
    // 3. MAP
    // =====================================

    public static void contohMap(StringBuilder hasil) {

        hasil.append("C. MAP\n");
        hasil.append("-----------------------------\n");

        // HashMap
        Map<String, Double> hashMap = new HashMap<>();

        hashMap.put("Produksi PT TLL", 1500.0);
        hashMap.put("Panen PT TLL", 800.0);

        hasil.append("1. HashMap\n");

        for (Map.Entry<String, Double> data : hashMap.entrySet()) {
            hasil.append(data.getKey())
                 .append(" : ")
                 .append(data.getValue())
                 .append(" Ton\n");
        }

        hasil.append("Tidak menjamin urutan data.\n\n");

        // LinkedHashMap
        Map<String, Double> linkedHashMap = new LinkedHashMap<>();

        linkedHashMap.put("Produksi", 1500.0);
        linkedHashMap.put("Panen", 800.0);
        linkedHashMap.put("Stok", 700.0);

        hasil.append("2. LinkedHashMap\n");

        for (Map.Entry<String, Double> data : linkedHashMap.entrySet()) {
            hasil.append(data.getKey())
                 .append(" : ")
                 .append(data.getValue())
                 .append(" Ton\n");
        }

        hasil.append("Mempertahankan urutan penambahan.\n\n");

        // TreeMap
        Map<String, Double> treeMap = new TreeMap<>();

        treeMap.put("Stok", 700.0);
        treeMap.put("Produksi", 1500.0);
        treeMap.put("Panen", 800.0);

        hasil.append("3. TreeMap\n");

        for (Map.Entry<String, Double> data : treeMap.entrySet()) {
            hasil.append(data.getKey())
                 .append(" : ")
                 .append(data.getValue())
                 .append(" Ton\n");
        }

        hasil.append("Mengurutkan data berdasarkan key.\n\n");
    }

    // =====================================
    // 4. HIERARKI COLLECTION
    // =====================================

    public static void contohHierarki(StringBuilder hasil) {

        hasil.append("D. KONSEP HIERARKI COLLECTION\n");
        hasil.append("-----------------------------\n");

        hasil.append("Collection (Interface utama)\n");
        hasil.append("  |\n");
        hasil.append("  +-- List\n");
        hasil.append("  |     +-- ArrayList\n");
        hasil.append("  |     +-- LinkedList\n");
        hasil.append("  |\n");
        hasil.append("  +-- Set\n");
        hasil.append("        +-- HashSet\n");
        hasil.append("        +-- LinkedHashSet\n");
        hasil.append("        +-- TreeSet\n\n");

        hasil.append("Map (Interface terpisah)\n");
        hasil.append("  +-- HashMap\n");
        hasil.append("  +-- LinkedHashMap\n");
        hasil.append("  +-- TreeMap\n\n");

        hasil.append(
            "Catatan: Map bukan turunan dari Collection."
        );
    }

    // =====================================
    // 5. MENAMPILKAN SEMUA CONTOH
    // =====================================

    public static void contohDataCollection() {

        StringBuilder hasil = new StringBuilder();

        contohList(hasil);
        contohSet(hasil);
        contohMap(hasil);
        contohHierarki(hasil);

        TextArea area = new TextArea(hasil.toString());

        area.setEditable(false);
        area.setWrapText(true);
        area.setPrefWidth(550);
        area.setPrefHeight(500);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Materi 7 - Data Collection");
        alert.setHeaderText("Penerapan Data Collection SITAGAR");
        alert.getDialogPane().setContent(area);

        alert.showAndWait();
    }

    public static void tampilkanContoh() {
        contohDataCollection();
    }
}
