package org.example.minigit.model;

public final class Commit {
    public final String parent;                 // may be "" or null
    public final long timestampEpochSeconds;
    public final String message;
    public final java.util.Map<String, String> entries; // path -> blobHash snapshot

    public Commit(String parent, long ts, String message, java.util.Map<String,String> entries) {};

    public byte[] serialize() {};                  // stable serialization
    public static Commit parse(byte[] data) {};

    // convenience
    public String shortId(String fullHash) {};     // optional helper (or elsewhere)
}
