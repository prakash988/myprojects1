package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionTestParameter}
 * </p>
 * <p>
 * Description: protocol base condition test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:12 AM
 */
public interface BCiProtocolBaseConditionTestParameter extends BCiExpectedExceptionsProvider<BCiProtocolBaseConditionExpectedExceptions> {

	/**
	 * Gets the protocol base condition id
	 *
	 * @return the protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * Gets the source protocol base condition id
	 *
	 * @return the source protocol base condition id
	 */
	BCcDataId getSourceProtocolBaseConditionId();

	/**
	 * Gets the valid since for new protocol base condition
	 *
	 * @return the valid since
	 */
	Date getNewValidSince();

	/**
	 * Gets the valid until for new protocol base condition
	 *
	 * @return the valid until
	 */
	Date getNewValidUntil();

	/**
	 * @return promo code id list for new protocol base condition
	 */
	List<BCcDataId> getNewPromoCodeIdList();

	/**
	 * @return car model set id for new protocol base condition
	 */
	BCcDataId getNewCarModelSetId();

	/**
	 * Gets the protocol type id
	 *
	 * @return the protocol type id
	 */
	BCcDataId getProtocolTypeId();

	/**
	 * Gets the car model set id
	 *
	 * @return the car model set id
	 */
	BCcDataId getCarModelSetId();

	/**
	 * Gets default discount type
	 *
	 * @return default discount type
	 */
	BCnDiscountType getDefaultDiscountType();

	/**
	 * Gets the market id
	 *
	 * @return the market id
	 */
	BCcDataId getMarketId();

	/**
	 * Gets the mandant id
	 *
	 * @return the mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * @return promo code id list
	 */
	List<BCcDataId> getPromoCodeIdList();

	/**
	 * @return customer id list
	 */
	List<BCcDataId> getCustomerIdList();

	/**
	 * @return the expected value for validation attributes results
	 */
	boolean isValidationSuccessExpected();

	/**
	 * @return condition source file name (without suffix)
	 */
	String getImportConditionFileName();

	/**
	 * Gets the protocol base condition filtering condition
	 *
	 * @return the protocol base condition filtering condition
	 */
	BCcFilterBinaryCondition<?> getProtocolBaseConditionFilterCondition();

	/**
	 * Gets expected number of found protocol base conditions
	 *
	 * @return expected number of found protocol base conditions
	 */
	Integer getExpectedProtocolBaseConditionCount();
}
