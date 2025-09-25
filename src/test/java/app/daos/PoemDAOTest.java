package app.daos;

import app.config.HibernateConfig;
import app.dtos.PoemDTO;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PoemDAOTest {

    private static EntityManagerFactory emf;
    private static PoemDAO dao;

    @BeforeAll
    static void setup() {
        emf = HibernateConfig.getEntityManagerFactoryForTest();
        dao = PoemDAO.getInstance(emf);
    }

    @BeforeEach
    void clearDb() {
        dao.deleteAll();
    }

//    @Test
//    void testCreateAndGetById() {
//        PoemDTO dto = new PoemDTO(null, "Alice", 42);
//        PoemDTO saved = dao.create(dto);
//
//        assertNotNull(saved.getId());
//        assertEquals("Alice", saved.getUserName());
//
//        PoemDTO fetched = dao.getById(saved.getId());
//        assertEquals(saved.getUserName(), fetched.getUserName());
//    }

//    @Test
//    void testGetAllPoems() {
//        dao.create(new PoemDTO(null, "A", 1));
//        dao.create(new PoemDTO(null, "B", 2));
//
//        List<PoemDTO> list = dao.getAllPoems();
//        assertEquals(2, list.size());
//    }

//    @Test
//    void testUpdateSample() {
//        PoemDTO saved = dao.create(new PoemDTO(null, "C", 3));
//        PoemDTO updated = dao.update(saved.getId(), new PoemDTO(null, "Charlie", 33));
//
//        assertEquals("Charlie", updated.getUserName());
//        assertEquals(33, updated.getSampleNumber());
//    }

//    @Test
//    void testDeleteSample() {
//        PoemDTO saved = dao.create(new PoemDTO(null, "D", 4));
//        dao.delete(saved.getId());
//
//        assertNull(dao.getById(saved.getId()));
//    }
}
