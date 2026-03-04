package org.example.minigit.storage;

public final class ObjectStore {
    public ObjectStore(java.nio.file.Path objectsDir) {};

    public String put(byte[] data) {};      // returns hash
    public byte[] get(String hash) {};
    public boolean contains(String hash) {};

    // optional: mostly for debugging/tests
    public java.nio.file.Path pathFor(String hash) {};
}
