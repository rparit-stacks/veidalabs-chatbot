package com.rps.veidalabs.dto;

public class ResourceResponse {
    private Long id;
    private String title;
    private String url;
    private String type;

    public ResourceResponse() {
    }

    public ResourceResponse(Long id, String title, String url, String type) {
        this.id = id;
        this.title = title;
        this.url = url;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
