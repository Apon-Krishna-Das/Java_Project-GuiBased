package entities;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileIO {

    private File file;
    private FileWriter fileWriter;

    public void saveCustomerInfo(String text) throws IOException {

        file = new File("/Users/apon/JavaProjectGui/Data/Customer_Info.txt");

        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }

        LocalDateTime date = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm a, dd/MM/yyyy");
        String timeAndDate = date.format(format);

        fileWriter = new FileWriter(file, true);
        fileWriter.write("Date and time: " + timeAndDate);
        fileWriter.write("\n");
        fileWriter.write(text);
        fileWriter.write("\n-------------------------\n");
        fileWriter.flush();
        fileWriter.close();
    }

    public void saveProductInfo(String text) throws IOException {

        file = new File("/Users/apon/JavaProjectGui/Data/Product_Info.txt");

        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }

        LocalDateTime date = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm a, dd/MM/yyyy");
        String timeAndDate = date.format(format);

        fileWriter = new FileWriter(file, true);
        fileWriter.write("Date and time: " + timeAndDate);
        fileWriter.write("\n");
        fileWriter.write(text);
        fileWriter.write("\n-------------------------\n");
        fileWriter.flush();
        fileWriter.close();
    }
}
