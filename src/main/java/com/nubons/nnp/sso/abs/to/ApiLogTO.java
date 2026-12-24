package com.nubons.nnp.sso.abs.to;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.jackson.Jacksonized;

@Setter
@Getter
@ToString
@Builder
@Jacksonized
public class ApiLogTO extends AbstractBaseTO {
	
	private static final long serialVersionUID = 2064535667;
	
	private String userId;
	private String requestUrl;
	private String routeId;
	private String routeUrl;
	private String requestTs;
	private String responseTs;
	private boolean status;
	private String respStatusCode;
	private String sessionId;
	private String environmentId;
	private Long requestEpochMillis;
	private Long durationMillis;
	private String requestPath;
	private boolean signIn;
}
