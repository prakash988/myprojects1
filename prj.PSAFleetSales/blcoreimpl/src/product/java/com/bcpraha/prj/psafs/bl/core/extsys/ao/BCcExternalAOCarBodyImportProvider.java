package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarBody;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarBody;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBodyEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarBodyImportProvider}
 * </p>
 * <p>
 * Description: External AO car body import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 12:38
 */
@Service
public class BCcExternalAOCarBodyImportProvider extends BCcExternalAOCarLineDependantDataImportProvider<BCiAOCarBody>
		implements BCiExternalAOCarBodyImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant, List<BCiAOCarBody> aDataList, StringBuilder aViolationCollector, Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();

		for (BCiAOCarBody carBody : aDataList) {
			List<String> dataIdent = resolveIdentifierCode(carBody);
			if (dataIdent == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(mandantEO.getMandantId(), carBody, carLineCache);
			BCcExternalCarBodyEO externalCarBodyEO = carDAO.findExternalCarBody(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carBody.getCarBodyCode());

			if (externalCarBodyEO == null) {
				externalCarBodyEO = new BCcExternalCarBodyEO();

				fillRecord(externalCarBodyEO, carBody, externalCarLineEO, aImportDate);

				boolean isValid = validateInsert(externalCarBodyEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarBody(externalCarBodyEO);
				}
			}
			else if (validateImportDate(externalCarBodyEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarBodyEO, carBody, externalCarLineEO, aImportDate);
				validateUpdate(externalCarBodyEO, carDAO, dataIdent, aViolationCollector);
			}
		}

		return true;
	}

	private void fillRecord(
			BCcExternalCarBodyEO aExternalCarBodyEO,
			BCiAOCarBody aCarBody,
			BCcExternalCarLineEO aExternalCarLineEO,
			Date aImportDate) {

		aExternalCarBodyEO.setExternalCarLine(aExternalCarLineEO);
		aExternalCarBodyEO.setCarBodyCode(aCarBody.getCarBodyCode());
		aExternalCarBodyEO.setCarBodyName(aCarBody.getCarBodyName());
		aExternalCarBodyEO.setState(aCarBody.getState());
		aExternalCarBodyEO.setSortOrder(aCarBody.getSortOrder());
		aExternalCarBodyEO.setImportDate(aImportDate);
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

		List<BCcExternalCarBodyEO> externalCarBodyList = carDAO.getExternalCarBodyList(
				mandantEO.getMandantId(),
				null,
				null,
				aMinimalImportDate,
				null,
				null);

		for (BCcExternalCarBodyEO externalCarBodyEO : externalCarBodyList) {
			externalCarBodyEO.setState(aOutdatedAttributeState);
		}

	}

	@Override
	protected Class<? extends BCiAOCarBody> getExportDataClass(BCnMandant aMandant) {
		return BCcAOCarBody.class;
	}

	@Override
	public String getFilePrefix() {
		return "SILHOUETTE_EXTRACT";
	}
}
