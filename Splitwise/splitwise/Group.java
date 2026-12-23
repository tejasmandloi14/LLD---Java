package splitwise;

import java.util.*;

public class Group {

    private String id;
    private String name;
    private List<User> members;

    public Group(String id, String name) {
        this.id = id;
        this.name = name;
        this.members = new ArrayList<>();
    }

    public void addMember(User user) {
        members.add(user);
    }

    public List<User> getMembers() {
        return members;
    }

    public String getName() {
        return name;
    }
}