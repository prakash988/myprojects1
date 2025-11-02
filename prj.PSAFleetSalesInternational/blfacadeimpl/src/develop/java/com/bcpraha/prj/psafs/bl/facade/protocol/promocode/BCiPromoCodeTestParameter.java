package com.bcpraha.prj.psafs.bl.facade.protocol.promocode;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiPromoCodeTestParameter}
 * </p>
 * <p>
 * Description: promo code test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:13 AM
 */
public interface BCiPromoCodeTestParameter extends BCiExpectedExceptionsProvider<BCiPromoCodeExpectedExceptions> {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * @return promo code id
	 */
	BCcDataId getPromoCodeId();

	/**
	 * @return promo code group id
	 */
	BCcDataId getPromoCodeGroupId();

	/**
	 * @return valid since used in createPromoCode
	 */
	Date getNewValidSince();

	/**
	 * @return valid until used in createPromoCode
	 */
	Date getNewValidUntil();

	/**
	 * @return valid since used in modifyPromoCode
	 */
	Date getModifiedValidSince();

	/**
	 * @return valid until used in modifyPromoCode
	 */
	Date getModifiedValidUntil();

	/**
	 * @return promo code
	 */
	String getPromoCode();

	/**
	 * @return promo code name
	 */
	String getPromoCodeName();

	/**
	 * @return search pattern
	 */
	String getSearchPattern();

	/**
	 * Gets the promo code filtering condition
	 *
	 * @return the promo code filtering condition
	 */
	BCcFilterBinaryCondition<?> getPromoCodeFilterCondition();

	/**
	 * Gets expected number of found promo codes
	 *
	 * @return expected number of found promo codes
	 */
	Integer getExpectedPromoCodeCount();
}
