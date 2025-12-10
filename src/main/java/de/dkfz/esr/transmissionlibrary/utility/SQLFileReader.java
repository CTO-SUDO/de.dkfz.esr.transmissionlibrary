package de.dkfz.esr.transmissionlibrary.utility;


import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import jcifs.smb.SmbFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 */
public class SQLFileReader implements AutoCloseable {

	private final Logger logger = LoggerFactory.getLogger(SQLFileReader.class);

	private final Connection connection;

	/**
	 * @param connection
	 */
	public SQLFileReader(Connection connection) {
		this.connection = connection;
	}

	/**
	 * @param sqlStatementFile
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 * @throws IOException
	 */
	public void ExecuteStatementFile(File sqlStatementFile)
			throws SQLException, IOException {
		ExecuteStatements(ReadFile(sqlStatementFile));
	}

	/**
	 * @param sqlStatementFile
	 * @param placeholder1
	 * @param placeholder2
	 * @throws SQLException
	 * @throws IOException
	 */
	public void ExecuteStatementFile(File sqlStatementFile, String placeholder1, String placeholder2)
			throws SQLException, IOException {
		ExecuteStatements(ReadFile(sqlStatementFile), placeholder1, placeholder2);
	}

	/**
	 * @param sqlStatementFile
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 * @throws IOException
	 */
	public void ExecuteStatementFile(SmbFile sqlStatementFile)
			throws SQLException, IOException {
		ExecuteStatements(ReadFile(sqlStatementFile));
	}

	/**
	 * @param sqlStatements
	 * @throws ClassNotFoundException
	 * @throws SQLException
	 */
	public void ExecuteStatements(String[] sqlStatements) throws SQLException {
		for (String sqlStatement : sqlStatements) {
			if (!sqlStatement.endsWith(";")) {
				sqlStatement = sqlStatement + ";";
			}
			ExecuteStatement(sqlStatement);
		}
	}

	/**
	 * @param sqlStatements
	 * @param placeholder1
	 * @param placeholder2
	 * @throws SQLException
	 */
	public void ExecuteStatements(String[] sqlStatements, String placeholder1, String placeholder2)
			throws SQLException {
		for (String sqlStatement : sqlStatements) {
			if (!sqlStatement.endsWith(";")) {
				sqlStatement = sqlStatement + ";";
			}
			ExecuteStatement(sqlStatement.replace("<placeholder1>", placeholder1)
					.replace("<placeholder2>", placeholder2));
		}
	}

	/**
	 * @param sqlStatement
	 * @throws SQLException
	 * @throws ClassNotFoundException
	 */
	public void ExecuteStatement(String sqlStatement) throws SQLException {
		Statement stmt = connection.createStatement();
		sqlStatement = sqlStatement.replaceAll("--[^-]*--", "");
		logger.info("Run sql statement: " + sqlStatement);
		stmt.execute(sqlStatement);
		connection.commit();
	}

	/**
	 * @param file
	 * @return
	 * @throws IOException
	 */
	public String[] ReadFile(SmbFile file) throws IOException {
		StringBuilder text = new StringBuilder();
		try (BufferedReader reader = new BufferedReader(
				new InputStreamReader(file.getInputStream(), StandardCharsets.ISO_8859_1))) {
			String line;
			while ((line = reader.readLine()) != null) {
				text.append(line.trim() + " ");
			}
		}
		List<String> textList = new ArrayList<>();
		for (String string : text.toString().split(";;")) {
			if (!StringUtil.isEmpty(string)) {
				textList.add(string);
			}
		}
		return textList.toArray(new String[textList.size()]);
	}

	/**
	 * @param file
	 * @return
	 * @throws IOException
	 */
	public String[] ReadFile(File file) throws IOException {
		StringBuilder text = new StringBuilder();
		try (BufferedReader reader = Files
				.newBufferedReader(file.toPath(), StandardCharsets.UTF_8)) {
			String line;
			while ((line = reader.readLine()) != null) {
				text.append(line.trim()).append(" ");
			}
		}

		return text.toString().split(";;");
	}

	/**
	 * @param commit
	 * @throws SQLException
	 */
	public void SetAutoCommitOnConnection(boolean commit) throws SQLException {
		connection.setAutoCommit(commit);
	}

	/**
	 *
	 */
	@Override
	public void close() {
		try {
			connection.close();
		} catch (SQLException e) {
			logger.error("Exception while closing Connection in SQL File Reader.");
		}
	}
}
