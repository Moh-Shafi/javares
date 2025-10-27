/**
 * کلاس آیتم منو برای نمایش و مدیریت آیتم‌های منوی رستوران
 * این کلاس شامل اطلاعات کامل هر غذا یا نوشیدنی در منو می‌باشد
 * 
 * ویژگی‌های کلاس:
 * - ذخیره اطلاعات غذا (نام، قیمت، دسته‌بندی، توضیحات)
 * - مدیریت وضعیت موجودی آیتم
 * - متدهای دسترسی و تغییر اطلاعات
 * - نمایش اطلاعات آیتم به صورت فرمت شده
 */
public class MenuItem {
    // اطلاعات اصلی آیتم منو
    private String name;        // نام غذا یا نوشیدنی
    private double price;       // قیمت آیتم به دلار
    private String category;    // دسته‌بندی آیتم (مثل کباب، خورشت، نوشیدنی)
    private String description; // توضیحات کامل آیتم
    
    // وضعیت موجودی آیتم
    private boolean isAvailable; // آیا آیتم در حال حاضر موجود است یا خیر
    
    /**
     * سازنده کلاس آیتم منو
     * اطلاعات اولیه آیتم را تنظیم می‌کند و آن را به صورت موجود تنظیم می‌کند
     * 
     * @param name نام آیتم منو
     * @param price قیمت آیتم
     * @param category دسته‌بندی آیتم
     * @param description توضیحات آیتم
     */
    public MenuItem(String name, double price, String category, String description) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.description = description;
        this.isAvailable = true; // به صورت پیش‌فرض موجود است
    }
    
    // متدهای Getter و Setter برای دسترسی و تغییر اطلاعات
    
    /**
     * دریافت نام آیتم منو
     * @return نام آیتم
     */
    public String getName() {
        return name;
    }
    
    /**
     * تغییر نام آیتم منو
     * @param name نام جدید آیتم
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * دریافت قیمت آیتم منو
     * @return قیمت آیتم
     */
    public double getPrice() {
        return price;
    }
    
    /**
     * تغییر قیمت آیتم منو
     * @param price قیمت جدید آیتم
     */
    public void setPrice(double price) {
        this.price = price;
    }
    
    /**
     * دریافت دسته‌بندی آیتم منو
     * @return دسته‌بندی آیتم
     */
    public String getCategory() {
        return category;
    }
    
    /**
     * تغییر دسته‌بندی آیتم منو
     * @param category دسته‌بندی جدید آیتم
     */
    public void setCategory(String category) {
        this.category = category;
    }
    
    /**
     * دریافت توضیحات آیتم منو
     * @return توضیحات آیتم
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * تغییر توضیحات آیتم منو
     * @param description توضیحات جدید آیتم
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * بررسی وضعیت موجودی آیتم
     * @return true اگر آیتم موجود باشد، false در غیر این صورت
     */
    public boolean isAvailable() {
        return isAvailable;
    }
    
    /**
     * تغییر وضعیت موجودی آیتم
     * @param available وضعیت جدید موجودی
     */
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    /**
     * نمایش اطلاعات آیتم منو به صورت فرمت شده
     * این متد برای نمایش آیتم در لیست منو یا گزارش‌ها استفاده می‌شود
     * 
     * @return رشته فرمت شده شامل نام، قیمت و دسته‌بندی آیتم
     */
    @Override
    public String toString() {
        return String.format("%s - $%.2f (%s)", name, price, category);
    }
}
