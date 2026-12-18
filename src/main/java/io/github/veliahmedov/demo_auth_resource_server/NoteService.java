package io.github.veliahmedov.demo_auth_resource_server;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {
    private final NoteRepository repo;

    public NoteService(NoteRepository repo) {
        this.repo = repo;
    }

    List<NoteDto> myNotes(String owner) {
        return repo.findByOwner(owner);
    }

    List<NoteDto> allNotes() {
        return repo.findAll();
    }

    NoteDto addNote(String owner, String text) {
        return repo.save(owner, text);
    }
}
