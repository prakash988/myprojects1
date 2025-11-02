package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiPaymentTermLeadTimeTestParameter}
 * </p>
 * <p>
 * Description: Payment term lead time test parameter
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
public interface BCiPaymentTermLeadTimeTestParameter
		extends BCiExpectedExceptionsProvider<BCiPaymentTermLeadTimeExpectedExceptions> {

	/**
	 * Get the identifier of the payment term lead time
	 *
	 * @return the identifier of the payment term lead time
	 */
	BCcDataId getPaymentTermLeadTimeId();

	/**
	 * Get the payment term lead time code
	 *
	 * @return the payment term lead time code
	 */
	String getPaymentTermLeadTimeCode();

	/**
	 * Get the lead time in days
	 *
	 * @return the lead time in days
	 */
	Integer getLeadTimeInDays();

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
	 * Get expected number of found payment term lead times
	 *
	 * @return Expected number of found payment term lead times
	 */
	int getExpectedPaymentTermLeadTimeCount();
}
