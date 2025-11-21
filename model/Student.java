package model;
public class Student {
    private String id;
    private String name;
    private int age;
    private String email;

    public Student(String id, String name, int age, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String toString() {
        return String.format("%s | %s | %d | %s", this.id, this.name, this.age, this.email);
    }

    public String toCSV() {
        return String.format("%s,%s,%d,%s", escape(this.id), escape(this.name), this.age, escape(this.email));
    }

    public static Student fromCSV(String csvLine) {
        String[] parts = csvLine.split(",", -1);
        if (parts.length < 4) {
            return null;
        } else {
            String id = unescape(parts[0]);
            String name = unescape(parts[1]);
            int age = 0;

            try {
                age = Integer.parseInt(parts[2]);
            } catch (Exception var6) {
            }

            String email = unescape(parts[3]);
            return new Student(id, name, age, email);
        }
    }

    private static String escape(String s) {
        return s == null ? "" : s.replace("\\", "\\\\").replace(",", "\\,").replace("\n", "\\n");
    }

    private static String unescape(String s) {
        return s == null ? "" : s.replace("\\,", ",").replace("\\n", "\n").replace("\\\\", "\\");
    }
}

