/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tvseriesgmanager;

/**
 * Represents a TV series with basic details:
 * - Unique ID
 * - Name
 * - Age restriction
 * - Number of episodes
 */
public class SeriesModel {
    public String SeriesId;
    public String SeriesName;
    public int SeriesAge;
    public int SeriesNumberOfEpisodes;

    /**
     * Constructor to initialize a new SeriesModel
     * with its ID, name, age restriction, and number of episodes.
     */
    public SeriesModel(String id, String name, int age, int episodes) {
        this.SeriesId = id;
        this.SeriesName = name;
        this.SeriesAge = age;
        this.SeriesNumberOfEpisodes = episodes;
    }

    /**
     * Returns a formatted string containing all the details
     * of the series (ID, name, age restriction, and episodes).
     */
    @Override
    public String toString() {
        return "Series ID: " + SeriesId +
                "\nSeries Name: " + SeriesName +
                "\nAge Restriction: " + SeriesAge +
                "\nNumber of Episodes: " + SeriesNumberOfEpisodes;
    }
}

