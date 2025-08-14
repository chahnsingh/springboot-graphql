package springbootgraphql.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.web.bind.annotation.RestController;
import springbootgraphql.controller.response.GenericResponse;
import springbootgraphql.service.StudentService;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @QueryMapping
    public GenericResponse getAllStudents() {
        return studentService.getAllStudents();
    }

    @QueryMapping
    public GenericResponse getStudentById(@Argument Long id) {
        return studentService.getStudentById(id);
    }

    @MutationMapping
    public GenericResponse createStudent(@Argument String name, @Argument String email) {
        return studentService.createStudent(name, email);
    }

    @MutationMapping
    public GenericResponse updateStudent(@Argument Long id,
                                 @Argument String name,
                                 @Argument String email) {
        return studentService.updateStudent(id, name, email);
    }

    @MutationMapping
    public GenericResponse deleteStudent(@Argument Long id) {
        return studentService.deleteStudent(id);
    }
}
