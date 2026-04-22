package com.example.portofolio;

public class Project {
    private String title;
    private String technology;
    private int year; // Ubah dari int menjadi String

    // Untuk menginput tahun dan membuat ringkasannya
    public Project(String title, String technology, int year) {
        this.title = title;
        this.technology = technology;
        this.year = year;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTechnology() { return technology; }
    public void setTechnology(String technology) { this.technology = technology; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }


    public String getProjectSummary() {
        return "Berperan di " + this.technology + " untuk kegiatan " + this.title + " pada periode " + this.year + ".";
    }
}