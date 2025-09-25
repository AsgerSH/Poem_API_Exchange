package app.routes;

import app.controllers.PoemController;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.*;


public class PoemRoutes {
    PoemController controller = new PoemController();

    public EndpointGroup getRoutes(){
        return () -> {
            get("/", controller::getAllPoems);
            get("/{id}", controller::getPoemById);
            post("/", controller::createPoem);
            put("/{id}", controller::updatePoem);
            delete("/{id}", controller::deletePoem);
        };
    }
}
