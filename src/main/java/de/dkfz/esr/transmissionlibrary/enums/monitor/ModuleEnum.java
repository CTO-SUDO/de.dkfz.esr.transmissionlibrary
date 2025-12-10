

package de.dkfz.esr.transmissionlibrary.enums.monitor;


public enum ModuleEnum {
  DIS_IMPORTER("DIS Importer"),
  DIS_CLIENT("DIS Client"),
  DIS_SOURCE_WORKER("DIS Source Worker"),
  DIS_TARGET_WORKER("DIS Target Worker"),
  DIS_EXTRACTOR("DIS Extractor"),
  DIS_TABLEAU_WORKER("DIS Tableau Worker"),
  TEST("Test");

  private final String value;

  ModuleEnum(String value) {
    this.value = value;
  }

  public static ModuleEnum getEnumByName(String name)
      throws IllegalArgumentException, NullPointerException {
    return ModuleEnum.valueOf(ModuleEnum.class, name);
  }

  public static ModuleEnum getEnumByValue(String value)
      throws IllegalArgumentException, NullPointerException {
    if (value == null) {
      throw new NullPointerException();
    }
    for (ModuleEnum v : values()) {
      if (v.value.equalsIgnoreCase(value)) {
        return v;
      }
    }
    throw new IllegalArgumentException();
  }

  @Override
  public String toString() {
    return this.value;
  }

  public String getName() {
    return this.name();
  }

}
