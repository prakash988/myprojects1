package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCarModelVersion;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCcAOCitroenCarModelVersion;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiAOCarModelVersion;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCarModelVersionImportProvider}
 * </p>
 * <p>
 * Description: External AO car model version import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 14:33
 */
@Service
public class BCcExternalAOCarModelVersionImportProvider
		extends BCcExternalAOCarLineDependantDataImportProvider<BCiAOCarModelVersion>
		implements BCiExternalAOCarModelVersionImportProvider {

	@Override
	protected boolean importData(
			BCnMandant aMandant,
			List<BCiAOCarModelVersion> aDataList,
			StringBuilder aViolationCollector,
			Date aImportDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		for (BCiAOCarModelVersion carModelVersion : aDataList) {

			List<String> dataIdent = resolveIdentifierCode(carModelVersion);
			if (dataIdent == null) {
				continue;
			}

			if (!validateCarModelVersionData(carModelVersion, dataIdent, aViolationCollector)) {
				continue;
			}

			BCcExternalCarModelVersionEO externalCarModelVersionEO = carDAO.findExternalCarModelVersion(
					mandantEO.getMandantId(),
					carModelVersion.getLcdvCode());

			if (externalCarModelVersionEO == null) {
				externalCarModelVersionEO = new BCcExternalCarModelVersionEO();

				fillRecord(externalCarModelVersionEO, carModelVersion, aImportDate);
				externalCarModelVersionEO.setMandant(mandantEO);

				boolean isValid = validateInsert(externalCarModelVersionEO, dataIdent, aViolationCollector);
				if (isValid) {
					carDAO.insertExternalCarModelVersion(externalCarModelVersionEO);
				}
			}
			else if (validateImportDate(externalCarModelVersionEO.getImportDate(), aImportDate, dataIdent, aViolationCollector)) {
				fillRecord(externalCarModelVersionEO, carModelVersion, aImportDate);
				validateUpdate(externalCarModelVersionEO, carDAO, dataIdent, aViolationCollector);
			}

		}

		return true;
	}

	private boolean validateCarModelVersionData(
			BCiAOCarModelVersion aCarModelVersion,
			List<String> aIdentification,
			StringBuilder aViolationCollector) {

		String carUtilizationCode = aCarModelVersion.getCarUtilizationCode();
		String carFuelCode = aCarModelVersion.getCarFuelCode();

		boolean containsCarUtilizationCode = carUtilizationCode != null && carUtilizationCode.contains("?");
		boolean containsCarFuelCode = carFuelCode != null && carFuelCode.contains("?");

		if (containsCarUtilizationCode || containsCarFuelCode) {

			StringBuilder violations = new StringBuilder();
			violations.append("Invalid ");
			if (containsCarUtilizationCode) {
				violations.append("CarUtilizationCode");
			}

			if (containsCarFuelCode) {
				if (containsCarUtilizationCode) {
					violations.append(" and ");
				}
				violations.append("CarFuelCode");
			}

			violations.append(" contain(s) \"?\"");

			handleViolations(violations.toString(), aIdentification, aViolationCollector);
			return false;
		}

		return true;
	}

	private void fillRecord(
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO,
			BCiAOCarModelVersion aAOCarModelVersion,
			Date aImportDate) {

		aExternalCarModelVersionEO.setLcdvCode(aAOCarModelVersion.getLcdvCode());
		aExternalCarModelVersionEO.setCarLineCode(aAOCarModelVersion.getCarLineCode());
		aExternalCarModelVersionEO.setCarBodyCode(aAOCarModelVersion.getCarBodyCode());
		aExternalCarModelVersionEO.setCarDesignCode(aAOCarModelVersion.getCarDesignCode());
		aExternalCarModelVersionEO.setCarEngineCode(aAOCarModelVersion.getCarEngineCode());
		aExternalCarModelVersionEO.setCarGearBoxCode(aAOCarModelVersion.getCarGearBoxCode());
		aExternalCarModelVersionEO.setCarCountryCode(aAOCarModelVersion.getCarCountryCode());
		aExternalCarModelVersionEO.setCarCustomerSegmentCode(aAOCarModelVersion.getCarCustomerSegmentCode());
		aExternalCarModelVersionEO.setCarModelYearCode(aAOCarModelVersion.getCarModelYearCode());
		aExternalCarModelVersionEO.setCarModelYearVersionCode(aAOCarModelVersion.getCarModelYearVersionCode());
		aExternalCarModelVersionEO.setCarModelYearName(aAOCarModelVersion.getCarModelYearName());
		aExternalCarModelVersionEO.setCarUtilizationCode(aAOCarModelVersion.getCarUtilizationCode());
		aExternalCarModelVersionEO.setCarFuelCode(aAOCarModelVersion.getCarFuelCode());
		aExternalCarModelVersionEO.setCarModelVersionName(aAOCarModelVersion.getCarModelVersionName());
		aExternalCarModelVersionEO.setCarTaxCode(aAOCarModelVersion.getCarTaxCode());
		aExternalCarModelVersionEO.setState(aAOCarModelVersion.getState());
		aExternalCarModelVersionEO.setSignificant(Boolean.TRUE.equals(aAOCarModelVersion.getSignificant()));
		aExternalCarModelVersionEO.setSortOrder(aAOCarModelVersion.getSortOrder());
		aExternalCarModelVersionEO.setImportDate(aImportDate);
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

		List<BCcExternalCarModelVersionEO> externalCarModelVersionList = carDAO.getExternalCarModelVersionList(
				mandantEO.getMandantId(),
				null,
				aMinimalImportDate);

		for (BCcExternalCarModelVersionEO externalCarModelVersionEO : externalCarModelVersionList) {
			externalCarModelVersionEO.setState(aOutdatedAttributeState);
		}

	}

	@Override
	protected Class<? extends BCiAOCarModelVersion> getExportDataClass(BCnMandant aMandant) {
		if (BCnMandant.CITROEN.equals(aMandant) || BCnMandant.DS.equals(aMandant)) {
			return BCcAOCitroenCarModelVersion.class;
		}
		else {
			return BCcAOCarModelVersion.class;
		}
	}

	@Override
	public String getFilePrefix() {
		return "VERSION_EXTRACT";
	}
}
