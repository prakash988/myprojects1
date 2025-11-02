package com.bcpraha.prj.psafs.bl.common.to.admin.email;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiEmailNotificationConfigurationItemOTO}
 * </p>
 * <p>
 * Description: Email notification configuration item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.06.2023 15:20
 */
@BlTO
@PlTO (idProperty = "emailNotificationConfigurationId" )
public interface BCiEmailNotificationConfigurationItemOTO extends BCiOutputDataObject {

	/**
	 * Gets email notification configuration id.
	 *
	 * @return email notification configuration id
	 */
	BCcDataId getEmailNotificationConfigurationId();

	/**
	 * Gets market name.
	 *
	 * @return the marketName
	 */
	String getMarketName();

	/**
	 * Gets user name.
	 *
	 * @return user name
	 */
	String getUserName();

	/**
	 * Gets email.
	 *
	 * @return email email
	 */
	String getEmail();

	/**
	 * @return Is customer payment term expiration.
	 */
	boolean isCustomerPaymentTermExpiration();

	/**
	 * @return Is customer payment term invalid vat.
	 */
	boolean isCustomerPaymentTermInvalidVat();

	/**
	 * @return Is customer payment term approval creation.
	 */
	boolean isCustomerPaymentTermApprovalCreation();

	/**
	 * @return Is customer payment term approval cancellation.
	 */
	boolean isCustomerPaymentTermApprovalCancellation();

}
