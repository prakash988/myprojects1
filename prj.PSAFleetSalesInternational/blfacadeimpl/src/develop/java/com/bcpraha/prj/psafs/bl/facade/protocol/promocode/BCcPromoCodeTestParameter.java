package com.bcpraha.prj.psafs.bl.facade.protocol.promocode;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcPromoCodeTestParameter}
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
 * @date 8/26/2020 9:31 AM
 */
public class BCcPromoCodeTestParameter implements BCiPromoCodeTestParameter {

	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final BCcDataId promoCodeId;
	private final BCcDataId promoCodeGroupId;
	private final Date newValidSince;
	private final Date newValidUntil;
	private final Date modifiedValidSince;
	private final Date modifiedValidUntil;
	private final String promoCode;
	private final String promoCodeName;
	private final String searchPattern;
	private final BCcFilterBinaryCondition<?> promoCodeFilterCondition;
	private final Integer expectedPromoCodeCount;
	private final BCiPromoCodeExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcPromoCodeTestParameter}
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aNewValidSince new valid since
	 * @param aNewValidUntil new valid until
	 * @param aModifiedValidSince new valid since
	 * @param aModifiedValidUntil new valid until
	 * @param aPromoCodeId promo code id
	 * @param aPromoCodeGroupId promo code group id
	 * @param aPromoCode promo code
	 * @param aPromoCodeName promo code name
	 * @param aSearchPattern search pattern
	 * @param aPromoCodeFilterCondition promo code filter condition
	 * @param aExpectedPromoCodeCount expected promo code count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcPromoCodeTestParameter(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aPromoCodeId,
			BCcDataId aPromoCodeGroupId,
			Date aNewValidSince,
			Date aNewValidUntil,
			Date aModifiedValidSince,
			Date aModifiedValidUntil,
			String aPromoCode,
			String aPromoCodeName,
			String aSearchPattern,
			BCcFilterBinaryCondition<?> aPromoCodeFilterCondition,
			Integer aExpectedPromoCodeCount,
			BCiPromoCodeExpectedExceptions aExpectedExceptions) {
		marketId = aMarketId;
		mandantId = aMandantId;
		promoCodeId = aPromoCodeId;
		promoCodeGroupId = aPromoCodeGroupId;
		newValidSince = aNewValidSince;
		newValidUntil = aNewValidUntil;
		modifiedValidSince = aModifiedValidSince;
		modifiedValidUntil = aModifiedValidUntil;
		promoCode = aPromoCode;
		promoCodeName = aPromoCodeName;
		searchPattern = aSearchPattern;
		promoCodeFilterCondition = aPromoCodeFilterCondition;
		expectedPromoCodeCount = aExpectedPromoCodeCount;
		expectedExceptions = aExpectedExceptions;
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
	public BCcDataId getPromoCodeId() {
		return promoCodeId;
	}

	@Override
	public BCcDataId getPromoCodeGroupId() {
		return promoCodeGroupId;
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
	public Date getModifiedValidSince() {
		return modifiedValidSince;
	}

	@Override
	public Date getModifiedValidUntil() {
		return modifiedValidUntil;
	}

	@Override
	public String getPromoCode() {
		return promoCode;
	}

	@Override
	public String getPromoCodeName() {
		return promoCodeName;
	}

	@Override
	public String getSearchPattern() {
		return searchPattern;
	}

	@Override
	public BCcFilterBinaryCondition<?> getPromoCodeFilterCondition() {
		return promoCodeFilterCondition;
	}

	@Override
	public Integer getExpectedPromoCodeCount() {
		return expectedPromoCodeCount;
	}

	@Override
	public BCiPromoCodeExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
