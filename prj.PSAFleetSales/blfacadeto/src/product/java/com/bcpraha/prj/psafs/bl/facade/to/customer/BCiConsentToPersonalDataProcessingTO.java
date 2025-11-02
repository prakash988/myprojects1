package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCiDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;

/**
 * <p>
 * Title: {@link BCiConsentToPersonalDataProcessingTO}
 * </p>
 * <p>
 * Description: Consent to personal data processing TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.10.2013 14:34:05
 * @version $Rev$
 */
public interface BCiConsentToPersonalDataProcessingTO extends BCiDataObject {

	/**
	 * @return <code>true</code> if the phone communication is not allowed; otherwise
	 *         <code>false</code>
	 */
	@Nullable(value = true)
	/* It's true because of the check boxes in the form */
	Boolean getIsPhoneNotAllowed();

	/**
	 * @return <code>true</code> if the mobile communication is not allowed; otherwise
	 *         <code>false</code>
	 */
	@Nullable(value = true)
	/* It's true because of the check boxes in the form */
	Boolean getIsMobileNotAllowed();

	/**
	 * @return <code>true</code> if the "post" communication is not allowed; otherwise
	 *         <code>false</code>
	 */
	@Nullable(value = true)
	/* It's true because of the check boxes in the form */
	Boolean getIsPostNotAllowed();

	/**
	 * @return <code>true</code> if the "email" communication is not allowed; otherwise
	 *         <code>false</code>
	 */
	@Nullable(value = true)
	/* It's true because of the check boxes in the form */
	Boolean getIsEmailNotAllowed();

	/**
	 * @return <code>true</code> if the address is undeliverable; otherwise <code>false</code>
	 */
	@Nullable(value = true)
	/* It's true because of the check boxes in the form */
	Boolean getIsUndeliverableAddress();

	/**
	 * @return <code>true</code> if the market research not allowed; otherwise <code>false</code>
	 */
	@Nullable(value = true)
	/* It's true because of the check boxes in the form */
	Boolean getIsMarketResearchNotAllowed();

	/**
	 * @return <code>true</code> if the address is incorrect; otherwise <code>false</code>
	 */
	@Nullable(value = true)
	/* It's true because of the check boxes in the form */
	Boolean getIsIncorrectAddress();

	/**
	 * @return <code>true</code> if the customer person is deceased; otherwise <code>false</code>
	 */
	@Nullable(value = true)
	/* It's true because of the check boxes in the form */
	Boolean getIsCustomerPersonDeceased();

}
