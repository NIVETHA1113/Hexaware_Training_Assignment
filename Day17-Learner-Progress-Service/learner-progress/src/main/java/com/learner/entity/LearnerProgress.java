package com.learner.entity;

// Java automatically generates the constructor, 
// accessor methods, toString(), equals() and hashCode()
public record LearnerProgress(
    int learnerId,
    String name,
    String course,
    int progress
) {}