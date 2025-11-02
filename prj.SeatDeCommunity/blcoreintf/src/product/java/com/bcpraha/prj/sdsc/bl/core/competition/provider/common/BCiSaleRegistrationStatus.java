package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;


/**
 * <p>Title: {@link BCiSaleRegistrationStatus}</p>
 * <p>Description: Sale registration status</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 26.1.2011 14:28:03
 * @version $Rev: 298 $
 *
 */
public interface BCiSaleRegistrationStatus {

	/**
	 * Indicates whether the sale registration is relevant of the sales competition
	 * @return <code>true</code> if the sale registration is relevant; <code>false</code> otherwise 
	 */
	boolean isRelevantSaleRegistration();

	/**
	 * Gets array of status messages
	 * @return array of status messages
	 */
	String[] getStatus();
	
}
