package com.bcpraha.prj.psafs.bl.facade.protocol.promocode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiPromoCodeGroupTestParameter}
 * </p>
 * <p>
 * Description: Promo code group test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.8.2020 22:50:00
 */
public interface BCiPromoCodeGroupTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return promo code group
	 */
	BCcDataId getPromoCodeGroupId();

	/**
	 * Gets the promo code group filtering condition
	 *
	 * @return the promo code group filtering condition
	 */
	BCcFilterBinaryCondition<?> getPromoCodeGroupFilterCondition();

	/**
	 * Gets expected number of found promo code groups
	 *
	 * @return expected number of found promo code groups
	 */
	Integer getExpectedPromoCodeGroupCount();

}
