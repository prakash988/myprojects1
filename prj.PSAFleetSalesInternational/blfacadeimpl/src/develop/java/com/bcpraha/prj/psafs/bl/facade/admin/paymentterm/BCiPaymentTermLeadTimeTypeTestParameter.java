package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiPaymentTermLeadTimeTypeTestParameter}
 * </p>
 * <p>
 * Description: Payment term lead time type test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 16:08
 */
public interface BCiPaymentTermLeadTimeTypeTestParameter
		extends BCiExpectedExceptionsProvider<BCiPaymentTermLeadTimeTypeExpectedExceptions> {

	/**
	 * Get the identifier of the payment term lead time type
	 *
	 * @return the identifier of the payment term lead time type
	 */
	BCcDataId getPaymentTermLeadTimeTypeId();

	/**
	 * Get the payment term lead time type code
	 *
	 * @return the payment term lead time type code
	 */
	String getPaymentTermLeadTimeTypeCode();

	/**
	 * Get the payment term lead time type name
	 *
	 * @return the payment term lead time type name
	 */
	String getPaymentTermLeadTimeTypeName();

	/**
	 * Get the active flag
	 *
	 * @return the active flag
	 */
	boolean isActive();

	/**
	 * Get the active market id list
	 *
	 * @return the active market id list
	 */
	List<BCcDataId> getActiveMarketIdList();

	/**
	 * Get expected number of found payment term lead time types
	 *
	 * @return Expected number of found payment term lead time types
	 */
	int getExpectedPaymentTermLeadTimeTypeCount();
}
