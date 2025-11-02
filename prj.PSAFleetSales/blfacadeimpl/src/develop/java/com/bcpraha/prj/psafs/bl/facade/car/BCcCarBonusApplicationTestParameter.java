package com.bcpraha.prj.psafs.bl.facade.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationAdvertisingSubsidyGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOpvDataITO;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationTestParameter}
 * </p>
 * <p>
 * Description: Customer person test parameter implementation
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
 * @date 28. 11. 2013 18:49:39
 */
public class BCcCarBonusApplicationTestParameter implements BCiCarBonusApplicationTestParameter {

	private final BCcDataId customerId;
	private final BCcDataId dealerId;
	private final BCcDataId carBonusApplicationId;
	private final BCcFilterBinaryCondition<?> carBonusApplicationFilterCondition;
	private final Integer expectedCarBonusApplicationCount;
	private final String orderNumber;
	private final BCiCarBonusApplicationOpvDataITO opvData;
	private final BCnCarBonusApplicationAdvertisingSubsidyGridViewType carBonusApplicationAdvertisingSubsidyGridViewType;
	private final BCnCarBonusApplicationPaymentType carBonusApplicationPaymentType;
	private final BCnMandant mandant;
	private final int deletedCarBonusApplicationsMaxMonths;
	private final boolean expectedValidationSuccessful;
	private final Integer expectedCarBonusApplicationAdvertisingSubsidyCount;
	private final Integer expectedExternalCarCount;

	private final BCiCarBonusApplicationExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarBonusApplicationTestParameter}
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerId Identifier of the dealer
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @param aCarBonusApplicationFilterCondition filtering condition for customer person browse list
	 * @param aExpectedCarBonusApplicationCount Expected number of car bonus applications
	 * @param aOrderNumber the order number
	 * @param aOpvDataITO the OPV data
	 * @param aCarBonusApplicationAdvertisingSubsidyGridViewType car bonus application advertising subsidy grid view type
	 * @param aCarBonusApplicationPaymentType car bonus application payment type
	 * @param aMandant mandant
	 * @param aDeletedCarBonusApplicationsMaxMonths deleted car bonus applications max months
	 * @param aExpectedValidationSuccessful the expected validation successful flag
	 * @param aExpectedCarBonusApplicationAdvertisingSubsidyCount Expected number of car bonus applications advertising subsidy
	 * @param aExpectedExternalCarCount Expected number of external car
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarBonusApplicationTestParameter(
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			BCcDataId aCarBonusApplicationId,
			BCcFilterBinaryCondition<?> aCarBonusApplicationFilterCondition,
			Integer aExpectedCarBonusApplicationCount,
			String aOrderNumber,
			BCiCarBonusApplicationOpvDataITO aOpvDataITO,
			BCnCarBonusApplicationAdvertisingSubsidyGridViewType aCarBonusApplicationAdvertisingSubsidyGridViewType,
			BCnCarBonusApplicationPaymentType aCarBonusApplicationPaymentType,
			BCnMandant aMandant,
			int aDeletedCarBonusApplicationsMaxMonths,
			boolean aExpectedValidationSuccessful,
			Integer aExpectedCarBonusApplicationAdvertisingSubsidyCount,
			Integer aExpectedExternalCarCount,
			BCiCarBonusApplicationExpectedExceptions aExpectedExceptions) {

		super();
		customerId = aCustomerId;
		dealerId = aDealerId;
		carBonusApplicationId = aCarBonusApplicationId;
		carBonusApplicationFilterCondition = aCarBonusApplicationFilterCondition;
		expectedCarBonusApplicationCount = aExpectedCarBonusApplicationCount;
		orderNumber = aOrderNumber;
		opvData = aOpvDataITO;
		carBonusApplicationAdvertisingSubsidyGridViewType = aCarBonusApplicationAdvertisingSubsidyGridViewType;
		carBonusApplicationPaymentType = aCarBonusApplicationPaymentType;
		mandant = aMandant;
		deletedCarBonusApplicationsMaxMonths = aDeletedCarBonusApplicationsMaxMonths;
		expectedValidationSuccessful = aExpectedValidationSuccessful;
		expectedCarBonusApplicationAdvertisingSubsidyCount = aExpectedCarBonusApplicationAdvertisingSubsidyCount;
		expectedExternalCarCount = aExpectedExternalCarCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCarBonusApplicationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getDealerId() {
		return dealerId;
	}

	@Override
	public BCcDataId getCarBonusApplicationId() {
		return carBonusApplicationId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getCarBonusApplicationFilterCondition() {
		return carBonusApplicationFilterCondition;
	}

	@Override
	public Integer getExpectedCarBonusApplicationCount() {
		return expectedCarBonusApplicationCount;
	}

	@Override
	public String getOrderNumber() {
		return orderNumber;
	}

	@Override
	public BCiCarBonusApplicationOpvDataITO getOpvData() {
		return opvData;
	}

	@Override
	public BCnCarBonusApplicationAdvertisingSubsidyGridViewType getCarBonusApplicationAdvertisingSubsidyGridViewType() {
		return carBonusApplicationAdvertisingSubsidyGridViewType;
	}

	@Override
	public BCnCarBonusApplicationPaymentType getCarBonusApplicationPaymentType() {
		return carBonusApplicationPaymentType;
	}

	@Override
	public BCnMandant getMandant() {
		return mandant;
	}

	@Override
	public int getDeletedCarBonusApplicationsMaxMonths() {
		return deletedCarBonusApplicationsMaxMonths;
	}

	@Override
	public boolean isExpectedValidationSuccessful() {
		return expectedValidationSuccessful;
	}

	@Override
	public Integer getExpectedCarBonusApplicationAdvertisingSubsidyCount() {
		return expectedCarBonusApplicationAdvertisingSubsidyCount;
	}

	@Override
	public Integer getExpectedExternalCarCount() {
		return expectedExternalCarCount;
	}
}