package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationRestrictionType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationExportType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationProtocolLevel;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationTestParameter}
 * </p>
 * <p>
 * Description: Protocol authorization test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/11/2021 10:08 AM
 */
public class BCcProtocolAuthorizationTestParameter implements BCiProtocolAuthorizationTestParameter {

	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final BCnProtocolAuthorizationType protocolAuthorizationType;
	private final BCnProtocolAuthorizationLevel protocolAuthorizationLevel;
	private final BCnProtocolBehavior protocolBehavior;
	private final BCnProtocolAuthorizationProtocolLevel protocolLevel;
	private final BCnProtocolAuthorizationRestrictionType protocolAuthorizationRestrictionType;
	private final boolean onlyActivePromoCodes;
	private final boolean unusedPromoCodesIncluded;
	private final Date protocolBaseConditionReferenceDate;
	private final BCnProtocolAuthorizationExportType exportType;

	private final Integer expectedProtocolAuthorizationCarModelCount;

	private final BCcDataId protocolAuthorizationRestrictionId;
	private final BCcDataId protocolAuthorizationCarModelId;
	private final BCcDataId promoCodeId;
	private final BCnProtocolAuthorizationRestrictionValueType restrictionValueType;
	private final BigDecimal restrictionValue;
	private final boolean encodeProtocolAuthorizationRestrictionId;
	private final Integer expectedProtocolAuthorizationRestrictionHistoryCount;
	private final Integer expectedProtocolAuthorizationInconsistencyCount;

