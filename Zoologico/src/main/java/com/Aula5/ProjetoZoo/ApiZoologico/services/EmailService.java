package com.Aula5.ProjetoZoo.ApiZoologico.services;

import com.Aula5.ProjetoZoo.ApiZoologico.models.Animal;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Cuidador;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendAnimalUpdatedEmail(Cuidador cuidador, Animal animal) {
        if (cuidador == null || cuidador.getEmail() == null) return;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(cuidador.getEmail());
        message.setSubject("Atualização do animal: " + animal.getNome());
        StringBuilder sb = new StringBuilder();
        sb.append("Olá ").append(cuidador.getNome()).append(",\n\n");
        sb.append("O cadastro do animal foi atualizado:\n\n");
        sb.append("ID: ").append(animal.getId()).append("\n");
        sb.append("Nome: ").append(animal.getNome()).append("\n");
        sb.append("Espécie: ").append(animal.getEspecie()).append("\n");
        sb.append("Idade: ").append(animal.getIdade()).append("\n");
        if (animal.getHabitat() != null) {
            sb.append("Habitat: ").append(animal.getHabitat().getNome()).append("\n");
        }
        sb.append("\nAtenciosamente,\nEquipe ApiZoologico");
        message.setText(sb.toString());

        mailSender.send(message);
    }
}
