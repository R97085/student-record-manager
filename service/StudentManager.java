package service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import model.Student;
import Storage.FileStorage;

public class StudentManager {
    private final List<Student> students;
    private final FileStorage Storage;

    public StudentManager(FileStorage storage) {
        this.Storage = storage;
        this.students = new ArrayList(storage.load());
    }

    public List<Student> listAll() {
        return new ArrayList(this.students);
    }

    public boolean addStudent(Student s) {
        if (this.findById(s.getId()).isPresent()) {
            return false;
        } else {
            this.students.add(s);
            this.Storage.save(this.students);
            return true;
        }
    }

    public boolean updateStudent(String id, String name, Integer age, String email) {
        Optional<Student> opt = this.findById(id);
        if (!opt.isPresent()) {
            return false;
        } else {
            Student s = (Student)opt.get();
            if (name != null) {
                s.setName(name);
            }

            if (age != null) {
                s.setAge(age);
            }

            if (email != null) {
                s.setEmail(email);
            }

            this.Storage.save(this.students);
            return true;
        }
    }

    public boolean deleteStudent(String id) {
        Optional<Student> opt = this.findById(id);
        if (!opt.isPresent()) {
            return false;
        } else {
            this.students.remove(opt.get());
            this.Storage.save(this.students);
            return true;
        }
    }

    public Optional<Student> findById(String id) {
        return this.students.stream().filter((s) -> {
            return s.getId().equals(id);
        }).findFirst();
    }

    public List<Student> searchByName(String query) {
        String q = query.toLowerCase();
        return (List)this.students.stream().filter((s) -> {
            return s.getName().toLowerCase().contains(q);
        }).collect(Collectors.toList());
    }
}

