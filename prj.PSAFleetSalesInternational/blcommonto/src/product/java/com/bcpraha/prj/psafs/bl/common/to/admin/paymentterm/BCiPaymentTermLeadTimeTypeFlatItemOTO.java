package com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiPaymentTermLeadTimeTypeFlatItemOTO}
 * </p>
 * <p>
 * Description: Payment term lead time type item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 14:03
 */
@BlTO
public interface BCiPaymentTermLeadTimeTypeFlatItemOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the payment term lead time type
	 *
	 * @return identifier of the payment term lead time type
	 */
	BCcDataId getPaymentTermLeadTimeTypeId();

	/**
	 * @return the payment term lead time type code
	 */
	String getPaymentTermLeadTimeTypeCode();

	/**
	 * @return the payment term lead time type name
	 */
	String getPaymentTermLeadTimeTypeName();

	/**
	 * @return localized payment term lead time type name
	 */
	String getLocalizedPaymentTermLeadTimeTypeName();

	/**
	 * @return resource key
	 */
	BCcDataId getResourceKeyId();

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
