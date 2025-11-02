package com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPaymentTermLeadTimeItemOTO}
 * </p>
 * <p>
 * Description: Payment term lead time item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 14:02
 */
@PlTO(idProperty = "paymentTermLeadTimeId")
@BlTO
public interface BCiPaymentTermLeadTimeItemOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the payment term lead time
	 *
	 * @return identifier of the payment term lead time
	 */
	BCcDataId getPaymentTermLeadTimeId();

	/**
	 * @return the payment term lead time code
	 */
	String getPaymentTermLeadTimeCode();

	/**
	 * @return the lead time in days
	 */
	Integer getLeadTimeInDays();

	/**
	 * @return active
	 */
	boolean isActive();

	/**
	 * @return the market codes
	 */
	String getMarketCodes();

	/**
	 * @return the created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * @return the changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return the changed at
	 */
	Date getChangedAt();
}
