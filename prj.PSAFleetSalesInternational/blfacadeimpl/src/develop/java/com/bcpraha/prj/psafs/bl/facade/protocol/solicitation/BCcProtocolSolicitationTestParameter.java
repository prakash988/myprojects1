package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationTestParameter}
 * </p>
 * <p>
 * Description: Protocol solucitation test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 14:37
 */
public class BCcProtocolSolicitationTestParameter implements BCiProtocolSolicitationTestParameter {
	private final BCcDataId customerId;
	private final BCcDataId dealerId;
	private final BCcDataId protocolTypeId;
	private final BCcDataId scoringGroupId;
	private final BCcDataId promoCodeId;
	private final BCcDataId protocolSolicitationId;
	private final BCcDataId carModelId;
	private final Integer protocolSolicitationCarModelCount;
	private final BCcDataId carSegmentId;
	private final String brandIdent;
	private final BCiProtocolSolicitationExpectedExceptions expectedExceptions;

	/**
	 * @param aCustomerId customer id
	 * @param aDealerId dealer id
	 * @param aProtocolTypeId protocol type id
	 * @param aScoringGroupId scoring group id
	 * @param aPromoCodeId promo code id
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @param aCarModelId base condition car model id
	 * @param aProtocolSolicitationCarModelCount car count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolSolicitationTestParameter(
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			BCcDataId aProtocolTypeId,
			BCcDataId aScoringGroupId, BCcDataId aPromoCodeId,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aCarModelId,
			Integer aProtocolSolicitationCarModelCount,
			BCcDataId aCarSegmentId,
			String aBrandIdent,
			BCiProtocolSolicitationExpectedExceptions aExpectedExceptions) {
		customerId = aCustomerId;
		dealerId = aDealerId;
		protocolTypeId = aProtocolTypeId;
		scoringGroupId = aScoringGroupId;
		promoCodeId = aPromoCodeId;
		protocolSolicitationId = aProtocolSolicitationId;
		carModelId = aCarModelId;
		protocolSolicitationCarModelCount = aProtocolSolicitationCarModelCount;
		carSegmentId = aCarSegmentId;
		brandIdent = aBrandIdent;
		expectedExceptions = aExpectedExceptions;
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
	public BCcDataId getProtocolTypeId() {
		return protocolTypeId;
	}

	@Override
	public BCcDataId getScoringGroupId() {
		return scoringGroupId;
	}

	@Override
	public BCcDataId getPromoCodeId() {
		return promoCodeId;
	}

	@Override
	public BCcDataId getProtocolSolicitationId() {
		return protocolSolicitationId;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public Integer getProtocolSolicitationCarModelCount() {
		return protocolSolicitationCarModelCount;
	}

	@Override
	public BCcDataId getCarSegmentId() {
		return carSegmentId;
	}

	@Override
	public String getBrandIdent() {
		return brandIdent;
	}

	@Override
	public BCiProtocolSolicitationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
