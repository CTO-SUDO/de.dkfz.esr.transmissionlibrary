package de.dkfz.esr.transmissionlibrary.documentTypes;


import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import de.dkfz.esr.transmissionlibrary.enums.documentTypes.CDMDocumentTypeEnum;
import de.dkfz.esr.transmissionlibrary.enums.documentTypes.IDocumentTypeEnum;
import de.dkfz.esr.transmissionlibrary.enums.documentTypes.MASTERDocumentTypeEnum;
import de.dkfz.esr.transmissionlibrary.enums.documentTypes.MRIDocumentTypeEnum;

/**
 * This class mapps document type enums from one type into another
 */
public class DocumentTypeUtil {

  /**
   * Maps a MASTERDocumentTypeEnum to a CDMDocumentTypeEnum
   *
   * @param master The MASTERDocumentTypeEnum to map.
   * @return the mapped CDMDocumentTypeEnum.
   */
  public static CDMDocumentTypeEnum getCDMTypeFromMASTERType(MASTERDocumentTypeEnum master) {
    switch (master) {
      case ANMELDUNG:
        return CDMDocumentTypeEnum.UNBEKANNT;
      case ARZTBRIEFE:
        return CDMDocumentTypeEnum.AB;
      case EMAIL:
        return CDMDocumentTypeEnum.UNBEKANNT;
      case PATHOLOGIE:
        return CDMDocumentTypeEnum.BEF_PATH;
      case LABOR:
        return CDMDocumentTypeEnum.BEF_LAB;
      case CRF:
        return CDMDocumentTypeEnum.UNBEKANNT;
      case MASTER_MRT:
        return CDMDocumentTypeEnum.BEF_RAD_MRT;
      case TUMORBOARD:
        return CDMDocumentTypeEnum.TUBO_MOL;
      case BILDGEBUNG:
        return CDMDocumentTypeEnum.BEF_RAD;
      default:
        return CDMDocumentTypeEnum.UNBEKANNT;
    }
  }

