package com.duran.backend.connexion;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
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

import com.duran.backend.utilisateur.UtilisateurService;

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
    void voirSesNuitsAvecConnexionAccepte() throws Exception {
        // 1. Connecte testeur avec le bon mot de passe,
        //    et récupère sa session
        MockHttpSession session = connecterTesteur();

        // 2. Demande /api/nuits avec cette session
        mockMvc.perform( get("/api/nuits").session(session) )
                .andExpect(status().isOk());
        // 3. Vérifie le code 200
    }

    @Test
    void demanderUneDeconnexionApresUneConnexionEstAccepte() throws Exception{
          // 1. Connecte testeur avec le bon mot de passe,
        //    et récupère sa session
        MockHttpSession session = connecterTesteur();

        mockMvc.perform( delete("/api/connexion").session(session) )
                .andExpect(status().isNoContent());
    }

    @Test
    void demanderUneDeconnexionSansEtreConnecteEstRefuse() throws Exception{

        mockMvc.perform( delete("/api/connexion"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void voirSesNuitsApresUneConnexionPuisDeconnexionRefuse() throws Exception{
         // 1. Connecte testeur avec le bon mot de passe,
        //    et récupère sa session
        MockHttpSession session = connecterTesteur();

        mockMvc.perform( delete("/api/connexion").session(session) )
                .andExpect(status().isNoContent());

        // 2. Demande /api/nuits avec cette session
        mockMvc.perform( get("/api/nuits").session(session) )
                .andExpect(status().isUnauthorized());
        // 3. Vérifie le code 401

    }

}