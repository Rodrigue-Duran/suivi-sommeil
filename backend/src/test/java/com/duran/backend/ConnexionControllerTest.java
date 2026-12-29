package com.duran.backend;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ConnexionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UtilisateurService service;

    @BeforeEach
    void creerUnCompte() {
        service.creerCompte("testeur", LocalDate.of(2000, 1, 1), "secret123");
    }

    @Test
    void bonMotDePasseAccepte() throws Exception {
        mockMvc.perform(post("/api/connexion")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"pseudo":"testeur","motDePasse":"secret123"}
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pseudo").value("testeur"));
    }

    // à toi : mauvaisMotDePasseRefuse
    // à toi : pseudoInconnuRefuse

    @Test
    void mauvaisMotDePasseRefuse() throws Exception{
        mockMvc.perform(post("/api/connexion")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"pseudo":"testeur", "motDePasse":"secret122"} 
                        """))
                        .andExpect(status().isUnauthorized())
                        .andExpect( jsonPath("$.detail").value("Pseudo ou mot de passe incorrect"));
    }

    @Test
    void pseudoInconnuRefuse() throws Exception{
        mockMvc.perform(post("/api/connexion")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {"pseudo":"testeur2", "motDePasse":"secret123"}
                """))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.detail").value("Pseudo ou mot de passe incorrect"));
    }

    @Test
    void voirSesNuitsAvecConnexionAccepte() throws Exception {
        // 1. Connecte testeur avec le bon mot de passe,
        //    et récupère sa session
        MockHttpSession session = (MockHttpSession) mockMvc
                .perform(post("/api/connexion").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"pseudo":"testeur", "motDePasse":"secret123"}
                        """))
                .andReturn().getRequest().getSession();

        // 2. Demande /api/nuits avec cette session
        mockMvc.perform( get("/api/nuits").session(session) )
                .andExpect(status().isNotFound());
        // 3. Vérifie le code 404
    }


}