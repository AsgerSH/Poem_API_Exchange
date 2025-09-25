package app.controllers;

import app.config.HibernateConfig;
import app.daos.PoemDAO;
import app.dtos.PoemDTO;
import jakarta.persistence.EntityManagerFactory;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.util.List;
import java.util.Map;

public class PoemController {

    private final EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
    PoemDAO poemDAO = PoemDAO.getInstance(emf);

    private static final Logger logger = LoggerFactory.getLogger(PoemController.class);
    private static final Logger debugLogger = LoggerFactory.getLogger("app");

    public void createPoem(Context ctx) {
        PoemDTO[] poemDTOS = ctx.bodyAsClass(PoemDTO[].class);

        List<PoemDTO> newPoemDTOS = poemDAO.createFromList(poemDTOS);
        ctx.status(HttpStatus.CREATED);
        ctx.json(newPoemDTOS);
    }

    public void getAllPoems(Context ctx) {
        List<PoemDTO> poemDTOS = poemDAO.getAllPoems();
        ctx.status(HttpStatus.OK);
        ctx.json(poemDTOS);
        logger.info("Fetched all poems, count: "  + poemDTOS.size());
    }

    public void getPoemById(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        PoemDTO poemDTO = poemDAO.getById(id);
        if (poemDTO != null) {
            ctx.status(HttpStatus.OK);
            ctx.json(poemDTO);
            logger.info("Fetched poem with id: " + id);
        } else {
            ctx.status(HttpStatus.NOT_FOUND);
            ctx.json(Map.of("error", "Poem with id " + id + " not found"));
            logger.warn("Poem with id " + id + " not found");
    }
    }

    public void updatePoem(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        PoemDTO poemDTO = ctx.bodyAsClass(PoemDTO.class);
        poemDTO = poemDAO.update(id, poemDTO);
        ctx.status(HttpStatus.OK);
        ctx.json(poemDTO);
    }

    public void deletePoem(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        poemDAO.delete(id);
        ctx.result("Poem with id " + id + " deleted");
    }
}
