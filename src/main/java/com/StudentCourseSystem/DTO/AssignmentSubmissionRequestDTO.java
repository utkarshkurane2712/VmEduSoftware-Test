package com.StudentCourseSystem.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentSubmissionRequestDTO {

    private Long assignmentId;
    private Long studentId;
    private double marks;
}
