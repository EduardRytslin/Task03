import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.logging.Logger;

public class Controller {

    private final StreamService streamService = new StreamService();
    private final StudentGroupService studentGroupService = new StudentGroupService();
    private int lastGroupNum = 0;

    public Stream newStream(String name, int countGroups, int minStudentCount, int maxStudentCount) {
        Stream stream = new Stream(name);
        Random random = new Random();
        for (int i = 0; i < countGroups; i++) {
            stream.addGroup(newGroup(random.nextInt(minStudentCount, maxStudentCount)));
        }
        return stream;
    }

    public void showGroupList(Stream stream) {
        Logger logger = Logger.getAnonymousLogger();
        for (var g : stream) {
            logger.info(g.toString());
        }
    }

    public void sortListStream(List<iStream> list) {
        streamService.sortByGroupNum(list);
    }

    public StudentGroup newGroup(int studNum) {
        String rnd = UUID.randomUUID().toString();
        List<Student> group = new ArrayList<>();

        for (int i = 1; i < studNum; i++) {
            group.add(new Student((long)i, rnd, rnd, rnd));
        }

        lastGroupNum++;

        return new StudentGroup(lastGroupNum, group);
    }

    public void removeStudentByFIO(String firstName, String lastName, String middleName) {
        studentGroupService.removeStudentFIO(firstName, lastName, middleName);
    }

    public List<Student> getSortedStudentList() {
        return studentGroupService.getSortedStudentList();
    }

    public List<Student> getSortedStudentByFIO() {
        return studentGroupService.getSortedStudentByFIO();
    }
}