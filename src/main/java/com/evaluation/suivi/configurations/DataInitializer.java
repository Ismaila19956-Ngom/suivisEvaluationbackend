package com.evaluation.suivi.configurations;

import com.evaluation.suivi.entities.AgentEntity;
import com.evaluation.suivi.entities.ProfileEntity;
import com.evaluation.suivi.entities.SecteurEntity;
import com.evaluation.suivi.entities.UserEntity;
import com.evaluation.suivi.entities.enums.Portee;
import com.evaluation.suivi.entities.enums.Sexe;
import com.evaluation.suivi.repositories.AgentRepository;
import com.evaluation.suivi.repositories.ProfileRepository;
import com.evaluation.suivi.repositories.SecteurRepository;
import com.evaluation.suivi.repositories.UserRepository;
import com.evaluation.suivi.repositories.ParametreRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final AgentRepository agentRepository;
    private final SecteurRepository secteurRepository;
    private final ParametreRepository parametreRepository;
    private final PasswordEncoder passwordEncoder;

    private static final String ADMIN_LOGIN    = "admin";
    private static final String ADMIN_PASSWORD = "pieej@2026";
    private static final String ADMIN_PROFILE  = "ADMIN";

    @Override
    public void run(ApplicationArguments args) {
        initProfiles();
        initAgents();
        initUsers();
        initDefaultSecteurs();
        initDefaultParametres();
    }

    private void initProfiles() {
        createProfileIfNotFound("COORDONNATEUR", "Coordonnateur", Portee.ALL, Arrays.asList(
                "ALL_ACCESS", "READ_USER", "READ_PROFILE", "READ_AGENT", "READ_PROJECT", "READ_INDICATOR"
        ));
        createProfileIfNotFound("CHARGE_MISSION", "Chargé de mission", Portee.ALL, Arrays.asList(
                "VIEW_ALL", "EDIT_REMBOURSEMENT", "EDIT_TERRAIN", "EDIT_INCUBATION"
        ));
        createProfileIfNotFound("ANIMATEUR", "Animateur", Portee.ALL, Arrays.asList(
                "VIEW_INCUBATION", "VIEW_REMBOURSEMENT", "EDIT_TERRAIN"
        ));
    }

    private void createProfileIfNotFound(String code, String libelle, Portee portee, List<String> permissions) {
        if (profileRepository.findByCode(code).isEmpty()) {
            ProfileEntity profile = new ProfileEntity();
            profile.setCode(code);
            profile.setLibelle(libelle);
            profile.setPortee(portee);
            profile.setPermissions(permissions);
            profileRepository.save(profile);
            log.info("✅ Profil {} créé.", code);
        }
    }

    private void initAgents() {
        createAgentIfNotFound("AGT_COORD", "Diallo", "Amadou", "amadou.diallo@pieej.sn", "770000001");
        createAgentIfNotFound("AGT_MISSION", "Ndiaye", "Fatou", "fatou.ndiaye@pieej.sn", "770000002");
        createAgentIfNotFound("AGT_ANIM", "Sow", "Cheikh", "cheikh.sow@pieej.sn", "770000003");
    }

    private void createAgentIfNotFound(String matricule, String nom, String prenom, String email, String phone) {
        if (agentRepository.findByMatricule(matricule).isEmpty()) {
            AgentEntity agent = new AgentEntity();
            agent.setMatricule(matricule);
            agent.setSexe(Sexe.M);
            agent.setNom(nom);
            agent.setPrenom(prenom);
            agent.setEmail(email);
            agent.setTelephone(phone);
            agentRepository.save(agent);
            log.info("✅ Agent {} créé.", matricule);
        }
    }

    private void initUsers() {
        createUserIfNotFound("coordonnateur", "passer123", "COORDONNATEUR", "AGT_COORD");
        createUserIfNotFound("charge_mission", "passer123", "CHARGE_MISSION", "AGT_MISSION");
        createUserIfNotFound("animateur", "passer123", "ANIMATEUR", "AGT_ANIM");
    }

    private void createUserIfNotFound(String login, String password, String profileCode, String agentMatricule) {
        if (userRepository.findByLogin(login).isEmpty()) {
            ProfileEntity profile = profileRepository.findByCode(profileCode)
                    .orElseThrow(() -> new RuntimeException("Profil " + profileCode + " introuvable"));
            AgentEntity agent = agentRepository.findByMatricule(agentMatricule)
                    .orElseThrow(() -> new RuntimeException("Agent " + agentMatricule + " introuvable"));

            UserEntity user = new UserEntity();
            user.setLogin(login);
            user.setPassword(passwordEncoder.encode(password));
            user.setStatus(true);
            user.setOnline(false);
            user.setFirstAttempt(false);
            user.setProfile(profile);
            user.setAgent(agent);
            userRepository.save(user);
            log.info("✅ Utilisateur {} créé.", login);
        } else {
            userRepository.findByLogin(login).ifPresent(user -> {
                if (!passwordEncoder.matches(password, user.getPassword())) {
                    user.setPassword(passwordEncoder.encode(password));
                    userRepository.save(user);
                    log.info("✅ Mot de passe de {} mis à jour.", login);
                }
            });
        }
    }

    private void initDefaultSecteurs() {
        if (secteurRepository.count() == 0) {
            List<SecteurEntity> secteurs = Arrays.asList(
                SecteurEntity.builder().nom("Agriculture").description("Activites liees a l'agriculture").actif(true).montantPret(500000.0).build(),
                SecteurEntity.builder().nom("Commerce digital").description("Vente en ligne et e-commerce").actif(true).montantPret(750000.0).build(),
                SecteurEntity.builder().nom("Energie renouvelable").description("Projets lies a l'energie verte").actif(true).montantPret(1000000.0).build(),
                SecteurEntity.builder().nom("Agro-alimentaire").description("Transformation des produits agricoles").actif(true).montantPret(600000.0).build(),
                SecteurEntity.builder().nom("Formation & Tech").description("Centres de formation et services tech").actif(true).montantPret(400000.0).build(),
                SecteurEntity.builder().nom("Artisanat").description("Produits artisanaux locaux").actif(true).montantPret(300000.0).build()
            );
            secteurRepository.saveAll(secteurs);
            log.info("\u2705 {} secteurs par defaut crees.", secteurs.size());
        }
    }

    private void initDefaultParametres() {
        if (parametreRepository.count() == 0) {
            List<com.evaluation.suivi.entities.ParametreEntity> parametres = Arrays.asList(
                com.evaluation.suivi.entities.ParametreEntity.builder().type("DEPARTEMENT").code("FATICK").libelle("Fatick").actif(true).build(),
                com.evaluation.suivi.entities.ParametreEntity.builder().type("DEPARTEMENT").code("DIOURBEL").libelle("Diourbel").actif(true).build(),
                com.evaluation.suivi.entities.ParametreEntity.builder().type("DEPARTEMENT").code("DAKAR").libelle("Dakar").actif(true).build(),
                com.evaluation.suivi.entities.ParametreEntity.builder().type("DEPARTEMENT").code("SAINT-LOUIS").libelle("Saint-Louis").actif(true).build(),
                com.evaluation.suivi.entities.ParametreEntity.builder().type("DEPARTEMENT").code("THIES").libelle("Thiès").actif(true).build(),
                com.evaluation.suivi.entities.ParametreEntity.builder().type("DEPARTEMENT").code("KAOLACK").libelle("Kaolack").actif(true).build(),
                
                com.evaluation.suivi.entities.ParametreEntity.builder().type("OBJET_VISITE").code("DEMARRAGE").libelle("Visite de démarrage").actif(true).build(),
                com.evaluation.suivi.entities.ParametreEntity.builder().type("OBJET_VISITE").code("SUIVI_PERIODIQUE").libelle("Suivi périodique").actif(true).build(),
                com.evaluation.suivi.entities.ParametreEntity.builder().type("OBJET_VISITE").code("SUIVI_FINANCIER").libelle("Suivi financier").actif(true).build(),
                com.evaluation.suivi.entities.ParametreEntity.builder().type("OBJET_VISITE").code("SUIVI_TECHNIQUE").libelle("Suivi technique").actif(true).build(),
                com.evaluation.suivi.entities.ParametreEntity.builder().type("OBJET_VISITE").code("AUTRE").libelle("Autre").actif(true).build()
            );
            parametreRepository.saveAll(parametres);
            log.info("\u2705 {} parametres par defaut crees.", parametres.size());
        }
    }
}
