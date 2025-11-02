package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarFuel;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarFuel;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarFuelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarFuelImportProvider}
 * </p>
 * <p>
 * Description: AO car fuel import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 14:53
 */
@Service
public class BCcExternalAOCarFuelImportProvider extends BCcExternalAOCommonImportProvider<BCiAOCarFuel>
		implements BCiExternalAOCarFuelImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant, List<BCiAOCarFuel> aDataList, StringBuilder aViolationCollector, Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		for (BCiAOCarFuel carFuel : aDataList) {

			List<String> dataIdent = resolveIdentifierCode(carFuel);
			if (dataIdent == null) {
				continue;
			}

			BCcExternalCarFuelEO externalCarFuelEO = carDAO.findExternalCarFuel(
					mandantEO.getMandantId(),
					carFuel.getCarFuelCode());

			if (externalCarFuelEO == null) {
				externalCarFuelEO = new BCcExternalCarFuelEO();

				fillRecord(externalCarFuelEO, carFuel, aImportDate);
				externalCarFuelEO.setMandant(mandantEO);

				boolean isValid = validateInsert(externalCarFuelEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarFuel(externalCarFuelEO);
				}
			}
			else if (validateImportDate(externalCarFuelEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarFuelEO, carFuel, aImportDate);
				validateUpdate(externalCarFuelEO, carDAO, dataIdent, aViolationCollector);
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

		List<BCcExternalCarFuelEO> externalCarFuelList = carDAO.getExternalCarFuelList(
				mandantEO.getMandantId(),
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarFuelEO externalCarFuelEO : externalCarFuelList) {
			externalCarFuelEO.setState(aOutdatedAttributeState);
		}
	}

	private void fillRecord(
			BCcExternalCarFuelEO aExternalCarFuelEO,
			BCiAOCarFuel aCarFuel,
			Date aImportDate) {

		aExternalCarFuelEO.setCarFuelCode(aCarFuel.getCarFuelCode());
		aExternalCarFuelEO.setCarFuelName(aCarFuel.getCarFuelName());
		aExternalCarFuelEO.setState(aCarFuel.getState());
		aExternalCarFuelEO.setSortOrder(aCarFuel.getSortOrder());
		aExternalCarFuelEO.setImportDate(aImportDate);
	}

	@Override
	protected Class<? extends BCiAOCarFuel> getExportDataClass(BCnMandant aMandant) {
		return BCcAOCarFuel.class;
	}

	@Override
	public String getFilePrefix() {
		return "ENERGIE_EXTRACT";
	}
}
