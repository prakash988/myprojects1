package com.bcpraha.prj.psafs.bl.core.protocol.validator.authorization;

import java.util.Collection;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.extsys.contrib.BCiExternalContribProvider;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCcAllOfProtocolBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiCommonProtocolBusinessRule;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;

/**
 * <p>
 * Title: {@link BCcAbstractAuthorizationBusinessRule}
 * </p>
 * <p>
 * Description: Authorization Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 10:22
 */
public abstract class BCcAbstractAuthorizationBusinessRule<T> implements BCiCommonProtocolBusinessRule<T> {

	private final BCiDaoManager daoManager;
	private final BCiExternalProviderManager externalProviderManager;
	private final BCiCommonProtocolBusinessRule<T> financialApprovalStateBusinessRule;
	private final BCiCommonProtocolBusinessRule<T> profitabilityStudyStateBusinessRule;
	private final BCiCommonProtocolBusinessRule<T> protocolMarginAuthorizationBusinessRule;
	private final BCiCommonProtocolBusinessRule<T> protocolDiscountAuthorizationBusinessRule;

	/**
	 * Constructs {@link BCcAbstractAuthorizationBusinessRule}
	 *
	 * @param aDaoManager dao manager
	 * @param aExternalProviderManager external provider manager
	 * @param aFinancialApprovalStateBusinessRule financial approval state business rule
	 * @param aProfitabilityStudyStateBusinessRule profitability study state business rule
	 * @param aProtocolMarginAuthorizationBusinessRule protocol margin authorization business rule
	 * @param aProtocolDiscountAuthorizationBusinessRule protocol discount authorization business rule
	 */
	public BCcAbstractAuthorizationBusinessRule(
			BCiDaoManager aDaoManager, BCiExternalProviderManager aExternalProviderManager,
			BCiCommonProtocolBusinessRule<T> aFinancialApprovalStateBusinessRule,
			BCiCommonProtocolBusinessRule<T> aProfitabilityStudyStateBusinessRule,
			BCiCommonProtocolBusinessRule<T> aProtocolMarginAuthorizationBusinessRule,
			BCiCommonProtocolBusinessRule<T> aProtocolDiscountAuthorizationBusinessRule) {

		daoManager = aDaoManager;
		externalProviderManager = aExternalProviderManager;
		financialApprovalStateBusinessRule = aFinancialApprovalStateBusinessRule;
		profitabilityStudyStateBusinessRule = aProfitabilityStudyStateBusinessRule;
		protocolMarginAuthorizationBusinessRule = aProtocolMarginAuthorizationBusinessRule;
		protocolDiscountAuthorizationBusinessRule = aProtocolDiscountAuthorizationBusinessRule;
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

		BCcProtocolEO protocolEO = resolveProtocol(aValidatedEntity);
		BCcMarketEO marketEO = protocolEO.getMarket();

		boolean isProfitabilityStudySupported = resolveIsProfitabilityStudySupported(protocolEO);
		boolean isProfitabilityStudyMandatory = resolveIsProfitabilityStudyMandatoryForFinancialApproval(protocolEO);

		BCcProfitabilityStudyEO profitabilityStudyEO = resolveProfitabilityStudy(aValidatedEntity);
		BCcFinancialApprovalEO financialApprovalEO = resolveFinancialApproval(aValidatedEntity);

		if (marketEO.isFinancialApprovalSupported()) {
			boolean evaluateFinancialApproval = false;
			if (isProfitabilityStudySupported && profitabilityStudyEO != null) {
				evaluateFinancialApproval = profitabilityStudyEO.getFinancialApprovalCollection().stream()
						.map(BCcFinancialApprovalEO::getFinancialApprovalState)
						.anyMatch(e -> !BCnFinancialApprovalState.CANCELED.equals(e));
			}
			if (!evaluateFinancialApproval && !isProfitabilityStudyMandatory && financialApprovalEO != null
					&& !BCnFinancialApprovalState.CANCELED.equals(financialApprovalEO.getFinancialApprovalState())) {
				evaluateFinancialApproval = true;
			}

			if (evaluateFinancialApproval) {
				return financialApprovalStateBusinessRule.validateRule(aSessionUser, aValidatedEntity, aSkippedValidationCollection);
			}
		}

		if (isProfitabilityStudySupported && profitabilityStudyEO != null) {

			BCcAllOfProtocolBusinessRule<T> profitabilityStudyRule = new BCcAllOfProtocolBusinessRule<>(
					true,
					profitabilityStudyStateBusinessRule,
					protocolMarginAuthorizationBusinessRule);

			/* HPTASK simon.kohout 04.08.2022 11:31 append message that you can create an approval? but only if study is validated state... */
			return profitabilityStudyRule.validateRule(aSessionUser, aValidatedEntity, aSkippedValidationCollection);

		}
		else {

			BCiProtocolBusinessCompositeRuleValidationResult protocolDiscountAuthorizationBusinessRuleResult = protocolDiscountAuthorizationBusinessRule.validateRule(
					aSessionUser,
					aValidatedEntity,
					aSkippedValidationCollection);

			if (!protocolDiscountAuthorizationBusinessRuleResult.isValid() && isProfitabilityStudySupported) {
				BCiProtocolBusinessRuleValidationResult discountRuleResult = protocolDiscountAuthorizationBusinessRuleResult.getInvalidValidationResultList().stream().findAny().orElseThrow();
				String messagesString = "<strong>"
						+ BCsLocalizator.getText(BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDDISCOUNTCONFLICT_CREATESTU)
						+ "</strong>";

				discountRuleResult.appendMessage(messagesString);
			}

			return protocolDiscountAuthorizationBusinessRuleResult;

		}

	}

	private boolean resolveIsProfitabilityStudySupported(BCcProtocolEO aProtocolEO) {
		BCiExternalContribProvider contribProvider = externalProviderManager.getContribProvider();
		return !aProtocolEO.isConfidential() && contribProvider.resolveIsExternalSystemSupported(aProtocolEO.getMarketMandantId());
	}

	private boolean resolveIsProfitabilityStudyMandatoryForFinancialApproval(BCcProtocolEO aProtocolEO) {
		/* HPTASK simon.kohout 18.10.2022 16:30 use cache */
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aProtocolEO.getMarketMandantId());
		return systemConfigurationEO.isProfitabilityStudyMandatoryForFinancialApproval() && !aProtocolEO.isConfidential();
	}

	protected abstract BCcProtocolEO resolveProtocol(T aValidatedEntity);

	protected abstract BCcProfitabilityStudyEO resolveProfitabilityStudy(T aValidatedEntity);

	protected abstract BCcFinancialApprovalEO resolveFinancialApproval(T aValidatedEntity);

}