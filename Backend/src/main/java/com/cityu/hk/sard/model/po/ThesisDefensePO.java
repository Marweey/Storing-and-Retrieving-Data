package com.cityu.hk.sard.model.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ThesisDefensePO {
    private int defenseId = 0;

    private int thesisId  = 0;

    private String secretary  = "";

    private String teacher1  = ""; // 默认为答辩会主席

    private String teacher2  = "";

    private String teacher3  = "";

    private String conclusion  = ""; // 答辩结论（通过、暂缓通过、不通过）

    private String resolution  = ""; // 答辩决议（正式、暂缓）

    private String defenseRemarks  = ""; // 答辩附言

    private String defenseUrl  = ""; // 答辩附件url

    private String resolutionUrl  = ""; // 决议附件url

    private String place  = ""; // 答辩地点

    private Date date ; // 答辩时间

    private String review  = ""; // 答辩三个一评价


}
