package com.sgm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchResultDTO {
    private Long matchedStudentId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String major;
    private Integer commonCourses;
    private Integer overlapHours;
}
