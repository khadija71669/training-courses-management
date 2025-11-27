
package training;

import java.util.ArrayList;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        // نعمل سكانر عشان ناخذ مدخلات من المستخدم
        Scanner input = new Scanner(System.in);

        // هنا بنخزن أسماء الدورات
        ArrayList<String> courses = new ArrayList<>();

        // هنا بنخزن أسماء المدربين
        ArrayList<String> trainers = new ArrayList<>();

        // نضيف مدربين جاهزين
        trainers.add("أحمد");
        trainers.add("ليلى");

        // نبدأ حلقة مستمرة عشان المستخدم يختار العملية اللي يبغاها
        while (true) {
            System.out.println("\n_______________ إدارة الدورات التدريبية ______________");
            System.out.println("1. إضافة دورة"); // خيار إضافة دورة
            System.out.println("2. عرض كل الدورات"); // خيار عرض الدورات
            System.out.println("3. تعديل دورة"); // خيار تعديل اسم دورة
            System.out.println("4. حذف دورة"); // خيار حذف دورة
            System.out.println("5. خروج"); // خيار للخروج من البرنامج
            System.out.print("اختر رقم العملية: ");

            int choice = input.nextInt(); // ناخذ رقم العملية
            input.nextLine(); // ننظف الإدخال بعد الرقم

            if (choice == 1) {
                // إضافة دورة جديدة
                System.out.print("أدخل اسم الدورة: ");
                String name = input.nextLine();
                System.out.println("اختر مدرب: 1. أحمد  2. ليلى");
                int t = input.nextInt() - 1; // نختار رقم المدرب
                input.nextLine();

                if (t >= 0 && t < trainers.size()) {
                    // نضيف الدورة مع اسم المدرب
                    courses.add(name + " | مدرب: " + trainers.get(t));
                    System.out.println("تمت إضافة الدورة بنجاح");
                } else {
                    System.out.println("اختيار مدرب غير صحيح");
                }

            } else if (choice == 2) {
                // عرض كل الدورات
                System.out.println("\nقائمة الدورات");
                for (int i = 0; i < courses.size(); i++) {
                    System.out.println((i + 1) + ". " + courses.get(i));
                }

            } else if (choice == 3) {
                // تعديل اسم دورة موجودة
                System.out.print("أدخل رقم الدورة لتعديلها: ");
                int idx = input.nextInt() - 1;
                input.nextLine();
                if (idx >= 0 && idx < courses.size()) {
                    System.out.print("أدخل الاسم الجديد: ");
                    String newName = input.nextLine();
                    String old = courses.get(idx);
                    String trainerPart = old.substring(old.indexOf("|")); // نحافظ على اسم المدرب
                    courses.set(idx, newName + " " + trainerPart);
                    System.out.println("تم التعديل بنجاح");
                } else {
                    System.out.println("رقم غير صحيح");
                }

            } else if (choice == 4) {
                // حذف دورة
                System.out.print("أدخل رقم الدورة لحذفها: ");
                int idx = input.nextInt() - 1;
                input.nextLine();
                if (idx >= 0 && idx < courses.size()) {
                    courses.remove(idx);
                    System.out.println("تم الحذف بنجاح");
                } else {
                    System.out.println("رقم غير صحيح");
                }

            } else if (choice == 5) {
                // الخروج من البرنامج
                System.out.println("تم إنهاء البرنامج، شكرًا لاستخدامك النظام");
                break;

            } else {
                // لو المستخدم كتب رقم غير موجود
                System.out.println("خيار غير موجود");
            }
        }

        input.close(); // نقفل السكنر بعد ما نخلص
    }
}