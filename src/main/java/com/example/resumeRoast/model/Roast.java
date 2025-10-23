package com.example.resumeRoast.model;

import jakarta.persistence.*;

@Entity
@Table(name="roast")
public class Roast {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String resumeText;
    String jobDesc;
    String aiResponse;
    int atsScore;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getResumeText() {
        return resumeText;
    }

    public void setResumeText(String resumeText) {
        this.resumeText = resumeText;
    }

    public String getJobDesc() {
        return jobDesc;
    }

    public void setJobDesc(String jobDesc) {
        this.jobDesc = jobDesc;
    }

    public String getAiResponse() {
        return aiResponse;
    }

    public void setAiResponse(String aiResponse) {
        this.aiResponse = aiResponse;
    }

    public int getAtsScore() {
        return atsScore;
    }

    public void setAtsScore(int atsScore) {
        this.atsScore = atsScore;
    }
}
