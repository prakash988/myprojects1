package com.bcpraha.prj.sdbp.pl.authentication;

/**
 * <p>
 * Title: {@link BCcSeatSessionAuthenticationPrincipal}
 * </p>
 * <p>
 * Description: Seat Login Authentication Principal
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.03.2022 10:59
 */
public class BCcSeatSessionAuthenticationPrincipal {

	private final String ssoTicketId;
	private final String ssoSessionId;

	/**
	 * Instantiates seat login authentication principal.
	 *
	 * @param aSsoTicketId the ticket id
	 * @param aSsoSessionId the session id
	 */
	public BCcSeatSessionAuthenticationPrincipal(String aSsoTicketId, String aSsoSessionId) {
		ssoTicketId = aSsoTicketId;
		ssoSessionId = aSsoSessionId;
	}

	/**
	 * Gets sso ticket id.
	 *
	 * @return the sso ticket id
	 */
	public String getSsoTicketId() {
		return ssoTicketId;
	}

	/**
	 * Gets sso session id.
	 *
	 * @return the sso session id
	 */
	public String getSsoSessionId() {
		return ssoSessionId;
	}
}
