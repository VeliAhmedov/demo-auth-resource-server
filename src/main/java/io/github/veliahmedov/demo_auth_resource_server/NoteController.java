package io.github.veliahmedov.demo_auth_resource_server;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {
    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    @GetMapping
    public List<NoteDto> getNotes(@AuthenticationPrincipal Jwt jwt) {
        return service.myNotes(jwt.getSubject());
    }

    @PostMapping
    NoteDto createNote(@AuthenticationPrincipal Jwt jwt, @RequestBody CreateNoteRequest request) {
        return service.addNote(jwt.getSubject(), request.text());
    }

    // ROLE_ADMIN only
    @GetMapping("/all")
    public List<NoteDto> getAllNotes() {
        return service.allNotes();
    }
}
