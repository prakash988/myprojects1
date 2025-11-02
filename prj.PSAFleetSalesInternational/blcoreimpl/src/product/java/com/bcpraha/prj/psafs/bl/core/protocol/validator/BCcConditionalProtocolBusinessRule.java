package com.bcpraha.prj.psafs.bl.core.protocol.validator;

import java.util.Collection;
import java.util.function.Function;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcConditionalProtocolBusinessRule}
 * </p>
 * <p>
 * Description: All Of Protocol Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 26.07.2022 7:40
 */
public class BCcConditionalProtocolBusinessRule<T> implements BCiCommonProtocolBusinessRule<T> {

	private final Function<T, Boolean> condition;
	private final BCiCommonProtocolBusinessRule<T> firstRule;
	private final BCiCommonProtocolBusinessRule<T> secondRule;

	/**
	 * Constructs {@link BCcConditionalProtocolBusinessRule}
	 *
	 * @param aCondition condition
	 * @param aFirstRule rule
	 * @param aSecondRule second rule
	 */
	public BCcConditionalProtocolBusinessRule(
			Function<T, Boolean> aCondition,
			BCiCommonProtocolBusinessRule<T> aFirstRule,
			BCiCommonProtocolBusinessRule<T> aSecondRule) {

		condition = aCondition;
		firstRule = aFirstRule;
		secondRule = aSecondRule;
	}

	@Override
	public BCiProtocolBusinessCompositeRuleValidationResult validateRule(
			BCiSessionUser aSessionUser,
			T aValidatedEntity,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		BCiCommonProtocolBusinessRule<T> rule = condition.apply(aValidatedEntity) ? firstRule : secondRule;
		return rule.validateRule(aSessionUser, aValidatedEntity, aSkippedValidationCollection);
	}

	@Override
	public BCnProtocolBusinessRuleType getRuleType() {
		return null;
	}
}
