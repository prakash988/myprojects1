package com.bcpraha.prj.sdsc.bl.facade.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationType;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationCreationTestParameter}
 * </p>
 * <p>
 * Description: Sale registration creation test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.01.2019 14:45
 */
public class BCcSaleRegistrationCreationTestParameter implements BCiSaleRegistrationCreationTestParameter {

	private final BCcDataId emulatedSalesmanId;
	private final BCnSaleRegistrationType saleRegistrationType;
	private final String commissionNumber;
	private final Integer commissionYear;
	private final String vin;
	private final boolean skipExternalCarValidation;
	private final boolean expectedSuccess;
	private final Integer expectedMessageCount;

	/**
	 * @param aEmulatedSalesmanId emulated salesman id
	 * @param aSaleRegistrationType sale registration type
	 * @param aCommissionNumber commission number
	 * @param aCommissionYear commission year
	 * @param aVin vin
	 * @param aSkipExternalCarValidation skip validation
	 * @param aExpectedSuccess expected success
	 * @param aExpectedMessageCount expected message count
	 */
	public BCcSaleRegistrationCreationTestParameter(
			BCcDataId aEmulatedSalesmanId,
			BCnSaleRegistrationType aSaleRegistrationType,
			String aCommissionNumber,
			Integer aCommissionYear,
			String aVin,
			boolean aSkipExternalCarValidation,
			boolean aExpectedSuccess,
			Integer aExpectedMessageCount) {
		emulatedSalesmanId = aEmulatedSalesmanId;
		saleRegistrationType = aSaleRegistrationType;
		commissionNumber = aCommissionNumber;
		commissionYear = aCommissionYear;
		vin = aVin;
		skipExternalCarValidation = aSkipExternalCarValidation;
		expectedSuccess = aExpectedSuccess;
		expectedMessageCount = aExpectedMessageCount;
	}

	@Override
	public BCcDataId getEmulatedSalesmanId() {
		return emulatedSalesmanId;
	}

	@Override
	public BCnSaleRegistrationType getSaleRegistrationType() {
		return saleRegistrationType;
	}

	@Override
	public String getCommissionNumber() {
		return commissionNumber;
	}

	@Override
	public Integer getCommissionYear() {
		return commissionYear;
	}

	@Override
	public String getVin() {
		return vin;
	}

	@Override
	public boolean isSkipExternalCarValidation() {
		return skipExternalCarValidation;
	}

	@Override
	public boolean isExpectedSuccess() {
		return expectedSuccess;
	}

	@Override
	public Integer getExpectedMessageCount() {
		return expectedMessageCount;
	}
}
