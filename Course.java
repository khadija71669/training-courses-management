
package training;

public class Course extends Record {
    private double fee;
    private Trainer trainer;

    // Constructor
    public Course(int id, String name, double fee, Trainer trainer) {
        super(id, name); // يرسل id و name للفئة الأب Record
        this.fee = fee;
        this.trainer = trainer;
    }

    // دوال للحصول على المعلومات
    public double getFee() {
        return fee;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    // يعرض تفاصيل الدورة بالكامل
    @Override
    public String getDetails() {
        return "دورة: " + getName() + " | ID: " + getId() +
               " | رسوم: " + fee + " | " + trainer.toString();
    }
}