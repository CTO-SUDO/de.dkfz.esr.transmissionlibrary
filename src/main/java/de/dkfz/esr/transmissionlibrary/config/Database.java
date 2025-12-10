package de.dkfz.esr.transmissionlibrary.config;

import de.dkfz.esr.json_library.GsonClass;

public class Database extends GsonClass {
	private String host;
	private String port;
	private String database;
	private String schema;
	private String driver;
	private String drivername;
	private String dialect;
	private String user;
	private String password;
	private String bearer_token;

	public Database(String host, String port, String database, String schema, String driver,
			String drivername, String dialect, String user, String password, String bearer_token) {
		this.host = host;
		this.port = port;
		this.database = database;
		this.schema = schema;
		this.driver = driver;
		this.drivername = drivername;
		this.dialect = dialect;
		this.user = user;
		this.password = password;
		this.bearer_token = bearer_token;
	}

	public Database() {
	}

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getDatabase() {
		return database;
	}

	public void setDatabase(String database) {
		this.database = database;
	}

	public String getSchema() {
		return schema;
	}

	public void setSchema(String schema) {
		this.schema = schema;
	}

	public String getDriver() {
		return driver;
	}

	public void setDriver(String driver) {
		this.driver = driver;
	}

	public String getDrivername() {
		return drivername;
	}

	public void setDrivername(String drivername) {
		this.drivername = drivername;
	}

	public String getDialect() {
		return dialect;
	}

	public void setDialect(String dialect) {
		this.dialect = dialect;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getBearer_token() {
		return bearer_token;
	}

	public void setBearer_token(String bearer_token) {
		this.bearer_token = bearer_token;
	}
}
