package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarBody;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarBody;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBodyEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarBodyImportProvider}
 * </p>
 * <p>
 * Description: External Geos car body import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 12:38
 */
@Service
public class BCcExternalGeosCarBodyImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarBody, BCcExternalCarBodyEO>
		implements BCiExternalGeosCarBodyImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarBody> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();

		for (BCiGeosCarBody carBody : aDataList) {
			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carBody, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(
					dataIdentifier.getMarketMandantId(),
					carBody,
					aImportDate,
					carLineCache);
			BCcExternalCarBodyEO externalCarBodyEO = carModelDAO.findExternalCarBody(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carBody.getCarBodyCode());

			if (externalCarBodyEO == null) {
				externalCarBodyEO = new BCcExternalCarBodyEO();

				fillRecord(externalCarBodyEO, carBody, externalCarLineEO, aImportDate);

				validateAndInsert(
						externalCarBodyEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarBody,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (validateImportDate(externalCarBodyEO.getImportDate(), aImportDate, dataIdentifier, aImportResult)) {
				boolean isChanged = fillRecord(externalCarBodyEO, carBody, externalCarLineEO, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarBodyEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
				}
			}
		}

	}

	private boolean fillRecord(
			BCcExternalCarBodyEO aExternalCarBodyEO,
			BCiGeosCarBody aCarBody,
			BCcExternalCarLineEO aExternalCarLineEO,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aExternalCarLineEO,
				aExternalCarBodyEO.getExternalCarLine(),
				aExternalCarBodyEO::setExternalCarLine,
				false);
		isChanged = updateValue(aCarBody.getCarBodyCode(), aExternalCarBodyEO.getCarBodyCode(), aExternalCarBodyEO::setCarBodyCode, isChanged);
		isChanged = updateValue(aCarBody.getCarBodyName(), aExternalCarBodyEO.getCarBodyName(), aExternalCarBodyEO::setCarBodyName, isChanged);
		isChanged = updateValue(aCarBody.getState(), aExternalCarBodyEO.getState(), aExternalCarBodyEO::setState, isChanged);
		isChanged = updateValue(aCarBody.getSortOrder(), aExternalCarBodyEO.getSortOrder(), aExternalCarBodyEO::setSortOrder, isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarBodyEO, isChanged);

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

		List<BCcExternalCarBodyEO> externalCarBodyList = carModelDAO.getExternalCarBodyList(
				aMarketMandantId,
				null,
				null,
				aMinimalImportDate,
				null,
				null);

		for (BCcExternalCarBodyEO externalCarBodyEO : externalCarBodyList) {
			externalCarBodyEO.setState(aOutdatedAttributeState);
		}

	}

	@Override
	protected Class<? extends BCiGeosCarBody> getExportDataClass() {
		return BCcGeosCarBody.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_BODY;
	}
}
