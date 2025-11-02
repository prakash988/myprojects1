package com.bcpraha.prj.psafs.bl.core.protocol.validator;

import java.util.Collection;
import java.util.List;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidatorResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCcProtocolAuthorizationHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.authorization.BCcProtocolAuthorizationBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.authorization.BCcProtocolRequestAuthorizationBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.dealer.BCcProtocolDealerAccessBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.dealer.BCcProtocolRequestDealerAccessBusinessRule;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCcProtocolBusinessRuleValidator}
 * </p>
 * <p>
 * Description: Protocol business rule validator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.07.2021 13:13
 */
@Component
public class BCcProtocolBusinessRuleValidator {

	private BCiCommonProtocolBusinessRule<BCcProtocolEO> protocolBusinessRule;

	private BCiCommonProtocolBusinessRule<BCcProtocolRequestEO> protocolRequestBusinessRule;

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiExternalProviderManager externalProviderManager;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCcProtocolAuthorizationHelper protocolAuthorizationHelper;

	@PostConstruct
	protected void initialize() {

		BCiProtocolBusinessRule protocolDealerAccessBusinessRule = new BCcProtocolDealerAccessBusinessRule();
		BCiProtocolRequestBusinessRule protocolRequestDealerAccessBusinessRule = new BCcProtocolRequestDealerAccessBusinessRule();

		BCiProtocolRequestBusinessRule protocolRequestFinancingBusinessRule = new BCcProtocolRequestFinancingBusinessRule(daoManager);

		BCcProtocolAuthorizationBusinessRule protocolAuthorizationBusinessRule = new BCcProtocolAuthorizationBusinessRule(
				daoManager,
				externalProviderManager,
				protocolAuthorizationHelper);
		BCcProtocolRequestAuthorizationBusinessRule protocolRequestAuthorizationBusinessRule = new BCcProtocolRequestAuthorizationBusinessRule(
				daoManager, externalProviderManager,
				protocolCoreService,
				protocolAuthorizationHelper);

		protocolBusinessRule = new BCcAllOfProtocolBusinessRule<>(
				false,
				protocolDealerAccessBusinessRule,
				protocolAuthorizationBusinessRule);

		protocolRequestBusinessRule = new BCcAllOfProtocolBusinessRule<>(
				false,
				protocolRequestDealerAccessBusinessRule,
				protocolRequestFinancingBusinessRule,
				protocolRequestAuthorizationBusinessRule);
	}

	/**
	 * Validates protocol
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolEO the protocol
	 * @param aSkippedValidationCollection the skipped validation collection
	 * @return protocol business rule validation result
	 */
	public BCiProtocolBusinessRuleValidatorResult validateProtocol(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		BCiProtocolBusinessCompositeRuleValidationResult ruleValidationResult = protocolBusinessRule.validateRule(
				aSessionUser,
				aProtocolEO,
				aSkippedValidationCollection);

		BCiProtocolBusinessRuleValidatorResult protocolBusinessRuleValidatorResult = resolveProtocolBusinessRuleValidatorResult(
				ruleValidationResult);

		return protocolBusinessRuleValidatorResult;
	}

	/**
	 * Validates protocol request
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolRequestEO protocol request
	 * @param aSkippedValidationCollection skipped validation collection
	 * @return protocol business rule validation result
	 */
	public BCiProtocolBusinessRuleValidatorResult validateProtocolRequest(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		BCiProtocolBusinessCompositeRuleValidationResult ruleValidationResult = protocolRequestBusinessRule.validateRule(
				aSessionUser,
				aProtocolRequestEO,
				aSkippedValidationCollection);

		BCiProtocolBusinessRuleValidatorResult protocolBusinessRuleValidatorResult = resolveProtocolBusinessRuleValidatorResult(
				ruleValidationResult);

		return protocolBusinessRuleValidatorResult;
	}

	private BCiProtocolBusinessRuleValidatorResult resolveProtocolBusinessRuleValidatorResult(BCiProtocolBusinessCompositeRuleValidationResult aBusinessRuleValidationResult) {
		return new BCcProtocolBusinessRuleValidatorResult(
				aBusinessRuleValidationResult.isValid(),
				aBusinessRuleValidationResult.getInvalidValidationResultList());
	}

	private static final class BCcProtocolBusinessRuleValidatorResult implements BCiProtocolBusinessRuleValidatorResult {

		private final boolean isValid;

		private final List<BCiProtocolBusinessRuleValidationResult> invalidBusinessRuleList;

		private BCcProtocolBusinessRuleValidatorResult(
				boolean aIsValid,
				List<BCiProtocolBusinessRuleValidationResult> aInvalidBusinessRuleList) {
			isValid = aIsValid;
			invalidBusinessRuleList = aInvalidBusinessRuleList;
		}

		@Override
		public boolean isValid() {
			return isValid;
		}

		@Override
		public List<BCiProtocolBusinessRuleValidationResult> getInvalidBusinessRuleList() {
			return invalidBusinessRuleList;
		}
	}
}
