package com.example.gemini.gemini.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "generated_code")
public class GeneratedCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")   // <-- updated
    private String prompt;
    

    @Column(columnDefinition = "TEXT")
    private String code;

    private String type; // html, css, js

    public GeneratedCode() {}

    public GeneratedCode(String prompt, String code, String type) {
        this.prompt = prompt;
        this.code = code;
        this.type = type;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public String getPrompt() { return prompt; }
    public String getCode() { return code; }
    public String getType() { return type; }
    public void setId(Long id) { this.id = id; }
    public void setPrompt(String prompt) { this.prompt = prompt; }
    public void setCode(String code) { this.code = code; }
    public void setType(String type) { this.type = type; }
}