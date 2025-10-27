import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * کلاس اصلی رستوران برای مدیریت عملیات رستوران
 * این کلاس شامل مدیریت منو، سفارشات، مشتریان و رسیدها می‌باشد
 * 
 * ویژگی‌های اصلی:
 * - مدیریت منوی رستوران با دسته‌بندی غذاها
 * - ثبت و مدیریت اطلاعات مشتریان
 * - ایجاد و پردازش سفارشات
 * - تولید رسید و گزارش‌گیری فروش
 * - رابط کاربری متنی برای تعامل با سیستم
 */
public class Restaurant {
    // اطلاعات اصلی رستوران
    private String restaurantName;    // نام رستوران
    private String address;           // آدرس رستوران
    private String phoneNumber;       // شماره تلفن رستوران
    
    // لیست‌های مدیریتی
    private List<MenuItem> menu;      // لیست آیتم‌های منو
    private List<Order> orders;       // لیست سفارشات
    private List<Customer> customers; // لیست مشتریان
    
    // ابزار ورودی برای تعامل با کاربر
    private Scanner scanner;
    
    /**
     * سازنده کلاس رستوران
     * اطلاعات اولیه رستوران را تنظیم می‌کند و منو را مقداردهی می‌کند
     * 
     * @param restaurantName نام رستوران
     * @param address آدرس رستوران  
     * @param phoneNumber شماره تلفن رستوران
     */
    public Restaurant(String restaurantName, String address, String phoneNumber) {
        this.restaurantName = restaurantName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.menu = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        
        // اضافه کردن آیتم‌های پیش‌فرض به منو
        initializeMenu();
    }
    
    /**
     * مقداردهی اولیه منو با غذاهای پیش‌فرض
     * این متد غذاهای مختلف را با قیمت و دسته‌بندی به منو اضافه می‌کند
     */
    private void initializeMenu() {
        // اضافه کردن غذاهای کبابی
        menu.add(new MenuItem("Grilled Kebab", 15.99, "Grilled", "Traditional grilled kebab with rice and herbs"));
        menu.add(new MenuItem("Chicken Kebab", 13.99, "Grilled", "Grilled chicken kebab with rice and herbs"));
        
        // اضافه کردن خورشت‌ها
        menu.add(new MenuItem("Gheymeh Stew", 12.99, "Stew", "Traditional Persian stew with rice and herbs"));
        menu.add(new MenuItem("Ghormeh Sabzi", 11.99, "Stew", "Herb stew with rice and vegetables"));
        
        // اضافه کردن سوپ‌ها
        menu.add(new MenuItem("Kaleh Pacheh", 9.99, "Soup", "Traditional Persian soup"));
        menu.add(new MenuItem("Ash Reshteh", 8.99, "Soup", "Persian noodle soup with yogurt"));
        
        // اضافه کردن نوشیدنی‌ها
        menu.add(new MenuItem("Doogh", 2.99, "Beverage", "Traditional Persian yogurt drink"));
        menu.add(new MenuItem("Tea", 1.99, "Beverage", "Hot Persian tea"));
        menu.add(new MenuItem("Turkish Coffee", 4.99, "Beverage", "Traditional Turkish coffee"));
    }
    
    /**
     * نمایش منوی رستوران به صورت منظم و دسته‌بندی شده
     * غذاها بر اساس دسته‌بندی گروه‌بندی شده و نمایش داده می‌شوند
     */
    public void displayMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    " + restaurantName + " Menu");
        System.out.println("=".repeat(60));
        
