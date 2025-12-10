package com.cityu.hk.sard.model.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReviewVO {
    private String title;

    private String thesisId;

    private String studentName;

    private String teacherName;

    private String status;
}
