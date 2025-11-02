package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarModelVersion;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarModelVersion;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarModelVersionImportProvider}
 * </p>
 * <p>
 * Description: External Geos car model version import provider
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
public class BCcExternalGeosCarModelVersionImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarModelVersion, BCcExternalCarModelVersionEO>
		implements BCiExternalGeosCarModelVersionImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarModelVersion> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
				aImportResult.getExternalSystemLogId(),
				LockMode.NONE);

		for (BCiGeosCarModelVersion carModelVersion : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carModelVersion, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			if (!validateCarModelVersionData(carModelVersion, dataIdentifier, aImportResult)) {
				continue;
			}

			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(dataIdentifier.getMarketMandantId());
			BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.findExternalCarModelVersion(
					marketMandantEO.getMarketMandantId(),
					carModelVersion.getLcdvCode());

			if (externalCarModelVersionEO == null) {
				externalCarModelVersionEO = new BCcExternalCarModelVersionEO();
				externalCarModelVersionEO.setCarModelDefinitionType(BCnCarModelDefinitionType.PSA);

				fillRecord(externalCarModelVersionEO, carModelVersion, externalSystemLogEO, aImportDate);
				externalCarModelVersionEO.setMarketMandant(marketMandantEO);

				validateAndInsert(
						externalCarModelVersionEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarModelVersion,
						dataIdentifier.getResultContext(),
						aImportResult);

			}
			else if (validateImportDate(
					externalCarModelVersionEO.getImportDate(),
					aImportDate,
					dataIdentifier,
					aImportResult)) {
				boolean isChanged = fillRecord(externalCarModelVersionEO, carModelVersion, externalSystemLogEO, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarModelVersionEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
				}
			}
		}
	}

	private boolean validateCarModelVersionData(
			BCiGeosCarModelVersion aCarModelVersion,
			BCcDataIdentifier aDataIdentifier,
			BCiExternalGeosImportResult aImportResult) {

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

			BCiExternalGeosImportResultContext resultContext = aDataIdentifier.getResultContext();
			aImportResult.appendViolation(resultContext, aDataIdentifier.getIdentifierCode().toString(), violations.toString());
			aImportResult.incrementFailedRecordCount(resultContext);

			return false;
		}

		return true;
	}

	private boolean fillRecord(
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO,
			BCiGeosCarModelVersion aGeosCarModelVersion,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aGeosCarModelVersion.getLcdvCode(),
				aExternalCarModelVersionEO.getCarModelVersionCode(),
				aExternalCarModelVersionEO::setCarModelVersionCode,
				false);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarLineCode(),
				aExternalCarModelVersionEO.getCarLineCode(),
				aExternalCarModelVersionEO::setCarLineCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarBodyCode(),
				aExternalCarModelVersionEO.getCarBodyCode(),
				aExternalCarModelVersionEO::setCarBodyCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarDesignCode(),
				aExternalCarModelVersionEO.getCarDesignCode(),
				aExternalCarModelVersionEO::setCarDesignCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarEngineCode(),
				aExternalCarModelVersionEO.getCarEngineCode(),
				aExternalCarModelVersionEO::setCarEngineCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarGearBoxCode(),
				aExternalCarModelVersionEO.getCarGearBoxCode(),
				aExternalCarModelVersionEO::setCarGearBoxCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarCountryCode(),
				aExternalCarModelVersionEO.getCarCountryCode(),
				aExternalCarModelVersionEO::setCarCountryCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarCustomerSegmentCode(),
				aExternalCarModelVersionEO.getCarCustomerSegmentCode(),
				aExternalCarModelVersionEO::setCarCustomerSegmentCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarModelYearCode(),
				aExternalCarModelVersionEO.getCarModelYearCode(),
				aExternalCarModelVersionEO::setCarModelYearCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarModelYearVersionCode(),
				aExternalCarModelVersionEO.getCarModelYearVersionCode(),
				aExternalCarModelVersionEO::setCarModelYearVersionCode,
				isChanged);
		isChanged = updateValue(
				StringUtils.isEmpty(aGeosCarModelVersion.getCarModelYearName())
						? aGeosCarModelVersion.getCarModelYearCode()
						: aGeosCarModelVersion.getCarModelYearName(),
				aExternalCarModelVersionEO.getCarModelYearName(),
				aExternalCarModelVersionEO::setCarModelYearName,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarUtilizationCode(),
				aExternalCarModelVersionEO.getCarUtilizationCode(),
				aExternalCarModelVersionEO::setCarUtilizationCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarFuelCode(),
				aExternalCarModelVersionEO.getCarFuelCode(),
				aExternalCarModelVersionEO::setCarFuelCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarModelVersionName(),
				aExternalCarModelVersionEO.getCarModelVersionName(),
				aExternalCarModelVersionEO::setCarModelVersionName,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getCarTaxCode(),
				aExternalCarModelVersionEO.getCarTaxCode(),
				aExternalCarModelVersionEO::setCarTaxCode,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getState(),
				aExternalCarModelVersionEO.getState(),
				aExternalCarModelVersionEO::setState,
				isChanged);
		isChanged = updateValue(
				Boolean.TRUE.equals(aGeosCarModelVersion.getSignificant()),
				aExternalCarModelVersionEO.isSignificant(),
				aExternalCarModelVersionEO::setSignificant,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelVersion.getSortOrder(),
				aExternalCarModelVersionEO.getSortOrder(),
				aExternalCarModelVersionEO::setSortOrder,
				isChanged);
		isChanged = updateValue(
				false,
				aExternalCarModelVersionEO.isIncomplete(),
				aExternalCarModelVersionEO::setIncomplete,
				isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarModelVersionEO, isChanged);

		if (isChanged) {
			aExternalCarModelVersionEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	@Override
	protected void processOutdatedData(
			BCcDataId aMarketMandantId,
			Date aMinimalImportDate,
			BCnCarModelAttributeState aOutdatedAttributeState) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		List<BCcExternalCarModelVersionEO> externalCarModelVersionList = carModelDAO.getExternalCarModelVersionList(
				aMarketMandantId,
				null,
				aMinimalImportDate,
				null,
				null,
				null);

		for (BCcExternalCarModelVersionEO externalCarModelVersionEO : externalCarModelVersionList) {
			externalCarModelVersionEO.setState(aOutdatedAttributeState);
		}

	}

	@Override
	protected Class<? extends BCiGeosCarModelVersion> getExportDataClass() {
		return BCcGeosCarModelVersion.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_MODEL_VERSION;
	}
}
