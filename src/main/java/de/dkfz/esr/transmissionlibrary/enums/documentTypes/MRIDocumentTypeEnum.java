package de.dkfz.esr.transmissionlibrary.enums.documentTypes;


/**
 * This enum represents all mri document types with their short name as name and long name as
 * value.
 */
public enum MRIDocumentTypeEnum implements IDocumentTypeEnum {

  PATH("PATH");

  /**
   * Value of an MRIDocumentTypeEnum (Value in brackets).
   */
  private final String value;

  /**
   * Initialize an enum with a specific value.
   *
   * @param value Value for the enum.
   */
  MRIDocumentTypeEnum(String value) {
    this.value = value;
  }

  /**
   * Return a MRIDocumentTypeEnum by the name of the enum. For example. the string "PATH" return the
   * enum "PATH("PATH")".
   *
   * @param name Name of an MRIDocumentTypeEnum as String.
   * @return a specific MRIDocumentTypeEnum.
   */
  public static MRIDocumentTypeEnum getEnumByName(String name) {
    return MRIDocumentTypeEnum.valueOf(MRIDocumentTypeEnum.class, name);
  }

  /**
   * Return a MRIDocumentTypeEnum by the value of the enum. For example. the string "PATH" return
   * the enum "PATH("PATH")". Upper and lower case will be ignored.
   *
   * @param value of an MRIDocumentTypeEnum.
   * @return a specific MRIDocumentTypeEnum.
   */
  public static MRIDocumentTypeEnum getEnumByValue(String value) {
    for (MRIDocumentTypeEnum v : values()) {
      if (v.value.equalsIgnoreCase(value)) {
        return v;
      }
    }
    throw new IllegalArgumentException();
  }

  /**
   * Get the mri catalogue name for document types.
   *
   * @return "MRI00.Dokumenttypen"
   */
  public static String getCatalogName() {
    return "MRI00.Dokumenttypen";
  }

  /**
   * Return the value of the enum instead of the name.
   *
   * @return value of this MRIDocumentTypeEnum
   */
  @Override
  public String toString() {
    return this.value;
  }
}
