package com.bcpraha.prj.psafs.bl.core.protocol.validator.profitability;

import java.util.Collection;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCcCommonProtocolBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiCommonProtocolBusinessRule;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;

/**
 * <p>
 * Title: {@link BCcAbstractProfitabilityStudyStateBusinessRule}
 * </p>
 * <p>
 * Description: Profitability study state business rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.07.2021 14:24
 */
public abstract class BCcAbstractProfitabilityStudyStateBusinessRule<T> extends BCcCommonProtocolBusinessRule<T> implements BCiCommonProtocolBusinessRule<T> {

	@Override
	public BCnProtocolBusinessRuleType getRuleType() {
		return BCnProtocolBusinessRuleType.PROFITABILITY_STUDY_STATUS;
	}

	@Override
	public BCiProtocolBusinessCompositeRuleValidationResult validateRule(
			BCiSessionUser aSessionUser,
			T aValidatedEntity,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		validateSkippableBusinessRule(false, shouldSkip(aSkippedValidationCollection));

		BCcProfitabilityStudyEO profitabilityStudyEO = resolveProfitabilityStudy(aValidatedEntity);

		if (profitabilityStudyEO == null) {
			throw new IllegalStateException("Profitability study cannot be null when validating profitability study state");
		}


		BCiProtocolBusinessRuleValidationResult result;
		if (!BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState())) {
			String msg = BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_VALIDATOR_MANDATORYPROFITABILITYSTUDY);

			result = createProtocolBusinessRuleValidationResult(false, false, msg);
		}
		else {
			result = createProtocolBusinessRuleValidationResult(true, false, null);
		}

		return createProtocolBusinessCompositeRuleValidationResult(result);
	}

	protected abstract BCcProfitabilityStudyEO resolveProfitabilityStudy(T aValidatedEntity);
}