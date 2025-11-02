package com.bcpraha.prj.psafs.bl.core.finance;

import org.hibernate.LockMode;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalHelper}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.03.2024 15:34
 */
@Component
public class BCcFinancialApprovalHelper extends BCcCommonHelper {

	/**
	 * Inserts the financial approval state history
	 *
	 * @param aModificationContext the modification context
	 * @param aFinancialApprovalEO the financial approval EO
	 */
	public void insertFinancialApprovalStateHistory(
			BCiDataModificationContext aModificationContext,
			BCcFinancialApprovalEO aFinancialApprovalEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO modificationUserEO = systemDAO.getUser(aModificationContext.getModificationUserId(), LockMode.NONE);

		BCcFinancialApprovalStateHistoryEO financialApprovalStateHistoryEO = new BCcFinancialApprovalStateHistoryEO();
		financialApprovalStateHistoryEO.setFinancialApproval(aFinancialApprovalEO);
		financialApprovalStateHistoryEO.setFinancialApprovalState(aFinancialApprovalEO.getFinancialApprovalState());
		financialApprovalStateHistoryEO.setCancellationReason(aFinancialApprovalEO.getCancellationReason());
		financialApprovalStateHistoryEO.setChangedBy(modificationUserEO);
		financialApprovalStateHistoryEO.setChangedAt(aModificationContext.getModificationDate());

		financeDAO.insertFinancialApprovalStateHistory(financialApprovalStateHistoryEO);

		aFinancialApprovalEO.setLastFinancialApprovalStateHistory(financialApprovalStateHistoryEO);
	}

}
