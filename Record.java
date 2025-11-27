
package training;

public abstract class Record {
    private int id;
    private String name;

    public Record(int id, String name) {
        this.id = id;
        this.name = name;
    }
                         /* ترجع قيمة*/
    public int getId() {
        return id;
    }
 /* ترجع قيمة*/
    public String getName() {
        return name;
    }

    // كل سجل يطبق هذه الطريقة ليعطي تفاصيله
    public abstract String getDetails();
}