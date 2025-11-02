package com.bcpraha.prj.psafs.bl.core.extsys.incident;

import com.bcpraha.lib.customer.psa.incidmgmt.BCiPsaIncidentMessageSender;

/**
 * <p>
 * Title: {@link BCnPsaIncidentMessageSender}
 * </p>
 * <p>
 * Description: Defines the senders used in the PSA incident management ( reporting )
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author linhart1
 * @date 23.02.21 11:50
 */
public enum BCnPsaIncidentMessageSender implements BCiPsaIncidentMessageSender {
	CORE("CORE"),
	EXTSYS("EXTSYS");

	private final String senderCode;

	/**
	 * Enum constructor
	 * @param aSenderCode maximum 8 character long code,
	 *    see {@link BCiPsaIncidentMessageSender#getMessageSenderSubsystemCode()}
	 */
	BCnPsaIncidentMessageSender(String aSenderCode) {
		senderCode = aSenderCode;
	}

	@Override
	public String getSenderName() {
		return name();
	}

	@Override
	public String getMessageSenderSubsystemCode() {
		return senderCode;
	}
}
