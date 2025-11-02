package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarUtilization;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarUtilization;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarUtilizationImportProvider}
 * </p>
 * <p>
 * Description: AO car utilization import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 15:17
 */
@Service
public class BCcExternalAOCarUtilizationImportProvider extends BCcExternalAOCommonImportProvider<BCiAOCarUtilization>
		implements BCiExternalAOCarUtilizationImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant, List<BCiAOCarUtilization> aDataList, StringBuilder aViolationCollector, Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		for (BCiAOCarUtilization carUtilization : aDataList) {

			List<String> dataIdent = resolveIdentifierCode(carUtilization);
			if (dataIdent == null) {
				continue;
			}

			BCcExternalCarUtilizationEO externalCarUtilizationEO = carDAO.findExternalCarUtilization(
					mandantEO.getMandantId(),
					carUtilization.getCarUtilizationCode());

			if (externalCarUtilizationEO == null) {
				externalCarUtilizationEO = new BCcExternalCarUtilizationEO();

				fillRecord(externalCarUtilizationEO, carUtilization, aImportDate);
				externalCarUtilizationEO.setMandant(mandantEO);

				boolean isValid = validateInsert(externalCarUtilizationEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarUtilization(externalCarUtilizationEO);
				}
			}
			else if (validateImportDate(externalCarUtilizationEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarUtilizationEO, carUtilization, aImportDate);
				validateUpdate(externalCarUtilizationEO, carDAO, dataIdent, aViolationCollector);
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

		List<BCcExternalCarUtilizationEO> externalCarUtilizationList = carDAO.getExternalCarUtilizationList(
				mandantEO.getMandantId(),
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarUtilizationEO externalCarUtilizationEO : externalCarUtilizationList) {
			externalCarUtilizationEO.setState(aOutdatedAttributeState);
		}
	}

	private void fillRecord(
			BCcExternalCarUtilizationEO aExternalCarUtilizationEO,
			BCiAOCarUtilization aCarUtilization,
			Date aImportDate) {

		aExternalCarUtilizationEO.setCarUtilizationCode(aCarUtilization.getCarUtilizationCode());
		aExternalCarUtilizationEO.setCarUtilizationName(aCarUtilization.getCarUtilizationName());
		aExternalCarUtilizationEO.setState(BCnCarModelAttributeState.OPEN);
		aExternalCarUtilizationEO.setSortOrder(aCarUtilization.getSortOrder());
		aExternalCarUtilizationEO.setImportDate(aImportDate);
	}

	@Override
	protected Class<? extends BCiAOCarUtilization> getExportDataClass(BCnMandant aMandant) {
		return BCcAOCarUtilization.class;
	}

	@Override
	public String getFilePrefix() {
		return "VPVU_EXTRACT";
	}
}
