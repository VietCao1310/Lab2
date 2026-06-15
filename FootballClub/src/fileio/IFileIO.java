package fileio;

import java.util.List;

public interface IFileIO<T> {
    List<T> load();
    void save(List<T> list);
}
