package app.routes;

import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.get;
import static io.javalin.apibuilder.ApiBuilder.path;

public class Routes {

private PoemRoutes poemRoutes = new PoemRoutes();
private PoemsRoutes poemsRoutes = new PoemsRoutes();

public EndpointGroup getRoutes() {
    return () -> {
        get("/", ctx -> ctx.result("Hello World"));
        path("/poem", poemRoutes.getRoutes());
        path("/poems", poemsRoutes.getRoutes());
    };
}
}
