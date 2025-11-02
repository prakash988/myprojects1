package com.bcpraha.prj.psafs.dal.eo.common;

import java.util.Collection;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCiOptInCapableEO}
 * </p>
 * <p>
 * Description: Opt-in capable EO marker interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 25. 4. 2014 15:04:07
 * @version $Rev$
 */
public interface BCiOptInCapableEO<T extends BCiOptInCapableEO<T>> {

	/**
	 * @return data ID
	 */
	BCcDataId getDataId();

	/**
	 * @return email support type
	 */
	BCnEmailSupportType getEmailSupportType();

	/**
	 * @param aEmailSupportType email support type
	 */
	void setEmailSupportType(BCnEmailSupportType aEmailSupportType);

	/**
	 * @param aNoEmailReason no email reason
	 */
	void setNoEmailReason(BCnNoEmailReason aNoEmailReason);

	/**
	 * @return no email reason
	 */
	BCnNoEmailReason getNoEmailReason();

	/**
	 * @return email changed by user EO
	 */
	BCcUserEO getEmailChangedBy();

	/**
	 * @return email changed at date
	 */
	Date getEmailChangedAt();

	/**
	 * @param aEmailChangedBy email changed by user EO
	 */
	void setEmailChangedBy(BCcUserEO aEmailChangedBy);

	/**
	 * @param aEmailChangedAt email changed at date
	 */
	void setEmailChangedAt(Date aEmailChangedAt);

	/**
	 * @return opt in email collection
	 */
	Collection<BCiOptInEmailEO<T>> getOptInEmailCollection();
	
}
