package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbBonusCarModel;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbBonusCarModel;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbBonusCarModelExportProvider}
 * </p>
 * <p>
 * Description: external ifdb bonus car model export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/10/2021 2:15 PM
 */
@Service
public class BCcExternalIfdbBonusCarModelExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbBonusCarModel, BCcExternalBonusCarModelEO>
		implements BCiExternalIfdbBonusCarModelExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		List<BCcDataId> bonusCarModelIdList = bonusDAO.getExternalBonusCarModelIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return bonusCarModelIdList;
	}

	@Override
	protected BCcExternalBonusCarModelEO loadExportedData(BCcDataId aDataId) {
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcExternalBonusCarModelEO externalBonusCarModelEO = bonusDAO.getExternalBonusCarModel(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalBonusCarModelEO;
	}

	@Override
	protected boolean validateExportedEntity(BCcExternalBonusCarModelEO aDataEO) {
		return aDataEO.isExportRequired();
	}

	@Override
	protected BCiIfdbBonusCarModel convertRecord(
			BCcExternalBonusCarModelEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCcBonusCarModelEO bonusCarModelEO = aDataEO.getBonusCarModel();

		BCcBonusEO bonusEO;
		String carModelCode;
		String bonusCarModelCode;
		if (bonusCarModelEO != null) {
			bonusEO = bonusCarModelEO.getBonus();
			carModelCode = bonusCarModelEO.getCarModel().getCarModelCode();
			bonusCarModelCode = bonusCarModelEO.getBonusCarModelCode();
		}
		else {
			BCcBonusExcludedCarModelEO excludedBonusCarModelEO = aDataEO.getExcludedBonusCarModel();
			carModelCode = excludedBonusCarModelEO.getCarModel().getCarModelCode();
			bonusEO = excludedBonusCarModelEO.getBonusExclusion().getBonus();
			bonusCarModelCode = excludedBonusCarModelEO.getBonusExcludedCarModelCode();
		}

		BCcIfdbBonusCarModel ifdbBonusCarModel = new BCcIfdbBonusCarModel();
		ifdbBonusCarModel.setBonusCarModelCode(bonusCarModelCode);
		ifdbBonusCarModel.setBonusCode(bonusEO.getBonusCode());
		ifdbBonusCarModel.setCarModelCode(carModelCode);
		ifdbBonusCarModel.setEventType(resolveEventType(aDataEO));
		ifdbBonusCarModel.setMandantCode(resolveMandantCode(aExportContextHolder, bonusEO.getMandant().getMandant()));
		ifdbBonusCarModel.setMarketCode(resolveMarketCode(aExportContextHolder, bonusEO.getMarketId()));

		return ifdbBonusCarModel;
	}

	private String resolveEventType(BCcExternalBonusCarModelEO aExternalBonusCarModelEO) {

		BCcBonusCarModelEO bonusCarModelEO = aExternalBonusCarModelEO.getBonusCarModel();
		BCcBonusExcludedCarModelEO excludedBonusCarModelEO = aExternalBonusCarModelEO.getExcludedBonusCarModel();
		if ((bonusCarModelEO != null && bonusCarModelEO.isDeleted())
				|| (excludedBonusCarModelEO != null && excludedBonusCarModelEO.isDeleted())) {
			return "S";
		}
		else if (aExternalBonusCarModelEO.getLastExternalExportLog() == null) {
			return "C";
		}
		return "M";
	}

	@Override
	protected void processExportedEntity(
			BCcExternalBonusCarModelEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		aDataEO.setExportRequired(false);

		BCcExternalBonusCarModelLogEO externalBonusCarModelLogEO = new BCcExternalBonusCarModelLogEO();
		externalBonusCarModelLogEO.setExternalBonusCarModel(aDataEO);
		externalBonusCarModelLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalBonusCarModelLogEO = bonusDAO.insertExternalBonusCarModelLog(externalBonusCarModelLogEO);
		aDataEO.setLastExternalExportLog(externalBonusCarModelLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalBonusCarModelEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getBonusDAO().deleteExternalBonusCarModelLog(e));

	}

	@Override
	protected Class<BCiIfdbBonusCarModel> getExportDataClass() {
		return BCiIfdbBonusCarModel.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.BONUS_CAR_MODEL;
	}
}
