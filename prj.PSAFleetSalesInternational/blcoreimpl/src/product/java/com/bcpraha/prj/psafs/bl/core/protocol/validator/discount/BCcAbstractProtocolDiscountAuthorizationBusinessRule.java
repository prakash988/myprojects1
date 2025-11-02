package com.bcpraha.prj.psafs.bl.core.protocol.validator.discount;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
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
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcAbstractProtocolDiscountAuthorizationBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Discount Authorization Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 13.10.2021 12:18
 */
public abstract class BCcAbstractProtocolDiscountAuthorizationBusinessRule<T> extends BCcCommonProtocolAuthorizationBusinessRule<T>
		implements BCiCommonProtocolBusinessRule<T> {

	private final BCcProtocolAuthorizationHelper protocolAuthorizationHelper;

	/**
	 * Constructs {@link BCcAbstractProtocolDiscountAuthorizationBusinessRule}.
	 *
	 * @param aProtocolAuthorizationHelper protocol authorization helper
	 */
	public BCcAbstractProtocolDiscountAuthorizationBusinessRule(BCcProtocolAuthorizationHelper aProtocolAuthorizationHelper) {
		protocolAuthorizationHelper = aProtocolAuthorizationHelper;
	}

	@Override
	public BCnProtocolBusinessRuleType getRuleType() {
		return BCnProtocolBusinessRuleType.PROTOCOL_DISCOUNT_AUTHORIZATION;
	}

	@Override
	public BCiProtocolBusinessCompositeRuleValidationResult validateRule(
			BCiSessionUser aSessionUser,
			T aValidatedEntity,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		validateSkippableBusinessRule(false, shouldSkip(aSkippedValidationCollection));

		BCcProtocolEO protocolEO = resolveProtocol(aValidatedEntity);
		Map<BCiCarModelEO, BigDecimal> carModelRequestedDiscountMap = resolveCarModelRequestedDiscountMap(aValidatedEntity);

		BCnProtocolAuthorizationLevel protocolAuthorizationLevel = protocolAuthorizationHelper.resolveProtocolAuthorizationLevel(aSessionUser.getCurrentUserRole());
		List<BCiProtocolAuthorizationCarModelRestrictionConflict> protocolAuthorizationCarModelDiscountConflicts = protocolAuthorizationHelper.resolveProtocolAuthorizationCarModelDiscountConflictList(
				protocolAuthorizationLevel,
				protocolEO,
				carModelRequestedDiscountMap);

		BCiProtocolBusinessRuleValidationResult protocolBusinessRuleValidationResult = createProtocolBusinessRuleValidationResult(
				protocolAuthorizationLevel,
				protocolAuthorizationCarModelDiscountConflicts);

		return createProtocolBusinessCompositeRuleValidationResult(protocolBusinessRuleValidationResult);

	}

	protected abstract BCcProtocolEO resolveProtocol(T aValidatedEntity);

	protected abstract Map<BCiCarModelEO, BigDecimal> resolveCarModelRequestedDiscountMap(T aValidatedEntity);

	private BCiProtocolBusinessRuleValidationResult createProtocolBusinessRuleValidationResult(
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			List<BCiProtocolAuthorizationCarModelRestrictionConflict> aDiscountConflictList) {

		if (aDiscountConflictList.isEmpty()) {
			return createProtocolBusinessRuleValidationResult(
					true,
					false,
					null);
		}

		StringBuilder messagesString = createInitialMessagesString(
				BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDDISCOUNTCONFLICT_DISCOUNTC,
				aProtocolAuthorizationLevel);

		appendCarModelRestrictionConflictTable(
				messagesString,
				aDiscountConflictList,
				BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDDISCOUNTCONFLICT_ENTEREDDI,
				BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDDISCOUNTCONFLICT_MAXDISCOU);

		messagesString.append("<strong>");
		messagesString.append(BCsLocalizator.getText(BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDDISCOUNTCONFLICT_REDUCETHE));
		messagesString.append("</strong>");

		return createProtocolBusinessRuleValidationResult(
				false,
				false,
				messagesString.toString());
	}
}
