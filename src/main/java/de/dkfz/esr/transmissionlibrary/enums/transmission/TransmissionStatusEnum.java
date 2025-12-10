

package de.dkfz.esr.transmissionlibrary.enums.transmission;


/**
 * Enum for the different primary statii of transmissions between the dis components.
 */
public enum TransmissionStatusEnum {
  CANCELED("Der Upload wurde manuel abgebrochen."),
  ERROR("Ein Fehler ist aufgetreten. Der Upload muss erneut gestartet werden."),
  FINISHED("Upload wurde erfolgreich beendet."),
  PROCESSING("Upload wird durchgefuehrt."),
  EXPORTING("Export von Daten an externes System wird durchgefuehrt."),
  TEST("Test"),
  UNKNOWN("Unknown"),
  WAITING("Wartet auf Bearbeitung.");

  /**
   * This value contains a description of the enum in user readable text.
   */
  private final String value;

  /**
   * Constructor
   *
   * @param value Value for a specific Enum
   */
  TransmissionStatusEnum(String value) {
    this.value = value;
  }

  /**
   * This method returns a specific enum by its defined name {@code name}.
   * <p>
   * (For example, the name {@code name} string "CANCELED"  will return the
   * TransmissionStatusEnum.CANCELED)
   *
   * @param name The string representation of the enum
   * @return The enum constant if the string match an enum name
   * @throws IllegalArgumentException if there is no specific enum matching the entered String
   * @throws NullPointerException     if {@code name} is null
   */
  public static TransmissionStatusEnum getEnumByName(String name)
      throws IllegalArgumentException, NullPointerException {
    return TransmissionStatusEnum.valueOf(TransmissionStatusEnum.class, name);
  }

  /**
   * This method returns a specific enum by its defined value {@code value}. The enum is only
   * returned if the value {@code value} string and the value of an enum match exactly.
   * <p>
   * (For example, "Der Upload wurde manuel abgebrochen." is the name of the
   * TransmissionStatusEnum.CANCELED)
   *
   * @param value The string representation of the value of an enum.
   * @return The enum constant if the string match the exact value of an enum.
   * @throws IllegalArgumentException if there is no specific enum matching the entered String
   * @throws NullPointerException     if {@code name} is null
   */
  public static TransmissionStatusEnum getEnumByValue(String value)
      throws IllegalArgumentException, NullPointerException {
    if (value == null) {
      throw new NullPointerException();
    }
    for (TransmissionStatusEnum v : values()) {
      if (v.value.equalsIgnoreCase(value)) {
        return v;
      }
    }
    throw new IllegalArgumentException();
  }

  /**
   * Return the value of an enum as a string. This is a user friendly and readable interpretation of
   * the enum. Don't use this to store the enum, for example in a database, instead of this you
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
