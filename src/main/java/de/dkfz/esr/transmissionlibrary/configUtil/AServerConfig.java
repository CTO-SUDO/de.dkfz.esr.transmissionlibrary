
package de.dkfz.esr.transmissionlibrary.configUtil;


import de.dkfz.esr.transmissionlibrary.config.Proxy;
import org.apache.tomcat.jdbc.pool.DataSource;

/**
 * Basic fields for server configuration attributes
 *
 * @param <T> Any kind of Worker class created by JaxB from configuration xml file
 */
public abstract class AServerConfig<T> implements IServerConfig {

/**
* Configuration file
 */
  protected static String FILE_SERVERCONFIG;

  /**
  * Create configuration for proxy.
   */
  protected Proxy proxy = new Proxy();

  /**
  * Specific Worker configuration class. For example the configuration class from Target Worker or Source Worker.
   */
  protected T worker;

  /**
  * Contains the name of the project.
   */
  protected String projectName;

  /**
  * Fallback path.
   */
  protected String fallback = "/WEB-INF";

  /**
  * Get Worker configuration.
   */
  public T getConfig() {
    return worker;
  }

  /**
  * Get Proxy configuration.
   */
  public Proxy getProxy() {
    return proxy;
  }



 protected DataSource getDataSource(String url, String user, String password, String treiber) {
  return getDataSource(url,user,password, treiber,true,true,5,50,10,5);
 }

 protected DataSource getDataSource(String url, String user, String password, String treiber,
     boolean autocommit) {
  return getDataSource(url,user,password, treiber,true,true,5,50,10,5);
 }

 protected DataSource getDataSource(String url, String user, String password, String treiber,
     boolean autocommit,boolean testOnBorrow, int initialSize, int maxActive, int maxIdle, int minIdle ){
  DataSource dataSource = new DataSource();
  dataSource.setDriverClassName(treiber);
  dataSource.setUsername(user);
  dataSource.setPassword(password);
  dataSource.setUrl(url);
  dataSource.setInitialSize(initialSize);
  dataSource.setMaxActive(maxActive);
  dataSource.setMaxIdle(maxIdle);
  dataSource.setMinIdle(minIdle);
  dataSource.setTestOnBorrow(testOnBorrow);
  dataSource.setDefaultAutoCommit(autocommit);
  return dataSource;
 }

}
