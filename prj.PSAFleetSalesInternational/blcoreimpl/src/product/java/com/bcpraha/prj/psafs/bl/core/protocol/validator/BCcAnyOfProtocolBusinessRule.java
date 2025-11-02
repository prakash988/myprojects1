package com.bcpraha.prj.psafs.bl.core.protocol.validator;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcAnyOfProtocolBusinessRule}
 * </p>
 * <p>
 * Description: Any Of Protocol Business Rule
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
public class BCcAnyOfProtocolBusinessRule<T> extends BCcCommonProtocolBusinessRule<T> implements BCiCommonProtocolBusinessRule<T> {

	private final List<BCiCommonProtocolBusinessRule<T>> ruleList;

	/**
	 * Constructs {@link BCcAllOfProtocolBusinessRule}
	 *
	 * @param aRules rules
	 */
	@SafeVarargs
	public BCcAnyOfProtocolBusinessRule(BCiCommonProtocolBusinessRule<T>... aRules) {
		ruleList = List.of(aRules);
	}

	@Override
	public BCnProtocolBusinessRuleType getRuleType() {
		return null;
	}

	@Override
	public BCiProtocolBusinessCompositeRuleValidationResult validateRule(
			BCiSessionUser aSessionUser,
			T aValidatedEntity,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		return resolveValidationResult(ruleList.stream()
				.map(rule -> rule.validateRule(aSessionUser, aValidatedEntity, aSkippedValidationCollection))
				.collect(Collectors.toList()));
	}

	private BCiProtocolBusinessCompositeRuleValidationResult resolveValidationResult(List<BCiProtocolBusinessCompositeRuleValidationResult> aValidationResultList) {
		List<BCiProtocolBusinessCompositeRuleValidationResult> invalidValidationResultList = aValidationResultList.stream()
				.filter(result -> !result.isValid())
				.collect(Collectors.toList());

		List<BCiProtocolBusinessRuleValidationResult> validationResultList = aValidationResultList.stream()
				.flatMap(result -> result.getValidationResultList().stream())
				.collect(Collectors.toList());

		boolean invalid = invalidValidationResultList.size() == ruleList.size();

		if (!invalid) {
			return createProtocolBusinessCompositeRuleValidationResult(
					true,
					validationResultList,
					List.of());
		}

		List<BCiProtocolBusinessRuleValidationResult> invalidValidationResultLeafList = invalidValidationResultList.stream()
				.flatMap(result -> result.getInvalidValidationResultList().stream())
				.collect(Collectors.toList());

		return createProtocolBusinessCompositeRuleValidationResult(
				false,
				validationResultList,
				invalidValidationResultLeafList);
	}
}
