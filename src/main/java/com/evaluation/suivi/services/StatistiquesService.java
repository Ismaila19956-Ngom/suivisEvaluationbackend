package com.evaluation.suivi.services;

import com.evaluation.suivi.entities.EntrepreneurEntity;
import com.evaluation.suivi.entities.RemboursementEntity;
import com.evaluation.suivi.models.StatRemboursementBeneficiaireDTO;
import com.evaluation.suivi.models.StatRemboursementDepartementDTO;
import com.evaluation.suivi.repositories.EntrepreneurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StatistiquesService {

    private final EntrepreneurRepository entrepreneurRepository;
    
    // Constants defined by business rules
    private static final double MONTANT_PRET_BENEFICIAIRE = 500000.0;
    private static final double MONTANT_ATTENDU_DEPARTEMENT = 11000000.0;

    public StatRemboursementBeneficiaireDTO getStatBeneficiaire(Long entrepreneurId) {
        EntrepreneurEntity entrepreneur = entrepreneurRepository.findById(entrepreneurId)
                .orElseThrow(() -> new RuntimeException("Entrepreneur non trouvé avec l'id : " + entrepreneurId));
                
        double totalVerse = 0;
        if (entrepreneur.getRemboursements() != null) {
            totalVerse = entrepreneur.getRemboursements().stream()
                    .mapToDouble(RemboursementEntity::getMontant)
                    .sum();
        }
        
        double reliquat = Math.max(0, MONTANT_PRET_BENEFICIAIRE - totalVerse);
        double taux = (totalVerse / MONTANT_PRET_BENEFICIAIRE) * 100.0;
        
        StatRemboursementBeneficiaireDTO dto = new StatRemboursementBeneficiaireDTO();
        dto.setEntrepreneurId(entrepreneur.getId());
        dto.setNom(entrepreneur.getNom());
        dto.setPrenom(entrepreneur.getPrenom());
        dto.setMontantPret(MONTANT_PRET_BENEFICIAIRE);
        dto.setTotalVerse(totalVerse);
        dto.setReliquat(reliquat);
        dto.setTauxRemboursement(taux);
        
        return dto;
    }

    public StatRemboursementDepartementDTO getStatDepartement(String departement) {
        List<EntrepreneurEntity> entrepreneurs = entrepreneurRepository.findAll().stream()
                .filter(e -> departement.equalsIgnoreCase(e.getDepartement()))
                .collect(Collectors.toList());
                
        double totalVerseDept = 0;
        for (EntrepreneurEntity e : entrepreneurs) {
            if (e.getRemboursements() != null) {
                totalVerseDept += e.getRemboursements().stream()
                        .mapToDouble(RemboursementEntity::getMontant)
                        .sum();
            }
        }
        
        double reliquat = Math.max(0, MONTANT_ATTENDU_DEPARTEMENT - totalVerseDept);
        double taux = (totalVerseDept / MONTANT_ATTENDU_DEPARTEMENT) * 100.0;
        
        StatRemboursementDepartementDTO dto = new StatRemboursementDepartementDTO();
        dto.setDepartement(departement);
        dto.setMontantAttendu(MONTANT_ATTENDU_DEPARTEMENT);
        dto.setTotalVerse(totalVerseDept);
        dto.setReliquat(reliquat);
        dto.setTauxRemboursement(taux);
        
        return dto;
    }

    public List<StatRemboursementBeneficiaireDTO> getAllStatsBeneficiaires() {
        return entrepreneurRepository.findAll().stream().map(entrepreneur -> {
            double totalVerse = 0;
            if (entrepreneur.getRemboursements() != null) {
                totalVerse = entrepreneur.getRemboursements().stream()
                        .mapToDouble(RemboursementEntity::getMontant)
                        .sum();
            }
            
            double reliquat = Math.max(0, MONTANT_PRET_BENEFICIAIRE - totalVerse);
            double taux = (totalVerse / MONTANT_PRET_BENEFICIAIRE) * 100.0;
            
            StatRemboursementBeneficiaireDTO dto = new StatRemboursementBeneficiaireDTO();
            dto.setEntrepreneurId(entrepreneur.getId());
            dto.setNom(entrepreneur.getNom());
            dto.setPrenom(entrepreneur.getPrenom());
            dto.setMontantPret(MONTANT_PRET_BENEFICIAIRE);
            dto.setTotalVerse(totalVerse);
            dto.setReliquat(reliquat);
            dto.setTauxRemboursement(taux);
            
            return dto;
        }).collect(Collectors.toList());
    }

    public StatRemboursementDepartementDTO getStatGlobal() {
        List<EntrepreneurEntity> allEntrepreneurs = entrepreneurRepository.findAll();
        
        double totalVerseGlobal = 0;
        for (EntrepreneurEntity e : allEntrepreneurs) {
            if (e.getRemboursements() != null) {
                totalVerseGlobal += e.getRemboursements().stream()
                        .mapToDouble(RemboursementEntity::getMontant)
                        .sum();
            }
        }
        
        // Total attendu depends on business rules. If it's simply 11M * number of departments, 
        // we can dynamically calculate it. Let's assume there are 5 fixed departments (Fatick, Diourbel, etc.)
        // But for global let's say total expected is number of beneficiaries * 500k.
        double totalAttenduGlobal = allEntrepreneurs.size() * MONTANT_PRET_BENEFICIAIRE;
        
        double reliquat = Math.max(0, totalAttenduGlobal - totalVerseGlobal);
        double taux = totalAttenduGlobal > 0 ? (totalVerseGlobal / totalAttenduGlobal) * 100.0 : 0;
        
        StatRemboursementDepartementDTO dto = new StatRemboursementDepartementDTO();
        dto.setDepartement("Global");
        dto.setMontantAttendu(totalAttenduGlobal);
        dto.setTotalVerse(totalVerseGlobal);
        dto.setReliquat(reliquat);
        dto.setTauxRemboursement(taux);
        
        return dto;
    }

    public List<StatRemboursementDepartementDTO> getAllStatsDepartements() {
        List<EntrepreneurEntity> allEntrepreneurs = entrepreneurRepository.findAll();
        
        // Group by departement
        Map<String, List<EntrepreneurEntity>> byDept = allEntrepreneurs.stream()
                .filter(e -> e.getDepartement() != null && !e.getDepartement().isEmpty())
                .collect(Collectors.groupingBy(EntrepreneurEntity::getDepartement));
                
        List<StatRemboursementDepartementDTO> result = new ArrayList<>();
        
        for (Map.Entry<String, List<EntrepreneurEntity>> entry : byDept.entrySet()) {
            double totalVerseDept = 0;
            for (EntrepreneurEntity e : entry.getValue()) {
                if (e.getRemboursements() != null) {
                    totalVerseDept += e.getRemboursements().stream()
                            .mapToDouble(RemboursementEntity::getMontant)
                            .sum();
                }
            }
            
            double reliquat = Math.max(0, MONTANT_ATTENDU_DEPARTEMENT - totalVerseDept);
            double taux = (totalVerseDept / MONTANT_ATTENDU_DEPARTEMENT) * 100.0;
            
            StatRemboursementDepartementDTO dto = new StatRemboursementDepartementDTO();
            dto.setDepartement(entry.getKey());
            dto.setMontantAttendu(MONTANT_ATTENDU_DEPARTEMENT);
            dto.setTotalVerse(totalVerseDept);
            dto.setReliquat(reliquat);
            dto.setTauxRemboursement(taux);
            
            result.add(dto);
        }
        
        return result;
    }
}
