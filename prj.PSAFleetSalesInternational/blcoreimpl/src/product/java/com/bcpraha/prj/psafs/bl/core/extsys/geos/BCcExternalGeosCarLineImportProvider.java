package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarLine;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarLine;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarLineImportProvider}
 * </p>
 * <p>
 * Description: External Geos Car line import provider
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
public class BCcExternalGeosCarLineImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarLine, BCcExternalCarLineEO>
		implements BCiExternalGeosCarLineImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarLine> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		for (BCiGeosCarLine carLine : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carLine, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(dataIdentifier.getMarketMandantId());
			BCcExternalCarLineEO externalCarLineEO = carModelDAO.findExternalCarLine(
					marketMandantEO.getMarketMandantId(),
					carLine.getCarLineCode());

			if (externalCarLineEO == null) {
				externalCarLineEO = new BCcExternalCarLineEO();

				fillRecord(externalCarLineEO, carLine, aImportDate);
				externalCarLineEO.setMarketMandant(marketMandantEO);

				validateAndInsert(
						externalCarLineEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarLine,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (externalCarLineEO.isIncomplete()) {
				boolean isChanged = fillRecord(externalCarLineEO, carLine, aImportDate);
				if (isChanged) {
					boolean isValid = validateUpdate(
							externalCarLineEO,
							systemDAO,
							dataIdentifier.getIdentifierCode(),
							aImportResult.getViolationCollector());
					if (isValid) {
						aImportResult.incrementInsertedRecordCount(dataIdentifier.getResultContext());
					}
					else {
						aImportResult.incrementFailedRecordCount(dataIdentifier.getResultContext());
					}
				}

			}
			else if (validateImportDate(
					externalCarLineEO.getImportDate(),
					aImportDate,
					dataIdentifier,
					aImportResult)) {
				boolean isChanged = fillRecord(externalCarLineEO, carLine, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarLineEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
				}
			}
		}
	}

	private boolean fillRecord(BCcExternalCarLineEO aExternalCarLineEO, BCiGeosCarLine aCarLine, Date aImportDate) {

		boolean isChanged = updateValue(false, aExternalCarLineEO.isIncomplete(), aExternalCarLineEO::setIncomplete, false);
		isChanged = updateValue(aCarLine.getCarLineCode(), aExternalCarLineEO.getCarLineCode(), aExternalCarLineEO::setCarLineCode, isChanged);
		isChanged = updateValue(aCarLine.getCarLineName(), aExternalCarLineEO.getCarLineName(), aExternalCarLineEO::setCarLineName, isChanged);
		isChanged = updateValue(aCarLine.getState(), aExternalCarLineEO.getState(), aExternalCarLineEO::setState, isChanged);
		isChanged = updateValue(aCarLine.getSortOrder(), aExternalCarLineEO.getSortOrder(), aExternalCarLineEO::setSortOrder, isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarLineEO, isChanged);

		return isChanged;
	}

	@Override
	protected void processOutdatedData(
			BCcDataId aMarketMandantId,
			Date aMinimalImportDate,
			BCnCarModelAttributeState aOutdatedAttributeState) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		List<BCcExternalCarLineEO> externalCarLineList = carModelDAO.getExternalCarLineList(
				aMarketMandantId,
				null,
				null,
				aMinimalImportDate,
				false,
				null,
				null);

		for (BCcExternalCarLineEO externalCarLineEO : externalCarLineList) {
			externalCarLineEO.setState(aOutdatedAttributeState);
		}
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	@Override
	protected Class<? extends BCiGeosCarLine> getExportDataClass() {
		return BCcGeosCarLine.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_LINE;
	}
}
