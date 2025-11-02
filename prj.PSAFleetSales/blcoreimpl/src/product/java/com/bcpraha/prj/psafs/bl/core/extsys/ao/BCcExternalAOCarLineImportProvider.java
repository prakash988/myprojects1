package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarLine;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarLine;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarLineImportProvider}
 * </p>
 * <p>
 * Description: External AO Car line import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 10:24
 */
@Service
public class BCcExternalAOCarLineImportProvider extends BCcExternalAOCarLineDependantDataImportProvider<BCiAOCarLine>
		implements BCiExternalAOCarLineImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant, List<BCiAOCarLine> aDataList, StringBuilder aViolationCollector, Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		for (BCiAOCarLine carLine : aDataList) {

			List<String> dataIdent = resolveIdentifierCode(carLine);
			if (dataIdent == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = carDAO.findExternalCarLine(mandantEO.getMandantId(), carLine.getCarLineCode());

			if (externalCarLineEO == null) {
				externalCarLineEO = new BCcExternalCarLineEO();

				fillRecord(externalCarLineEO, carLine, aImportDate);
				externalCarLineEO.setMandant(mandantEO);

				boolean isValid = validateInsert(externalCarLineEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarLine(externalCarLineEO);
				}
			}
			else if (validateImportDate(externalCarLineEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarLineEO, carLine, aImportDate);
				validateUpdate(externalCarLineEO, carDAO, dataIdent, aViolationCollector);
			}
		}

		return true;
	}

	private void fillRecord(BCcExternalCarLineEO aExternalCarLineEO, BCiAOCarLine aCarLine, Date aImportDate) {
		aExternalCarLineEO.setCarLineCode(aCarLine.getCarLineCode());
		aExternalCarLineEO.setCarLineName(aCarLine.getCarLineName());
		aExternalCarLineEO.setState(aCarLine.getState());
		aExternalCarLineEO.setSortOrder(aCarLine.getSortOrder());
		aExternalCarLineEO.setImportDate(aImportDate);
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
		List<BCcExternalCarLineEO> externalCarLineList = carDAO.getExternalCarLineList(
				mandantEO.getMandantId(),
				null,
				aMinimalImportDate,
				null,
				null);

		for (BCcExternalCarLineEO externalCarModelVersionEO : externalCarLineList) {
			externalCarModelVersionEO.setState(aOutdatedAttributeState);
		}
	}

	@Override
	protected Class<? extends BCiAOCarLine> getExportDataClass(BCnMandant aMandant) {
		return BCcAOCarLine.class;
	}

	@Override
	public String getFilePrefix() {
		return "FAMILLE_EXTRACT";
	}
}
