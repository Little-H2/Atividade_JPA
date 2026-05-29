package export;

import java.util.List;

public interface ExportStrategy<T> {
    void export(List<T> data, String filePath);
}