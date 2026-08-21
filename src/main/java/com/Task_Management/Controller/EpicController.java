package com.Task_Management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task_Management.Entity.Epic;
import com.Task_Management.Service.EpicService;

@RestController
@RequestMapping("/api/epics")
public class EpicController {

    @Autowired
    private EpicService epicService;

    @PostMapping
    public ResponseEntity<Epic> createEpic(@RequestBody Epic epic) {
        return ResponseEntity.ok(epicService.createEpic(epic));
    }

    @GetMapping
    public ResponseEntity<List<Epic>> getAllEpics() {
        return ResponseEntity.ok(epicService.getAllEpics());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Epic> getEpicById(@PathVariable Long id) {
        return ResponseEntity.ok(epicService.getEpicById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Epic> updateEpic(
            @PathVariable Long id,
            @RequestBody Epic epic) {

        return ResponseEntity.ok(
                epicService.updateEpic(id, epic)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEpic(@PathVariable Long id) {

        epicService.deleteEpic(id);

        return ResponseEntity.ok("Epic deleted successfully");
    }
}