package de.dkfz.esr.transmissionlibrary.utility;


import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;
import org.jooq.DSLContext;
import org.jooq.InsertQuery;
import org.jooq.StoreQuery;
import org.jooq.UpdateQuery;
import org.jooq.impl.DSL;

/**
 *
 */
public class SQLHelper {

    private static SQLHelper instance;

    /**
     *
     */
    private SQLHelper() {
    }

    /**
     * @return
     */
    public static SQLHelper get() {
        if (instance == null) {
            instance = new SQLHelper();
        }
        return instance;
    }

    /**
     * @param connection
     * @param databaseName
     * @return user, pid, ip
     * @throws ESRException
     */
    public ArrayList<String> getActiveDBConnections(Connection connection, String databaseName) throws ESRException {
        try {
            ArrayList<String> activeConnections = new ArrayList<>();
            PreparedStatement pstmt = connection.prepareStatement("SELECT usename, pid, client_addr FROM pg_stat_activity WHERE datname = ?;");
            pstmt.setString(1,databaseName);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                activeConnections.add("Active connection with user: " + rs.getString("usename") + " PID: " + rs.getString("pid") + " and IP: " + rs.getString("client_addr"));
            }
            pstmt.close();
            return activeConnections;
        } catch (SQLException e) {
            throw new ESRException("Error getting active db connections", e);
        }
    }

    public void grantReadRights(Connection connection, String database, String schema, String user) throws ESRException {
            grantConnectToDatabase(connection, database,user);
            grantReadSchema(connection, schema, user);
    }

    public void grantConnectToDatabase(Connection connection, String database, String user) throws ESRException {
        try {
            connection.createStatement().execute("GRANT CONNECT ON DATABASE \"" + database + "\" TO \"" + user + "\";");
        } catch (SQLException e) {
            throw new ESRException("Error while granting rights", e);
        }
    }

    public void grantReadSchema(Connection connection, String schema, String user) throws ESRException {
        try {
            connection.createStatement().execute("GRANT USAGE ON SCHEMA \"" + schema + "\" TO \"" + user + "\";");
            connection.createStatement().execute("GRANT SELECT ON ALL TABLES IN SCHEMA \"" + schema + "\" TO \"" + user + "\";");
        } catch (SQLException e) {
            throw new ESRException("Error while granting rights", e);
        }
    }

    public void grantAllSchema(Connection connection, String database, String schema, String user) throws ESRException {
        try {
            connection.createStatement().execute("GRANT USAGE ON SCHEMA \"" + schema + "\" TO \"" + user + "\";");
            connection.createStatement().execute("GRANT ALL ON ALL TABLES IN SCHEMA \"" + schema + "\" TO \"" + user + "\";");
        } catch (SQLException e) {
            throw new ESRException("Error while granting rights", e);
        }
    }

    /**
     * @param connection
     * @param user
     * @param databaseName
     * @throws ESRException
     */
    public void terminateAllSessions(Connection connection, String user, String databaseName) throws ESRException {
        try {
            ResultSet databaseExists = connection.createStatement().executeQuery("SELECT datname FROM pg_catalog.pg_database WHERE datname = \'" + databaseName + "\';");
            if (databaseExists.next()) {
                connection.createStatement().execute("REVOKE CONNECT ON DATABASE \"" + databaseName + "\" FROM PUBLIC, " + user + ";");
                connection.createStatement().execute("SELECT pg_terminate_backend(pid) FROM pg_stat_activity WHERE pid <> pg_backend_pid() AND datname = \'" + databaseName + "\';");
            }
        } catch (SQLException e) {
            throw new ESRException("Error terminating sessions", e);
        }
    }

    /**
     * @param connection
     * @param ownSchema
     * @param server
     * @param host
     * @param port
     * @param user
     * @param poolUser
     * @param poolUserPW
     * @param foreignSchema
     * @throws ESRException
     */
    public void createPoolConnection(Connection connection, String ownSchema, String server, String host, String port, String user, String poolUser, String poolUserPW, String foreignSchema) throws ESRException {
        try {
            // create extension
            // create remote pool schema
            String poolCon =
                "CREATE EXTENSION IF NOT EXISTS postgres_fdw;" + "DROP SCHEMA IF EXISTS \""
                    + ownSchema + "\" CASCADE;"
                    + "CREATE SCHEMA \"" + ownSchema + "\";"

                    // create server
                    + "DROP SERVER IF EXISTS \"" + server + "\" CASCADE;"
                    + "CREATE SERVER \"" + server + "\"" +
                    "FOREIGN DATA WRAPPER postgres_fdw OPTIONS (host \'" + host
                    + "\', port \'" + port + "\' , dbname \'" + server + "\');"

                    // create user mapping
                    + "DROP USER MAPPING IF EXISTS FOR \"" + user + "\"" +
                    "SERVER \"" + server + "\";"
                    + "CREATE USER MAPPING FOR \"" + user + "\"" +
                    "SERVER \"" + server + "\" OPTIONS (user \'" + poolUser + "\', password \'"
                    + poolUserPW + "\');"
                    + "IMPORT FOREIGN SCHEMA \"" + foreignSchema + "\" FROM SERVER \"" + server
                    + "\" INTO " + ownSchema + ";";
            connection.createStatement().execute(
                poolCon);
        } catch (SQLException e) {
            throw new ESRException("Error connecting to pool", e);
        }
    }

    /**
     * @param connection
     * @param schema
     * @param table
     * @param element
     * @throws SQLException
     */
    public void createTimestampTrigger(Connection connection,
                                        String schema, String table, String element)
            throws SQLException {
        String sql = "CREATE OR REPLACE FUNCTION generate_" + table + "_" + element + "_timestamp"
                + "() RETURNS TRIGGER AS $$ BEGIN NEW.\"" + "timestamp"
                + "\" = current_timestamp; RETURN NEW; END; $$ LANGUAGE plpgsql;";
        connection.createStatement().execute(sql);

        sql = "DROP TRIGGER IF EXISTS  \"set_timestamp_" + table + "_" + element + "\" ON \""
                + schema + "\".\"" + table + "\";";
        connection.createStatement().execute(sql);

        sql = "CREATE TRIGGER  \"set_timestamp_" + table + "_" + element
                + "\" BEFORE INSERT OR UPDATE ON \"" + schema + "\".\"" + table
                + "\" FOR EACH ROW EXECUTE PROCEDURE generate_" + table + "_" + element + "_timestamp();";
        connection.createStatement().execute(sql);
    }

    /**
     * @param schema
     * @param table
     * @param connection
     * @throws ESRException
     */
    public void dropTable(String schema, String table,
                          Connection connection) throws ESRException {
        try {
            connection.createStatement()
                    .execute("DROP TABLE IF EXISTS \"" + schema + "\".\"" + table + "\" CASCADE;");
        } catch (SQLException e) {
            throw new ESRException("Error while dropping table '" + table + "'.", e);
        }
    }

    /**
     * @param table
     * @param connection
     * @return
     * @throws ESRException
     */
    public boolean checkIfTableExists(String table, Connection connection)
            throws ESRException {
        try {
            ResultSet rs = connection.createStatement()
                    .executeQuery("SELECT relname FROM pg_class WHERE relname = '" + table + "'");
            return rs.next();
        } catch (SQLException e) {
            throw new ESRException("Error while checking if table '" + table + "' exists.", e);
        }
    }

    /**
     * @param table
     * @param column
     * @param connection
     * @return
     * @throws ESRException
     */
    public boolean checkIfColumnExists(String table, String column, Connection connection)
            throws ESRException {
        try {
            ResultSet rs = connection.createStatement()
                    .executeQuery(
                            "SELECT column_name  FROM information_schema.columns WHERE table_name = '" + table
                                    + "' and column_name='" + column + "'");
            return rs.next();
        } catch (SQLException e) {
            throw new ESRException(
                    "Error while checking if column '" + column + "' exists in table '" + table + "'.", e);
        }
    }

    public void createSchema(String name,
        Connection connection) throws ESRException {
        try {
            String statement = "CREATE SCHEMA IF NOT EXISTS \"" + name + "\";";
            connection.createStatement().execute(statement);
        } catch (Exception e) {
            throw new ESRException("Error creating schema.", e);
        }
    }

    /**
     * @param schema
     * @param table
     * @param columns
     * @param connection
     * @throws ESRException
     */
    public void createTable(String schema, String table, List<String> columns,
                                  Connection connection)
            throws ESRException {
        try {
            StringBuilder sql = new StringBuilder("Create TABLE IF NOT EXISTS \"");
            sql.append(schema).append("\".\"")
                    .append(table)
                    .append("\" ( ");

            for (String element : columns) {
                String type = "varchar";
                sql.append('"');
                sql.append(element);
                sql.append("\" ").append(type).append(", ");
            }

            if (sql.toString().endsWith(", ")) {
                sql.replace(sql.length() - 2, sql.length(), ")");
            } else {
                sql.append(")");
            }
            sql.append(";");
            connection.createStatement().execute(sql.toString());
        } catch (Exception e) {
            throw new ESRException("Exception while creating table '" + table + "'.", e);
        }
    }

    /**
     * @param table
     * @param columns
     * @param connection
     * @throws ESRException
     */
    public void createTemporaryTable(String table, List<String> columns,
                                     Connection connection)
            throws ESRException {
        try {
            StringBuilder sql = new StringBuilder("Create TABLE IF NOT EXISTS \"");
            sql.append(table)
                    .append("\" ( ");

            for (String element : columns) {
                String type = "varchar";
                sql.append('"');
                sql.append(element);
                sql.append("\" ").append(type).append(", ");
            }

            if (sql.toString().endsWith(", ")) {
                sql.replace(sql.length() - 2, sql.length(), ")");
            } else {
                sql.append(")");
            }
            sql.append(";");
            connection.createStatement().execute(sql.toString());
        } catch (Exception e) {
            throw new ESRException("Exception while creating table '" + table + "'.", e);
        }
    }

    /**
     * @param schema
     * @param table
     * @param columns
     * @param connection
     * @param temporary
     * @throws ESRException
     */
    public void createSimpleTable(String schema, String table, List<String> columns,
                                  Connection connection, boolean temporary)
            throws ESRException {
        try {
            StringBuilder sql = new StringBuilder("CREATE");
            if (temporary) {
                sql.append(" TEMPORARY");
            }
            sql.append(" TABLE IF NOT EXISTS \"");
            sql.append(schema).append("\".\"")
                    .append(table)
                    .append("\" ( ");

            for (String element : columns) {
                String type = "varchar";
                sql.append('"');
                sql.append(element);
                sql.append("\" ").append(type).append(", ");
            }

            if (sql.toString().endsWith(", ")) {
                sql.replace(sql.length() - 2, sql.length(), ")");
            } else {
                sql.append(")");
            }
            sql.append(";");
            connection.createStatement().execute(sql.toString());
        } catch (Exception e) {
            throw new ESRException("Exception while creating table '" + table + "'.", e);
        }
    }

    /**
     * @param connection
     * @param schema
     * @param table
     * @throws SQLException
     */
    public void refreshMaterializedView(Connection connection, String schema, String table)
            throws SQLException {
        String sql = "REFRESH MATERIALIZED VIEW " + schema + ".\"" + table + "\";";
        connection.createStatement().execute(sql);
    }

    /**
     * @param connection
     * @param sourceschema
     * @param targetSchema
     * @param sourcetable
     * @param targettable
     * @throws SQLException
     */
    public void createMaterializedView(Connection connection, String sourceschema,
                                       String targetSchema, String sourcetable, String targettable) throws SQLException {
        String sql =
                "CREATE MATERIALIZED VIEW " + targetSchema + ".\"" + targettable + "\" AS (SELECT * FROM "
                        + sourceschema + ".\"" + sourcetable + "\");";
        connection.createStatement().execute(sql);
    }

    /**
     * @param connection
     * @param schema
     * @param table
     * @param indexFields
     * @throws SQLException
     */
    public void createIndexesForTable(Connection connection, String schema, String table,
                                      List<String> indexFields) throws SQLException {
        if (indexFields != null && indexFields.size() > 0) {
            for (String i : indexFields) {
                String sql =
                        "CREATE INDEX IF NOT EXISTS \"" + table
                                + "_" + i + "_index\" ON \"" + schema + "\".\"" + table
                                + "\" (\"" + i + "\");";
                Statement indexStatement = connection.createStatement();
                indexStatement.execute(sql);
                indexStatement.close();
            }
        }
    }
    public void recreacteEmptySchema(Connection connection, String schema) throws SQLException {
                String sql =
                    "DROP SCHEMA IF EXISTS \"" + schema + "\" CASCADE;";
                Statement indexStatement = connection.createStatement();
                indexStatement.execute(sql);
                indexStatement.close();
        sql =
            "CREATE SCHEMA IF NOT EXISTS \"" + schema + "\";";
        indexStatement = connection.createStatement();
        indexStatement.execute(sql);
        indexStatement.close();
    }

    /**
     * @param idParam
     * @param date
     * @return
     */
    public String createId(String idParam, LocalDateTime date) {
        LocalDateTime localDateTime;
        if (date != null) {
            localDateTime = date;
        } else {
            localDateTime = LocalDateTime.now();
        }
        ZonedDateTime zdt = ZonedDateTime.of(localDateTime, ZoneId.systemDefault());
        return idParam + zdt.toInstant().toEpochMilli() + UUID.randomUUID();
    }

    /**
     * @param idParam
     * @param date
     * @return
     */
    public UUID createUUID(String idParam, LocalDateTime date) {
        LocalDateTime localDateTime;
        if (date != null) {
            localDateTime = date;
        } else {
            localDateTime = LocalDateTime.now();
        }
        ZonedDateTime zdt = ZonedDateTime.of(localDateTime, ZoneId.systemDefault());
        return UUIDv5Generator.nameUUIDFromNamespaceAndString(UUIDv5Generator.NAMESPACE_OID,
                idParam + zdt.toInstant().toEpochMilli())
                ;
    }

    /**
     * @param context
     * @param schema
     * @param tableName
     * @param values
     */
    public void insertToDatabase(DSLContext context, String schema, String tableName,
                                 Map<String, Object> values) {
        InsertQuery query = insertQuery(context, schema, tableName);
        addValuesToQuery(query, values);
        query.execute();
    }

    /**
     * @param context
     * @param schema
     * @param tableName
     * @param keys
     * @param values
     */
    public void updateDatabase(DSLContext context, String schema, String tableName,
                               Map<String, Object> keys, Map<String, Object> values) {
        UpdateQuery query = updateQuery(context, schema, tableName);
        for (Entry<String, Object> key : keys.entrySet()) {
            query.addConditions(DSL.field(key.getKey()).equal(key.getValue()));
        }
        addValuesToQuery(query, values);
        query.execute();
    }

    /**
     * @param context
     * @param schema
     * @param tableName
     * @param values
     * @param pks
     */
    public void insertOrUpdateToDatabase(DSLContext context, String schema, String tableName,
                                         Map<String, Object> values, Map<String, Object> pks) {
        InsertQuery query = insertQuery(context, schema, tableName);
        addValuesToQuery(query, pks);
        addValuesToQuery(query, values);
        query.onDuplicateKeyUpdate(true);
        addDuplicateValues(query, values);
        query.execute();
    }

    /**
     * @param context
     * @param schema
     * @param tableName
     * @return
     */
    public InsertQuery insertQuery(DSLContext context, String schema, String tableName) {
        return context.insertQuery(DSL.table(schema + ".\"" + tableName + "\""));
    }

    /**
     * @param context
     * @param schema
     * @param tableName
     * @return
     */
    public UpdateQuery updateQuery(DSLContext context, String schema, String tableName) {
        return context.updateQuery(DSL.table(schema + ".\"" + tableName + "\""));
    }

    /**
     * @param query
     * @param values
     * @return
     */
    public StoreQuery addValuesToQuery(StoreQuery query, Map<String, Object> values) {
        for (String key : values.keySet()) {
            if (values.get(key) != null) {
                Object value = values.get(key);
                query.addValue(DSL.field(key), value);
            }
        }
        return query;
    }

    /**
     * @param query
     * @param values
     * @return
     */
    public InsertQuery addDuplicateValues(InsertQuery query, Map<String, Object> values) {
        for (String key : values.keySet()) {
            if (values.get(key) != null) {
                Object value = values.get(key);
                query.addValueForUpdate(DSL.field(key), value);
            }
        }
        return query;
    }

}
