package techstore;

public class Main {
    public static void main(String[] args) {
        // 4.1 : test de l'énumération SystemeExploitation
        SystemeExploitation s1 = SystemeExploitation.Windows;
        SystemeExploitation s2 = SystemeExploitation.Ubuntu;
        System.out.println(s1);
        System.out.println(s2);
        for (SystemeExploitation s : SystemeExploitation.values()) {
            System.out.println(s);
        }

        System.out.println("---------- Articles TechStore ----------");
        Mobile m1 = new Mobile(1, "Galaxy S24", "REF-M1", 2500.0, 6.2, "Snapdragon", 8,
                SystemeExploitation.Android, 50, 12, 2, 4000);
        Mobile m2 = new Mobile(2, "Redmi 12", "REF-M2", 700.0, 6.5, "Helio", 4,
                SystemeExploitation.Android, 50, 8, 2, 5000);
        OrdinateurDeBureau pc = new OrdinateurDeBureau(3, "PC Gamer", "REF-D1", 3200.0, 24.0,
                "Intel i7", 16, SystemeExploitation.Windows, 1000, "RTX 4060", "650W");
        OrdinateurPortable lap = new OrdinateurPortable(4, "ThinkBook", "REF-P1", 2100.0, 15.6,
                "Ryzen 5", 16, SystemeExploitation.FreeDos, 512, "Intégrée", 5000);
        ComposantStockage ssd1 = new ComposantStockage(5, "SSD 256Go", "REF-S1", 120.0, 256);
        ComposantStockage ssd2 = new ComposantStockage(6, "SSD 1To", "REF-S2", 300.0, 1000);
        Peripheriques souris = new Peripheriques(7, "Souris sans fil", "REF-X1", 35.0,
                "Bluetooth", "sans fil");

        System.out.println(m1);
        System.out.println("Garantie : " + m1.garantirAppareil() + " an(s)");
        System.out.println(m2);
        System.out.println("Garantie : " + m2.garantirAppareil() + " an(s)");
        System.out.println(pc);
        System.out.println("Garantie : " + pc.garantirAppareil() + " an(s)");
        System.out.println(lap);
        System.out.println("Garantie : " + lap.garantirAppareil() + " an(s)");
        System.out.println(ssd1);
        System.out.println("Garantie : " + ssd1.garantirAppareil() + " an(s)");
        System.out.println(ssd2);
        System.out.println("Garantie : " + ssd2.garantirAppareil() + " an(s)");
        System.out.println(souris);
    }
}
