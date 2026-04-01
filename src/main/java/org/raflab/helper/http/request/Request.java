package org.raflab.helper.http.request;

import org.raflab.helper.http.HTTPMethod;

public class Request {
    private final HTTPMethod method;
    private final String path;
    private final String version;

    public Request(HTTPMethod method, String path, String version) {
        this.method = method;
        this.path = path;
        this.version = version;
    }

    public HTTPMethod getMethod() {
        return method;
    }

    public String getPath() {
        return path;
    }

    public String getVersion() { return version; }
}
