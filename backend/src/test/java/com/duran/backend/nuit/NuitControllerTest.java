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
import com.jayway.jsonpath.JsonPath;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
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

    private MockHttpSession connecter(String pseudo) throws Exception {
        return (MockHttpSession) mockMvc
                .perform(post("/api/connexion").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"pseudo":"%s", "motDePasse":"secret123"}
                        """.formatted(pseudo)))
                .andExpect(status().isOk())
                .andReturn().getRequest().getSession();
    }

    @Test
    void enregistrerUneNuitAccepte() throws Exception {
        MockHttpSession session = connecter("testeur");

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
        MockHttpSession session = connecter("testeur");

        mockMvc.perform(post("/api/nuits").session(session)     // enregistrer la premiere nuit pour un jour accepte
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"2026-12-28T22:30", "lever":"2026-12-29T06:45"} """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.dureeMinutes").value(495));

        mockMvc.perform(post("/api/nuits").session(session)             // mais la seconde nuit pour ce même jour est refusee
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"2026-12-29T01:00", "lever":"2026-12-29T08:00"} """))
                .andExpect(status().isConflict());

        
    }

    @Test
    void paulNeVoitPasLesNuitsDeTesteur() throws Exception {
        // 1 crée le compte de paul, mot de passe secret123
        service.creerCompte("paul", LocalDate.of(2000, 1, 1), "secret123");

        // 2  connecte testeur, enregistre une nuit, vérifie 201
        MockHttpSession sessionTesteur = connecter("testeur");

        mockMvc.perform(post("/api/nuits")
                .session(sessionTesteur)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                                {"coucher":"2026-12-28T22:30", "lever":"2026-12-29T06:45"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.dureeMinutes").value(495));

        

        // 3 connecte paul, demande GET /api/nuits avec SA session,
        //    puis vérifie 200 et une liste vide
        MockHttpSession sessionPaul = connecter("paul");
        mockMvc.perform(get("/api/nuits").session(sessionPaul))
                        .andExpect(status().isOk())
                        .andExpect(jsonPath("$").isEmpty());
    }


    private Integer enregistrerUneNuit(MockHttpSession session) throws Exception {
        String reponse = mockMvc.perform(post("/api/nuits").session(session)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"2026-12-28T22:30", "lever":"2026-12-29T06:45"}
                        """))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(reponse, "$.id");
    }

        @Test
    void supprimerSaNuitAccepte() throws Exception {
        MockHttpSession session = connecter("testeur");
        Integer id = enregistrerUneNuit(session);

        mockMvc.perform(delete("/api/nuits/{id}", id).session(session))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/nuits").session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void paulNePeutPasSupprimerLaNuitDeTesteur() throws Exception {
        // 1 : crée paul, connecte testeur, enregistre sa nuit
        // 2 : connecte paul, essaie de supprimer cette nuit, vérifie 404
        // 3 : avec la session de testeur, vérifie que la nuit est toujours là

        service.creerCompte("paul", LocalDate.of(2000, 1, 1), "secret123");
        MockHttpSession sessionTesteur  = connecter("testeur");
        Integer idNuit = enregistrerUneNuit(sessionTesteur);

        MockHttpSession sessionPaul = connecter("paul");
        mockMvc.perform(delete("/api/nuits/"+idNuit).session(sessionPaul))
                .andExpect(status().isNotFound());

        mockMvc.perform(get("/api/nuits").session(sessionTesteur))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isNotEmpty());

    }


    @Test
    void corrigerLHeureDeSaNuitAccepte() throws Exception {
        MockHttpSession session = connecter("testeur");
        Integer id = enregistrerUneNuit(session);

        mockMvc.perform(put("/api/nuits/{id}", id).session(session)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"2026-12-28T22:30", "lever":"2026-12-29T07:00"}
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.dureeMinutes").value(510));
    }

    
    @Test
    void deplacerSaNuitSurUnJourDejaPrisRefuse() throws Exception {
        // 1. testeur enregistre sa nuit du 29
        MockHttpSession session = connecter("testeur");
        Integer idNuitDu29 = enregistrerUneNuit(session);

        // 2. il enregistre aussi une nuit le 28
        mockMvc.perform(post("/api/nuits").session(session)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"2026-12-27T22:30", "lever":"2026-12-28T06:45"}
                        """))
                .andExpect(status().isCreated());

        // 3. il essaie de déplacer la nuit du 29 sur le 28, déjà pris : 409
        mockMvc.perform(put("/api/nuits/{id}", idNuitDu29).session(session)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"2026-12-28T07:00", "lever":"2026-12-28T14:00"}
                        """))
                .andExpect(status().isConflict());
    }

    @Test
    void paulNePeutPasModifierLaNuitDeTesteur() throws Exception {
        // 1. testeur enregistre sa nuit
        service.creerCompte("paul", LocalDate.of(2000, 1, 1), "secret123");
        MockHttpSession sessionTesteur = connecter("testeur");
        Integer idNuit = enregistrerUneNuit(sessionTesteur);

        // 2. paul essaie de la modifier : 404
        MockHttpSession sessionPaul = connecter("paul");
        mockMvc.perform(put("/api/nuits/{id}", idNuit).session(sessionPaul)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"2026-12-28T20:00", "lever":"2026-12-29T10:00"}
                        """))
                .andExpect(status().isNotFound());

        // 3. la nuit de testeur n'a pas changé : toujours 495 minutes
        mockMvc.perform(get("/api/nuits").session(sessionTesteur))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].dureeMinutes").value(495));
    }

    @Test
    void nuitAvantLaNaissanceRefusee() throws Exception {
        // testeur est né le 2000-01-01 : il ne peut pas se coucher la veille
        MockHttpSession session = connecter("testeur");

        mockMvc.perform(post("/api/nuits").session(session)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"coucher":"1999-12-31T22:00", "lever":"2000-01-01T06:00"}
                        """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("Cette nuit est avant ta date de naissance"));
    }

}
