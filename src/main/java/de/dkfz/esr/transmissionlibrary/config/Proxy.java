
package de.dkfz.esr.transmissionlibrary.config;

import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class Proxy extends GsonClass {

    private ProxyPath http;
    private ProxyPath https;
    private List<String> noProxyHosts;
    private String realm;

    public Proxy(ProxyPath http, ProxyPath https, List<String> noProxyHosts, String realm) {
        this.http = http;
        this.https = https;
        this.noProxyHosts = noProxyHosts;
        this.realm = realm;
    }

    public Proxy() {
    }

    public ProxyPath getHttp() {
        return http;
    }

    public void setHttp(ProxyPath http) {
        this.http = http;
    }

    public ProxyPath getHttps() {
        return https;
    }

    public void setHttps(ProxyPath https) {
        this.https = https;
    }

    public List<String> getNoProxyHosts() {
        return noProxyHosts;
    }

    public void setNoProxyHosts(List<String> noProxyHosts) {
        this.noProxyHosts = noProxyHosts;
    }

    public String getRealm() {
        return realm;
    }

    public void setRealm(String realm) {
        this.realm = realm;
    }
}
