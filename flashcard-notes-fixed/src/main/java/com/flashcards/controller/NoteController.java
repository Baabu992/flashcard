package com.flashcards.controller;

import com.flashcards.model.Note;
import com.flashcards.model.User;
import com.flashcards.repository.NoteRepository;
import com.flashcards.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notes")
public class NoteController {
    private final NoteRepository noteRepository;
    private final UserRepository userRepository;
    public NoteController(NoteRepository noteRepository, UserRepository userRepository) {
        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
    }
    @GetMapping
    public String listNotes(Model model, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName());
        model.addAttribute("notes", noteRepository.findByUser(user));
        return "notes";
    }
    @PostMapping("/add")
    public String addNote(@RequestParam String question, @RequestParam String answer, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName());
        Note note = new Note();
        note.setQuestion(question);
        note.setAnswer(answer);
        note.setUser(user);
        noteRepository.save(note);
        return "redirect:/notes";
    }
    @PostMapping("/delete/{id}")
    public String deleteNote(@PathVariable Long id) {
        noteRepository.deleteById(id);
        return "redirect:/notes";
    }
}
