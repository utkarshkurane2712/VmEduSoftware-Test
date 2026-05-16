package com.StudentCourseSystem.Controller;

import com.StudentCourseSystem.DTO.*;
import com.StudentCourseSystem.Entity.*;
import com.StudentCourseSystem.Exception.CustomException;
import com.StudentCourseSystem.Service.StudentCourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api")
@RequiredArgsConstructor
public class StudentCourseSystemController {

    @Autowired
    private StudentCourseService studentCourseService;

    @PostMapping("/student")
    public MessageTO addStudent(@RequestBody StudentRequestDTO studentRequestDTO) throws CustomException {
        return studentCourseService.addStudent(studentRequestDTO);
    }

    @PostMapping("/course")
    public MessageTO addCourse(@RequestBody CourseRequestDTO courseRequestDTO) throws CustomException {
        return studentCourseService.addCourse(courseRequestDTO);
    }

    @PostMapping("/enroll")
    public MessageTO enrollStudent(@RequestBody EnrollmentRequestDTO enrollmentRequestDTO) throws CustomException {
        return studentCourseService.enrollStudent(enrollmentRequestDTO);
    }

    @PostMapping("/assignment")
    public MessageTO addAssignment(@RequestBody AssignmentRequestDTO assignmentRequestDTO) throws CustomException{
            return studentCourseService.addAssignment(assignmentRequestDTO);
    }

    @PostMapping("/submit")
    public MessageTO submitAssignment(@RequestBody AssignmentSubmissionRequestDTO assignmentSubmissionRequestDTO) throws CustomException {
            return studentCourseService.submitAssignment(assignmentSubmissionRequestDTO);
    }
}
