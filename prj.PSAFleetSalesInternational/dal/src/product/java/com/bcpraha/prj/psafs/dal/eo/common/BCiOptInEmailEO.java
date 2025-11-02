package com.bcpraha.prj.psafs.dal.eo.common;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCiOptInEmailEO}
 * </p>
 * <p>
 * Description: Common Opt-In email entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 27. 3. 2014 11:54:25
 * @version $Rev$
 */
public interface BCiOptInEmailEO<T extends BCiOptInCapableEO<T>> {

	/**
	 * @return data ID
	 */
	BCcDataId getOptInEmailId();

	/**
	 * @return referenced EO
	 */
	T getReferencedData();

	/**
	 * @param aReferencedData referenced data (e.g customer, customer person, ...)
	 */
	void setReferencedData(T aReferencedData);
	
	/**
	 * @return sent email
	 */
	BCcEmailEO getSentEmail();

	/**
	 * @param aEmailEO email EO
	 */
	void setSentEmail(BCcEmailEO aEmailEO);

	/**
	 * @return the sentBy
	 */
	BCcUserEO getSentBy();

	/**
	 * @param aSentBy sent by user EO
	 */
	void setSentBy(BCcUserEO aSentBy);

	/**
	 * @return the sentAt
	 */
	Date getSentAt();

	/**
	 * @param aSentAt sent at date
	 */
	void setSentAt(Date aSentAt);

	/**
	 * @return the email
	 */
	String getEmail();

	/**
	 * @param aEmail email string
	 */
	void setEmail(String aEmail);

	/**
	 * @return the emailSupportType
	 */
	BCnEmailSupportType getEmailSupportType();

	/**
	 * @param aEmailSupportType email support type
	 */
	void setEmailSupportType(BCnEmailSupportType aEmailSupportType);

	/**
	 * @return the responseReceivedAt
	 */
	Date getResponseReceivedAt();

	/**
	 * @param aResponseReceivedAt response received at date
	 */
	void setResponseReceivedAt(Date aResponseReceivedAt);

	/**
	 * @return the canceledAt
	 */
	Date getCanceledAt();

	/**
	 * @param aCancelledAt cancelled at date
	 */
	void setCanceledAt(Date aCancelledAt);

}
