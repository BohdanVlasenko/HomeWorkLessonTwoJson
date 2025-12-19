//Написать код по аналогии с уроком для работы с JSON:
//1) [ { "name": "1.txt", "size": 1234, "type": "txt" },
// { "name": "2.png", "size": 456, "type": "png" }, ... ]
//2) { "count": 2, "files": [ { "name": "1.txt", "size": 1234, "type": "txt" },
// { "name": "2.png", "size": 456, "type": "png" } ] } -
// с функцией сравнения count с фактическим количеством файлов в массиве.
package org.example;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Arrays;
public class App {
    static final String JSON = """
        [{ "name": "1.txt", "size": 1234, "type": "txt" },
        { "name": "2.png", "size": 456, "type": "png" }]
    """;
    public static void main( String[] args )
    {
        Gson gson = new GsonBuilder().create();
        FileInfo[] files = gson.fromJson(JSON, FileInfo[].class);
        System.out.println(Arrays.toString(files));
        String json = gson.toJson(new FileList(files));
        System.out.println(json);
    }
}
class FileList {
    int count;
    FileInfo[] files;
    public FileList(FileInfo[] files) {
        this.files = files;
        this.count = files.length;
    }
}
class FileInfo {
    String name;
    int size;
    String type;
    @Override
    public String toString() {
        return "File{" +
                "name='" + name + '\'' +
                ", size=" + size +
                ", type='" + type + '\'' +
                '}';
    }
}