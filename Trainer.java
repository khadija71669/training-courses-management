
package training;

/**
 * يمثل المدرب في النظام
 */
public class Trainer {
    private String name;
    private int id;

    public Trainer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "مدرب: " + name + " | ID: " + id;
    }
}
