package springbootgraphql.service;

import springbootgraphql.controller.response.GenericResponse;

public interface StudentService {
     GenericResponse getAllStudents();

    GenericResponse getStudentById(Long id);

    GenericResponse createStudent(String name, String email);

    GenericResponse updateStudent(Long id,
                          String name,
                          String email);

    GenericResponse deleteStudent(Long id);

}
