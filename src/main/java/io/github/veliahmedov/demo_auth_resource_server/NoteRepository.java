package io.github.veliahmedov.demo_auth_resource_server;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class NoteRepository {
    private final Map<String, List<NoteDto>> OwnersNote = new ConcurrentHashMap<>();

    List<NoteDto> findByOwner(String owner) {
        return OwnersNote.getOrDefault(owner, List.of());
    }

    List<NoteDto> findAll() {
        return OwnersNote.values().stream().flatMap(List::stream).toList();
    }

    NoteDto save(String owner, String text) {
        NoteDto note = new NoteDto(UUID.randomUUID(), text);
        OwnersNote.computeIfAbsent(owner, k -> new CopyOnWriteArrayList<>()).add(note);
        return note;
    }
}
