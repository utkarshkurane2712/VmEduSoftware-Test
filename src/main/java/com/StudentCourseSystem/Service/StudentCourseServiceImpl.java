package com.StudentCourseSystem.Service;

import com.StudentCourseSystem.DTO.*;
import com.StudentCourseSystem.Entity.*;
import com.StudentCourseSystem.Exception.CustomException;
import com.StudentCourseSystem.Repos.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class StudentCourseServiceImpl implements StudentCourseService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private AssignmentSubmissionRepository assignmentSubmissionRepository;

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Override
    public MessageTO addStudent(StudentRequestDTO studentRequestDTO) throws CustomException {
        try {
            Date date = new Date();
            Student student = new Student();
            student.setName(studentRequestDTO.getName());
            student.setEmail(studentRequestDTO.getEmail());
            student.setDepartment(studentRequestDTO.getDepartment());
            student.setCreatedOn(date);
            studentRepository.save(student);
            return new MessageTO("Student Added Successfully");

        } catch (Exception e) {
            throw new CustomException("Failed to add Student", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @Override
    public MessageTO addCourse(CourseRequestDTO courseRequestDTO) throws CustomException {
        try {
            Date date = new Date();
            Course course = new Course();
            course.setCourseName(courseRequestDTO.getCourseName());
            course.setDuration(courseRequestDTO.getDuration());
            course.setCreatedOn(date);
            courseRepository.save(course);
            return new MessageTO("Course Added Successfully");
        } catch (Exception e) {
            throw new CustomException("Failed to add Course", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public MessageTO enrollStudent(EnrollmentRequestDTO enrollmentRequestDTO) throws CustomException {
        try {
            Date date = new Date();
            Student student = studentRepository.findById(enrollmentRequestDTO.getStudentId())
                    .orElseThrow(() -> new RuntimeException("Student not found"));

            Course course = courseRepository.findById(enrollmentRequestDTO.getCourseId())
                    .orElseThrow(() -> new RuntimeException("Course not found"));

            Enrollment enrollment = new Enrollment();
            enrollment.setStudent(student);
            enrollment.setCourse(course);
            enrollment.setCreatedOn(date);
            enrollmentRepository.save(enrollment);
            return new MessageTO("Enroll Student Successfully");

        } catch (Exception e) {
            throw new CustomException("Failed to Enroll", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public MessageTO addAssignment(AssignmentRequestDTO assignmentRequestDTO) throws CustomException {
        try {
            Course course = courseRepository.findById(assignmentRequestDTO.getCourseId())
                    .orElseThrow(() -> new RuntimeException("Course not found"));

            Assignment assignment = new Assignment();
            assignment.setTitle(assignmentRequestDTO.getTitle());
            assignment.setMaxMarks(assignmentRequestDTO.getMaxMarks());
            assignment.setCourse(course);
            assignmentRepository.save(assignment);
            return new MessageTO("Assignment Added Successfully");

        } catch (Exception e) {
            throw new CustomException("Failed to add Assignment", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public MessageTO submitAssignment(AssignmentSubmissionRequestDTO assignmentSubmissionRequestDTO) throws CustomException {
        try {
            Date date = new Date();
            Assignment assignment = assignmentRepository.findById(assignmentSubmissionRequestDTO.getAssignmentId())
                    .orElseThrow(() -> new RuntimeException("Assignment not found"));

            Student student = studentRepository.findById(assignmentSubmissionRequestDTO.getStudentId())
                    .orElseThrow(() -> new RuntimeException("Student not found"));

            AssignmentSubmission submission = new AssignmentSubmission();
            submission.setAssignment(assignment);
            submission.setStudent(student);
            submission.setMarks(assignmentSubmissionRequestDTO.getMarks());
            submission.setSubmittedAt(date);
            assignmentSubmissionRepository.save(submission);
            return new MessageTO("Assignment Submitted Successfully");

        } catch (Exception e) {
            throw new CustomException("Failed to add Assignment Submission", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
