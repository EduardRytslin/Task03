import java.util.Collections;
import java.util.List;

public class StreamService implements iStreamService{
    @Override
    public void sortByGroupNum(List<iStream> stream) {
        StreamComparator comparator = new StreamComparator();
        Collections.sort(stream, comparator);
    }
}
