package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarDesign;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarDesign;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarDesignEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarDesignImportProvider}
 * </p>
 * <p>
 * Description: External Geos car desing import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 14:40
 */
@Service
public class BCcExternalGeosCarDesignImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarDesign, BCcExternalCarDesignEO>
		implements BCiExternalGeosCarDesignImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarDesign> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<String, BCcExternalCarLineEO> carLineCache = new HashMap<>();

		for (BCiGeosCarDesign carDesign : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carDesign, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(
					dataIdentifier.getMarketMandantId(),
					carDesign,
					aImportDate,
					carLineCache);
			BCcExternalCarDesignEO externalCarDesignEO = carModelDAO.findExternalCarDesign(
					externalCarLineEO != null ? externalCarLineEO.getExternalCarLineId() : null,
					carDesign.getCarDesignCode());

			if (externalCarDesignEO == null) {
				externalCarDesignEO = new BCcExternalCarDesignEO();

				fillRecord(externalCarDesignEO, carDesign, externalCarLineEO, aImportDate);

				validateAndInsert(
						externalCarDesignEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarDesign,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (validateImportDate(
					externalCarDesignEO.getImportDate(),
					aImportDate,
					dataIdentifier,
					aImportResult)) {
				boolean isChanged = fillRecord(externalCarDesignEO, carDesign, externalCarLineEO, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarDesignEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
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

		List<BCcExternalCarDesignEO> externalCarDesignList = carModelDAO.getExternalCarDesignList(
				aMarketMandantId,
				null,
				null,
				aMinimalImportDate,
				null,
				null);
		for (BCcExternalCarDesignEO externalCarDesignEO : externalCarDesignList) {
			externalCarDesignEO.setState(aOutdatedAttributeState);
		}
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	private boolean fillRecord(
			BCcExternalCarDesignEO aExternalCarDesignEO,
			BCiGeosCarDesign aCarDesign,
			BCcExternalCarLineEO aExternalCarLineEO,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aExternalCarLineEO,
				aExternalCarDesignEO.getExternalCarLine(),
				aExternalCarDesignEO::setExternalCarLine,
				false);
		isChanged = updateValue(
				aCarDesign.getCarDesignCode(),
				aExternalCarDesignEO.getCarDesignCode(),
				aExternalCarDesignEO::setCarDesignCode,
				isChanged);
		isChanged = updateValue(
				aCarDesign.getCarDesignName(),
				aExternalCarDesignEO.getCarDesignName(),
				aExternalCarDesignEO::setCarDesignName,
				isChanged);
		isChanged = updateValue(aCarDesign.getState(), aExternalCarDesignEO.getState(), aExternalCarDesignEO::setState, isChanged);
		isChanged = updateValue(aCarDesign.getSortOrder(), aExternalCarDesignEO.getSortOrder(), aExternalCarDesignEO::setSortOrder, isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarDesignEO, isChanged);

		return isChanged;
	}

	@Override
	protected Class<? extends BCiGeosCarDesign> getExportDataClass() {
		return BCcGeosCarDesign.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_DESIGN;
	}

}
