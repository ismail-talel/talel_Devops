
package tn.esprit.backend.service;
 
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;
import tn.esprit.backend.service.impl.EquipeServiceImpl;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;
 
import java.util.List;
import java.util.Optional;
 
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
 
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class ServicesTest {
 
    // ===================== ENTREPRISE =====================
    @Nested
    class EntrepriseServiceTests {
 
        @Mock
        private EntrepriseRepository entrepriseRepository;
 
        @InjectMocks
        private EntrepriseServiceImpl service;
 
        @Test
        void add_shouldSaveAndReturn() {
            Entreprise e = new Entreprise();
            when(entrepriseRepository.save(e)).thenReturn(e);
 
            assertEquals(e, service.addEntreprise(e));
            verify(entrepriseRepository).save(e);
        }
 
        @Test
        void update_shouldSaveAndReturn() {
            Entreprise e = new Entreprise();
            when(entrepriseRepository.save(e)).thenReturn(e);
 
            assertEquals(e, service.updateEntreprise(e));
            verify(entrepriseRepository).save(e);
        }
 
        @Test
        void delete_shouldCallDeleteById() {
            service.deleteEntreprise(1L);
 
            verify(entrepriseRepository).deleteById(1L);
        }
 
        @Test
        void getById_shouldReturnEntreprise() {
            Entreprise e = new Entreprise();
            when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));
 
            assertEquals(e, service.getEntrepriseById(1L));
        }
 
        @Test
        void getAll_shouldReturnList() {
            when(entrepriseRepository.findAll())
                    .thenReturn(List.of(new Entreprise(), new Entreprise()));
 
            assertEquals(2, service.getAllEntreprises().size());
        }
    }
 
    // ===================== EQUIPE =====================
    @Nested
    class EquipeServiceTests {
 
        @Mock
        private EquipeRepository equipeRepository;
 
        @Mock
        private EntrepriseRepository entrepriseRepository;
 
        @Mock
        private ProjetRepository projetRepository;
 
        @InjectMocks
        private EquipeServiceImpl service;
 
        @Test
        void add_shouldSaveAndReturn() {
            Equipe e = new Equipe();
            when(equipeRepository.save(e)).thenReturn(e);
 
            assertEquals(e, service.addEquipe(e));
            verify(equipeRepository).save(e);
        }
 
        @Test
        void update_shouldSaveAndReturn() {
            Equipe e = new Equipe();
            when(equipeRepository.save(e)).thenReturn(e);
 
            assertEquals(e, service.updateEquipe(e));
            verify(equipeRepository).save(e);
        }
 
        @Test
        void delete_shouldCallDeleteById() {
            service.deleteEquipe(1L);
 
            verify(equipeRepository).deleteById(1L);
        }
 
        @Test
        void getById_shouldReturnEquipe() {
            Equipe e = new Equipe();
            when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
 
            assertEquals(e, service.getEquipeById(1L));
        }
 
        @Test
        void getAll_shouldReturnList() {
            when(equipeRepository.findAll()).thenReturn(List.of(new Equipe(), new Equipe()));
 
            assertEquals(2, service.getAllEquipes().size());
        }
 
        @Test
        void getByEntreprise_shouldReturnList() {
            when(equipeRepository.findByEntrepriseId(1L))
                    .thenReturn(List.of(new Equipe(), new Equipe()));
 
            assertEquals(2, service.getEquipesByEntreprise(1L).size());
        }
 
        @Test
        void assignToEntreprise_shouldSaveAndReturn() {
            when(equipeRepository.findById(1L)).thenReturn(Optional.of(new Equipe()));
            when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(new Entreprise()));
            when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));
 
            assertNotNull(service.assignEquipeToEntreprise(1L, 2L));
            verify(equipeRepository).save(any(Equipe.class));
        }
 
        @Test
        void assignToProjet_shouldSaveAndReturn() {
            when(equipeRepository.findById(1L)).thenReturn(Optional.of(new Equipe()));
            when(projetRepository.findById(3L)).thenReturn(Optional.of(new Projet()));
            when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));
 
            assertNotNull(service.assignEquipeToProjet(1L, 3L));
            verify(equipeRepository).save(any(Equipe.class));
        }
    }
 
    // ===================== PROJET DETAILLE =====================
    @Nested
    class ProjetDetailleServiceTests {
 
        @Mock
        private ProjetDetailleRepository projetDetailleRepository;
 
        @Mock
        private ProjetRepository projetRepository;
 
        @InjectMocks
        private ProjetDetailleServiceImpl service;
 
        @Test
        void add_shouldSaveAndReturn() {
            ProjetDetaille p = new ProjetDetaille();
            when(projetDetailleRepository.save(p)).thenReturn(p);
 
            assertEquals(p, service.addProjetDetaille(p));
            verify(projetDetailleRepository).save(p);
        }
 
        @Test
        void update_shouldSaveAndReturn() {
            ProjetDetaille p = new ProjetDetaille();
            when(projetDetailleRepository.save(p)).thenReturn(p);
 
            assertEquals(p, service.updateProjetDetaille(p));
            verify(projetDetailleRepository).save(p);
        }
 
        @Test
        void delete_shouldCallDeleteById() {
            service.deleteProjetDetaille(1L);
 
            verify(projetDetailleRepository).deleteById(1L);
        }
 
        @Test
        void getById_shouldReturnProjetDetaille() {
            ProjetDetaille p = new ProjetDetaille();
            when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(p));
 
            assertEquals(p, service.getProjetDetailleById(1L));
        }
 
        @Test
        void getAll_shouldReturnList() {
            when(projetDetailleRepository.findAll())
                    .thenReturn(List.of(new ProjetDetaille(), new ProjetDetaille()));
 
            assertEquals(2, service.getAllProjetsDetailles().size());
        }
 
        @Test
        void getByProjet_shouldReturnList() {
            when(projetDetailleRepository.findByProjetId(1L))
                    .thenReturn(List.of(new ProjetDetaille()));
 
            assertEquals(1, service.getProjetDetaillesByProjet(1L).size());
        }
 
        @Test
        void assignToProjet_shouldSaveAndReturn() {
            when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(new ProjetDetaille()));
            when(projetRepository.findById(2L)).thenReturn(Optional.of(new Projet()));
            when(projetDetailleRepository.save(any(ProjetDetaille.class)))
                    .thenAnswer(i -> i.getArgument(0));
 
            assertNotNull(service.assignProjetDetailleToProjet(1L, 2L));
            verify(projetDetailleRepository).save(any(ProjetDetaille.class));
        }
    }
}
