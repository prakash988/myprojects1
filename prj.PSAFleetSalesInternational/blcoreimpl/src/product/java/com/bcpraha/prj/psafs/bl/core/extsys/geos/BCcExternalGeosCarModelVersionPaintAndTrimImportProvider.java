package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarModelVersionPaintAndTrim;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarModelVersionPaintAndTrim;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarModelVersionPaintAndTrimImportProvider}
 * </p>
 * <p>
 * Description: external geos car model version paint and trim import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/10/2022 10:02 AM
 */
@Service
public class BCcExternalGeosCarModelVersionPaintAndTrimImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarModelVersionPaintAndTrim, BCcExternalCarModelVersionOptionEO>
		implements BCiExternalGeosCarModelVersionPaintAndTrimImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarModelVersionPaintAndTrim> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
				aImportResult.getExternalSystemLogId(),
				LockMode.NONE);

		BCcGeosDataCache<BCcExternalCarModelVersionEO> carModelVersionCache = new BCcGeosDataCache<>();
		BCcGeosDataCache<BCcExternalCarModelOptionEO> carModelOptionCache = new BCcGeosDataCache<>();

		for (BCiGeosCarModelVersionPaintAndTrim carModelVersionPaintAndTrim : aDataList) {
			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(
					aExternalSystemConfigurationResolver,
					carModelVersionPaintAndTrim,
					aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcExternalCarModelVersionEO externalCarModelVersionEO = resolveExternalCarModelVersion(
					dataIdentifier.getMarketMandantId(),
					carModelVersionPaintAndTrim.getLcdvCode(),
					aImportResult,
					aImportDate,
					carModelVersionCache);
			if (externalCarModelVersionEO == null) {
				aImportResult.incrementFailedRecordCount(dataIdentifier.getResultContext());
				continue;
			}

			updateCarModelVersionOption(
					externalCarModelVersionEO,
					carModelVersionPaintAndTrim,
					dataIdentifier,
					carModelVersionPaintAndTrim.getCarModelPaintCode(),
					carModelVersionPaintAndTrim.getCarModelPaintName(),
					externalSystemLogEO,
					carModelOptionCache,
					aImportDate, aImportResult);
			updateCarModelVersionOption(
					externalCarModelVersionEO,
					carModelVersionPaintAndTrim,
					dataIdentifier,
					carModelVersionPaintAndTrim.getCarModelTrimCode(),
					carModelVersionPaintAndTrim.getCarModelTrimName(),
					externalSystemLogEO,
					carModelOptionCache,
					aImportDate, aImportResult);
		}

	}

	private void updateCarModelVersionOption(
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO,
			BCiGeosCarModelVersionPaintAndTrim aCarModelVersionPaintAndTrim,
			BCcDataIdentifier aDataIdentifier,
			String aFullOptionCode,
			String aOptionName,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCcGeosDataCache<BCcExternalCarModelOptionEO> aCarModelOptionCache,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		String optionCode = StringUtils.substring(aFullOptionCode, 0, 4);

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalCarModelOptionEO externalCarModelOptionEO = resolveExternalCarModelOption(
				aDataIdentifier.getMarketMandantId(),
				optionCode,
				aImportDate,
				aCarModelOptionCache);
		if (externalCarModelOptionEO == null) {
			aImportResult.incrementFailedRecordCount(aDataIdentifier.getResultContext());
			return;
		}

		BCcExternalCarModelVersionOptionEO externalCarModelVersionOptionEO = carModelDAO.findExternalCarModelVersionOption(
				aExternalCarModelVersionEO.getExternalCarModelVersionId(),
				externalCarModelOptionEO.getExternalCarModelOptionId());

		if (externalCarModelVersionOptionEO == null) {
			externalCarModelVersionOptionEO = new BCcExternalCarModelVersionOptionEO();
			externalCarModelVersionOptionEO.setExternalCarModelVersion(aExternalCarModelVersionEO);
			externalCarModelVersionOptionEO.setExternalCarModelOption(externalCarModelOptionEO);
			externalCarModelVersionOptionEO.setValidSince(null);
			externalCarModelVersionOptionEO.setValidUntil(null);
			externalCarModelVersionOptionEO.setMinimalPrice(null);
			externalCarModelVersionOptionEO.setMaximalPrice(null);
			externalCarModelVersionOptionEO.setSignificant(true);
			externalCarModelVersionOptionEO.setSortOrder(1000);

			fillRecord(externalCarModelVersionOptionEO, aCarModelVersionPaintAndTrim, aImportDate, aExternalSystemLogEO);

			boolean isValid = validateAndInsert(
					externalCarModelVersionOptionEO,
					aDataIdentifier.getIdentifierCode(),
					carModelDAO::insertExternalCarModelVersionOption,
					aDataIdentifier.getResultContext(),
					aImportResult);
			if (isValid && externalCarModelOptionEO.isIncomplete()) {
				externalCarModelOptionEO.setIncomplete(false);
				externalCarModelOptionEO.setCarModelOptionType(resolveCarModelOptionType(BCnCarModelOptionType.COLOR_AND_TRIM, optionCode));
				externalCarModelOptionEO.setCarModelOptionName(aOptionName);
			}
		}
		else if (validateImportDate(
				externalCarModelVersionOptionEO.getImportDate(),
				aImportDate,
				aDataIdentifier,
				aImportResult)) {
			boolean isChanged = fillRecord(
					externalCarModelVersionOptionEO,
					aCarModelVersionPaintAndTrim,
					aImportDate,
					aExternalSystemLogEO);
			if (isChanged) {
				validateUpdate(
						externalCarModelVersionOptionEO,
						aDataIdentifier.getIdentifierCode(),
						aDataIdentifier.getResultContext(),
						aImportResult);
			}
		}
	}

	private boolean fillRecord(
			BCcExternalCarModelVersionOptionEO aExternalCarModelVersionOptionEO,
			BCiGeosCarModelVersionPaintAndTrim aCarModelVersionPaintAndTrim,
			Date aImportDate, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean changed = updateValue(
				aCarModelVersionPaintAndTrim.getState(),
				aExternalCarModelVersionOptionEO.getState(),
				aExternalCarModelVersionOptionEO::setState,
				false);
		changed = updateValue(
				false,
				aExternalCarModelVersionOptionEO.isIncomplete(),
				aExternalCarModelVersionOptionEO::setIncomplete,
				changed);
		changed = updateImportDate(aImportDate, aExternalCarModelVersionOptionEO, changed);

		if (changed) {
			aExternalCarModelVersionOptionEO.getExternalCarModelVersion().setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return changed;
	}

	@Override
	protected void processOutdatedData(
			BCcDataId aMarketMandantId, Date aMinimalImportDate, BCnCarModelAttributeState aOutdatedAttributeState) {

	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return false;
	}

	@Override
	protected Class<? extends BCiGeosCarModelVersionPaintAndTrim> getExportDataClass() {
		return BCcGeosCarModelVersionPaintAndTrim.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_MODEL_VERSION_PAINT_TRIM;
	}
}
