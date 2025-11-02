package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarGearBox;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarGearBox;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarGearBoxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarGearBoxImportProvider}
 * </p>
 * <p>
 * Description: Geos car gear box import provider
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
public class BCcExternalGeosCarGearBoxImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarGearBox, BCcExternalCarGearBoxEO>
		implements BCiExternalGeosCarGearBoxImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarGearBox> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();

		for (BCiGeosCarGearBox carGearBox : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carGearBox, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(
					dataIdentifier.getMarketMandantId(),
					carGearBox,
					aImportDate,
					carLineCache);
			BCcExternalCarGearBoxEO externalCarGearBoxEO = carModelDAO.findExternalCarGearBox(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carGearBox.getCarGearBoxCode());

			if (externalCarGearBoxEO == null) {
				externalCarGearBoxEO = new BCcExternalCarGearBoxEO();

				fillRecord(externalCarGearBoxEO, carGearBox, externalCarLineEO, aImportDate);

				validateAndInsert(externalCarGearBoxEO, dataIdentifier.getIdentifierCode(), carModelDAO::insertExternalCarGearBox,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (validateImportDate(
					externalCarGearBoxEO.getImportDate(),
					aImportDate,
					dataIdentifier,
					aImportResult)) {
				boolean isChanged = fillRecord(externalCarGearBoxEO, carGearBox, externalCarLineEO, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarGearBoxEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
				}
			}
		}

	}

	private boolean fillRecord(
			BCcExternalCarGearBoxEO aExternalCarGearBoxEO,
			BCiGeosCarGearBox aCarGearBox,
			BCcExternalCarLineEO aExternalCarLineEO,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aExternalCarLineEO,
				aExternalCarGearBoxEO.getExternalCarLine(),
				aExternalCarGearBoxEO::setExternalCarLine,
				false);
		isChanged = updateValue(
				aCarGearBox.getCarGearBoxCode(),
				aExternalCarGearBoxEO.getCarGearBoxCode(),
				aExternalCarGearBoxEO::setCarGearBoxCode,
				isChanged);
		isChanged = updateValue(
				aCarGearBox.getCarGearBoxName(),
				aExternalCarGearBoxEO.getCarGearBoxName(),
				aExternalCarGearBoxEO::setCarGearBoxName,
				isChanged);
		isChanged = updateValue(aCarGearBox.getState(), aExternalCarGearBoxEO.getState(), aExternalCarGearBoxEO::setState, isChanged);
		isChanged = updateValue(
				aCarGearBox.getSortOrder(),
				aExternalCarGearBoxEO.getSortOrder(),
				aExternalCarGearBoxEO::setSortOrder,
				isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarGearBoxEO, isChanged);

		return isChanged;
	}

	@Override
	protected void processOutdatedData(
			BCcDataId aMarketMandantId,
			Date aMinimalImportDate,
			BCnCarModelAttributeState aOutdatedAttributeState) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		List<BCcExternalCarGearBoxEO> externalCarGearBoxList = carModelDAO.getExternalCarGearBoxList(
				aMarketMandantId,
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
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	@Override
	protected Class<? extends BCiGeosCarGearBox> getExportDataClass() {
		return BCcGeosCarGearBox.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_GEAR_BOX;
	}
}
