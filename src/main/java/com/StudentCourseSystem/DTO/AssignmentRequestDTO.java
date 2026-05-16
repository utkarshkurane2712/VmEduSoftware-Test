package com.StudentCourseSystem.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AssignmentRequestDTO {

    private String title;
    private double maxMarks ;
    private Long courseId;
}
