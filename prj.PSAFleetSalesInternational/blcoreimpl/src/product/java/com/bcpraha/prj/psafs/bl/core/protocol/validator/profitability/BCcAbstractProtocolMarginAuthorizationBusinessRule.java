package com.bcpraha.prj.psafs.bl.core.protocol.validator.profitability;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCcProtocolAuthorizationHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCiProtocolAuthorizationCarModelRestrictionConflict;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCcCommonProtocolAuthorizationBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiCommonProtocolBusinessRule;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcAbstractProtocolMarginAuthorizationBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Margin Authorization Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 02.05.2022 11:32
 */
public abstract class BCcAbstractProtocolMarginAuthorizationBusinessRule<T> extends BCcCommonProtocolAuthorizationBusinessRule<T>
		implements BCiCommonProtocolBusinessRule<T> {

	private final BCcProtocolAuthorizationHelper protocolAuthorizationHelper;

	/**
	 * Constructs {@link BCcAbstractProtocolMarginAuthorizationBusinessRule}.
	 *
	 * @param aProtocolAuthorizationHelper protocol authorization helper
	 */
	public BCcAbstractProtocolMarginAuthorizationBusinessRule(BCcProtocolAuthorizationHelper aProtocolAuthorizationHelper) {
		protocolAuthorizationHelper = aProtocolAuthorizationHelper;
	}

	@Override
	public BCnProtocolBusinessRuleType getRuleType() {
		return BCnProtocolBusinessRuleType.PROTOCOL_MARGIN_AUTHORIZATION;
	}

	@Override
	public BCiProtocolBusinessCompositeRuleValidationResult validateRule(
			BCiSessionUser aSessionUser,
			T aValidatedEntity,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		validateSkippableBusinessRule(false, shouldSkip(aSkippedValidationCollection));

		BCcProfitabilityStudyEO profitabilityStudyEO = resolveProfitabilityStudy(aValidatedEntity);

		if (profitabilityStudyEO == null) {
			throw new IllegalStateException("Profitability study cannot be null when validating margin rule");
		}

		BCcProtocolEO protocolEO = resolveProtocol(aValidatedEntity);
		Map<BCiCarModelEO, BigDecimal> carModelRequestedMarginMap = resolveCarModelRequestedMarginMap(aValidatedEntity);

		BCnProtocolAuthorizationLevel protocolAuthorizationLevel = protocolAuthorizationHelper.resolveProtocolAuthorizationLevel(aSessionUser.getCurrentUserRole());
		List<BCiProtocolAuthorizationCarModelRestrictionConflict> protocolAuthorizationCarModelMarginConflicts = protocolAuthorizationHelper.resolveProtocolAuthorizationCarModelMarginConflictList(
				protocolAuthorizationLevel,
				protocolEO,
				profitabilityStudyEO.getEstimatedRbcvPercentage(),
				carModelRequestedMarginMap);

		BCiProtocolBusinessRuleValidationResult protocolBusinessRuleValidationResult = createProtocolBusinessRuleValidationResult(
				protocolAuthorizationLevel,
				protocolAuthorizationCarModelMarginConflicts);

		return createProtocolBusinessCompositeRuleValidationResult(protocolBusinessRuleValidationResult);
	}

	protected abstract BCcProtocolEO resolveProtocol(T aValidatedEntity);

	protected abstract BCcProfitabilityStudyEO resolveProfitabilityStudy(T aValidatedEntity);

	protected abstract Map<BCiCarModelEO, BigDecimal> resolveCarModelRequestedMarginMap(T aValidatedEntity);

	private BCiProtocolBusinessRuleValidationResult createProtocolBusinessRuleValidationResult(
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			List<BCiProtocolAuthorizationCarModelRestrictionConflict> aMarginConflictList) {

		if (aMarginConflictList.isEmpty()) {
			return createProtocolBusinessRuleValidationResult(
					true,
					false,
					null);
		}

		List<BCiProtocolAuthorizationCarModelRestrictionConflict> protocolCarModelMarginConflictList = aMarginConflictList.stream()
				.filter(e -> !e.getCarModelType().equals(BCnProtocolAuthorizationCarModelType.TOTAL))
				.collect(Collectors.toList());

		if (protocolCarModelMarginConflictList.isEmpty()) {
			return createProtocolBusinessRuleValidationResult(
					true,
					false,
					null);
		}

		Optional<BCiProtocolAuthorizationCarModelRestrictionConflict> protocolMarginConflict = aMarginConflictList.stream()
				.filter(e -> e.getCarModelType().equals(BCnProtocolAuthorizationCarModelType.TOTAL))
				.findAny();

		if (protocolMarginConflict.isEmpty()) {
			return createProtocolBusinessRuleValidationResult(
					true,
					false,
					null);
		}

		StringBuilder messagesString = createInitialMessagesString(
				BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDMARGINCONFLICT_MARGINCONFL,
				aProtocolAuthorizationLevel);

		messagesString.append(BCsLocalizator.getText(
				BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDMARGINCONFLICT_PROTOCOLCON,
				BCsCommonUtils.formatNumberForExport(protocolMarginConflict.get().getRequestedValue()) + "%",
				BCsCommonUtils.formatNumberForExport(protocolMarginConflict.get().getRestrictionValue()) + "%"));

		messagesString.append("<br/><br/>");

		appendCarModelRestrictionConflictTable(
				messagesString,
				protocolCarModelMarginConflictList,
				BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDMARGINCONFLICT_ENTEREDMARG,
				BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDMARGINCONFLICT_MINMARGIN);

		messagesString.append("<strong>");
		messagesString.append(BCsLocalizator.getText(BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDMARGINCONFLICT_INCREASETHE));
		messagesString.append("</strong>");

		return createProtocolBusinessRuleValidationResult(
				false,
				false,
				messagesString.toString());
	}
}