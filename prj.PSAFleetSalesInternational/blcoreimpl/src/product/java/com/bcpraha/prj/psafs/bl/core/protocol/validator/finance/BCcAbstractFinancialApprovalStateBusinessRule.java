package com.bcpraha.prj.psafs.bl.core.protocol.validator.finance;

import java.util.Collection;
import java.util.List;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCcCommonProtocolBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiCommonProtocolBusinessRule;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;

/**
 * <p>
 * Title: {@link BCcAbstractFinancialApprovalStateBusinessRule}
 * </p>
 * <p>
 * Description: Financial Approval state business rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.07.2022 11:07
 */
public abstract class BCcAbstractFinancialApprovalStateBusinessRule<T> extends BCcCommonProtocolBusinessRule<T>
		implements BCiCommonProtocolBusinessRule<T> {

	private final BCiDaoManager daoManager;

	protected BCcAbstractFinancialApprovalStateBusinessRule(BCiDaoManager aDaoManager) {
		daoManager = aDaoManager;
	}

	/**
	 * @return dao manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	@Override
	public BCnProtocolBusinessRuleType getRuleType() {
		return BCnProtocolBusinessRuleType.FINANCIAL_APPROVAL_STATUS;
	}

	@Override
	public BCiProtocolBusinessCompositeRuleValidationResult validateRule(
			BCiSessionUser aSessionUser,
			T aValidatedEntity,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		validateSkippableBusinessRule(false, shouldSkip(aSkippedValidationCollection));

		Collection<BCcFinancialApprovalEO> financialApprovalCollection;
		BCcProfitabilityStudyEO profitabilityStudyEO = resolveProfitabilityStudy(aValidatedEntity);

		if (profitabilityStudyEO != null && profitabilityStudyEO.getState().equals(BCnProfitabilityStudyState.VALIDATED)) {
			financialApprovalCollection = profitabilityStudyEO.getFinancialApprovalCollection();
		}
		else {
			BCcFinancialApprovalEO financialApprovalEO = resolveCurrentFinancialApproval(aValidatedEntity);
			if (financialApprovalEO == null) {
				throw new IllegalArgumentException();
			}
			financialApprovalCollection = List.of(financialApprovalEO);
		}

		boolean financialApprovalApproved = financialApprovalCollection.stream()
				.map(BCcFinancialApprovalEO::getFinancialApprovalState)
				.anyMatch(BCnFinancialApprovalState::isApproved);

		BCiProtocolBusinessRuleValidationResult result;
		if (financialApprovalApproved) {
			result = createProtocolBusinessRuleValidationResult(true, false, null);
		}
		else {
			String msg = BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_VALIDATOR_OPTIONALFINANCIALAPPROVAL);

			result = createProtocolBusinessRuleValidationResult(false, false, msg);
		}

		return createProtocolBusinessCompositeRuleValidationResult(result);
	}

	protected abstract BCcProfitabilityStudyEO resolveProfitabilityStudy(T aValidatedEntity);

	protected abstract BCcFinancialApprovalEO resolveCurrentFinancialApproval(T aValidatedEntity);

}