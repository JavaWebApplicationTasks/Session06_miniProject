package com.edupath.model;

public class Course {
    private String id;
    private String name;
    private String level; // Beginner, Intermediate, Advanced
    private double fee;
    private String description;
    private String instructor;
    private String duration;
    private boolean isFull;
    private int studentCount;
    private String startDate;

    public Course() {}

    public Course(String id, String name, String level, double fee, String description, String instructor, String duration, boolean isFull, int studentCount, String startDate) {
        this.id = id; this.name = name; this.level = level; this.fee = fee;
        this.description = description; this.instructor = instructor; this.duration = duration;
        this.isFull = isFull; this.studentCount = studentCount; this.startDate = startDate;
    }

    // Getters and Setters (Tự sinh đầy đủ trong IDE nhé)
    public String getId() { return id; } public void setId(String id) { this.id = id; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getLevel() { return level; } public void setLevel(String level) { this.level = level; }
    public double getFee() { return fee; } public void setFee(double fee) { this.fee = fee; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description = description; }
    public String getInstructor() { return instructor; } public void setInstructor(String instructor) { this.instructor = instructor; }
    public String getDuration() { return duration; } public void setDuration(String duration) { this.duration = duration; }
    public boolean getIsFull() { return isFull; } public void setIsFull(boolean full) { isFull = full; }
    public int getStudentCount() { return studentCount; } public void setStudentCount(int studentCount) { this.studentCount = studentCount; }
    public String getStartDate() { return startDate; } public void setStartDate(String startDate) { this.startDate = startDate; }
}