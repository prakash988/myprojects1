package com.bcpraha.prj.psafs.bl.core.protocol.validator.finance;

import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcProtocolFinancialApprovalStateBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Financial Approval State Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.08.2022 14:15
 */
public class BCcProtocolFinancialApprovalStateBusinessRule extends BCcAbstractFinancialApprovalStateBusinessRule<BCcProtocolEO> {

	/**
	 * @param aDaoManager dao manager
	 */
	public BCcProtocolFinancialApprovalStateBusinessRule(BCiDaoManager aDaoManager) {
		super(aDaoManager);
	}

	@Override
	protected BCcProfitabilityStudyEO resolveProfitabilityStudy(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.getCurrentProfitabilityStudy();
	}

	@Override
	protected BCcFinancialApprovalEO resolveCurrentFinancialApproval(BCcProtocolEO aValidatedEntity) {
		return aValidatedEntity.getCurrentFinancialApproval();
	}
}
