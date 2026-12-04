package com.example.sleepenvironmentbackend.model;

import com.google.cloud.firestore.annotation.DocumentId;
import java.util.Date;

public class SensorReading {
    @DocumentId
    private String id;          // filled with the document ID automatically
    private String uuid;
    private double temperature;
    private double humidity;
    private long light;         // Firestore integers map to long
    private long sound;
    private Date timestamp;

    public SensorReading() {}   // required by Firestore's toObject()

    // getters and setters for every field
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }
    public double getHumidity() { return humidity; }
    public void setHumidity(double humidity) { this.humidity = humidity; }
    public long getLight() { return light; }
    public void setLight(long light) { this.light = light; }
    public long getSound() { return sound; }
    public void setSound(long sound) { this.sound = sound; }
    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }
}