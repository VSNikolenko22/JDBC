package com.example.tanzel.controller;

import com.example.tanzel.model.Song;
import com.example.tanzel.repository.SongRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/songs")
public class SongRestController {
    private final SongRepository repository;

    public SongRestController(SongRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Song> findAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Song findById(@PathVariable long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Song create(@RequestBody Song song) { return repository.save(song); }

    @PutMapping("/{id}")
    public Song update(@PathVariable long id, @RequestBody Song song) {
        song.setId(id);
        if (!repository.update(song)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return song;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        if (!repository.deleteById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
}
