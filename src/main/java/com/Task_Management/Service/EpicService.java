package com.Task_Management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.Epic;
import com.Task_Management.Repository.EpicRepository;

@Service
public class EpicService {

    @Autowired
    private EpicRepository epicRepo;

    public Epic createEpic(Epic epic) {

        if (epic.getTitle() == null || epic.getTitle().trim().isEmpty()) {
            throw new RuntimeException("Epic title cannot be empty");
        }

        return epicRepo.save(epic);
    }

    public List<Epic> getAllEpics() {
        return epicRepo.findAll();
    }

    public Epic getEpicById(Long id) {
        return epicRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Epic not found"));
    }

    public Epic updateEpic(Long id, Epic updatedEpic) {

        Epic existingEpic = getEpicById(id);

        if (updatedEpic.getTitle() == null ||
            updatedEpic.getTitle().trim().isEmpty()) {

            throw new RuntimeException("Epic title cannot be empty");
        }

        existingEpic.setTitle(updatedEpic.getTitle());
        existingEpic.setSummery(updatedEpic.getSummery());

        return epicRepo.save(existingEpic);
    }

    public void deleteEpic(Long id) {

        if (!epicRepo.existsById(id)) {
            throw new RuntimeException("Epic not found");
        }

        epicRepo.deleteById(id);
    }
}