	private final String importProtocolAuthorizationDataFileName;
	private final BCiProtocolAuthorizationExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolAuthorizationTestParameter}
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aProtocolAuthorizationType protocol authorization type
	 * @param aProtocolAuthorizationLevel the protocol authorization level
	 * @param aProtocolBehavior the protocol behavior
	 * @param aProtocolLevel the protocol level
	 * @param aProtocolAuthorizationRestrictionType the restriction type
	 * @param aOnlyActivePromoCodes the only active promo codes
	 * @param aUnusedPromoCodesIncluded unused promo codes included
	 * @param aProtocolBaseConditionReferenceDate reference date
	 * @param aExportType export type
	 * @param aExpectedProtocolAuthorizationCarModelCount the expected protocol authorization car model count
	 * @param aProtocolAuthorizationRestrictionId protocol authorization restriction id
	 * @param aProtocolAuthorizationCarModelId protocol authorization car model id
	 * @param aPromoCodeId the promo code id
	 * @param aRestrictionValueType the restriction value type
	 * @param aRestrictionValue the discount
	 * @param aEncodeProtocolAuthorizationRestrictionId encode protocol authorization restriction id
	 * @param aExpectedProtocolAuthorizationRestrictionHistoryCount the expected protocol authorization discount history item count
	 * @param aExpectedProtocolAuthorizationInconsistencyCount the expected protocol authorization inconsistency item count
	 * @param aImportProtocolAuthorizationDataFileName import protocol authorization data file name
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolAuthorizationTestParameter(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior,
			BCnProtocolAuthorizationProtocolLevel aProtocolLevel,
			BCnProtocolAuthorizationRestrictionType aProtocolAuthorizationRestrictionType,
			boolean aOnlyActivePromoCodes,
			boolean aUnusedPromoCodesIncluded,
			Date aProtocolBaseConditionReferenceDate,
			BCnProtocolAuthorizationExportType aExportType,
			Integer aExpectedProtocolAuthorizationCarModelCount,
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCcDataId aProtocolAuthorizationCarModelId,
			BCcDataId aPromoCodeId,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType,
			BigDecimal aRestrictionValue,
			boolean aEncodeProtocolAuthorizationRestrictionId,
			Integer aExpectedProtocolAuthorizationRestrictionHistoryCount,
			Integer aExpectedProtocolAuthorizationInconsistencyCount,
			String aImportProtocolAuthorizationDataFileName,
			BCiProtocolAuthorizationExpectedExceptions aExpectedExceptions) {
		marketId = aMarketId;
		mandantId = aMandantId;
		protocolAuthorizationType = aProtocolAuthorizationType;
		protocolAuthorizationLevel = aProtocolAuthorizationLevel;
		protocolBehavior = aProtocolBehavior;
		protocolLevel = aProtocolLevel;
		protocolAuthorizationRestrictionType = aProtocolAuthorizationRestrictionType;
		onlyActivePromoCodes = aOnlyActivePromoCodes;
		unusedPromoCodesIncluded = aUnusedPromoCodesIncluded;
		protocolBaseConditionReferenceDate = aProtocolBaseConditionReferenceDate;
		exportType = aExportType;
		expectedProtocolAuthorizationCarModelCount = aExpectedProtocolAuthorizationCarModelCount;
		protocolAuthorizationRestrictionId = aProtocolAuthorizationRestrictionId;
		protocolAuthorizationCarModelId = aProtocolAuthorizationCarModelId;
		promoCodeId = aPromoCodeId;
		restrictionValueType = aRestrictionValueType;
		restrictionValue = aRestrictionValue;
		encodeProtocolAuthorizationRestrictionId = aEncodeProtocolAuthorizationRestrictionId;
		expectedProtocolAuthorizationRestrictionHistoryCount = aExpectedProtocolAuthorizationRestrictionHistoryCount;
		expectedProtocolAuthorizationInconsistencyCount = aExpectedProtocolAuthorizationInconsistencyCount;
		importProtocolAuthorizationDataFileName = aImportProtocolAuthorizationDataFileName;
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
	public BCnProtocolAuthorizationType getProtocolAuthorizationType() {
		return protocolAuthorizationType;
	}

	@Override
	public BCnProtocolAuthorizationLevel getProtocolAuthorizationLevel() {
		return protocolAuthorizationLevel;
	}

	@Override
	public BCnProtocolBehavior getProtocolBehavior() {
		return protocolBehavior;
	}

	@Override
	public BCnProtocolAuthorizationProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	@Override
	public BCnProtocolAuthorizationRestrictionType getProtocolAuthorizationRestrictionType() {
		return protocolAuthorizationRestrictionType;
	}

	@Override
	public boolean isOnlyActivePromoCodes() {
		return onlyActivePromoCodes;
	}

	@Override
	public boolean isUnusedPromoCodesIncluded() {
		return unusedPromoCodesIncluded;
	}

	@Override
	public Date getProtocolBaseConditionReferenceDate() {
		return protocolBaseConditionReferenceDate;
	}

	@Override
	public BCnProtocolAuthorizationExportType getExportType() {
		return exportType;
	}

	@Override
	public Integer getExpectedProtocolAuthorizationCarModelCount() {
		return expectedProtocolAuthorizationCarModelCount;
	}

	@Override
	public BCcDataId getProtocolAuthorizationRestrictionId() {
		return protocolAuthorizationRestrictionId;
	}

	@Override
	public BCcDataId getProtocolAuthorizationCarModelId() {
		return protocolAuthorizationCarModelId;
	}

	@Override
	public BCcDataId getPromoCodeId() {
		return promoCodeId;
	}

	@Override
	public BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType() {
		return restrictionValueType;
	}

	@Override
	public BigDecimal getRestrictionValue() {
		return restrictionValue;
	}

	@Override
	public boolean encodeProtocolAuthorizationRestrictionId() {
		return encodeProtocolAuthorizationRestrictionId;
	}

	@Override
	public Integer getExpectedProtocolAuthorizationRestrictionHistoryCount() {
		return expectedProtocolAuthorizationRestrictionHistoryCount;
	}

	@Override
	public Integer getExpectedProtocolAuthorizationInconsistencyCount() {
		return expectedProtocolAuthorizationInconsistencyCount;
	}

	@Override
	public String getImportProtocolAuthorizationDataFileName() {
		return importProtocolAuthorizationDataFileName;
	}

	@Override
	public BCiProtocolAuthorizationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

}
