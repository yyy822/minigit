package org.example.minigit.core;

import java.nio.file.Path
public final class Repository {

    public Repository(java.nio.file.Path workDir) {};

    // Paths / layout
    public java.nio.file.Path workDir() {};
    public java.nio.file.Path repoDir() {};
    public java.nio.file.Path objectsDir() {};
    public java.nio.file.Path refsDir() {};
    public java.nio.file.Path headPath() {};
    public java.nio.file.Path indexPath() {};
    public java.nio.file.Path masterRefPath() {};

    // Repo existence checks
    public boolean isInitialized() {};
    public void requireInitializ    ed() {};

    // Safe path handling
    public java.nio.file.Path resolveWorkPath(String userPath) {};
    public String toRepoRelativePath(java.nio.file.Path absWorkPath) {};
    public void requireRegularFile(java.nio.file.Path absWorkPath) {};

    // Init helper (low-level)
    public void createEmptyRepoLayout() {};

    // Refs / HEAD
    public String readHeadRefName() {};
    public String readRef(String refName) {};
    public void writeRef(String refName, String commitId) {};
    public String readMasterCommitId() {};
    public void writeMasterCommitId(String commitId) {};

    // Access to stores
    public com.example.minigit.storage.ObjectStore objectStore() {};
    public com.example.minigit.index.IndexStore indexStore() {};
}
