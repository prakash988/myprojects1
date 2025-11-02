package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarEngine;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarEngine;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEngineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarEngineImportProvider}
 * </p>
 * <p>
 * Description: AO car engine import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 14:46
 */
@Service
public class BCcExternalAOCarEngineImportProvider extends BCcExternalAOCarLineDependantDataImportProvider<BCiAOCarEngine>
		implements BCiExternalAOCarEngineImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant, List<BCiAOCarEngine> aDataList, StringBuilder aViolationCollector, Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();

		for (BCiAOCarEngine carEngine : aDataList) {

			List<String> dataIdent = resolveIdentifierCode(carEngine);
			if (dataIdent == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(mandantEO.getMandantId(), carEngine, carLineCache);
			BCcExternalCarEngineEO externalCarEngineEO = carDAO.findExternalCarEngine(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carEngine.getCarEngineCode());

			if (externalCarEngineEO == null) {
				externalCarEngineEO = new BCcExternalCarEngineEO();

				fillRecord(externalCarEngineEO, carEngine, externalCarLineEO, aImportDate);

				boolean isValid = validateInsert(externalCarEngineEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarEngine(externalCarEngineEO);
				}
			}
			else if (validateImportDate(externalCarEngineEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarEngineEO, carEngine, externalCarLineEO, aImportDate);
				validateUpdate(externalCarEngineEO, carDAO, dataIdent, aViolationCollector);
			}
		}

		return true;
	}

	@Override
	protected void processOutdatedData(
			BCnMandant aMandant,
			Date aMinimalImportDate,
			BCnCarModelAttributeState aOutdatedAttributeState) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		List<BCcExternalCarEngineEO> externalCarEngineList = carDAO.getExternalCarEngineList(
				mandantEO.getMandantId(),
				null,
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarEngineEO externalCarEngineEO : externalCarEngineList) {
			externalCarEngineEO.setState(aOutdatedAttributeState);
		}
	}

	private void fillRecord(
			BCcExternalCarEngineEO aExternalCarEngineEO,
			BCiAOCarEngine aCarEngine,
			BCcExternalCarLineEO aCarLineEO,
			Date aImportDate) {

		aExternalCarEngineEO.setExternalCarLine(aCarLineEO);
		aExternalCarEngineEO.setCarEngineCode(aCarEngine.getCarEngineCode());
		aExternalCarEngineEO.setCarEngineName(aCarEngine.getCarEngineName());
		aExternalCarEngineEO.setState(aCarEngine.getState());
		aExternalCarEngineEO.setSortOrder(aCarEngine.getSortOrder());
		aExternalCarEngineEO.setImportDate(aImportDate);
	}

	@Override
	protected Class<? extends BCiAOCarEngine> getExportDataClass(BCnMandant aMandant) {
		return BCcAOCarEngine.class;
	}

	@Override
	public String getFilePrefix() {
		return "MOTEUR_EXTRACT";
	}
}
