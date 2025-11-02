package com.bcpraha.prj.psafs.bl.core.protocol.validator.authorization;

import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCcProtocolAuthorizationHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.discount.BCcProtocolDiscountAuthorizationBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.finance.BCcProtocolFinancialApprovalStateBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.profitability.BCcProtocolMarginAuthorizationBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.profitability.BCcProtocolProfitabilityStudyStateBusinessRule;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Authorization Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2022 12:57
 */
public class BCcProtocolAuthorizationBusinessRule extends BCcAbstractAuthorizationBusinessRule<BCcProtocolEO> {

	/**
	 * Constructs {@link BCcProtocolAuthorizationBusinessRule}
	 *
	 * @param aDaoManager dao manager
	 * @param aExternalProviderManager external provider manager
	 * @param aProtocolAuthorizationHelper protocol authorization helper
	 */
	public BCcProtocolAuthorizationBusinessRule(
			BCiDaoManager aDaoManager, BCiExternalProviderManager aExternalProviderManager,
			BCcProtocolAuthorizationHelper aProtocolAuthorizationHelper) {

		super(
				aDaoManager,
				aExternalProviderManager,
				new BCcProtocolFinancialApprovalStateBusinessRule(aDaoManager),
				new BCcProtocolProfitabilityStudyStateBusinessRule(),
				new BCcProtocolMarginAuthorizationBusinessRule(aProtocolAuthorizationHelper),
				new BCcProtocolDiscountAuthorizationBusinessRule(aProtocolAuthorizationHelper));
	}

	@Override
	protected BCcProtocolEO resolveProtocol(BCcProtocolEO aProtocolEO) {
		return aProtocolEO;
	}

	@Override
	protected BCcProfitabilityStudyEO resolveProfitabilityStudy(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.getCurrentProfitabilityStudy();
	}

	@Override
	protected BCcFinancialApprovalEO resolveFinancialApproval(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.getCurrentFinancialApproval();
	}
}
