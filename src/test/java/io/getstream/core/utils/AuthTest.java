package io.getstream.core.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.auth0.jwt.JWT;
import java.util.Date;
import org.junit.Test;

public class AuthTest {
  @Test
  public void frontendTokenCarriesUserID() {
    String token = Auth.buildFrontendToken("secret", "john").toString();
    assertEquals("john", JWT.decode(token).getClaim("user_id").asString());
  }

  @Test
  public void frontendTokenRequiresUserID() {
    for (String userID : new String[] {null, ""}) {
      assertThrows(
          IllegalArgumentException.class, () -> Auth.buildFrontendToken("secret", userID));
      assertThrows(
          IllegalArgumentException.class,
          () -> Auth.buildFrontendToken("secret", userID, new Date()));
    }
  }
}
