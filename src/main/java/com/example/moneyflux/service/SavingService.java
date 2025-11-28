package com.example.moneyflux.service;

import com.example.moneyflux.model.Saving;
import com.example.moneyflux.repository.SavingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SavingService {

    private final SavingRepository savingRepository;

    public SavingService(SavingRepository savingRepository) {
        this.savingRepository = savingRepository;
    }

    public List<Saving> getAllSavings() {
        return savingRepository.findAll();
    }

    public void addSaving(Saving saving) {
        savingRepository.save(saving);
    }

    public void updateSaving(Saving saving) {
        savingRepository.save(saving);
    }

    public void deleteSaving(Long id) {
        savingRepository.deleteById(id);
    }
}
