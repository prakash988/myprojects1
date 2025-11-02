package com.bcpraha.prj.psafs.bl.core.protocol.validator;

import java.util.Collection;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCommonProtocolBusinessRule}
 * </p>
 * <p>
 * Description: Protocol business rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.07.2021 12:07
 */
public interface BCiCommonProtocolBusinessRule<T> {

	/**
	 * @return rule type
	 */
	BCnProtocolBusinessRuleType getRuleType();

	/**
	 * Validate rule
	 *
	 * @param aSessionUser the session user
	 * @param aValidatedEntity validated entity
	 * @param aSkippedValidationCollection skipped validation collection
	 * @return validation result
	 */
	BCiProtocolBusinessCompositeRuleValidationResult validateRule(
			BCiSessionUser aSessionUser,
			T aValidatedEntity,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection);

}
