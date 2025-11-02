package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;

/**
 * <p>
 * Title: {@link BCcScoringGroupTestParameter}
 * </p>
 * <p>
 * Description: Scoring group test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 26.07.2023 9:03
 */
public class BCcScoringGroupTestParameter implements BCiScoringGroupTestParameter {

	private final BCcDataId scoringGroupId;
	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final BCcDataId carModelSetId;
	private final Date validSince;
	private final Date validUntil;
	private final boolean isAutomaticScoringAllowed;
	private final BigDecimal minForcedManualSolicitationScoringPointThreshold;
	private final BCnScoringGroupPromoCodeSelectionType scoringGroupPromoCodeSelectionType;
	private final BCcFilterBinaryCondition<?> scoringGroupFilterCondition;
	private final List<BCcDataId> protocolTypeIdList;
	private final List<BCcDataId> protocolBaseConditionIdList;
	private final Integer expectedScoringGroupCount;
	private final Date expectedValidSince;
	private final Date expectedValidUntil;
	private final BCcDataId expectedCarModelSetId;
	private final boolean expectedSuccess;
	private final Integer expectedProtocolTypeCount;

	private final BCiScoringGroupExpectedExceptions expectedExceptions;

	/**
	 * @param aScoringGroupId identifier of the scoring group
	 * @param aMarketId identifier of the market
	 * @param aMandantId identifier of the mandant
	 * @param aCarModelSetId identifier of the car model set
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aIsAutomaticScoringAllowed automatic scoring allowed
	 * @param aMinForcedManualSolicitationScoringPointThreshold min forced manual solicitation scoring point threshold
	 * @param aScoringGroupPromoCodeSelectionType scoring group promo code selection type
	 * @param aScoringGroupFilterCondition scoring group filter condition
	 * @param aProtocolTypeIdList protocol type id collection
	 * @param aProtocolBaseConditionIdList protocol base condition id list
	 * @param aExpectedScoringGroupCount expected scoring group count
	 * @param aExpectedValidSince expected valid since
	 * @param aExpectedValidUntil expected valid until
	 * @param aExpectedCarModelSetId expected car model set id
	 * @param aExpectedSuccess expected success
	 * @param aExpectedProtocolTypeCount protocol type count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcScoringGroupTestParameter(
			BCcDataId aScoringGroupId,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aCarModelSetId,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsAutomaticScoringAllowed,
			BigDecimal aMinForcedManualSolicitationScoringPointThreshold,
			BCnScoringGroupPromoCodeSelectionType aScoringGroupPromoCodeSelectionType,
			BCcFilterBinaryCondition<?> aScoringGroupFilterCondition,
			List<BCcDataId> aProtocolTypeIdList,
			List<BCcDataId> aProtocolBaseConditionIdList,
			Integer aExpectedScoringGroupCount,
			boolean aExpectedSuccess,
			BCcDataId aExpectedCarModelSetId,
			Date aExpectedValidSince,
			Date aExpectedValidUntil,
			Integer aExpectedProtocolTypeCount,
			BCiScoringGroupExpectedExceptions aExpectedExceptions) {
		scoringGroupId = aScoringGroupId;
		marketId = aMarketId;
		mandantId = aMandantId;
		carModelSetId = aCarModelSetId;
		validSince = aValidSince;
		validUntil = aValidUntil;
		isAutomaticScoringAllowed = aIsAutomaticScoringAllowed;
		minForcedManualSolicitationScoringPointThreshold = aMinForcedManualSolicitationScoringPointThreshold;
		scoringGroupPromoCodeSelectionType = aScoringGroupPromoCodeSelectionType;
		scoringGroupFilterCondition = aScoringGroupFilterCondition;
		protocolTypeIdList = aProtocolTypeIdList;
		protocolBaseConditionIdList = aProtocolBaseConditionIdList;
		expectedScoringGroupCount = aExpectedScoringGroupCount;
		expectedValidSince = aExpectedValidSince;
		expectedValidUntil = aExpectedValidUntil;
		expectedCarModelSetId = aExpectedCarModelSetId;
		expectedSuccess = aExpectedSuccess;
		expectedProtocolTypeCount = aExpectedProtocolTypeCount;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return the scoringGroupId
	 */
	@Override
	public BCcDataId getScoringGroupId() {
		return scoringGroupId;
	}

	/**
	 * @return the marketId
	 */
	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the carModelSetId
	 */
	@Override
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	/**
	 * @return the validSince
	 */
	@Override
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the automaticScoringAllowed
	 */
	@Override
	public boolean isAutomaticScoringAllowed() {
		return isAutomaticScoringAllowed;
	}

	/**
	 * @return the minForcedManualSolicitationScoringPointThreshold
	 */
	@Override
	public BigDecimal getMinForcedManualSolicitationScoringPointThreshold() {
		return minForcedManualSolicitationScoringPointThreshold;
	}

	/**
	 * @return the scoringGroupPromoCodeSelectionType
	 */
	@Override
	public BCnScoringGroupPromoCodeSelectionType getScoringGroupPromoCodeSelectionType() {
		return scoringGroupPromoCodeSelectionType;
	}

	/**
	 * @return the scoringGroupFilterCondition
	 */
	@Override
	public BCcFilterBinaryCondition<?> getScoringGroupFilterCondition() {
		return scoringGroupFilterCondition;
	}

	/**
	 * @return the protocolTypeIdList
	 */
	@Override
	public List<BCcDataId> getProtocolTypeIdList() {
		return protocolTypeIdList;
	}

	/**
	 * @return the protocolBaseConditionIdList
	 */
	@Override
	public List<BCcDataId> getProtocolBaseConditionIdList() {
		return protocolBaseConditionIdList;
	}

	/**
	 * @return the expectedScoringGroupCount
	 */
	@Override
	public Integer getExpectedScoringGroupCount() {
		return expectedScoringGroupCount;
	}

	/**
	 * @return the expectedValidSince
	 */
	@Override
	public Date getExpectedValidSince() {
		return expectedValidSince;
	}

	/**
	 * @return the expectedValidUntil
	 */
	@Override
	public Date getExpectedValidUntil() {
		return expectedValidUntil;
	}

	/**
	 * @return the expectedCarModelSetId
	 */
	@Override
	public BCcDataId getExpectedCarModelSetId() {
		return expectedCarModelSetId;
	}

	@Override
	public boolean getExpectedSuccess() {
		return expectedSuccess;
	}

	@Override
	public Integer getExpectedProtocolTypeCount() {
		return expectedProtocolTypeCount;
	}

	/**
	 * @return the expectedExceptions
	 */
	@Override
	public BCiScoringGroupExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
