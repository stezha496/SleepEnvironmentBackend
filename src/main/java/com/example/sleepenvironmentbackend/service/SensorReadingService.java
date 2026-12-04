package com.example.sleepenvironmentbackend.service;

import com.example.sleepenvironmentbackend.model.SensorReading;
import com.google.cloud.firestore.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
public class SensorReadingService {

    private static final String COLLECTION = "sensorReadings";
    private final Firestore db;

    public SensorReadingService(Firestore db) {
        this.db = db;
    }

    // One document by its ID
    public SensorReading getById(String id) throws ExecutionException, InterruptedException {
        DocumentSnapshot doc = db.collection(COLLECTION).document(id).get().get();
        return doc.exists() ? doc.toObject(SensorReading.class) : null;
    }

    // Most recent reading for a given uuid
    public SensorReading getLatestForUser(String uuid) throws ExecutionException, InterruptedException {
        QuerySnapshot snap = db.collection(COLLECTION)
                .whereEqualTo("uuid", uuid)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .limit(1)
                .get().get();

        return snap.isEmpty() ? null : snap.getDocuments().get(0).toObject(SensorReading.class);
    }

    // All readings for one user, newest first
    public List<SensorReading> getAllForUser(String uuid) throws ExecutionException, InterruptedException {
        QuerySnapshot snap = db.collection(COLLECTION)
                .whereEqualTo("uuid", uuid)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .get().get();

        List<SensorReading> readings = new ArrayList<>();
        for (QueryDocumentSnapshot doc : snap.getDocuments()) {
            readings.add(doc.toObject(SensorReading.class));
        }
        return readings;
    }
}
