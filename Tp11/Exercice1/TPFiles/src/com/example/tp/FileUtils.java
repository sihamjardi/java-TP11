package com.example.tp;

import java.io.IOException;
import java.nio.file.*;

public class FileUtils {
    public static void deleteFile(String path) throws IOException {
        Files.deleteIfExists(Paths.get(path));
    }

    public static boolean exists(String path) {
        return Files.exists(Paths.get(path));
    }
}
