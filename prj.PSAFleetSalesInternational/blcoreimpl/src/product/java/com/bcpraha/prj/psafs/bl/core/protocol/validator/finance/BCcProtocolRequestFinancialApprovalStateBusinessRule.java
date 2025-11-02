package com.bcpraha.prj.psafs.bl.core.protocol.validator.finance;

import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestFinancialApprovalStateBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Request Financial Approval State Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.08.2022 15:16
 */
public class BCcProtocolRequestFinancialApprovalStateBusinessRule
		extends BCcAbstractFinancialApprovalStateBusinessRule<BCcProtocolRequestEO> {

	/**
	 * @param aDaoManager dao manager
	 */
	public BCcProtocolRequestFinancialApprovalStateBusinessRule(BCiDaoManager aDaoManager) {
		super(aDaoManager);
	}

	@Override
	protected BCcProfitabilityStudyEO resolveProfitabilityStudy(BCcProtocolRequestEO aProtocolRequestEO) {
		return aProtocolRequestEO.getCurrentProfitabilityStudy();
	}

	@Override
	protected BCcFinancialApprovalEO resolveCurrentFinancialApproval(BCcProtocolRequestEO aProtocolRequestEO) {
		return aProtocolRequestEO.getCurrentFinancialApproval();
	}
}
