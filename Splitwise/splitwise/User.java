package splitwise;
public class User {
    private String id;
    private String name;
    public User(String userId,String name){
        this.id=userId;
        this.name=name;
    }
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
