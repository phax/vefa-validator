package no.difi.vefa.validator.api;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Test class for class {@link CVefaValidatorVersion}.
 *
 * @author Philip Helger
 */
public final class CVefaValidatorVersionTest
{
  @Test
  public void testBasic ()
  {
    assertNotNull (CVefaValidatorVersion.BUILD_VERSION);
    assertNotEquals ("undefined", CVefaValidatorVersion.BUILD_VERSION);
    assertFalse (CVefaValidatorVersion.BUILD_VERSION.contains ("${"));
    assertNotNull (CVefaValidatorVersion.BUILD_TIMESTAMP);
    assertNotEquals ("undefined", CVefaValidatorVersion.BUILD_TIMESTAMP);
    assertFalse (CVefaValidatorVersion.BUILD_TIMESTAMP.contains ("${"));
  }
}
