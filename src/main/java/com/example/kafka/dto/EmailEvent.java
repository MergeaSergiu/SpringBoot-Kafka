package com.example.kafka.dto;

public class EmailEvent{

    private String eventId;
    private String to;
    private String subject;
    private String body;

    public EmailEvent(String eventId, String to, String subject, String body){
        this.eventId = eventId;
        this.to = to;
        this.subject = subject;
        this.body = body;
    }

    public  EmailEvent(){}


    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }
}
