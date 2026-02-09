package com.rps.veidalabs.dto;

import java.util.List;

public class ThreadResponse {
    private Long id;
    private String name;
    private String question;
    private String answer;
    private List<ResourceResponse> resources;

    public ThreadResponse() {
    }

    public ThreadResponse(Long id, String name, String question, String answer, List<ResourceResponse> resources) {
        this.id = id;
        this.name = name;
        this.question = question;
        this.answer = answer;
        this.resources = resources;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public List<ResourceResponse> getResources() {
        return resources;
    }

    public void setResources(List<ResourceResponse> resources) {
        this.resources = resources;
    }
}
