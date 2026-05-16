package com.StudentCourseSystem.Service;

import com.StudentCourseSystem.DTO.*;
import com.StudentCourseSystem.Entity.*;
import com.StudentCourseSystem.Exception.CustomException;

public interface StudentCourseService {

    MessageTO addStudent(StudentRequestDTO studentRequestDTO) throws CustomException;

    MessageTO addCourse(CourseRequestDTO courseRequestDTO) throws CustomException;

    MessageTO enrollStudent(EnrollmentRequestDTO enrollmentRequestDTO) throws CustomException;

    MessageTO addAssignment(AssignmentRequestDTO assignmentRequestDTO) throws CustomException;

    MessageTO submitAssignment(AssignmentSubmissionRequestDTO assignmentSubmissionRequestDTO) throws CustomException;
}
