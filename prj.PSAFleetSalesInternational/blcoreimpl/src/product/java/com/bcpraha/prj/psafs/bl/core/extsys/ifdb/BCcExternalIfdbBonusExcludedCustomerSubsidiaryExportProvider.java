package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbBonusExcludedCustomer;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbBonusExcludedCustomer;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusExcludedCustomerLogEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbBonusExcludedCustomerSubsidiaryExportProvider}
 * </p>
 * <p>
 * Description: external ifdb bonus excluded customer export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/9/2021 2:45 PM
 */
@Service
public class BCcExternalIfdbBonusExcludedCustomerSubsidiaryExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbBonusExcludedCustomer, BCcExternalBonusExcludedCustomerEO>
		implements BCiExternalIfdbBonusExcludedCustomerSubsidiaryExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		List<BCcDataId> bonusExcludedCustomerIdList = bonusDAO.getExternalBonusExcludedCustomerIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				aIsExportRequired,
				BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY,
				aLastExportLogId);

		return bonusExcludedCustomerIdList;
	}

	@Override
	protected BCcExternalBonusExcludedCustomerEO loadExportedData(BCcDataId aDataId) {
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcExternalBonusExcludedCustomerEO externalBonusExcludedCustomerEO = bonusDAO.getExternalBonusExcludedCustomer(
				aDataId,
				LockMode.PESSIMISTIC_WRITE);
		return externalBonusExcludedCustomerEO;
	}

	@Override
	protected boolean validateExportedEntity(BCcExternalBonusExcludedCustomerEO aDataEO) {
		return aDataEO.isExportRequired();
	}

	@Override
	protected BCiIfdbBonusExcludedCustomer convertRecord(
			BCcExternalBonusExcludedCustomerEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCcBonusExcludedCustomerEO bonusExcludedCustomerEO = aDataEO.getBonusExcludedCustomer();

		BCcBonusExclusionEO bonusExclusionEO = bonusExcludedCustomerEO.getBonusExclusion();
		BCcBonusEO bonusEO = bonusExclusionEO.getBonus();

		BCcCustomerEO customerEO = bonusExcludedCustomerEO.getCustomer();
		String customerCode = resolveCustomerCode(customerEO, bonusEO.getMarketMandant(), aExportContextHolder);

		BCcIfdbBonusExcludedCustomer ifdbBonusExcludedCustomer = new BCcIfdbBonusExcludedCustomer();
		ifdbBonusExcludedCustomer.setBonusExcludedCustomerCode(bonusExcludedCustomerEO.getBonusExcludedCustomerCode());
		ifdbBonusExcludedCustomer.setBonusCode(bonusEO.getBonusCode());
		ifdbBonusExcludedCustomer.setCustomerCode(customerCode);
		ifdbBonusExcludedCustomer.setEventType(resolveEventType(aDataEO));
		ifdbBonusExcludedCustomer.setMandantCode(resolveMandantCode(
				aExportContextHolder,
				bonusEO.getMandant().getMandant()));
		ifdbBonusExcludedCustomer.setMarketCode(resolveMarketCode(aExportContextHolder, bonusEO.getMarketId()));

		return ifdbBonusExcludedCustomer;
	}

	private String resolveEventType(BCcExternalBonusExcludedCustomerEO aExternalBonusExcludedCustomerEO) {

		BCcBonusExcludedCustomerEO bonusExcludedCustomerEO = aExternalBonusExcludedCustomerEO.getBonusExcludedCustomer();
		if (bonusExcludedCustomerEO.isDeleted()) {
			return "S";
		}
		else if (aExternalBonusExcludedCustomerEO.getLastExternalExportLog() == null) {
			return "C";
		}
		return "M";
	}

	@Override
	protected void processExportedEntity(
			BCcExternalBonusExcludedCustomerEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		aDataEO.setExportRequired(false);

		BCcExternalBonusExcludedCustomerLogEO externalBonusExcludedCustomerLogEO = new BCcExternalBonusExcludedCustomerLogEO();
		externalBonusExcludedCustomerLogEO.setExternalBonusExcludedCustomer(aDataEO);
		externalBonusExcludedCustomerLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalBonusExcludedCustomerLogEO = bonusDAO.insertExternalBonusExcludedCustomerLog(externalBonusExcludedCustomerLogEO);
		aDataEO.setLastExternalExportLog(externalBonusExcludedCustomerLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalBonusExcludedCustomerEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getBonusDAO().deleteExternalBonusExcludedCustomerLog(e));

	}

	@Override
	protected Class<BCiIfdbBonusExcludedCustomer> getExportDataClass() {
		return BCiIfdbBonusExcludedCustomer.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.BONUS_EXCLUDED_CUSTOMER;
	}
}
