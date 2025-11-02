package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarCountry;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarCountry;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCountryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarCountryImportProvider}
 * </p>
 * <p>
 * Description: External Ao car country import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 13:46
 */
@Service
public class BCcExternalAOCarCountryImportProvider extends BCcExternalAOCarLineDependantDataImportProvider<BCiAOCarCountry>
		implements BCiExternalAOCarCountryImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant, List<BCiAOCarCountry> aDataList, StringBuilder aViolationCollector, Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();

		Integer sortOrder = BCsCommonUtils.coalesce(carDAO.resolveExternalCarCountryMaxSortOrder(mandantEO.getMandantId()), 0);

		for (BCiAOCarCountry carCountry : aDataList) {

			List<String> dataIdent = resolveIdentifierCode(carCountry);
			if (dataIdent == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(mandantEO.getMandantId(), carCountry, carLineCache);
			BCcExternalCarCountryEO externalCarCountryEO = carDAO.findExternalCarCountry(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carCountry.getCarCountryCode());

			if (externalCarCountryEO == null) {
				externalCarCountryEO = new BCcExternalCarCountryEO();

				fillRecord(externalCarCountryEO, carCountry, externalCarLineEO, aImportDate);
				externalCarCountryEO.setSortOrder(++sortOrder);

				boolean isValid = validateInsert(externalCarCountryEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarCountry(externalCarCountryEO);
				}
			}
			else if (validateImportDate(externalCarCountryEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarCountryEO, carCountry, externalCarLineEO, aImportDate);
				validateUpdate(externalCarCountryEO, carDAO, dataIdent, aViolationCollector);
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

		List<BCcExternalCarCountryEO> externalCarCountryList = carDAO.getExternalCarCountryList(
				mandantEO.getMandantId(),
				null,
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarCountryEO externalCarCountryEO : externalCarCountryList) {
			externalCarCountryEO.setState(aOutdatedAttributeState);
		}
	}

	private void fillRecord(
			BCcExternalCarCountryEO aExternalCarCountryEO,
			BCiAOCarCountry aCarCountry,
			BCcExternalCarLineEO aCarLineEO,
			Date aImportDate) {

		aExternalCarCountryEO.setExternalCarLine(aCarLineEO);
		aExternalCarCountryEO.setCarCountryCode(aCarCountry.getCarCountryCode());
		aExternalCarCountryEO.setCarCountryName(aCarCountry.getCarCountryName());
		aExternalCarCountryEO.setState(aCarCountry.getState());
		aExternalCarCountryEO.setImportDate(aImportDate);
	}

	@Override
	protected Class<? extends BCiAOCarCountry> getExportDataClass(BCnMandant aMandant) {
		return BCcAOCarCountry.class;
	}

	@Override
	public String getFilePrefix() {
		return "BASE_EXTRACT";
	}
}
