package export;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class CsvExportStrategy<T> implements ExportStrategy<T> {
    @Override
    public void export(List<T> data, String filePath) {
        if (data == null || data.isEmpty()) {
            System.out.println("Nenhum dado para exportar em CSV.");
            return;
        }

        Class<?> clazz = data.get(0).getClass();
        Field[] fields = clazz.getDeclaredFields();
        List<String> headers = new ArrayList<>();
        
        for (Field field : fields) {
            headers.add(field.getName());
        }

        try (FileWriter writer = new FileWriter(filePath);
             CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT.builder()
                     .setHeader(headers.toArray(new String[0]))
                     .build())) {

            for (T item : data) {
                List<Object> values = new ArrayList<>();
                for (Field field : fields) {
                    field.setAccessible(true);
                    try {
                        values.add(field.get(item));
                    } catch (IllegalAccessException e) {
                        values.add("N/A");
                    }
                }
                csvPrinter.printRecord(values);
            }
            System.out.println("Arquivo CSV gerado com sucesso: " + filePath);
        } catch (IOException e) {
            System.err.println("Erro ao exportar CSV: " + e.getMessage());
        }
    }
}