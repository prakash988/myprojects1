package com.bcpraha.prj.hdsm.pl.login;

import java.io.Serializable;

/**
 * <p>
 * Title: {@link BCcBenutzerLoginParameter}
 * </p>
 * <p>
 * Description: Last URL parameters sent by user.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 467 $
 * @date 1.11.2012 15:28:41
 */
public class BCcBenutzerLoginParameter implements Serializable {

	private static final long serialVersionUID = 5801806339677750701L;

	private Boolean isReloginRequired;

	private String ssoTicketId;

	/**
	 * @return whether re-login is required
	 */
	public Boolean isReloginRequired() {
		return isReloginRequired;
	}

	/**
	 * @param aIsReloginRequired indicates re-login
	 */
	public void setReloginRequired(Boolean aIsReloginRequired) {
		isReloginRequired = aIsReloginRequired;
	}

	/**
	 * @return the ssoTicketId
	 */
	public String getSsoTicketId() {
		return ssoTicketId;
	}

	/**
	 * @param aSsoTicketId the ssoTicketId
	 */
	public void setSsoTicketId(String aSsoTicketId) {
		ssoTicketId = aSsoTicketId;
	}
}
