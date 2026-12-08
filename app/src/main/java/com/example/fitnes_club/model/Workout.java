package com.example.fitnes_club.model;

public class Workout {
    public String title;
    public String level;
    public int minutes;
    public int kcal;
    public int img;

    public Workout(String title, int minutes, int kcal, int img, String level) {
        this.title = title;
        this.minutes = minutes;
        this.kcal = kcal;
        this.img = img;
        this.level = level;
    }
}