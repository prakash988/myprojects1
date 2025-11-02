package com.bcpraha.prj.psafs.bl.core.protocol.validator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcAllOfProtocolBusinessRule}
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
public class BCcAllOfProtocolBusinessRule<T> extends BCcCommonProtocolBusinessRule<T> implements BCiCommonProtocolBusinessRule<T> {

	private final boolean stopAfterFirstFail;
	private final List<BCiCommonProtocolBusinessRule<T>> ruleList;

	/**
	 * Constructs {@link BCcAllOfProtocolBusinessRule}
	 *
	 * @param aStopAfterFirstFail stop after first fail
	 * @param aRules rules
	 */
	@SafeVarargs
	public BCcAllOfProtocolBusinessRule(boolean aStopAfterFirstFail, BCiCommonProtocolBusinessRule<T>... aRules) {
		stopAfterFirstFail = aStopAfterFirstFail;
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

		List<BCiProtocolBusinessCompositeRuleValidationResult> resultList = new ArrayList<>();
		for (BCiCommonProtocolBusinessRule<T> rule : ruleList) {
			BCiProtocolBusinessCompositeRuleValidationResult result = rule.validateRule(
					aSessionUser,
					aValidatedEntity,
					aSkippedValidationCollection);

			resultList.add(result);

			if (stopAfterFirstFail && !result.isValid()) {
				break;
			}
		}

		return resolveValidationResult(resultList);
	}

	private BCiProtocolBusinessCompositeRuleValidationResult resolveValidationResult(List<BCiProtocolBusinessCompositeRuleValidationResult> aValidationResultList) {

		List<BCiProtocolBusinessRuleValidationResult> validationResultList = aValidationResultList.stream()
				.flatMap(result -> result.getValidationResultList().stream())
				.collect(Collectors.toList());

		List<BCiProtocolBusinessRuleValidationResult> invalidValidationResultList = aValidationResultList.stream()
				.filter(result -> !result.isValid())
				.flatMap(result -> result.getInvalidValidationResultList().stream())
				.collect(Collectors.toList());

		return createProtocolBusinessCompositeRuleValidationResult(
				invalidValidationResultList.isEmpty(),
				validationResultList,
				invalidValidationResultList);
	}
}
