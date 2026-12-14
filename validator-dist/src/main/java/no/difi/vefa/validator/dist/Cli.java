package no.difi.vefa.validator.dist;

import java.util.Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Cli
{
  public static final String LOG_PREFIX = "[phax@VEFA Validator] ";
  private static final String COMMAND_BUILD = "build";
  private static final String COMMAND_TESTER = "tester";
  private static final Logger log = LoggerFactory.getLogger (Cli.class);

  public static void main (final String... args) throws Exception
  {
    if (args.length == 0)
    {
      log.error (LOG_PREFIX + "No command specified.");
      System.exit (1);
    }

    final String [] realArgs = Arrays.copyOfRange (args, 1, args.length);

    switch (args[0])
    {
      case COMMAND_BUILD -> no.difi.vefa.validator.build.Cli.main (realArgs);
      case COMMAND_TESTER -> no.difi.vefa.validator.tester.Cli.main (realArgs);
      default ->
      {
        log.error (LOG_PREFIX +
                   "Unknown command: '" +
                   args[0] +
                   "'. Valid commands are: " +
                   COMMAND_BUILD +
                   " and " +
                   COMMAND_TESTER);
        System.exit (1);
      }
    }
  }
}
