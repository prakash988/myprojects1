package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarModelVersionOption;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarModelVersionOption;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarModelVersionOptionImportProvider}
 * </p>
 * <p>
 * Description: external geos car model version option import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/10/2022 10:00 AM
 */
@Service
public class BCcExternalGeosCarModelVersionOptionImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarModelVersionOption, BCcExternalCarModelVersionOptionEO>
		implements BCiExternalGeosCarModelVersionOptionImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarModelVersionOption> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
				aImportResult.getExternalSystemLogId(),
				LockMode.NONE);

		BCcGeosDataCache<BCcExternalCarModelVersionEO> carModelVersionCache = new BCcGeosDataCache<>();
		BCcGeosDataCache<BCcExternalCarModelOptionEO> carModelOptionCache = new BCcGeosDataCache<>();

		for (BCiGeosCarModelVersionOption carModelVersionOption : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carModelVersionOption, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			if (carModelVersionOption.getCarModelOptionType() == null) {
				continue;
			}

			BCcExternalCarModelVersionEO externalCarModelVersionEO = resolveExternalCarModelVersion(
					dataIdentifier.getMarketMandantId(),
					carModelVersionOption.getLcdvCode(),
					aImportResult,
					aImportDate,
					carModelVersionCache);
			BCcExternalCarModelOptionEO externalCarModelOptionEO = resolveExternalCarModelOption(
					dataIdentifier.getMarketMandantId(),
					carModelVersionOption.getCarModelOptionCode(),
					aImportDate,
					carModelOptionCache);

			if (externalCarModelVersionEO == null || externalCarModelOptionEO == null) {
				aImportResult.incrementFailedRecordCount(dataIdentifier.getResultContext());
				continue;
			}

			BCcExternalCarModelVersionOptionEO externalCarModelVersionOptionEO = carModelDAO.findExternalCarModelVersionOption(
					externalCarModelVersionEO.getExternalCarModelVersionId(),
					externalCarModelOptionEO.getExternalCarModelOptionId());

			if (externalCarModelVersionOptionEO == null) {
				externalCarModelVersionOptionEO = new BCcExternalCarModelVersionOptionEO();
				externalCarModelVersionOptionEO.setExternalCarModelVersion(externalCarModelVersionEO);
				externalCarModelVersionOptionEO.setExternalCarModelOption(externalCarModelOptionEO);
				externalCarModelVersionOptionEO.setValidSince(null);
				externalCarModelVersionOptionEO.setValidUntil(null);
				externalCarModelVersionOptionEO.setMinimalPrice(null);
				externalCarModelVersionOptionEO.setMaximalPrice(null);

				fillRecord(
						externalCarModelVersionOptionEO,
						carModelVersionOption,
						aImportDate,
						externalSystemLogEO);

				validateAndInsert(
						externalCarModelVersionOptionEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarModelVersionOption,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (validateImportDate(
					externalCarModelVersionOptionEO.getImportDate(),
					aImportDate,
					dataIdentifier,
					aImportResult)) {
				boolean isChanged = fillRecord(
						externalCarModelVersionOptionEO,
						carModelVersionOption,
						aImportDate,
						externalSystemLogEO);
				if (isChanged) {
					validateUpdate(
							externalCarModelVersionOptionEO,
							dataIdentifier.getIdentifierCode(),
							dataIdentifier.getResultContext(),
							aImportResult);
				}
			}
		}
	}

	private boolean fillRecord(
			BCcExternalCarModelVersionOptionEO aExternalCarModelVersionOptionEO,
			BCiGeosCarModelVersionOption aCarModelVersionOption,
			Date aImportDate,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		BCcExternalCarModelOptionEO externalCarModelOptionEO = aExternalCarModelVersionOptionEO.getExternalCarModelOption();

		boolean changed = updateValue(
				resolveCarModelOptionType(aCarModelVersionOption.getCarModelOptionType(), externalCarModelOptionEO.getCarModelOptionCode()),
				externalCarModelOptionEO.getCarModelOptionType(),
				externalCarModelOptionEO::setCarModelOptionType,
				false);
		updateValue(
				aCarModelVersionOption.getState(),
				aExternalCarModelVersionOptionEO.getState(),
				aExternalCarModelVersionOptionEO::setState,
				changed);
		changed = updateValue(
				aCarModelVersionOption.getSignificant(),
				aExternalCarModelVersionOptionEO.isSignificant(),
				aExternalCarModelVersionOptionEO::setSignificant,
				changed);
		changed = updateValue(
				aCarModelVersionOption.getSortOrder(),
				aExternalCarModelVersionOptionEO.getSortOrder(),
				aExternalCarModelVersionOptionEO::setSortOrder,
				changed);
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

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		List<BCcExternalCarModelVersionOptionEO> externalCarModelVersionOptionList = carModelDAO.getExternalCarModelVersionOptionList(
				aMarketMandantId,
				null,
				null,
				null,
				aMinimalImportDate,
				null,
				null);

		for (BCcExternalCarModelVersionOptionEO externalCarModelVersionOptionEO : externalCarModelVersionOptionList) {
			externalCarModelVersionOptionEO.setState(aOutdatedAttributeState);
		}
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return true;
	}

	@Override
	protected Class<? extends BCiGeosCarModelVersionOption> getExportDataClass() {
		return BCcGeosCarModelVersionOption.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_MODEL_VERSION_OPTION;
	}
}
