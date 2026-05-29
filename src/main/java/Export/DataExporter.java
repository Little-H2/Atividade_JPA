package export;

import java.util.List;

public class DataExporter<T> {
    private ExportStrategy<T> strategy;

    public DataExporter(ExportStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(ExportStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public void exportData(List<T> data, String filePath) {
        if (strategy == null) {
            throw new IllegalStateException("Estratégia de exportação não definida!");
        }
        strategy.export(data, filePath);
    }
}