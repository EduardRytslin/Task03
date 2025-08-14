import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StudentGroup implements Iterable<Student>{

    private int groupNum;
    private List<Student> studentList;

    public StudentGroup(int groupNum, List<Student> studentList) {
        this.groupNum = groupNum;
        this.studentList = studentList;
    }

    public StudentGroup(int groupNum) {
        this(groupNum, new ArrayList<>());
    }

    public int getGroupNum() {
        return groupNum;
    }

    public void setGroupNum(int groupNum) {
        this.groupNum = groupNum;
    }

    public List<Student> getStudentList() {
        return studentList;
    }

    public void setStudentList(List<Student> studentList) {
        this.studentList = studentList;
    }

    @Override
    public Iterator<Student> iterator() {
        return new StudentGroupIterator(this);
    }
}
