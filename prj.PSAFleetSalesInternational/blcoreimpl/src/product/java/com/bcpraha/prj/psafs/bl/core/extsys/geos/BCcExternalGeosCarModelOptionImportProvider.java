package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarModelOption;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarModelOption;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarModelOptionImportProvider}
 * </p>
 * <p>
 * Description: external geos car model option import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/10/2022 9:59 AM
 */
@Service
public class BCcExternalGeosCarModelOptionImportProvider
		extends BCcExternalGeosCarLineDependantDataImportProvider<BCiGeosCarModelOption, BCcExternalCarModelOptionEO>
		implements BCiExternalGeosCarModelOptionImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarModelOption> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Map<String, BCcExternalCarModelOptionCategoryEO> carModelOptionCategoryCache = new HashMap<>();

		for (BCiGeosCarModelOption carModelOption : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carModelOption, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcExternalCarModelOptionCategoryEO externalCarModelOptionCategoryEO = resolveExternalCarModelOptionCategory(
					dataIdentifier.getMarketMandantId(),
					carModelOption,
					aImportDate,
					carModelOptionCategoryCache);

			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(dataIdentifier.getMarketMandantId());
			BCcExternalCarModelOptionEO externalCarModelOptionEO = carModelDAO.findExternalCarModelOption(
					dataIdentifier.getMarketMandantId(),
					carModelOption.getCarModelOptionCode());

			if (externalCarModelOptionEO == null) {
				externalCarModelOptionEO = new BCcExternalCarModelOptionEO();

				fillRecord(externalCarModelOptionEO, carModelOption, externalCarModelOptionCategoryEO, aImportDate);
				externalCarModelOptionEO.setMarketMandant(marketMandantEO);
				externalCarModelOptionEO.setCarModelOptionType(resolveCarModelOptionType(
						BCnCarModelOptionType.OPTION,
						carModelOption.getCarModelOptionCode()));

				validateAndInsert(
						externalCarModelOptionEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarModelOption,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (externalCarModelOptionEO.isIncomplete()) {
				boolean isChanged = fillRecord(externalCarModelOptionEO, carModelOption, externalCarModelOptionCategoryEO, aImportDate);
				if (isChanged) {
					boolean isValid = validateUpdate(
							externalCarModelOptionEO,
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
					externalCarModelOptionEO.getImportDate(),
					aImportDate,
					dataIdentifier,
					aImportResult)) {
				boolean isChanged = fillRecord(externalCarModelOptionEO, carModelOption, externalCarModelOptionCategoryEO, aImportDate);
				if (isChanged) {
					validateUpdate(externalCarModelOptionEO, dataIdentifier.getIdentifierCode(), dataIdentifier.getResultContext(), aImportResult);
				}
			}
		}
	}

	private boolean fillRecord(
			BCcExternalCarModelOptionEO aExternalCarModelOptionEO,
			BCiGeosCarModelOption aCarModelOption,
			BCcExternalCarModelOptionCategoryEO aExternalCarModelOptionCategoryEO,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aExternalCarModelOptionCategoryEO,
				aExternalCarModelOptionEO.getExternalCarModelOptionCategory(),
				aExternalCarModelOptionEO::setExternalCarModelOptionCategory,
				false);
		isChanged = updateValue(
				aCarModelOption.getCarModelOptionCode(),
				aExternalCarModelOptionEO.getCarModelOptionCode(),
				aExternalCarModelOptionEO::setCarModelOptionCode,
				isChanged);

		if (!aExternalCarModelOptionEO.isImportedManually()) {
			isChanged = updateValue(
					aCarModelOption.getCarModelOptionName(),
					aExternalCarModelOptionEO.getCarModelOptionName(),
					aExternalCarModelOptionEO::setCarModelOptionName,
					isChanged);
			isChanged = updateValue(
					false,
					aExternalCarModelOptionEO.isImportedManually(),
					aExternalCarModelOptionEO::setImportedManually,
					isChanged);
		}

		isChanged = updateValue(
				aCarModelOption.getSortOrder(),
				aExternalCarModelOptionEO.getSortOrder(),
				aExternalCarModelOptionEO::setSortOrder,
				isChanged);
		isChanged = updateValue(false, aExternalCarModelOptionEO.isIncomplete(), aExternalCarModelOptionEO::setIncomplete, isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarModelOptionEO, isChanged);

		return isChanged;

	}

	private BCcExternalCarModelOptionCategoryEO resolveExternalCarModelOptionCategory(
			BCcDataId aMarketMandantId,
			BCiGeosCarModelOption aGeosCarModelOption,
			Date aImportDate,
			Map<String, BCcExternalCarModelOptionCategoryEO> aCarModelOptionCategoryCache) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		String carOptionIdentifier = aGeosCarModelOption.getCarModelOptionCategoryCode();
		BCcExternalCarModelOptionCategoryEO externalCarModelOptionCategoryEO = aCarModelOptionCategoryCache.computeIfAbsent(
				carOptionIdentifier,
				(aKey) -> {
					BCcExternalCarModelOptionCategoryEO locExternalCarModelOptionCategoryEO = carModelDAO.findExternalCarModelOptionCategory(
							aMarketMandantId,
							aKey);
					if (locExternalCarModelOptionCategoryEO == null) {
						BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

						locExternalCarModelOptionCategoryEO = new BCcExternalCarModelOptionCategoryEO();
						locExternalCarModelOptionCategoryEO.setMarketMandant(marketMandantEO);
						locExternalCarModelOptionCategoryEO.setIncomplete(true);
						locExternalCarModelOptionCategoryEO.setCarModelOptionCategoryCode(aKey);
						locExternalCarModelOptionCategoryEO.setCarModelOptionCategoryName(aKey);
						locExternalCarModelOptionCategoryEO.setSortOrder(-1);
						locExternalCarModelOptionCategoryEO.setImportDate(aImportDate);

						locExternalCarModelOptionCategoryEO = carModelDAO.insertExternalCarModelOptionCategory(locExternalCarModelOptionCategoryEO);
					}
					return locExternalCarModelOptionCategoryEO;
				}
		);
		return externalCarModelOptionCategoryEO;
	}

	@Override
	protected boolean isOutdatedDataDeactivationSupported() {
		return false;
	}

	@Override
	protected void processOutdatedData(
			BCcDataId aMarketMandantId, Date aMinimalImportDate, BCnCarModelAttributeState aOutdatedAttributeState) {
	}

	@Override
	protected Class<? extends BCiGeosCarModelOption> getExportDataClass() {
		return BCcGeosCarModelOption.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_MODEL_OPTION;
	}
}
