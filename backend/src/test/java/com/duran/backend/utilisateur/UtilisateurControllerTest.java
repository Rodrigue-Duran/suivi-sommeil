package com.duran.backend.utilisateur;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class UtilisateurControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void motDePasseTropCourtRefuse() throws Exception {
        mockMvc.perform(post("/api/utilisateurs")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"pseudo":"testeur","dateNaissance":"2000-01-01","motDePasse":"abc"}
                        """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail")
                        .value("Le mot de passe doit avoir entre 8 et 64 caractères"));
    }

    @Test
    void dateDeNaissanceFutureRefusee() throws Exception{
        mockMvc.perform(post("/api/utilisateurs")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"pseudo":"testeur","dateNaissance":"2999-01-01","motDePasse":"secret123"}
                        """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail")
                        .value("La date de naissance doit être dans le passé"));
    }
    
    @Test
    void compteValideCree() throws Exception {
        mockMvc.perform(post("/api/utilisateurs")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"pseudo":"testeur","dateNaissance":"2025-01-01","motDePasse":"secret123"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.pseudo")
                        .value("testeur"));
    }

    @Test
    void pseudoDejaPrisRefuse() throws Exception{

         mockMvc.perform(post("/api/utilisateurs")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"pseudo":"testeur","dateNaissance":"2005-01-01","motDePasse":"secret123"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.pseudo")
                        .value("testeur"));

        mockMvc.perform( post("/api/utilisateurs").contentType(MediaType.APPLICATION_JSON).content("""
                {"pseudo":"testeur", "dateNaissance":"2002-02-02", "motDePasse":"noSecret123" }
                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value("Ce pseudo est déjà utilisé pour un autre compte"));

    }


    @Test
    void motDePasseTropLongEnOctetsRefuse() throws Exception{

        mockMvc.perform( post("/api/utilisateurs").contentType(MediaType.APPLICATION_JSON).content("""
        {"pseudo":"testeur","dateNaissance":"2000-01-01","motDePasse":"%s"}"""
                .formatted("é".repeat(40))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("Le mot de passe est trop long, utilise moins de caractères spéciaux"));

    }
}

