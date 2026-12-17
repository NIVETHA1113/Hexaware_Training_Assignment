package com.learner.entity;

public class Learner {

    private int learnerId;
    private String name;
    private String course;
    private int progress;

    public Learner(int learnerId, String name, String course, int progress) {
        this.learnerId = learnerId;
        this.name = name;
        this.course = course;
        this.progress = progress;
    }

    public int getLearnerId() {
        return learnerId;
    }

    public void setLearnerId(int learnerId) {
        this.learnerId = learnerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    @Override
    public String toString() {
        return learnerId + " | " + name + " | " 
               + course + " | " + progress + "%";
    }
}