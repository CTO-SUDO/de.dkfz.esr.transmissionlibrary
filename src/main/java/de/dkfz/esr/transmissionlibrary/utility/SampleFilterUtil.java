
package de.dkfz.esr.transmissionlibrary.utility;


import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import java.util.ArrayList;
import java.util.List;

public final class SampleFilterUtil {

  private SampleFilterUtil() {
    throw new UnsupportedOperationException();
  }

  public static List <String> getSourcesFromOrganisation(String organisation,
      List <String> systemIds)
      throws ESRException {
    if (organisation == null && (systemIds == null ||systemIds.size() == 0)) {
      throw new ESRException("No organisation or systems defined.");
    }
    List <String> sourceIds = new ArrayList <>();
    if (systemIds.size() != 0) {
      for (String sid : systemIds) {
        try {
          sourceIds.add(sid);
        } catch (IllegalArgumentException e) {
          throw new ESRException("Unknown Source Id.", e);
        }
      }
    } else {
      sourceIds.add("MAINZ");
      switch (organisation) {
        case "DKFZ":
          sourceIds.add("KKR_S");
          sourceIds.add("MA_MB");
          sourceIds.add("MA_OS");
          sourceIds.add("SLIMS");
          sourceIds.add("MA_FT");
          sourceIds.add("MA_GP");
          sourceIds.add("MA_SL");
          break;
        case "MASTER":
          sourceIds.add("MA_OS");
          sourceIds.add("MA_SL");
          sourceIds.add("MA_FT");
          sourceIds.add("MA_GP");
          break;
        case "MASTER_BIOINFORMATIK":
          sourceIds.add("MA_MB");
          break;
        case "UKHD":
          sourceIds.add("ISHHD");
          sourceIds.add("SLIMS");
          break;
        case "UNITE":
          sourceIds.add("N2M2_");
          break;
        case "ICGC":
          sourceIds.add("ICGC0");
          break;
        case "ICGC_BIOINFORMATIK":
          sourceIds.add("ICGCG");
          sourceIds.add("ICGC0");
          break;
        case "ACCC":
          sourceIds.add("AC3OS");
          break;
        case "MASTER_DNA":
        case "MASTER_RNA":
          sourceIds.add("MA_MB");
          sourceIds.add("MA_OS");
          break;
        case "UNITE_BIOINFORMATIK":
          sourceIds.add("N2M2G");
          sourceIds.add("N2M2_");
          break;
        case "HAEMA":
          sourceIds.add("HAEMA");
          break;
        case "TEST":
          sourceIds.add("TEST0");
          break;
        default:
          throw new ESRException("The system "+organisation.toString()+" is not valid.");
      }
    }
    return sourceIds;
  }

}
