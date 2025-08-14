package springbootgraphql.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springbootgraphql.controller.response.GenericResponse;
import springbootgraphql.entity.Student;
import springbootgraphql.repository.StudentRepository;
import springbootgraphql.service.StudentService;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository repo;

    @Override
    public GenericResponse getAllStudents() {
        List<Student> students = repo.findAll();
        if (students.isEmpty()) {
            return new GenericResponse(false, "No students found", students);
        }
        return new GenericResponse(true, "Students retrieved successfully", students);
    }

    @Override
    public GenericResponse getStudentById(Long id) {
        return repo.findById(id)
                .map(student -> new GenericResponse(true, "Student found", student))
                .orElse(new GenericResponse(false, "Student not found", null));
    }

    @Override
    public GenericResponse createStudent(String name, String email) {
        if (name == null || email == null) {
            return new GenericResponse(false, "Name or email is missing", null);
        }
        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        Student saved = repo.save(student);
        return new GenericResponse(true, "Student created successfully", saved);
    }

    @Override
    public GenericResponse updateStudent(Long id, String name, String email) {
        return repo.findById(id).map(s -> {
            if (name != null) s.setName(name);
            if (email != null) s.setEmail(email);
            Student updated = repo.save(s);
            return new GenericResponse(true, "Student updated successfully", updated);
        }).orElse(new GenericResponse(false, "Student not found", null));
    }

    @Override
    public GenericResponse deleteStudent(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return new GenericResponse(true, "Student deleted successfully",null);
        }
        return new GenericResponse(false, "Student not found with id: " + id,null);
    }
}
