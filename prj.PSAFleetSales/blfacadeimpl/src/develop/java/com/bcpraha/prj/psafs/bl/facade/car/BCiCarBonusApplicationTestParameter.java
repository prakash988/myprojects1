package com.bcpraha.prj.psafs.bl.facade.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationAdvertisingSubsidyGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOpvDataITO;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationTestParameter}
 * </p>
 * <p>
 * Description: Customer person test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 28. 11. 2013 18:45:48
 */
public interface BCiCarBonusApplicationTestParameter extends BCiExpectedExceptionsProvider<BCiCarBonusApplicationExpectedExceptions> {

	/**
	 * Gets identifier of the customer
	 *
	 * @return identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * Gets ID of the dealer
	 *
	 * @return dealer ID
	 */
	BCcDataId getDealerId();

	/**
	 * Gets identifier of the car bonus application
	 *
	 * @return identifier of the car bonus application
	 */
	BCcDataId getCarBonusApplicationId();

	/**
	 * Gets the filtering condition
	 *
	 * @return the filtering condition
	 */
	BCcFilterBinaryCondition<?> getCarBonusApplicationFilterCondition();

	/**
	 * Gets expected number of found car bonus applications
	 *
	 * @return expected number of found car bonus applications
	 */
	Integer getExpectedCarBonusApplicationCount();

	/**
	 * @return the order number
	 */
	String getOrderNumber();

	/**
	 * @return the OPV data
	 */
	BCiCarBonusApplicationOpvDataITO getOpvData();

	/**
	 * @return car bonus application advertising subsidy grid view type
	 */
	BCnCarBonusApplicationAdvertisingSubsidyGridViewType getCarBonusApplicationAdvertisingSubsidyGridViewType();

	/**
	 * @return car bonus application payment type
	 */
	BCnCarBonusApplicationPaymentType getCarBonusApplicationPaymentType();

	/**
	 * @return the expected value for the validation successful flag
	 */
	boolean isExpectedValidationSuccessful();

	/**
	 * Gets expected number of found car bonus applications advertising subsidy
	 *
	 * @return expected number of found car bonus applications advertising subsidy
	 */
	Integer getExpectedCarBonusApplicationAdvertisingSubsidyCount();

	/**
	 * Gets expected number of found external car
	 *
	 * @return expected number of found external car
	 */
	Integer getExpectedExternalCarCount();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return deleted car bonus applications max months
	 */
	int getDeletedCarBonusApplicationsMaxMonths();
}
