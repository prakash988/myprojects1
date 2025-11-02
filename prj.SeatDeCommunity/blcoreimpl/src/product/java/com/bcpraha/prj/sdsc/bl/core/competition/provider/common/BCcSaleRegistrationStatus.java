package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationStatus}
 * </p>
 * <p>
 * Description: Sale registration status
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 26.1.2011 14:36:50
 * @version $Rev: 2672 $
 */
public class BCcSaleRegistrationStatus implements BCiSaleRegistrationStatus {

	private final boolean relevantSaleRegistration;
	private final String[] status;

	/**
	 * Constructs {@link BCcSaleRegistrationStatus}
	 * 
	 * @param aRelevantSaleRegistration Indicates whether sale registration is relevant
	 * @param aStatus Array of status messages
	 */
	public BCcSaleRegistrationStatus(boolean aRelevantSaleRegistration, String[] aStatus) {
		super();
		relevantSaleRegistration = aRelevantSaleRegistration;
		status = aStatus;
	}

	@Override
	public boolean isRelevantSaleRegistration() {
		return relevantSaleRegistration;
	}

	@Override
	public String[] getStatus() {
		return status;
	}

}
