package app.daos;

import app.dtos.PoemDTO;
import app.entities.Poem;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;

public class PoemDAO {

    private static PoemDAO instance;
    private static EntityManagerFactory emf;

    private PoemDAO() {}

    public static PoemDAO getInstance(EntityManagerFactory emf) {
        if (instance == null) {
            instance = new PoemDAO();
            PoemDAO.emf = emf;
        }
        return instance;
    }

    public List<PoemDTO> getAllPoems() {
        try (var em = emf.createEntityManager()) {
            TypedQuery<Poem> query = em.createQuery("SELECT p FROM Poem p", Poem.class);
            return PoemDTO.toDTOList(query.getResultList());
        }
    }

    public PoemDTO create(PoemDTO dto) {
        var entity = new Poem(dto);
        try (var em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            tx.begin();
            em.persist(entity);
            tx.commit();
            return new PoemDTO(entity);
        }
    }

    public List<PoemDTO> createFromList(PoemDTO[] dtos) {
        List<PoemDTO> createdList = new ArrayList<>();
        for (PoemDTO dto : dtos) {
            createdList.add(create(dto));
        }
        return createdList;
    }

    public PoemDTO getById(int id) {
        try (var em = emf.createEntityManager()) {
            var entity = em.find(Poem.class, id);
            return (entity != null) ? new PoemDTO(entity) : null;
        }
    }

    // Note: returns null if entity not found
    public PoemDTO update(int id, PoemDTO dto) {
        try (var em = emf.createEntityManager()) {
            Poem entity = em.find(Poem.class, id);
            if (entity != null) {
                var tx = em.getTransaction();
                tx.begin();
                entity.setId(dto.getId());
                entity.setTitle(dto.getTitle());
                entity.setText(dto.getText());
                entity.setAuthor(dto.getAuthor());
                em.merge(entity);
                tx.commit();
                return new PoemDTO(entity);
            }
            return null;
        }
    }

    public void delete(int id) {
        try (var em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            tx.begin();
            var entity = em.find(Poem.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            tx.commit();
        }
    }

    public void deleteAll() {
        try (var em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            tx.begin();
            em.createQuery("DELETE FROM Poem").executeUpdate();
            tx.commit();
        }
    }
}
