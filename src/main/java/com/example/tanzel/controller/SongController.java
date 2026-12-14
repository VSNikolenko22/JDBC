package com.example.tanzel.controller;

import com.example.tanzel.model.Song;
import com.example.tanzel.repository.SongRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class SongController {
    private final SongRepository repository;

    public SongController(SongRepository repository) {
        this.repository = repository;
    }

    @GetMapping({"/", "/login"})
    public String home() {
        return "redirect:/songs";
    }

    @GetMapping({"/books", "/books/**"})
    public String oldBookLink() {
        return "redirect:/songs";
    }

    @GetMapping("/songs")
    public String list(@RequestParam(defaultValue = "") String q, Model model) {
        model.addAttribute("songs", q.isBlank() ? repository.findAll() : repository.search(q));
        model.addAttribute("q", q);
        return "songs/list";
    }

    @GetMapping("/songs/new")
    public String newSong(Model model) {
        model.addAttribute("song", new Song());
        model.addAttribute("pageTitle", "Добавяне на песен");
        model.addAttribute("formAction", "/songs");
        return "songs/form";
    }

    @GetMapping("/songs/{id}/edit")
    public String edit(@PathVariable long id, Model model, RedirectAttributes redirect) {
        var song = repository.findById(id);
        if (song.isEmpty()) {
            redirect.addFlashAttribute("message", "Песента не е намерена.");
            return "redirect:/songs";
        }
        model.addAttribute("song", song.get());
        model.addAttribute("pageTitle", "Редактиране на песен");
        model.addAttribute("formAction", "/songs/" + id);
        return "songs/form";
    }

    @PostMapping("/songs")
    public String create(@ModelAttribute Song song, RedirectAttributes redirect) {
        if (!isValid(song)) {
            redirect.addFlashAttribute("message", "Попълнете коректно всички полета.");
            return "redirect:/songs/new";
        }
        repository.save(song);
        redirect.addFlashAttribute("message", "Песента е добавена успешно.");
        return "redirect:/songs";
    }

    @PostMapping("/songs/{id}")
    public String update(@PathVariable long id, @ModelAttribute Song song, RedirectAttributes redirect) {
        song.setId(id);
        if (!isValid(song)) {
            redirect.addFlashAttribute("message", "Попълнете коректно всички полета.");
            return "redirect:/songs/" + id + "/edit";
        }
        redirect.addFlashAttribute("message", repository.update(song)
                ? "Промените са записани." : "Песента не е намерена.");
        return "redirect:/songs";
    }

    @PostMapping("/songs/{id}/delete")
    public String delete(@PathVariable long id, RedirectAttributes redirect) {
        redirect.addFlashAttribute("message", repository.deleteById(id)
                ? "Песента е изтрита." : "Песента не е намерена.");
        return "redirect:/songs";
    }

    private boolean isValid(Song song) {
        return song.getTitle() != null && !song.getTitle().isBlank()
                && song.getPerformer() != null && !song.getPerformer().isBlank()
                && song.getGenre() != null && !song.getGenre().isBlank()
                && song.getDurationSeconds() > 0;
    }
}
