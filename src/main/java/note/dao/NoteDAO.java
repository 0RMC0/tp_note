package note.dao;

import note.model.Note;
import note.model.Candidat;
import note.model.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoteDAO extends JpaRepository<Note, Long> {
    List<Note> findByCandidatAndMatiere(Candidat candidat, Matiere matiere);
    List<Note> findByCandidatAndMatiereOrderByCorrecteurIdAsc(Candidat candidat, Matiere matiere);
}
