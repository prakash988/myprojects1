package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionTestParameter}
 * </p>
 * <p>
 * Description: protocol test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:29 AM
 */
public class BCcProtocolBaseConditionTestParameter implements BCiProtocolBaseConditionTestParameter {

	private final BCcDataId protocolBaseConditionId;
	private final BCcDataId sourceProtocolBaseConditionId;
	private final Date newValidSince;
	private final Date newValidUntil;
	private final List<BCcDataId> newPromoCodeIdList;
	private final BCcDataId newCarModelSetId;
	private final BCcDataId protocolTypeId;
	private final BCcDataId carModelSetId;
	private final BCnDiscountType defaultDiscountType;
	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final List<BCcDataId> promoCodeIdList;
	private final List<BCcDataId> customerIdList;
	private final boolean validationSuccessExpected;
	private final String importConditionFileName;
	private final BCcFilterBinaryCondition<?> protocolBaseConditionFilterCondition;
	private final Integer expectedProtocolBaseConditionCount;

	private final BCiProtocolBaseConditionExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolBaseConditionTestParameter}
	 *  @param aProtocolBaseConditionId protocol base condition id
	 * @param aSourceProtocolBaseConditionId the source protocol base condition id
	 * @param aNewValidSince the valid since for the new protocol base condition
	 * @param aNewValidUntil the valid until for the new protocol base condition
	 * @param aNewPromoCodeIdList promo code id list for the new protocol base condition
	 * @param aNewCarModelSetId car model set id for the new protocol base condition
	 * @param aProtocolTypeId protocol type id
	 * @param aCarModelSetId car model set id
	 * @param aDefaultDiscountType default discount type
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aPromoCodeIdList promo code id list
	 * @param aCustomerIdList customer id list
	 * @param aIsValidationSuccessExpected the expected value for validation
	 * @param aImportConditionFileName import condition file name
	 * @param aProtocolBaseConditionFilterCondition protocol base condition filter condition
	 * @param aExpectedProtocolBaseConditionCount expected protocol base condition count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolBaseConditionTestParameter(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aSourceProtocolBaseConditionId,
			Date aNewValidSince,
			Date aNewValidUntil,
			List<BCcDataId> aNewPromoCodeIdList,
			BCcDataId aNewCarModelSetId,
			BCcDataId aProtocolTypeId,
			BCcDataId aCarModelSetId,
			BCnDiscountType aDefaultDiscountType,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			List<BCcDataId> aPromoCodeIdList,
			List<BCcDataId> aCustomerIdList,
			boolean aIsValidationSuccessExpected,
			String aImportConditionFileName,
			BCcFilterBinaryCondition<?> aProtocolBaseConditionFilterCondition,
			Integer aExpectedProtocolBaseConditionCount,
			BCiProtocolBaseConditionExpectedExceptions aExpectedExceptions) {
		protocolBaseConditionId = aProtocolBaseConditionId;
		sourceProtocolBaseConditionId = aSourceProtocolBaseConditionId;
		newValidSince = aNewValidSince;
		newValidUntil = aNewValidUntil;
		newPromoCodeIdList = aNewPromoCodeIdList;
		newCarModelSetId = aNewCarModelSetId;
		protocolTypeId = aProtocolTypeId;
		carModelSetId = aCarModelSetId;
		defaultDiscountType = aDefaultDiscountType;
		marketId = aMarketId;
		mandantId = aMandantId;
		promoCodeIdList = aPromoCodeIdList;
		customerIdList = aCustomerIdList;
		validationSuccessExpected = aIsValidationSuccessExpected;
		importConditionFileName = aImportConditionFileName;
		protocolBaseConditionFilterCondition = aProtocolBaseConditionFilterCondition;
		expectedProtocolBaseConditionCount = aExpectedProtocolBaseConditionCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	@Override
	public BCcDataId getSourceProtocolBaseConditionId() {
		return sourceProtocolBaseConditionId;
	}

	@Override
	public Date getNewValidSince() {
		return newValidSince;
	}

	@Override
	public Date getNewValidUntil() {
		return newValidUntil;
	}

	@Override
	public List<BCcDataId> getNewPromoCodeIdList() {
		return newPromoCodeIdList;
	}

	@Override
	public BCcDataId getNewCarModelSetId() {
		return newCarModelSetId;
	}

	@Override
	public BCcDataId getProtocolTypeId() {
		return protocolTypeId;
	}

	@Override
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	@Override
	public BCnDiscountType getDefaultDiscountType() {
		return defaultDiscountType;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public List<BCcDataId> getPromoCodeIdList() {
		return promoCodeIdList;
	}

	@Override
	public List<BCcDataId> getCustomerIdList() {
		return customerIdList;
	}

	@Override
	public boolean isValidationSuccessExpected() {
		return validationSuccessExpected;
	}

	@Override
	public String getImportConditionFileName() {
		return importConditionFileName;
	}

	@Override
	public BCcFilterBinaryCondition<?> getProtocolBaseConditionFilterCondition() {
		return protocolBaseConditionFilterCondition;
	}

	@Override
	public Integer getExpectedProtocolBaseConditionCount() {
		return expectedProtocolBaseConditionCount;
	}

	@Override
	public BCiProtocolBaseConditionExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
