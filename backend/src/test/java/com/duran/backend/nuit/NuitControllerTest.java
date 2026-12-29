package com.duran.backend.nuit;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.duran.backend.utilisateur.UtilisateurService;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class NuitControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UtilisateurService service;


    @BeforeEach
    void creerUnCompte() {
        service.creerCompte("testeur", LocalDate.of(2000, 1, 1), "secret123");
    }

    private MockHttpSession connecterTesteur() throws Exception {
        MockHttpSession session = (MockHttpSession) mockMvc
                .perform(post("/api/connexion").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"pseudo":"testeur", "motDePasse":"secret123"}
                        """))
                .andExpect(status().isOk())
                .andReturn().getRequest().getSession();

        return  session;
    }

    @Test
    void enregistrerUneNuitAccepte() throws Exception {
        MockHttpSession session = connecterTesteur();

        mockMvc.perform(post("/api/nuits").session(session)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"2026-12-28T22:30", "lever":"2026-12-29T06:45"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.dureeMinutes").value(495));
    }

    @Test
    void deuxNuitsLeMemeJourRefuse() throws Exception {
        MockHttpSession session = connecterTesteur();

        mockMvc.perform(post("/api/nuits").session(session)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"2026-12-28T22:30", "lever":"2026-12-29T06:45"} """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.dureeMinutes").value(495));

        mockMvc.perform(post("/api/nuits").session(session)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"2026-12-29T01:00", "lever":"2026-12-29T08:00"} """))
                .andExpect(status().isConflict());

        
    }


}
