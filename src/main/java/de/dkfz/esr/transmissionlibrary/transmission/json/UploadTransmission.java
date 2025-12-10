package de.dkfz.esr.transmissionlibrary.transmission.json;


/**
 * Specialized transmission class for file upload operations.
 * Extends {@link Transmission} and adds fields for file upload metadata,
 * including AES encryption key, filename, and number of files.
 *
 * <p>This class is used for transmissions that involve uploading files to external systems.
 *
 * @author CTO SUDO
 */
public class UploadTransmission extends Transmission {

  private String aeskey;
  private int numberoffiles;

  private String filename;

  public String getAeskey() {
    return aeskey;
  }

  public void setAeskey(String aeskey) {
    this.aeskey = aeskey;
  }

  public int getNumberoffiles() {
    return numberoffiles;
  }

  public void setNumberoffiles(int numberoffiles) {
    this.numberoffiles = numberoffiles;
  }

  public String getFilename() {
    return filename;
  }

  public void setFilename(String filename) {
    this.filename = filename;
  }

  public UploadTransmission() {
  }


}
