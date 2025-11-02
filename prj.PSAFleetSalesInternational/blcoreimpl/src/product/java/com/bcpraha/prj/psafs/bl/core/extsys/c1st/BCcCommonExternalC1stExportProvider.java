package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdC1stCommonUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCommonExternalC1stExportProvider}
 * </p>
 * <p>
 * Description: Common External C1st Export Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.10.2022 8:41
 */
public class BCcCommonExternalC1stExportProvider extends BCcExternalCommonExportProvider {

	protected BCigdC1stCommonUpdateRequestITO fillC1stCommonUpdateRequestITO(
			BCigdC1stCommonUpdateRequestITO aC1stCommonUpdateRequestITO,
			BCnMandant aMandant,
			String aCountryCode,
			String aUserIdent) {

		aC1stCommonUpdateRequestITO.setMandant(aMandant);
		aC1stCommonUpdateRequestITO.setCountryCode(aCountryCode);
		aC1stCommonUpdateRequestITO.setUserIdent(aUserIdent);

		return aC1stCommonUpdateRequestITO;
	}

	protected void createExternalSystemLogItem(
			BCcMarketEO aMarketEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			String aDataContextCode,
			int aProcessedRecordCount,
			int aFailedRecordCount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemLogItemEO externalSystemLogItemEO = new BCcExternalSystemLogItemEO();
		externalSystemLogItemEO.setMarket(aMarketEO);
		externalSystemLogItemEO.setMarketMandant(aMarketMandantEO);
		externalSystemLogItemEO.setExternalSystemLog(aExternalSystemLogEO);
		externalSystemLogItemEO.setDataContextCode(aDataContextCode);

		externalSystemLogItemEO.setProcessedRecordCount(aProcessedRecordCount);
		externalSystemLogItemEO.setInsertedRecordCount(0);
		externalSystemLogItemEO.setUpdatedRecordCount(0);
		externalSystemLogItemEO.setFailedRecordCount(aFailedRecordCount);
		externalSystemLogItemEO.setDeletedRecordCount(0);

		externalSystemDAO.insertExternalSystemLogItem(externalSystemLogItemEO);
	}

	protected String resolvePortfolioItem(String aPortfolioName, BCcUserEO aUserEO) {

		return aPortfolioName
				+ ";"
				+ aUserEO.getUserIdent()
				+ " "
				+ BCsCommonUtils.resolveDisplayName(aUserEO.getFirstName(), aUserEO.getLastName());
	}

}
