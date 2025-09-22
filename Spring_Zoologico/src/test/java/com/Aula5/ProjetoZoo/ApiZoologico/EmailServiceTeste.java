package com.Aula5.ProjetoZoo.ApiZoologico;

import com.Aula5.ProjetoZoo.ApiZoologico.models.Animal;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Cuidador;
import com.Aula5.ProjetoZoo.ApiZoologico.services.EmailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.mockito.Mockito.*;

class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testEmailSentOnAnimalUpdate() {
        Animal animal = new Animal();
        animal.setId(2L);
        animal.setNome("Tigre");
        animal.setEspecie("Panthera tigris");
        animal.setIdade(6);

        Cuidador cuidador = new Cuidador();
        cuidador.setId(7L);
        cuidador.setNome("Brena");
        cuidador.setEmail("projetozoo@api.com");

        emailService.sendAnimalUpdatedEmail(cuidador, animal);

        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));

        System.out.println("Teste OK: e-mail disparado ao atualizar animal!");
    }
}
