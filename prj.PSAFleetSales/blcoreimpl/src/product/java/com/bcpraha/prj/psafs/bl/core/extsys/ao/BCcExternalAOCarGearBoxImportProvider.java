package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarGearBox;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarGearBox;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarGearBoxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarGearBoxImportProvider}
 * </p>
 * <p>
 * Description: AO car gear box import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 15:01
 */
@Service
public class BCcExternalAOCarGearBoxImportProvider extends BCcExternalAOCarLineDependantDataImportProvider<BCiAOCarGearBox>
		implements BCiExternalAOCarGearBoxImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant, List<BCiAOCarGearBox> aDataList, StringBuilder aViolationCollector, Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();

		for (BCiAOCarGearBox carGearBox : aDataList) {

			List<String> dataIdent = resolveIdentifierCode(carGearBox);
			if (dataIdent == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(mandantEO.getMandantId(), carGearBox, carLineCache);
			BCcExternalCarGearBoxEO externalCarGearBoxEO = carDAO.findExternalCarGearBox(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carGearBox.getCarGearBoxCode());

			if (externalCarGearBoxEO == null) {
				externalCarGearBoxEO = new BCcExternalCarGearBoxEO();

				fillRecord(externalCarGearBoxEO, carGearBox, externalCarLineEO, aImportDate);

				boolean isValid = validateInsert(externalCarGearBoxEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarGearBox(externalCarGearBoxEO);
				}
			}
			else if (validateImportDate(externalCarGearBoxEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarGearBoxEO, carGearBox, externalCarLineEO, aImportDate);
				validateUpdate(externalCarGearBoxEO, carDAO, dataIdent, aViolationCollector);
			}
		}

		return true;

	}

	private void fillRecord(
			BCcExternalCarGearBoxEO aExternalCarGearBoxEO,
			BCiAOCarGearBox aCarGearBox,
			BCcExternalCarLineEO aExternalCarLineEO,
			Date aImportDate) {

		aExternalCarGearBoxEO.setExternalCarLine(aExternalCarLineEO);
		aExternalCarGearBoxEO.setCarGearBoxCode(aCarGearBox.getCarGearBoxCode());
		aExternalCarGearBoxEO.setCarGearBoxName(aCarGearBox.getCarGearBoxName());
		aExternalCarGearBoxEO.setState(aCarGearBox.getState());
		aExternalCarGearBoxEO.setSortOrder(aCarGearBox.getSortOrder());
		aExternalCarGearBoxEO.setImportDate(aImportDate);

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

		List<BCcExternalCarGearBoxEO> externalCarGearBoxList = carDAO.getExternalCarGearBoxList(
				mandantEO.getMandantId(),
				null,
				null,
				aMinimalImportDate,
				null,
				null);

		for (BCcExternalCarGearBoxEO externalCarGearBoxEO : externalCarGearBoxList) {
			externalCarGearBoxEO.setState(aOutdatedAttributeState);
		}
	}

	@Override
	protected Class<? extends BCiAOCarGearBox> getExportDataClass(BCnMandant aMandant) {
		return BCcAOCarGearBox.class;
	}

	@Override
	public String getFilePrefix() {
		return "BOITE_EXTRACT";
	}
}
