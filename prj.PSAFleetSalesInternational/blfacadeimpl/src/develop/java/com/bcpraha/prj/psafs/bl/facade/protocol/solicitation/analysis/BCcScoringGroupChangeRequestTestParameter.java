package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcScoringGroupChangeRequestTestParameter}
 * </p>
 * <p>
 * Description: Scoring group change request test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 22.11.2023 14:25
 */
public class BCcScoringGroupChangeRequestTestParameter implements BCiScoringGroupChangeRequestTestParameter {

	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final BCcDataId scoringGroupId;
	private final BCcDataId scoringGroupProtocolTypeId;
	private final Integer scoringLevel;
	private final BCcDataId carModelSetId;
	private final BCcDataId carModelId;
	private final BigDecimal discount;
	private final Date validSince;
	private final Date validUntil;
	private final BCiScoringGroupChangeRequestExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcScoringGroupChangeRequestTestParameter}
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aScoringGroupId scoring group id
	 * @param aCarModelSetId car model set id
	 * @param aScoringGroupProtocolTypeId scoring group protocol type id
	 * @param aDiscount discount
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcScoringGroupChangeRequestTestParameter(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aScoringGroupId,
			BCcDataId aCarModelSetId,
			BCcDataId aScoringGroupProtocolTypeId,
			Integer aScoringLevel,
			BCcDataId aCarModelId,
			BigDecimal aDiscount,
			Date aValidSince, Date aValidUntil,
			BCiScoringGroupChangeRequestExpectedExceptions aExpectedExceptions) {

		scoringGroupId = aScoringGroupId;
		scoringGroupProtocolTypeId = aScoringGroupProtocolTypeId;
		scoringLevel = aScoringLevel;
		carModelSetId = aCarModelSetId;
		carModelId = aCarModelId;
		discount = aDiscount;
		marketId = aMarketId;
		mandantId = aMandantId;
		validSince = aValidSince;
		validUntil = aValidUntil;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getScoringGroupId() {
		return scoringGroupId;
	}

	@Override
	public BCcDataId getScoringGroupProtocolTypeId() {
		return scoringGroupProtocolTypeId;
	}

	@Override
	public Integer getScoringLevel() {
		return scoringLevel;
	}

	@Override
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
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
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public BigDecimal getDiscount() {
		return discount;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	@Override
	public BCiScoringGroupChangeRequestExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

}
