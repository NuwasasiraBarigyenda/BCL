package com.beitu.beitu_backend.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/** Image upload (admin only) and delivery. Files live OUTSIDE the web root and get random names. */
@RestController
public class MediaController {
    private static final long MAX_BYTES = 2L * 1024 * 1024;
    private static final Pattern NAME = Pattern.compile("^[a-f0-9-]{36}\\.(jpg|png|webp)$");
    private static final Set<String> TYPES = Set.of("image/jpeg", "image/png", "image/webp");
    private static final Set<String> EXTS = Set.of("jpg", "jpeg", "png", "webp");

    private final Path dir;

    public MediaController(@Value("${app.upload-dir:./uploads}") String uploadDir) throws IOException {
        dir = Path.of(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(dir);
    }

    @PostMapping("/api/admin/media")
    public Map<String, String> upload(@RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty() || file.getSize() > MAX_BYTES) throw bad("Image must be between 1 byte and 2 MB");
        String original = Optional.ofNullable(file.getOriginalFilename()).orElse("").toLowerCase(Locale.ROOT);
        String ext = original.contains(".") ? original.substring(original.lastIndexOf('.') + 1) : "";
        if (!EXTS.contains(ext) || !TYPES.contains(String.valueOf(file.getContentType()))) throw bad("Only JPG, PNG or WebP images are allowed");

        byte[] data = file.getBytes();
        String real = detect(data);                       // trust the file's real bytes, not its name
        if (real == null) throw bad("File content is not a valid JPG, PNG or WebP image");

        String name = UUID.randomUUID() + "." + real;
        Files.write(dir.resolve(name), data);
        return Map.of("url", "/media/" + name);
    }

    @GetMapping("/api/admin/media")
    public List<String> list() throws IOException {
        try (Stream<Path> s = Files.list(dir)) {
            return s.filter(p -> NAME.matcher(p.getFileName().toString()).matches())
                    .sorted(Comparator.comparingLong((Path p) -> p.toFile().lastModified()).reversed())
                    .map(p -> "/media/" + p.getFileName()).toList();
        }
    }

    @GetMapping("/media/{name}")
    public ResponseEntity<byte[]> serve(@PathVariable String name) throws IOException {
        if (!NAME.matcher(name).matches()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        Path file = dir.resolve(name).normalize();
        if (!file.startsWith(dir) || !Files.isRegularFile(file)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        MediaType type = name.endsWith(".png") ? MediaType.IMAGE_PNG
                : name.endsWith(".webp") ? MediaType.parseMediaType("image/webp") : MediaType.IMAGE_JPEG;
        return ResponseEntity.ok().contentType(type).cacheControl(CacheControl.maxAge(Duration.ofDays(1)).cachePublic())
                .body(Files.readAllBytes(file));
    }

    private static String detect(byte[] b) {
        if (b.length > 12 && (b[0] & 0xFF) == 0xFF && (b[1] & 0xFF) == 0xD8 && (b[2] & 0xFF) == 0xFF) return "jpg";
        if (b.length > 12 && (b[0] & 0xFF) == 0x89 && b[1] == 'P' && b[2] == 'N' && b[3] == 'G') return "png";
        if (b.length > 12 && b[0] == 'R' && b[1] == 'I' && b[2] == 'F' && b[3] == 'F' && b[8] == 'W' && b[9] == 'E' && b[10] == 'B' && b[11] == 'P') return "webp";
        return null;
    }

    private static ResponseStatusException bad(String msg) { return new ResponseStatusException(HttpStatus.BAD_REQUEST, msg); }
}
