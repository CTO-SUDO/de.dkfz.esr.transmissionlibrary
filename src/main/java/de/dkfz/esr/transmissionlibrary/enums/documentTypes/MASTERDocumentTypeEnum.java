package de.dkfz.esr.transmissionlibrary.enums.documentTypes;


/**
 * This enum represents all master document types with their short name as name and long name as
 * value.
 */
public enum MASTERDocumentTypeEnum implements IDocumentTypeEnum {

  ANMELDUNG("01_Anmeldung"),
  ARZTBRIEFE("02_Arztbriefe"),
  BILDGEBUNG("03_Bildgebung"),
  EMAIL("04_Email"),
  PATHOLOGIE("05_Pathologie"),
  LABOR("06_Labor"),
  CRF("07_CRF"),
  MASTER_MRT("08_MASTER-MRT"),
  TUMORBOARD("09_Tumorboard"),
  UNBEKANNT("Unbekannt");

  /**
   * Value of an MASTERDocumentTypeEnum (Value in brackets).
   */
  private final String value;

  /**
   * Initialize an enum with a specific value.
   *
   * @param value Value for the enum.
   */
  MASTERDocumentTypeEnum(String value) {
    this.value = value;
  }

  /**
   * Return a MASTERDocumentTypeEnum by the name of the enum. For example. the string "TUMORBOARD"
   * return the enum "TUMORBOARD("09_Tumorboard")".
   *
   * @param name Name of an MASTERDocumentTypeEnum as String.
   * @return a specific MASTERDocumentTypeEnum.
   */
  public static MASTERDocumentTypeEnum getEnumByName(String name) {
    return MASTERDocumentTypeEnum.valueOf(MASTERDocumentTypeEnum.class, name);
  }

  /**
   * Return a MASTERDocumentTypeEnum by the value of the enum. For example. the string
   * "09_Tumorboard" return the enum "TUMORBOARD("09_Tumorboard")". Upper and lower case will be
   * ignored.
   *
   * @param value of an MASTERDocumentTypeEnum.
   * @return a specific MASTERDocumentTypeEnum.
   */
  public static MASTERDocumentTypeEnum getEnumByValue(String value) {
    for (MASTERDocumentTypeEnum v : values()) {
      if (v.value.equalsIgnoreCase(value)) {
        return v;
      }
    }
    throw new IllegalArgumentException();
  }


  /**
   * Get the mri catalogue name for document types.
   *
   * @return "MA_FT.Dokumenttypen"
   */
  public static String getCatalogName() {
    return "MA_FT.Dokumenttypen";
  }

  /**
   * Return the value of the enum instead of the name.
   *
   * @return value of this MASTERDocumentTypeEnum.
   */
  @Override
  public String toString() {
    return this.value;
  }

}
