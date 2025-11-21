package Storage;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import model.Student;

public class FileStorage {
    private final String filename;

    public FileStorage(String filename) {
        this.filename = filename;
    }

    public List<Student> load() {
        List<Student> list = new ArrayList();
        File f = new File(this.filename);
        if (!f.exists()) {
            return list;
        } else {
            try {
                BufferedReader br = new BufferedReader(new FileReader(f));

                String line;
                try {
                    while((line = br.readLine()) != null) {
                        Student s = Student.fromCSV(line);
                        if (s != null) {
                            list.add(s);
                        }
                    }
                } catch (Throwable var7) {
                    try {
                        br.close();
                    } catch (Throwable var6) {
                        var7.addSuppressed(var6);
                    }

                    throw var7;
                }

                br.close();
            } catch (IOException var8) {
                System.err.println("Failed to load students: " + var8.getMessage());
            }

            return list;
        }
    }

    public void save(List<Student> students) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(this.filename));

            try {
                Iterator var3 = students.iterator();

                while(var3.hasNext()) {
                    Student s = (Student)var3.next();
                    bw.write(s.toCSV());
                    bw.newLine();
                }
            } catch (Throwable var6) {
                try {
                    bw.close();
                } catch (Throwable var5) {
                    var6.addSuppressed(var5);
                }

                throw var6;
            }

            bw.close();
        } catch (IOException var7) {
            System.err.println("Failed to save students: " + var7.getMessage());
        }

    }
}

