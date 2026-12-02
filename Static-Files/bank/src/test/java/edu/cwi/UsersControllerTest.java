package edu.cwi;

import static io.javalin.apibuilder.ApiBuilder.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;
import org.junit.jupiter.api.Test;

class UsersControllerTest {

  @Test
  void getUserReturns200() {
    Javalin app = Javalin.create(config -> {
      config.routes.apiBuilder(() -> {
        path("/users", () -> {
          crud("/{id}", new UsersController());
        });
      });
    });

    JavalinTest.test(app, (server, client) -> {
      var response = client.get("/users/1");
      assertEquals(200, response.code());
    });
  }
}
