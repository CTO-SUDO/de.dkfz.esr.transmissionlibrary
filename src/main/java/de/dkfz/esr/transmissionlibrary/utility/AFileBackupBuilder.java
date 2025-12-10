
package de.dkfz.esr.transmissionlibrary.utility;


import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AFileBackupBuilder {

  protected final Logger logger = LoggerFactory.getLogger(AFileBackupBuilder.class);

  protected void makeBackup(String backupPath, String sourceFilePath) throws ESRException {
    Path backupdirectoryPath = Paths.get(backupPath);
    File backupFolder = new File(backupdirectoryPath.toString());
    if (!Files.exists(backupdirectoryPath) && !backupFolder.mkdirs()) {
      throw new ESRException(
          "Can not create or enter Backup Directory.");
    }
    copyAllFiles(new File(sourceFilePath), backupFolder);
  }

  protected void copyAllFiles(File sourcedirectory, File targetDirectory) throws ESRException {
    try {
      File[] files = null;
      try {
        files = sourcedirectory.listFiles();
      } catch (NullPointerException e) {
        logger.info("There are no files to copy in: " + sourcedirectory + ".");
        return;
      }
      if (files != null) {
        for (File file : files) {
          if (!file.isDirectory()) {
            FileUtils.copyFileToDirectory(file, targetDirectory);
          } else {
            copyAllFiles(file, new File(targetDirectory.getAbsolutePath() + "_" + file.getName()));
          }
        }
      }
    } catch (Exception e) {
      logger.error(
          "Error while copying files from " + sourcedirectory.getPath() + " to " + targetDirectory
              .getPath() + ".");
      throw new ESRException(
          "Error while copying files from " + sourcedirectory.getPath() + " to " + targetDirectory
              .getPath() + ".", e);
    }
  }
}
