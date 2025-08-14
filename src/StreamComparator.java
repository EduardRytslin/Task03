import java.util.Comparator;

public class StreamComparator implements Comparator<iStream> {
    @Override
    public int compare(iStream o1, iStream o2) {
        return Integer.compare(o1.getCountGroups(), o2.getCountGroups());
    }
}
