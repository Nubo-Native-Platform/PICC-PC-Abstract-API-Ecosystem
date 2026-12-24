package com.nubons.nnp.sso.abs.constants;

public final class SessionLogProtocol {
    public static final String KEY_HEADER = "X-SSO-Log-Key";
    public static final String ENVIRONMENT_HEADER = "X-SSO-Log-Environment";
    public static final String KEY_PROPERTY = "${api.logging.session-key:}";
    public static final String SERVICE_PATH = "/log/sessions";
    public static final String GATEWAY_PATH = "/sso-gw/v1/service" + SERVICE_PATH;

    private SessionLogProtocol() {
    }
}
