package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarCountry;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarCountry;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCountryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarCountryImportProvider}
 * </p>
 * <p>
 * Description: External Geos car country import provider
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
public class BCcExternalGeosCarCountryImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarCountry, BCcExternalCarCountryEO>
		implements BCiExternalGeosCarCountryImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarCountry> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();
		BCcSortOrderResolver sortOrderResolver = new BCcSortOrderResolver(carModelDAO::resolveExternalCarCountryMaxSortOrder);

		for (BCiGeosCarCountry carCountry : aDataList) {
			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carCountry, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(
					dataIdentifier.getMarketMandantId(),
					carCountry,
					aImportDate,
					carLineCache);
			BCcExternalCarCountryEO externalCarCountryEO = carModelDAO.findExternalCarCountry(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carCountry.getCarCountryCode());

			if (externalCarCountryEO == null) {
				externalCarCountryEO = new BCcExternalCarCountryEO();

				fillRecord(externalCarCountryEO, carCountry, externalCarLineEO, aImportDate);
				externalCarCountryEO.setSortOrder(sortOrderResolver.getNextSortOrder(dataIdentifier.getMarketMandantId()));

				validateAndInsert(
						externalCarCountryEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarCountry,
						dataIdentifier.getResultContext(),
						aImportResult);

			}
			else if (validateImportDate(
					externalCarCountryEO.getImportDate(),
					aImportDate,
					dataIdentifier,
					aImportResult)) {
				boolean isChanged = fillRecord(externalCarCountryEO, carCountry, externalCarLineEO, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarCountryEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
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

		List<BCcExternalCarCountryEO> externalCarCountryList = carModelDAO.getExternalCarCountryList(
				aMarketMandantId,
				null,
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarCountryEO externalCarCountryEO : externalCarCountryList) {
			externalCarCountryEO.setState(aOutdatedAttributeState);
		}
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	private boolean fillRecord(
			BCcExternalCarCountryEO aExternalCarCountryEO,
			BCiGeosCarCountry aCarCountry,
			BCcExternalCarLineEO aCarLineEO,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aCarLineEO,
				aExternalCarCountryEO.getExternalCarLine(),
				aExternalCarCountryEO::setExternalCarLine,
				false);
		isChanged = updateValue(
				aCarCountry.getCarCountryCode(),
				aExternalCarCountryEO.getCarCountryCode(),
				aExternalCarCountryEO::setCarCountryCode,
				isChanged);
		isChanged = updateValue(
				aCarCountry.getCarCountryName(),
				aExternalCarCountryEO.getCarCountryName(),
				aExternalCarCountryEO::setCarCountryName,
				isChanged);
		isChanged = updateValue(aCarCountry.getState(), aExternalCarCountryEO.getState(), aExternalCarCountryEO::setState, isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarCountryEO, isChanged);

		return isChanged;
	}

	@Override
	protected Class<? extends BCiGeosCarCountry> getExportDataClass() {
		return BCcGeosCarCountry.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_COUNTRY;
	}

}
