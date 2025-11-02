package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarFuel;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarFuel;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarFuelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarFuelImportProvider}
 * </p>
 * <p>
 * Description: Geos car fuel import provider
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
public class BCcExternalGeosCarFuelImportProvider
		extends BCcExternalGeosCommonMandantDuplicationImportProvider<BCiGeosCarFuel, BCcExternalCarFuelEO>
		implements BCiExternalGeosCarFuelImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarFuel> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		for (BCiGeosCarFuel carFuel : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carFuel, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(dataIdentifier.getMarketMandantId());
			BCcExternalCarFuelEO externalCarFuelEO = carModelDAO.findExternalCarFuel(
					dataIdentifier.getMarketMandantId(),
					carFuel.getCarFuelCode());

			if (externalCarFuelEO == null) {
				externalCarFuelEO = new BCcExternalCarFuelEO();
				externalCarFuelEO.setMarketMandant(marketMandantEO);
				fillRecord(externalCarFuelEO, carFuel, aImportDate);

				validateAndInsert(
						externalCarFuelEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarFuel,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (validateImportDate(
					externalCarFuelEO.getImportDate(),
					aImportDate,
					dataIdentifier,
					aImportResult)) {
				boolean isChanged = fillRecord(externalCarFuelEO, carFuel, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarFuelEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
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

		List<BCcExternalCarFuelEO> externalCarFuelList = carModelDAO.getExternalCarFuelList(
				aMarketMandantId,
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarFuelEO externalCarFuelEO : externalCarFuelList) {
			externalCarFuelEO.setState(aOutdatedAttributeState);
		}
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	private boolean fillRecord(
			BCcExternalCarFuelEO aExternalCarFuelEO,
			BCiGeosCarFuel aCarFuel,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aCarFuel.getCarFuelCode(),
				aExternalCarFuelEO.getCarFuelCode(),
				aExternalCarFuelEO::setCarFuelCode,
				false);
		isChanged = updateValue(aCarFuel.getCarFuelName(), aExternalCarFuelEO.getCarFuelName(), aExternalCarFuelEO::setCarFuelName, isChanged);
		isChanged = updateValue(aCarFuel.getState(), aExternalCarFuelEO.getState(), aExternalCarFuelEO::setState, isChanged);
		isChanged = updateValue(aCarFuel.getSortOrder(), aExternalCarFuelEO.getSortOrder(), aExternalCarFuelEO::setSortOrder, isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarFuelEO, isChanged);

		return isChanged;

	}

	@Override
	protected Class<? extends BCiGeosCarFuel> getExportDataClass() {
		return BCcGeosCarFuel.class;
	}

	@Override
	protected BCiGeosCarFuel createRecord() {
		BCcGeosCarFuel geosCarFuel = new BCcGeosCarFuel();
		return geosCarFuel;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_FUEL;
	}
}
