package com.Task_Management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.Label;
import com.Task_Management.Repository.LabelRepository;

@Service
public class LabelService {

    @Autowired
    private LabelRepository labelRepo;

    public Label createLabel(Label label) {

        if (label.getName() == null || label.getName().trim().isEmpty()) {
            throw new RuntimeException("Label name cannot be empty");
        }

        if (labelRepo.findByName(label.getName()).isPresent()) {
            throw new RuntimeException("Label already exists");
        }

        return labelRepo.save(label);
    }

    public List<Label> getAllLabels() {
        return labelRepo.findAll();
    }

    public Label getLabelById(Long id) {
        return labelRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Label not found"));
    }

    public Label updateLabel(Long id, Label updatedLabel) {

        Label existingLabel = getLabelById(id);

        if (updatedLabel.getName() == null ||
            updatedLabel.getName().trim().isEmpty()) {

            throw new RuntimeException("Label name cannot be empty");
        }

        if (!existingLabel.getName().equals(updatedLabel.getName())
                && labelRepo.findByName(updatedLabel.getName()).isPresent()) {

            throw new RuntimeException("Label already exists");
        }

        existingLabel.setName(updatedLabel.getName());

        return labelRepo.save(existingLabel);
    }

    public void deleteLabel(Long id) {

        if (!labelRepo.existsById(id)) {
            throw new RuntimeException("Label not found");
        }

        labelRepo.deleteById(id);
    }
}