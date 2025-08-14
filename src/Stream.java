import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Stream implements Iterable<StudentGroup> {

    private String name;
    private List<StudentGroup> groups;

    public Stream(String name, List<StudentGroup> groups) {
        this.name = name;
        this.groups = groups;
    }

    public Stream(String name) {
        this(name, new ArrayList<StudentGroup>());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<StudentGroup> getGroups() {
        return this.groups;
    }

    public void addGroup(StudentGroup group) {
        this.groups.add(group);
    }

    public int getCountGroups() {
        return this.groups.size();
    }

    public StudentGroup getGroup(int num) {
        if (num < 0 || num >= this.groups.size()) {
            System.err.println("Такой группы не существует");
            return null;
        } else {
            return this.groups.get(num);
        }
    }

    @Override
    public String toString() {
        return "Поток {" + name + '\'' +
                ", групп — " + groups +
                '}';
    }

    @Override
    public Iterator<StudentGroup> iterator() {
        Iterator<StudentGroup> groupIterator = new Iterator<StudentGroup>() {
            private int num = 0;

            @Override
            public boolean hasNext() {
                return num < groups.size() - 1;
            }

            @Override
            public StudentGroup next() {
                if (!hasNext()) {
                    return null;
                }
                return groups.get(num++);
            }

            @Override
            public void remove() {
                if (0 <= num && num < groups.size()) {
                    groups.remove(num);
                }
            }
        };
        return groupIterator;
    }
}