        String currentCategory = "";
        for (MenuItem item : menu) {
            // اگر دسته‌بندی تغییر کرده، عنوان جدید نمایش داده می‌شود
            if (!item.getCategory().equals(currentCategory)) {
                currentCategory = item.getCategory();
                System.out.println("\n" + currentCategory.toUpperCase() + ":");
                System.out.println("-".repeat(30));
            }
            
            // نمایش آیتم منو با وضعیت موجودی
            if (item.isAvailable()) {
                System.out.printf("%d. %s - $%.2f\n", 
                    menu.indexOf(item) + 1, item.getName(), item.getPrice());
            } else {
                System.out.printf("%d. %s - Out of Stock\n", 
                    menu.indexOf(item) + 1, item.getName());
            }
        }
        System.out.println("=".repeat(60));
    }
    
    /**
     * ثبت مشتری جدید در سیستم
     * اطلاعات مشتری از کاربر دریافت شده و در لیست مشتریان ذخیره می‌شود
     * 
     * @return مشتری جدید ثبت شده
     */
    public Customer registerCustomer() {
        System.out.println("\nCustomer Registration:");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Phone Number: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        // ایجاد مشتری جدید و اضافه کردن به لیست
        Customer customer = new Customer(name, phone, email);
        customers.add(customer);
        System.out.println("Customer registered successfully!");
        return customer;
    }
    
    /**
     * ایجاد سفارش جدید برای مشتری
     * کاربر می‌تواند آیتم‌های مختلف را انتخاب کرده و به سفارش اضافه کند
     * 
     * @param customer مشتری که سفارش را ایجاد می‌کند
     * @return سفارش جدید ایجاد شده
     */
    public Order createOrder(Customer customer) {
        Order order = new Order(customer);
        orders.add(order);
        
        System.out.println("\nNew order created!");
        displayMenu();
        
        boolean continueOrdering = true;
        while (continueOrdering) {
            System.out.print("\nEnter item number (0 to finish): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // مصرف newline
            
            if (choice == 0) {
                continueOrdering = false;
            } else if (choice > 0 && choice <= menu.size()) {
                MenuItem selectedItem = menu.get(choice - 1);
                if (selectedItem.isAvailable()) {
                    System.out.print("Quantity: ");
                    int quantity = scanner.nextInt();
                    scanner.nextLine(); // مصرف newline
                    
                    order.addItem(selectedItem, quantity);
                    System.out.printf("%d x %s added to order.\n", 
                        quantity, selectedItem.getName());
                } else {
                    System.out.println("This item is currently unavailable.");
                }
            } else {
                System.out.println("Invalid selection!");
            }
        }
        
        return order;
    }
    
    /**
     * تولید رسید برای سفارش
     * رسید کامل با تمام جزئیات سفارش تولید و نمایش داده می‌شود
     * 
     * @param order سفارش مورد نظر
     */
    public void generateReceipt(Order order) {
        Receipt receipt = new Receipt(order);
        receipt.printReceipt();
    }
    
    /**
     * نمایش گزارش فروش رستوران
     * آمار کلی فروش شامل تعداد سفارشات، مجموع فروش و میانگین سفارش نمایش داده می‌شود
     */
    public void displaySalesReport() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           " + restaurantName + " Sales Report");
        System.out.println("=".repeat(50));
        
        double totalSales = 0;
        int totalOrders = orders.size();
        
        // محاسبه مجموع فروش
        for (Order order : orders) {
            totalSales += order.calculateTotal();
        }
        
        // نمایش آمار
        System.out.printf("Total Orders: %d\n", totalOrders);
        System.out.printf("Total Sales: $%.2f\n", totalSales);
        System.out.printf("Average Order: $%.2f\n", 
            totalOrders > 0 ? totalSales / totalOrders : 0);
        
        System.out.println("=".repeat(50));
    }
    
    /**
     * نمایش لیست تمام سفارشات
     * اطلاعات کلی تمام سفارشات شامل شماره، مشتری، مجموع و وضعیت نمایش داده می‌شود
     */
    public void displayOrders() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    Orders List");
        System.out.println("=".repeat(60));
        
        for (Order order : orders) {
            System.out.printf("Order #%d - %s - $%.2f - %s\n",
                order.getOrderId(),
                order.getCustomer().getName(),
                order.calculateTotal(),
                order.getStatus());
        }
        
        System.out.println("=".repeat(60));
    }
    
    /**
     * اجرای اپلیکیشن اصلی رستوران
     * منوی اصلی نمایش داده شده و کاربر می‌تواند عملیات مختلف را انجام دهد
     */
    public void runRestaurantApp() {
        System.out.println("Welcome to " + restaurantName + " Management System");
        
        boolean running = true;
        while (running) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("Main Menu:");
            System.out.println("1. Display Menu");
            System.out.println("2. Register New Customer");
            System.out.println("3. Create Order");
            System.out.println("4. Display Orders");
            System.out.println("5. Sales Report");
            System.out.println("6. Exit");
            System.out.println("=".repeat(40));
            
            System.out.print("Your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // مصرف newline
            
            switch (choice) {
                case 1:
                    displayMenu();
                    break;
                case 2:
                    registerCustomer();
                    break;
                case 3:
                    if (customers.isEmpty()) {
                        System.out.println("Please register a customer first!");
                        break;
                    }
                    System.out.println("Select Customer:");
                    for (int i = 0; i < customers.size(); i++) {
                        System.out.printf("%d. %s\n", i + 1, customers.get(i).getName());
                    }
                    System.out.print("Customer number: ");
                    int customerIndex = scanner.nextInt() - 1;
                    scanner.nextLine();
                    
                    if (customerIndex >= 0 && customerIndex < customers.size()) {
                        Order newOrder = createOrder(customers.get(customerIndex));
                        generateReceipt(newOrder);
                    } else {
                        System.out.println("Invalid customer number!");
                    }
                    break;
                case 4:
                    displayOrders();
                    break;
                case 5:
                    displaySalesReport();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using our system!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        
        scanner.close();
    }
    
    // متدهای Getter برای دسترسی به اطلاعات رستوران
    public String getRestaurantName() {
        return restaurantName;
    }
    
    public String getAddress() {
        return address;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public List<MenuItem> getMenu() {
        return menu;
    }
    
    public List<Order> getOrders() {
        return orders;
    }
    
    public List<Customer> getCustomers() {
        return customers;
    }
}