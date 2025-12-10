package com.cityu.hk.sard.dao;

import com.cityu.hk.sard.model.po.ReviewPO;
import com.cityu.hk.sard.model.vo.ReviewConclusionVO;
import com.cityu.hk.sard.model.vo.ReviewMessageVO;
import com.cityu.hk.sard.model.vo.ReviewRuleVO;
import com.cityu.hk.sard.model.vo.ReviewVO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Mapper
public interface ReviewDao {
    List<ReviewVO> getThesisByReviewerId(String teacherId);
    ReviewMessageVO getReviewMessageByThesisId(String thesisId);

    ReviewPO getReviewByThesisId(String thesisId);

    List<ReviewRuleVO> getRules();

    void insertRule(ReviewRuleVO ruleVO);
    void resetRule();

    void updateReview(ReviewPO reviewPO);

    List<ReviewConclusionVO> getReviewConclusion(String teacherId);

    void deleteReviewByThesisId(String thesisId);

    void insertReview(ReviewPO reviewPO);
}
