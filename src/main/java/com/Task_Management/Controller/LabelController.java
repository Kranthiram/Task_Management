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

import com.Task_Management.Entity.Label;
import com.Task_Management.Service.LabelService;

@RestController
@RequestMapping("/api/labels")
public class LabelController {

    @Autowired
    private LabelService labelService;

    @PostMapping
    public ResponseEntity<Label> createLabel(
            @RequestBody Label label) {

        return ResponseEntity.ok(
                labelService.createLabel(label)
        );
    }

    @GetMapping
    public ResponseEntity<List<Label>> getAllLabels() {

        return ResponseEntity.ok(
                labelService.getAllLabels()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Label> getLabelById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                labelService.getLabelById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Label> updateLabel(
            @PathVariable Long id,
            @RequestBody Label label) {

        return ResponseEntity.ok(
                labelService.updateLabel(id, label)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLabel(
            @PathVariable Long id) {

        labelService.deleteLabel(id);

        return ResponseEntity.ok(
                "Label deleted successfully"
        );
    }
}
