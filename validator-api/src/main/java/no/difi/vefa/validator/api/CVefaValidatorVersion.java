package no.difi.vefa.validator.api;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.version.BuildVersionInfo;

/**
 * Contains the version of the vefa-validator library.
 *
 * @author Philip Helger
 * @since 2.5.0
 */
@Immutable
public final class CVefaValidatorVersion
{
  /** Current version - from properties file */
  public static final String BUILD_VERSION;
  /** Build timestamp - from properties file */
  public static final String BUILD_TIMESTAMP;

  static
  {
    final BuildVersionInfo aInfo = BuildVersionInfo.readFromClassPath (CVefaValidatorVersion.class,
                                                                       "vefa-validator-version.properties");
    BUILD_VERSION = aInfo.getVersion ();
    BUILD_TIMESTAMP = aInfo.getTimestamp ();
  }

  private CVefaValidatorVersion ()
  {}
}
