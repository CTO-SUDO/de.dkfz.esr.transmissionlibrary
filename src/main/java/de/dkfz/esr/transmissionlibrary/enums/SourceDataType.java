

package de.dkfz.esr.transmissionlibrary.enums;


/**
 * Predefined date patterns for the usage in worker classes.
 */
public enum SourceDataType {

  GENOMIC("Genomic data"),
  CLINICAL("Clinical data"),
  PATIENT("Patient data"),
  OBSERVATION("Observation data"),
  DOCUMENTS("Documents");

  /**
   * Value of an DatePattern (Value in brackets).
   */
  private final String value;

  /**
   * Initialize an enum with a specific value.
   *
   * @param value Value for the enum.
   */
  SourceDataType(String value) {
    this.value = value;
  }

  /**
   * Return a DatePattern by the name of the enum.
   * For example. the string "UK_DATE" return the enum "UK_DATE("dd/MM/yyyy")".
   *
   * @param name Name of an DatePattern as String.
   *
   * @return a specific DatePattern.
   */
  public static SourceDataType getEnumByName(String name) {
    return SourceDataType.valueOf(SourceDataType.class, name);
  }

  /**
   * Return a DatePattern by the value of the enum.
   * For example. the string "dd/MM/yyyy" return the enum "UK_DATE("dd/MM/yyyy")".
   * Upper and lower case will be ignored.
   *
   * @param value of an DatePattern.
   *
   * @return a specific DatePattern.
   */
  public static SourceDataType getEnumByValue(String value) {
    for (SourceDataType v : values()) {
      if (v.value.equalsIgnoreCase(value)) {
        return v;
      }
    }
    throw new IllegalArgumentException();
  }


  /**
   * Return the value of the enum instead of the name.
   *
   * @return value of this DatePattern
   */
  @Override
  public String toString() {
    return this.value;
  }
}
