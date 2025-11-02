package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarDesign;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarDesign;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarDesignEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarDesignImportProvider}
 * </p>
 * <p>
 * Description: External AO car desing import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 14:40
 */
@Service
public class BCcExternalAOCarDesignImportProvider extends BCcExternalAOCarLineDependantDataImportProvider<BCiAOCarDesign>
		implements BCiExternalAOCarDesignImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant, List<BCiAOCarDesign> aDataList, StringBuilder aViolationCollector, Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();

		for (BCiAOCarDesign carDesign : aDataList) {

			List<String> dataIdent = resolveIdentifierCode(carDesign);
			if (dataIdent == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(mandantEO.getMandantId(), carDesign, carLineCache);
			BCcExternalCarDesignEO externalCarDesignEO = carDAO.findExternalCarDesign(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carDesign.getCarDesignCode());

			if (externalCarDesignEO == null) {
				externalCarDesignEO = new BCcExternalCarDesignEO();

				fillRecord(externalCarDesignEO, carDesign, externalCarLineEO, aImportDate);

				boolean isValid = validateInsert(externalCarDesignEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarDesign(externalCarDesignEO);
				}
			}
			else if (validateImportDate(externalCarDesignEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarDesignEO, carDesign, externalCarLineEO, aImportDate);
				validateUpdate(externalCarDesignEO, carDAO, dataIdent, aViolationCollector);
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

		List<BCcExternalCarDesignEO> externalCarDesignList = carDAO.getExternalCarDesignList(
				mandantEO.getMandantId(),
				null,
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarDesignEO externalCarDesignEO : externalCarDesignList) {
			externalCarDesignEO.setState(aOutdatedAttributeState);
		}
	}

	private void fillRecord(
			BCcExternalCarDesignEO aExternalCarDesignEO,
			BCiAOCarDesign aCarDesign,
			BCcExternalCarLineEO aExternalCarLineEO,
			Date aImportDate) {

		aExternalCarDesignEO.setExternalCarLine(aExternalCarLineEO);
		aExternalCarDesignEO.setCarDesignCode(aCarDesign.getCarDesignCode());
		aExternalCarDesignEO.setCarDesignName(aCarDesign.getCarDesignName());
		aExternalCarDesignEO.setState(aCarDesign.getState());
		aExternalCarDesignEO.setSortOrder(aCarDesign.getSortOrder());
		aExternalCarDesignEO.setImportDate(aImportDate);
	}

	@Override
	protected Class<? extends BCiAOCarDesign> getExportDataClass(BCnMandant aMandant) {
		return BCcAOCarDesign.class;
	}

	@Override
	public String getFilePrefix() {
		return "FINITION_EXTRACT";
	}
}
