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

    // Shared path: sensorReadings/users/{uuid}
    // Helper method
    private CollectionReference userReadings(String uuid) {
        return db.collection("sensorReadings").document("users").collection(uuid);
    }

    // One reading by document ID (now needs the uuid too)
    public SensorReading getById(String uuid, String id) throws ExecutionException, InterruptedException {
        DocumentSnapshot doc = userReadings(uuid).document(id).get().get();
        return doc.exists() ? doc.toObject(SensorReading.class) : null;
    }

    // Most recent reading for a user
    public SensorReading getLatestForUser(String uuid) throws ExecutionException, InterruptedException {
        QuerySnapshot snap = userReadings(uuid)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .limit(1)
                .get().get();

        return snap.isEmpty() ? null : snap.getDocuments().get(0).toObject(SensorReading.class);
    }

    // All readings for one user, newest first
    public List<SensorReading> getAllForUser(String uuid) throws ExecutionException, InterruptedException {
        QuerySnapshot snap = userReadings(uuid)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .get().get();

        List<SensorReading> readings = new ArrayList<>();
        for (QueryDocumentSnapshot doc : snap.getDocuments()) {
            readings.add(doc.toObject(SensorReading.class));
        }
        return readings;
    }
}
