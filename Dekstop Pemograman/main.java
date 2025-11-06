import java.util.ArrayList;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;


public class Main {
    private static ArrayList<Menu> menuList = new ArrayList<>();
    

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeMenu(); 
        mainMenuLoop(); 
        scanner.close(); 
    }


    private static void initializeMenu() {
        menuList.add(new Menu("Nasi Goreng Spesial", 35000, "Makanan"));
        menuList.add(new Menu("Ayam Bakar Madu", 28000, "Makanan"));
        menuList.add(new Menu("Sate Ayam (10 tusuk)", 30000, "Makanan"));
        menuList.add(new Menu("Sop Buntut", 65000, "Makanan"));
        menuList.add(new Menu("Iga Bakar", 80000, "Makanan"));
        menuList.add(new Menu("Es Teh Manis", 6000, "Minuman"));
        menuList.add(new Menu("Jus Jeruk", 15000, "Minuman"));
        menuList.add(new Menu("Kopi Hitam", 10000, "Minuman"));
        menuList.add(new Menu("Es Kelapa Muda", 18000, "Minuman"));
    }


    private static void mainMenuLoop() {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Selamat Datang di Aplikasi Restoran ---");
            System.out.println("1. Menu Pelanggan (Pesan)");
            System.out.println("2. Menu Pemilik (Kelola Menu)");
            System.out.println("0. Keluar");
            System.out.print("Pilih peran Anda: ");
            String input = scanner.nextLine();


            switch (input) {
                case "1":
                    customerOrderingProcess();
                    break;
                case "2":
                    ownerMenuLoop();
                    break;
                case "0":
                    running = false;
                    System.out.println("Terima kasih, sampai jumpa!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }


    private static void customerOrderingProcess() {

        ArrayList<Menu> orderList = new ArrayList<>();
        System.out.println("\n--- Silakan Pilih Pesanan Anda ---");


        while (true) {
            displayMenu(); 
            System.out.println("\nKetik 'selesai' untuk menyelesaikan pesanan.");
            System.out.print("Masukkan nomor menu yang ingin dipesan: ");
            String input = scanner.nextLine();

            
            if (input.equalsIgnoreCase("selesai")) {
                break; 
            }


            try {
                int menuNumber = Integer.parseInt(input);

                if (menuNumber > 0 && menuNumber <= menuList.size()) {
                    Menu selectedMenu = menuList.get(menuNumber - 1);
                    orderList.add(selectedMenu);
                    System.out.println(selectedMenu.getName() + " telah ditambahkan ke pesanan.");
                } else {
              
                    System.out.println("Nomor menu tidak valid. Silakan coba lagi.");
                }
            } catch (NumberFormatException e) {
             
                System.out.println("Input salah. Harap masukkan nomor atau 'selesai'.");
            }
        }


        if (orderList.isEmpty()) {
            System.out.println("Anda tidak memesan apa-apa. Kembali ke menu utama.");
            return;
        }


        calculateAndPrintReceipt(orderList);
    }

    private static void displayMenu() {
        System.out.println("\n--- DAFTAR MENU ---");
        int number = 1;

        System.out.println("--- Makanan ---");
        for (Menu item : menuList) {
            if (item.getCategory().equals("Makanan")) {
                System.out.printf("%d. %-25s (Rp%,.0f)\n", number, item.getName(), item.getPrice());
            }
            number++;
        }

        number = 1;

        System.out.println("\n--- Minuman ---");
        for (Menu item : menuList) {
            if (item.getCategory().equals("Minuman")) {
                System.out.printf("%d. %-25s (Rp%,.0f)\n", number, item.getName(), item.getPrice());
            }
            number++;
        }
    }
    
    private static void displayMenu_Alternative() {
        System.out.println("\n--- DAFTAR MENU ---");

        System.out.println("--- Makanan ---");
        for (int i = 0; i < menuList.size(); i++) {
            if (menuList.get(i).getCategory().equals("Makanan")) {
                System.out.printf("%d. %-25s (Rp%,.0f)\n", (i + 1), menuList.get(i).getName(), menuList.get(i).getPrice());
            }
        }

        System.out.println("\n--- Minuman ---");
        for (int i = 0; i < menuList.size(); i++) {
            if (menuList.get(i).getCategory().equals("Minuman")) {
                System.out.printf("%d. %-25s (Rp%,.0f)\n", (i + 1), menuList.get(i).getName(), menuList.get(i).getPrice());
            }
        }
    }


    private static void calculateAndPrintReceipt(ArrayList<Menu> orderList) {
        Map<String, Integer> quantities = new HashMap<>();
        Map<String, Double> prices = new HashMap<>();
        double subtotal = 0;

        for (Menu item : orderList) {
            subtotal += item.getPrice();
            quantities.put(item.getName(), quantities.getOrDefault(item.getName(), 0) + 1);
            prices.put(item.getName(), item.getPrice());
        }

        double discountAmount = 0;
        double bogoDiscount = 0;
        String bogoItemName = "";
        
        // Biaya tetap
        final double SERVICE_CHARGE = 20000;
        final double TAX_RATE = 0.10;

        if (subtotal > 100000) {
            discountAmount = subtotal * 0.10;
        }

        if (subtotal > 50000) {
            double minDrinkPrice = Double.MAX_VALUE;
            for (Menu item : orderList) {
                if (item.getCategory().equals("Minuman") && item.getPrice() < minDrinkPrice) {
                    minDrinkPrice = item.getPrice();
                    bogoItemName = item.getName();
                }
            }
            if (minDrinkPrice != Double.MAX_VALUE) {
                bogoDiscount = minDrinkPrice;
            }
        }

        double tax = subtotal * TAX_RATE; 
        double total = (subtotal - discountAmount - bogoDiscount) + tax + SERVICE_CHARGE;

        System.out.println("\n--- Struk Pesanan Anda ---");
        System.out.println("-------------------------------------------------");
        System.out.printf("%-20s %-5s %-12s %-12s\n", "Item", "Qty", "Harga", "Total");
        System.out.println("-------------------------------------------------");
        
        for (String itemName : quantities.keySet()) {
            int qty = quantities.get(itemName);
            double price = prices.get(itemName);
            double itemTotal = qty * price;
            System.out.printf("%-20s %-5d Rp%,-11.0f Rp%,-11.0f\n", itemName, qty, price, itemTotal);
        }
        
        System.out.println("-------------------------------------------------");
        System.out.printf("%-37s Rp%,-11.0f\n", "Subtotal", subtotal);

        if (discountAmount > 0) {
            System.out.printf("%-37s(Rp%,.0f)\n", "Diskon 10% (> 100rb)", -discountAmount);
        }
        if (bogoDiscount > 0) {
            System.out.printf("%-37s(Rp%,.0f)\n", "Gratis 1 Minuman (" + bogoItemName + ")", -bogoDiscount);
        }

        System.out.printf("%-37s Rp%,-11.0f\n", "Pajak (10%)", tax);
        System.out.printf("%-37s Rp%,-11.0f\n", "Biaya Pelayanan", SERVICE_CHARGE);
        System.out.println("-------------------------------------------------");
        System.out.printf("%-37s Rp%,-11.0f\n", "TOTAL AKHIR", total);
        System.out.println("-------------------------------------------------");
        System.out.println("\nTerima kasih atas kunjungan Anda!");
        System.out.println("Tekan Enter untuk kembali ke menu utama...");
        scanner.nextLine();
    }

    private static void ownerMenuLoop() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Menu Pengelolaan ---");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");
            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    addMenuItem();
                    break;
                case "2":
                    updateMenuItem();
                    break;
                case "3":
                    deleteMenuItem();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static void addMenuItem() {
        do {
            System.out.println("\n--- Tambah Menu Baru ---");
            System.out.print("Masukkan Nama Menu: ");
            String name = scanner.nextLine();
            
            double price = readDouble("Masukkan Harga Menu (misal: 25000): ");

            String category = "";
            while(true) {
                System.out.print("Masukkan Kategori (1: Makanan, 2: Minuman): ");
                String catInput = scanner.nextLine();
                if (catInput.equals("1")) {
                    category = "Makanan";
                    break;
                } else if (catInput.equals("2")) {
                    category = "Minuman";
                    break;
                } else {
                    System.out.println("Pilihan tidak valid. Harap masukkan 1 atau 2.");
                }
            }

            menuList.add(new Menu(name, price, category));
            System.out.println("Menu '" + name + "' berhasil ditambahkan.");

            System.out.print("Ingin menambah menu lain? (Ya/Tidak): ");
        } while (scanner.nextLine().equalsIgnoreCase("Ya"));
    }

    private static void updateMenuItem() {
        System.out.println("\n--- Ubah Harga Menu ---");
        displayMenu_Alternative();
        int menuIndex = selectMenuItem("ubah");
        if (menuIndex == -1) return;

        Menu itemToUpdate = menuList.get(menuIndex);
        System.out.println("Menu yang dipilih: " + itemToUpdate.getName());
        System.out.printf("Harga lama: Rp%,.0f\n", itemToUpdate.getPrice());
        
        double newPrice = readDouble("Masukkan Harga Baru: ");

        System.out.print("Anda yakin ingin mengubah harga? (Ya/Tidak): ");
        if (scanner.nextLine().equalsIgnoreCase("Ya")) {
            itemToUpdate.setPrice(newPrice);
            System.out.println("Harga berhasil diubah.");
        } else {
            System.out.println("Perubahan dibatalkan.");
        }
    }

    private static void deleteMenuItem() {
        System.out.println("\n--- Hapus Menu ---");
        displayMenu_Alternative();
        int menuIndex = selectMenuItem("hapus");
        if (menuIndex == -1) return;

        Menu itemToDelete = menuList.get(menuIndex);
        System.out.println("Menu yang akan dihapus: " + itemToDelete.getName());
        
        System.out.print("Anda yakin ingin menghapus menu ini? (Ya/Tidak): ");
        if (scanner.nextLine().equalsIgnoreCase("Ya")) {
            menuList.remove(menuIndex);
            System.out.println("Menu berhasil dihapus.");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    private static int selectMenuItem(String action) {
        while(true) {
            System.out.print("Masukkan nomor menu yang ingin di-" + action + " (0 untuk batal): ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice == 0) return -1; 
                if (choice > 0 && choice <= menuList.size()) {
                    return choice - 1; 
                } else {
                    System.out.println("Nomor menu tidak valid.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Masukkan nomor.");
            }
        }
    }
    
    private static double readDouble(String prompt) {
        double value = 0;
        while(true) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(scanner.nextLine());
                if (value > 0) {
                    break;
                } else {
                    System.out.println("Harga harus positif.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harga tidak valid. Masukkan angka.");
            }
        }
        return value;
    }
}
