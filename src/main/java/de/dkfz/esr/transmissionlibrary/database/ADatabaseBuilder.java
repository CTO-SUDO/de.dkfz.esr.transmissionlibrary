
package de.dkfz.esr.transmissionlibrary.database;


import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import de.dkfz.esr.transmissionlibrary.utility.FileFinderUtil;
import de.dkfz.esr.transmissionlibrary.utility.SQLFileReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class collect methods to run SQL scripts
 */
public abstract class ADatabaseBuilder {

  /**
   * The constant logger for all implementations of this class.
   */
  protected final Logger logger = LoggerFactory.getLogger(ADatabaseBuilder.class);

  protected void runSQLScript(Connection connection, String filepath) throws ESRException {
    try (SQLFileReader sqlFileReader = new SQLFileReader(connection)) {
       sqlFileReader.SetAutoCommitOnConnection(false);
      sqlFileReader.ExecuteStatementFile(new File(filepath));
      sqlFileReader.SetAutoCommitOnConnection(true);
    } catch(Exception e) {
      throw new ESRException("Error while running SQL Script file: " + filepath + " .", e);
    }
  }

  protected void runSQLScript(Connection connection,String filepath, String placeholder1, String placeholder2) throws ESRException {
    try (SQLFileReader sqlFileReader = new SQLFileReader(connection)) {
      sqlFileReader.SetAutoCommitOnConnection(false);
      sqlFileReader.ExecuteStatementFile(new File(filepath),placeholder1,placeholder2);
      sqlFileReader.SetAutoCommitOnConnection(true);
    } catch(Exception e) {
      throw new ESRException("Error while running SQL Script file: " + filepath + " .", e);
    }
  }

  protected String getFilePath(String filename, String fallback, String prefix)
      throws ESRException {
    try {
      return FileFinderUtil.findFile(
          "sql" +File.separator + filename,
          prefix, fallback + "WEB-INF").getAbsolutePath();
    } catch (FileNotFoundException e) {
      try {
        return FileFinderUtil.findFile(
            "sql" + File.separator + filename,
            prefix, fallback).getAbsolutePath();
      } catch (FileNotFoundException f) {
        throw new ESRException("Can not find file: " + filename, f);
      }

    }
  }
}
