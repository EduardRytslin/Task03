import java.util.List;

public interface iStream {

    List<StudentGroup> getGroups();

    void addGroup(StudentGroup group);
    int getCountGroups();
    StudentGroup getGroup(int num);

    String getName();
    void setName(String name);
}
