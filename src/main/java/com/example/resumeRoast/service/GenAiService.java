package com.example.resumeRoast.service;

import com.example.resumeRoast.model.Roast;
import com.example.resumeRoast.repository.Repository;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GenAiService {
    @Autowired
    private Repository repository;

    private final Client client;

    public GenAiService(Client client) {
        this.client = client;
    }

    public String explainAI( String resumeText, String jobDes) {
        GenerateContentResponse resp = client.models.generateContent(
                "gemini-2.5-flash",
                "As per Job DesCription tell the User area need to improve Given :-"+resumeText + "with the Job Description this "+ jobDes,
                null);
        System.out.println(resp.text());
        Roast roast= new Roast();
        roast.setAiResponse(resp.text());
        roast.setJobDesc(jobDes);
        roast.setResumeText(resumeText);
        repository.save(roast);
        return resp.text();
    }
    public String  getAtsScore(String resumeText, String jobDes)
    {
        GenerateContentResponse resp = client.models.generateContent(
                "gemini-2.5-flash",
                "return the ATS score for this resume only return integer out of 100 according to the resume standard"+ resumeText +" this is a job des"+jobDes,

                null);
        System.out.println(resp.text());

        return resp.text();
    }
}