  /**
   * Maps a MRIDocumentTypeEnum to a CDMDocumentTypeEnum
   *
   * @param cdm The CDMDocumentTypeEnum to map.
   * @return the mapped MRIDocumentTypeEnum.
   */
  public static MRIDocumentTypeEnum getMRITypeFromCDMType(CDMDocumentTypeEnum cdm) {
    switch (cdm) {
      case AB:
        return MRIDocumentTypeEnum.PATH;
      case AB_URO:
        return MRIDocumentTypeEnum.PATH;
      case AB_GASTRO:
        return MRIDocumentTypeEnum.PATH;
      case AB_GYN:
        return MRIDocumentTypeEnum.PATH;
      case AB_DERMA:
        return MRIDocumentTypeEnum.PATH;
      case AB_LYM:
        return MRIDocumentTypeEnum.PATH;
      case AB_SAR:
        return MRIDocumentTypeEnum.PATH;
      case AB_MM:
        return MRIDocumentTypeEnum.PATH;
      case AB_MKG:
        return MRIDocumentTypeEnum.PATH;
      case AB_HNO:
        return MRIDocumentTypeEnum.PATH;
      case AB_NEURO:
        return MRIDocumentTypeEnum.PATH;
      case AB_RADIO:
        return MRIDocumentTypeEnum.PATH;
      case AB_THOR:
        return MRIDocumentTypeEnum.PATH;
      case AB_CHIR:
        return MRIDocumentTypeEnum.PATH;
      case AB_NEUCHIR:
        return MRIDocumentTypeEnum.PATH;
      case AB_BEF:
        return MRIDocumentTypeEnum.PATH;
      case BEF_PATH:
        return MRIDocumentTypeEnum.PATH;
      case BEF_LAB:
        return MRIDocumentTypeEnum.PATH;
      case BEF_RAD:
        return MRIDocumentTypeEnum.PATH;
      case BEF_RAD_MRT:
        return MRIDocumentTypeEnum.PATH;
      case BER_RAD_OT:
        return MRIDocumentTypeEnum.PATH;
      case BEF_RAD_US:
        return MRIDocumentTypeEnum.PATH;
      case BEF_RAD_RT:
        return MRIDocumentTypeEnum.PATH;
      case BEF_RAD_MRT_PET:
        return MRIDocumentTypeEnum.PATH;
      case BEF_RAD_OT_PET:
        return MRIDocumentTypeEnum.PATH;
      case BEF_RAD_MAM:
        return MRIDocumentTypeEnum.PATH;
      case BR:
        return MRIDocumentTypeEnum.PATH;
      case BR_ERN:
        return MRIDocumentTypeEnum.PATH;
      case BR_SOZ:
        return MRIDocumentTypeEnum.PATH;
      case BR_PSYO:
        return MRIDocumentTypeEnum.PATH;
      case BR_SP:
        return MRIDocumentTypeEnum.PATH;
      case BER_OP:
        return MRIDocumentTypeEnum.PATH;
      case TUSOP:
        return MRIDocumentTypeEnum.PATH;
      case TUBO:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_URO:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_GASTRO:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_GYN:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_DERMA:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_LYM:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_SAR:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_MM:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_MKG:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_HNO:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_NEURO:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_RADIO:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_THOR:
        return MRIDocumentTypeEnum.PATH;
      case TUBO_MOL:
        return MRIDocumentTypeEnum.PATH;
      case VERL:
        return MRIDocumentTypeEnum.PATH;
      case VERL_URO:
        return MRIDocumentTypeEnum.PATH;
      case VERL_GASTRO:
        return MRIDocumentTypeEnum.PATH;
      case VERL_GYM:
        return MRIDocumentTypeEnum.PATH;
      case VERL_DERMA:
        return MRIDocumentTypeEnum.PATH;
      case VERL_LYM:
        return MRIDocumentTypeEnum.PATH;
      case VERL_SAR:
        return MRIDocumentTypeEnum.PATH;
      case VERL_MM:
        return MRIDocumentTypeEnum.PATH;
      case VERL_MKG:
        return MRIDocumentTypeEnum.PATH;
      case VERL_HNO:
        return MRIDocumentTypeEnum.PATH;
      case VERL_NEURO:
        return MRIDocumentTypeEnum.PATH;
      case VERL_RADIO:
        return MRIDocumentTypeEnum.PATH;
      case VERL_THOR:
        return MRIDocumentTypeEnum.PATH;
      case VERL_CHIR:
        return MRIDocumentTypeEnum.PATH;
      case VERL_NEUCHIR:
        return MRIDocumentTypeEnum.PATH;
      case UNBEKANNT:
        return MRIDocumentTypeEnum.PATH;
      default:
        return MRIDocumentTypeEnum.PATH;
    }
  }

  /**
   * @param sourceEnum
   * @return
   */
  public static CDMDocumentTypeEnum getCDMTypeFromSourceType(IDocumentTypeEnum sourceEnum)
      throws ESRException {
    if (sourceEnum instanceof MASTERDocumentTypeEnum) {
      return getCDMTypeFromMASTERType((MASTERDocumentTypeEnum) sourceEnum);
    } else {
      throw new ESRException("Class is not a known document enum type.");
    }
  }

  /**
   * ToDo Schönere Lösung suchen, welche das konkrete Enum erzeugt
   */
  public static IDocumentTypeEnum getDocumentTypeEnum(String catalogName) throws ESRException {
    if (CDMDocumentTypeEnum.getCatalogName().contains(catalogName)) {
      return CDMDocumentTypeEnum.UNBEKANNT;
    } else if (MRIDocumentTypeEnum.getCatalogName().contains(catalogName)) {
      return MRIDocumentTypeEnum.PATH;
    } else if (MASTERDocumentTypeEnum.getCatalogName().contains(catalogName)) {
      return MASTERDocumentTypeEnum.UNBEKANNT;
    } else {
      throw new ESRException("There is no document type enum with this name.");
    }
  }
}
