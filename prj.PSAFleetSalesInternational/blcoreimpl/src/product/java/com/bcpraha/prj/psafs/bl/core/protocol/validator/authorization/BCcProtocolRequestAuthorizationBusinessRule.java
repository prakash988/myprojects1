package com.bcpraha.prj.psafs.bl.core.protocol.validator.authorization;

import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCcProtocolAuthorizationHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.discount.BCcProtocolRequestDiscountAuthorizationBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.finance.BCcProtocolRequestFinancialApprovalStateBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.profitability.BCcProtocolRequestMarginAuthorizationBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.profitability.BCcProtocolRequestProfitabilityStudyStateBusinessRule;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestAuthorizationBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Request Authorization Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 12:59
 */
public class BCcProtocolRequestAuthorizationBusinessRule extends BCcAbstractAuthorizationBusinessRule<BCcProtocolRequestEO> {

	/**
	 * Constructs {@link BCcProtocolRequestAuthorizationBusinessRule}
	 *
	 * @param aDaoManager dao manager
	 * @param aExternalProviderManager external provider manager
	 * @param aProtocolCoreService protocol core service
	 * @param aProtocolAuthorizationHelper protocol authorization helper
	 */
	public BCcProtocolRequestAuthorizationBusinessRule(
			BCiDaoManager aDaoManager, BCiExternalProviderManager aExternalProviderManager,
			BCiProtocolCoreService aProtocolCoreService,
			BCcProtocolAuthorizationHelper aProtocolAuthorizationHelper) {

		super(
				aDaoManager,
				aExternalProviderManager,
				new BCcProtocolRequestFinancialApprovalStateBusinessRule(aDaoManager),
				new BCcProtocolRequestProfitabilityStudyStateBusinessRule(),
				new BCcProtocolRequestMarginAuthorizationBusinessRule(aDaoManager, aProtocolCoreService, aProtocolAuthorizationHelper),
				new BCcProtocolRequestDiscountAuthorizationBusinessRule(aDaoManager, aProtocolCoreService, aProtocolAuthorizationHelper));
	}

	@Override
	protected BCcProtocolEO resolveProtocol(BCcProtocolRequestEO aProtocolRequestEO) {
		return aProtocolRequestEO.getProtocol();
	}

	@Override
	protected BCcProfitabilityStudyEO resolveProfitabilityStudy(BCcProtocolRequestEO aProtocolRequestEO) {
		return aProtocolRequestEO.getCurrentProfitabilityStudy();
	}

	@Override
	protected BCcFinancialApprovalEO resolveFinancialApproval(BCcProtocolRequestEO aProtocolRequestEO) {
		return aProtocolRequestEO.getCurrentFinancialApproval();
	}
}
