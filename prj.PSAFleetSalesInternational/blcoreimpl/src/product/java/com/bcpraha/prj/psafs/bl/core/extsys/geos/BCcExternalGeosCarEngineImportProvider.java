package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarEngine;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarEngine;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEngineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarEngineImportProvider}
 * </p>
 * <p>
 * Description: Geos car engine import provider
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
public class BCcExternalGeosCarEngineImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarEngine, BCcExternalCarEngineEO>
		implements BCiExternalGeosCarEngineImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarEngine> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();

		for (BCiGeosCarEngine carEngine : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carEngine, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(
					dataIdentifier.getMarketMandantId(),
					carEngine,
					aImportDate,
					carLineCache);
			BCcExternalCarEngineEO externalCarEngineEO = carModelDAO.findExternalCarEngine(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carEngine.getCarEngineCode());

			if (externalCarEngineEO == null) {
				externalCarEngineEO = new BCcExternalCarEngineEO();

				fillRecord(externalCarEngineEO, carEngine, externalCarLineEO, aImportDate);

				validateAndInsert(
						externalCarEngineEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarEngine,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (validateImportDate(externalCarEngineEO.getImportDate(), aImportDate, dataIdentifier, aImportResult)) {
				boolean isChanged = fillRecord(externalCarEngineEO, carEngine, externalCarLineEO, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarEngineEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
				}
			}
		}
	}

	@Override
	protected void processOutdatedData(
			BCcDataId aMarketMandantId,
			Date aMinimalImportDate,
			BCnCarModelAttributeState aOutdatedAttributeState) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		List<BCcExternalCarEngineEO> externalCarEngineList = carModelDAO.getExternalCarEngineList(
				aMarketMandantId,
				null,
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarEngineEO externalCarEngineEO : externalCarEngineList) {
			externalCarEngineEO.setState(aOutdatedAttributeState);
		}
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	private boolean fillRecord(
			BCcExternalCarEngineEO aExternalCarEngineEO,
			BCiGeosCarEngine aCarEngine,
			BCcExternalCarLineEO aExternalCarLineEO,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aExternalCarLineEO,
				aExternalCarEngineEO.getExternalCarLine(),
				aExternalCarEngineEO::setExternalCarLine,
				false);
		isChanged = updateValue(
				aCarEngine.getCarEngineCode(),
				aExternalCarEngineEO.getCarEngineCode(),
				aExternalCarEngineEO::setCarEngineCode,
				isChanged);
		isChanged = updateValue(
				aCarEngine.getCarEngineName(),
				aExternalCarEngineEO.getCarEngineName(),
				aExternalCarEngineEO::setCarEngineName,
				isChanged);
		isChanged = updateValue(aCarEngine.getState(), aExternalCarEngineEO.getState(), aExternalCarEngineEO::setState, isChanged);
		isChanged = updateValue(aCarEngine.getSortOrder(), aExternalCarEngineEO.getSortOrder(), aExternalCarEngineEO::setSortOrder, isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarEngineEO, isChanged);

		return isChanged;

	}

	@Override
	protected Class<? extends BCiGeosCarEngine> getExportDataClass() {
		return BCcGeosCarEngine.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_ENGINE;
	}
}
