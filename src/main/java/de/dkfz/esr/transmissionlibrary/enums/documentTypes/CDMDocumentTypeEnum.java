package de.dkfz.esr.transmissionlibrary.enums.documentTypes;


/**
 * This enum represents all cdm document types with their short name as name and long name as
 * value.
 */
public enum CDMDocumentTypeEnum implements IDocumentTypeEnum {

  AB("ab"),
  AB_URO("ab_uro"),
  AB_GASTRO("ab_gastro"),
  AB_GYN("ab_gyn"),
  AB_DERMA("ab_derma"),
  AB_LYM("ab_lym"),
  AB_SAR("ab_sar"),
  AB_MM("ab_mm"),
  AB_MKG("ab_mkg"),
  AB_HNO("ab_hno"),
  AB_NEURO("ab_neuro"),
  AB_RADIO("ab_radio"),
  AB_THOR("ab_thor"),
  AB_CHIR("ab_chir"),
  AB_NEUCHIR("ab_neuchir"),
  AB_BEF("bef"),
  BEF_PATH("bef_path"),
  BEF_LAB("bef_lab"),
  BEF_RAD("bef_rad"),
  BEF_RAD_MRT("bef_rad_mrt"),
  BER_RAD_OT("bef_rad_ct"),
  BEF_RAD_US("bef_rad_us"),
  BEF_RAD_RT("bef_rad_rt"),
  BEF_RAD_MRT_PET("bef_rad_mrt_pet"),
  BEF_RAD_OT_PET("bef_rad_ct_pet"),
  BEF_RAD_MAM("bef_rad_mam"),
  BR("br"),
  BR_ERN("br_ern"),
  BR_SOZ("br_soz"),
  BR_PSYO("br_psyo"),
  BR_SP("br_sp"),
  BER_OP("ber_op"),
  TUSOP("tusop"),
  TUBO("tubo"),
  TUBO_URO("tubo_uro"),
  TUBO_GASTRO("tubo_gastro"),
  TUBO_GYN("tubo_gyn"),
  TUBO_DERMA("tubo_derma"),
  TUBO_LYM("tubo_lym"),
  TUBO_SAR("tubo_sar"),
  TUBO_MM("tubo_mm"),
  TUBO_MKG("tubo_mkg"),
  TUBO_HNO("tubo_hno"),
  TUBO_NEURO("tubo_neuro"),
  TUBO_RADIO("tubo_radio"),
  TUBO_THOR("tubo_thor"),
  TUBO_MOL("tubo_mol"),
  VERL("verl"),
  VERL_URO("verl_uro"),
  VERL_GASTRO("verl_gastro"),
  VERL_GYM("verl_gyn"),
  VERL_DERMA("verl_derma"),
  VERL_LYM("verl_lym"),
  VERL_SAR("verl_sar"),
  VERL_MM("verl_mm"),
  VERL_MKG("verl_mkg"),
  VERL_HNO("verl_hno"),
  VERL_NEURO("verl_neuro"),
  VERL_RADIO("verl_radio"),
  VERL_THOR("verl_thor"),
  VERL_CHIR("verl_chir"),
  VERL_NEUCHIR("verl_neuchir"),
  UNBEKANNT("unbekannt");

  /**
   * Value of an CDMDocumentTypeEnum (Value in brackets).
   */
  private final String value;

  /**
   * Initialize an enum with a specific value.
   *
   * @param value Value for the enum.
   */
  CDMDocumentTypeEnum(String value) {
    this.value = value;
  }

  /**
   * Return a CDMDocumentTypeEnum by the name of the enum. For example. the string "UNBEKANNT"
   * return the enum "UNBEKANNT("unbekannt")".
   *
   * @param name Name of an CDMDocumentTypeEnum as String.
   * @return a specific CDMDocumentTypeEnum.
   */
  public static CDMDocumentTypeEnum getEnumByName(String name) {
    return CDMDocumentTypeEnum.valueOf(CDMDocumentTypeEnum.class, name);
  }

  /**
   * Return a CDMDocumentTypeEnum by the value of the enum. For example. the string "unbekannt"
   * return the enum "UNBEKANNT("unbekannt")". Upper and lower case will be ignored.
   *
   * @param value of an CDMDocumentTypeEnum.
   * @return a specific CDMDocumentTypeEnum.
   */
  public static CDMDocumentTypeEnum getEnumByValue(String value) {
    for (CDMDocumentTypeEnum v : values()) {
      if (v.value.equalsIgnoreCase(value)) {
        return v;
      }
    }
    throw new IllegalArgumentException();
  }

  /**
   * Get the cdm catalogue name for document types.
   *
   * @return "CDM00.Dokumenttypen"
   */
  public static String getCatalogName() {
    return "CDM00.Dokumenttypen";
  }

  /**
   * Return the value of the enum instead of the name.
   *
   * @return value of this CDMDocumentTypeEnum
   */
  @Override
  public String toString() {
    return this.value;
  }
}
