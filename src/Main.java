/**
 * کلاس اصلی برنامه مدیریت رستوران
 * این کلاس نقطه ورود اصلی اپلیکیشن است و رابط گرافیکی تمیز را اجرا می‌کند
 * 
 * ویژگی‌های برنامه:
 * - رابط گرافیکی تمیز و هماهنگ با رنگ‌بندی حرفه‌ای
 * - مدیریت کامل منو، سفارشات، مشتریان و رسیدها
 * - طراحی مینیمال و کاربرپسند
 * - سازگار با تمام نسخه‌های Java
 * 
 * نحوه اجرا:
 * 1. فایل Main.java را اجرا کنید
 * 2. رابط گرافیکی تمیز باز خواهد شد
 * 3. از منوی اصلی برای دسترسی به بخش‌های مختلف استفاده کنید
 */
public class Main {
    /**
     * متد اصلی برنامه
     * رابط گرافیکی تمیز رستوران را اجرا می‌کند
     * 
     * @param args آرگومان‌های خط فرمان (استفاده نمی‌شود)
     */
    public static void main(String[] args) {
        // اجرای رابط گرافیکی مدرن رستوران با دیزاین Glassmorphism
        // برای استفاده از دیزاین قدیمی، CleanRestaurantGUI.main(args) را فراخوانی کنید
        javax.swing.SwingUtilities.invokeLater(() -> {
            try {
                // تنظیم Look and Feel مدرن
                javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new CleanRestaurantGUI().setVisible(true);
        });
    }
}
