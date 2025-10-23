package com.example.resumeRoast.controller;

import com.example.resumeRoast.exception.ResourceNotFoundException;
import com.example.resumeRoast.model.Roast;
import com.example.resumeRoast.service.GenAiService;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@RestController
@RequestMapping("/api/v1")
public class RoastController {
    @Autowired
    private GenAiService genAiService;
    private final Tika tika = new Tika();
    @PostMapping("/roast")
    ResponseEntity<String> getRoast(@RequestParam("file")MultipartFile file, @RequestParam("jobDes") String jobDes)
    {
        //
        try {
            // Tika can read directly from InputStream
            String text = tika.parseToString(file.getInputStream());
            // Generate Roast
            // External API to GPT having documnent data and Job De

          String aiRes=  genAiService.explainAI(text, jobDes);
            // save the response to db
            // return response

            return ResponseEntity.ok(aiRes);

        } catch (IOException | TikaException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to read document: " + e.getMessage());
        }
    }


    @GetMapping("/ats")
    ResponseEntity<String> getAtsScore(@RequestParam("file")MultipartFile file, @RequestParam("jobDes") String jobDes){
        try {
            // Tika can read directly from InputStream
            String text = tika.parseToString(file.getInputStream());
            // Generate Roast
            // External API to GPT having documnent data and Job De
            String aiRes=  genAiService.getAtsScore(text, jobDes);
            // save the response to db
            // return response
            getRanking(jobDes);
            return ResponseEntity.ok(aiRes);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return (ResponseEntity<String>) ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR);

    }

    Integer getRanking(String JobId)
    {

            throw new ResourceNotFoundException("User with  not found");

    }
}
