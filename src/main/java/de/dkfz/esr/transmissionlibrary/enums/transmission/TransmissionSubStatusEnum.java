

package de.dkfz.esr.transmissionlibrary.enums.transmission;


/**
 * Enum for the different secondary statii of transmissions between the dis components.
 */
public enum TransmissionSubStatusEnum {

  INITIAL("Initializing data load."),
  WAITING("Wait for start of transmission."),
  DB_VIEWS("Create database views."),
  STRUCTURE("Create json structure."),
  CONFIG_DATA("Create configuration files."),
  CSV_DATA("Create csv files."),
  MRI_DOCS("Create documents for MRI."),
  VCF_DATA("Create vcf files."),
  JSON_DATA("Create json files."),
  XML_DATA("Create xml files."),
  DEL_DATA("Delete old data."),
  UPLOAD("Upload data in target system."),
  EXPORT("Export data."),
  TEST("Test."),
  VT("Create virtual table."),
  CLEANUP("Clean up temporary files."),
  CLEANUP_STAGE("Clean up staging files."),
  ERROR("An error occurred."),
  EXTRACTING("Extracting files."),
  CONTACT("Contact next module."),
  SHA("Check sha of files."),
  MANIFEST("Check manifest file."),
  UNZIP("Unzip files."),
  STAGING("Unzip files."),
  INDEX("Indexing database."),
  REINDEX("Reindexing database."),
  IMPORT("Import data."),
  UPLOAD_REFCODES("Upload RefCodes."),
  CREATE_REFCODES("Create RefCodes."),
  METADATA("Create Metadata."),
  ENCRYPT("Encrypt data."),
  UNKNOWN("Unknown"),
  FINISHED("Upload finished successfully.");

  /**
   * This value contains a description of the enum in user readable text.
   */
  private final String value;

  /**
   * Constructor
   *
   * @param value Value for a specific Enum
   */
  TransmissionSubStatusEnum(String value) {
    this.value = value;
  }

  /**
   * This method returns a specific enum by its defined name {@code name}.
   * <p>
   * (For example, the name {@code name} string "WAITING" will return the
   * TransmissionSubStatusEnum.CANCELED)
   *
   * @param name The string representation of the enum
   * @return The enum constant if the string match an enum name
   * @throws IllegalArgumentException if there is no specific enum matching the entered String
   * @throws NullPointerException     if {@code name} is null
   */
  public static TransmissionSubStatusEnum getEnumByName(String name)
      throws IllegalArgumentException, NullPointerException {
    return TransmissionSubStatusEnum.valueOf(TransmissionSubStatusEnum.class, name);
  }

  /**
   * This method returns a specific enum by its defined value {@code value}. The enum is only
   * returned if the value {@code value} string and the value of an enum match exactly.
   * <p>
   * (For example, "Der Upload wurde manuel abgebrochen." is the name of the
   * TransmissionStatusEnum.CANCELED)
   *
   * @param value The string representation of the value of an enum
   */
  public static TransmissionSubStatusEnum getEnumByValue(String value)
      throws IllegalArgumentException, NullPointerException {
    if (value == null) {
      throw new NullPointerException();
    }
    for (TransmissionSubStatusEnum v : values()) {
      if (v.value.equalsIgnoreCase(value)) {
        return v;
      }
    }
    throw new IllegalArgumentException();
  }

  /**
   * Return the value of an enum as a string. This is a user friendly and readable interpretation of
   * the Enum. Don't use this to store the enum, for example in a database, instead of this you
   * should use getName() {@link #getName} in such a case.
   *
   * @return value of this enum as a string
   */
  @Override
  public String toString() {
    return this.value;
  }

  /**
   * Return the name of this enum as a string. This could be used for database entries of the
   * TransmissionStatusEnum.
   * <p>
   * For user information, you should always prefer the toString() {@link #toString} method, which
   * implements a more readable representation of this enum.
   *
   * @return the name of this enum
   */
  public String getName() {
    return this.name();
  }
}
