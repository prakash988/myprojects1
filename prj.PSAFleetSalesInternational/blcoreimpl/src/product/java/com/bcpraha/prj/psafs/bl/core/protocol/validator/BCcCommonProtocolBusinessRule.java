package com.bcpraha.prj.psafs.bl.core.protocol.validator;

import java.util.Collection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;

/**
 * <p>
 * Title: {@link BCcCommonProtocolBusinessRule}
 * </p>
 * <p>
 * Description: Common protocol business rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.07.2021 11:32
 */
public abstract class BCcCommonProtocolBusinessRule<T> implements BCiCommonProtocolBusinessRule<T> {

	private final Logger log = LoggerFactory.getLogger(getClass());

	protected final Logger getLogger() {
		return log;
	}

	protected boolean shouldSkip(Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {
		return aSkippedValidationCollection != null && getRuleType() != null && aSkippedValidationCollection.contains(getRuleType());
	}

	protected void validateSkippableBusinessRule(boolean aIsSkippable, boolean aSkip) {

		if (!aIsSkippable && aSkip) {
			throw new IllegalStateException("Rule can not be skipped! [" + getRuleType() + "]");
		}
	}

	protected BCiProtocolBusinessCompositeRuleValidationResult createProtocolBusinessCompositeRuleValidationResult(
			BCiProtocolBusinessRuleValidationResult aRuleValidationResult) {

		if (aRuleValidationResult.isValid()) {
			return createProtocolBusinessCompositeRuleValidationResult(
					true,
					List.of(aRuleValidationResult),
					List.of());
		}
		else {
			return createProtocolBusinessCompositeRuleValidationResult(
					false,
					List.of(aRuleValidationResult),
					List.of(aRuleValidationResult));
		}
	}

	protected BCiProtocolBusinessCompositeRuleValidationResult createProtocolBusinessCompositeRuleValidationResult(
			boolean aIsValid,
			List<BCiProtocolBusinessRuleValidationResult> aResultList,
			List<BCiProtocolBusinessRuleValidationResult> aInvalidResultList) {
		return new BCcProtocolBusinessCompositeRuleValidationResult(aIsValid, aResultList, aInvalidResultList);
	}

	protected BCiProtocolBusinessRuleValidationResult createProtocolBusinessRuleValidationResult(
			boolean aIsValid,
			boolean aIsSkippable,
			String aMessage) {
		return new BCcProtocolBusinessRuleValidationResult(aIsValid, getRuleType(), aIsSkippable, aMessage);
	}

	protected static class BCcProtocolBusinessCompositeRuleValidationResult implements BCiProtocolBusinessCompositeRuleValidationResult {

		private final boolean isValid;
		private final List<BCiProtocolBusinessRuleValidationResult> validationResultList;
		private final List<BCiProtocolBusinessRuleValidationResult> invalidValidationResultList;


		public BCcProtocolBusinessCompositeRuleValidationResult(
				boolean aIsValid,
				List<BCiProtocolBusinessRuleValidationResult> aValidationResultList,
				List<BCiProtocolBusinessRuleValidationResult> aInvalidValidationResultList) {

			isValid = aIsValid;
			validationResultList = aValidationResultList;
			invalidValidationResultList = aInvalidValidationResultList;
		}

		@Override
		public boolean isValid() {
			return isValid;
		}

		@Override
		public List<BCiProtocolBusinessRuleValidationResult> getValidationResultList() {
			return validationResultList;
		}

		@Override
		public List<BCiProtocolBusinessRuleValidationResult> getInvalidValidationResultList() {
			return invalidValidationResultList;
		}
	}

	protected static class BCcProtocolBusinessRuleValidationResult implements BCiProtocolBusinessRuleValidationResult {

		private final boolean isValid;
		private final BCnProtocolBusinessRuleType ruleType;
		private final boolean isSkippable;
		private String message;

		protected BCcProtocolBusinessRuleValidationResult(
				boolean aIsValid,
				BCnProtocolBusinessRuleType aRuleType,
				boolean aIsSkippable,
				String aMessage) {
			isValid = aIsValid;
			ruleType = aRuleType;
			isSkippable = aIsSkippable;
			message = aMessage;
		}

		@Override
		public boolean isValid() {
			return isValid;
		}

		@Override
		public BCnProtocolBusinessRuleType getRuleType() {
			return ruleType;
		}

		@Override
		public boolean isSkippable() {
			return isSkippable;
		}

		@Override
		public String getMessage() {
			return message;
		}

		@Override
		public void appendMessage(String aMessage) {
			message = message + aMessage;
		}
	}

}
