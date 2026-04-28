package com.rubeshka.springapp.service;

import com.rubeshka.springapp.model.Master;
import com.rubeshka.springapp.repository.MasterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MasterService {
    @Autowired
    private MasterRepository repository;

    public List<Master> getAll() {
        return repository.findAll();
    }

    public Master save(Master master) {
        return repository.save(master);
    }
//async Чтобы это работало, в твоем главном классе SpringappApplication.java должна стоять аннотация @EnableAsync
    @Async
    public void sendEmail(String name) {
        // Имитация отправки письма (просто вывод в консоль)
        System.out.println("Email: Мастер " + name + " успешно добавлен! Поток: " + Thread.currentThread().getName());
    }
}