package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCcGeosCarModelOptionCategory;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiGeosCarModelOptionCategory;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCarModelOptionCategoryImportProvider}
 * </p>
 * <p>
 * Description: external geos car model option category import provider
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
public class BCcExternalGeosCarModelOptionCategoryImportProvider
		extends BCcExternalGeosCommonMandantDuplicationImportProvider<BCiGeosCarModelOptionCategory, BCcExternalCarModelOptionCategoryEO>
		implements BCiExternalGeosCarModelOptionCategoryImportProvider {

	@Override
	protected void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<BCiGeosCarModelOptionCategory> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		for (BCiGeosCarModelOptionCategory carModelOptionCategory : aDataList) {

			BCcDataIdentifier dataIdentifier = resolveDataIdentifier(aExternalSystemConfigurationResolver, carModelOptionCategory, aImportResult);
			if (dataIdentifier == null) {
				continue;
			}

			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(dataIdentifier.getMarketMandantId());
			BCcExternalCarModelOptionCategoryEO externalCarModelOptionCategoryEO = carModelDAO.findExternalCarModelOptionCategory(
					marketMandantEO.getMarketMandantId(),
					carModelOptionCategory.getCarModelOptionCategoryCode());

			if (externalCarModelOptionCategoryEO == null) {
				externalCarModelOptionCategoryEO = new BCcExternalCarModelOptionCategoryEO();

				fillRecord(externalCarModelOptionCategoryEO, carModelOptionCategory, aImportDate);
				externalCarModelOptionCategoryEO.setMarketMandant(marketMandantEO);

				validateAndInsert(
						externalCarModelOptionCategoryEO,
						dataIdentifier.getIdentifierCode(),
						carModelDAO::insertExternalCarModelOptionCategory,
						dataIdentifier.getResultContext(),
						aImportResult);
			}
			else if (externalCarModelOptionCategoryEO.isIncomplete()) {
				boolean isChanged = fillRecord(externalCarModelOptionCategoryEO, carModelOptionCategory, aImportDate);
				if (isChanged) {
					boolean isValid = validateUpdate(
							externalCarModelOptionCategoryEO,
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
					externalCarModelOptionCategoryEO.getImportDate(),
					aImportDate,
					dataIdentifier,
					aImportResult)) {
				boolean isChanged = fillRecord(externalCarModelOptionCategoryEO, carModelOptionCategory, aImportDate);
				if (isChanged) {
					validateUpdate(
							externalCarModelOptionCategoryEO,
							dataIdentifier.getIdentifierCode(),
							dataIdentifier.getResultContext(),
							aImportResult);
				}
			}
		}
	}

	private boolean fillRecord(
			BCcExternalCarModelOptionCategoryEO aExternalCarModelOptionCategoryEO,
			BCiGeosCarModelOptionCategory aGeosCarModelOptionCategory,
			Date aImportDate) {

		boolean isChanged = updateValue(
				aGeosCarModelOptionCategory.getCarModelOptionCategoryCode(),
				aExternalCarModelOptionCategoryEO.getCarModelOptionCategoryCode(),
				aExternalCarModelOptionCategoryEO::setCarModelOptionCategoryCode,
				false);
		isChanged = updateValue(
				aGeosCarModelOptionCategory.getCarModelOptionCategoryName(),
				aExternalCarModelOptionCategoryEO.getCarModelOptionCategoryName(),
				aExternalCarModelOptionCategoryEO::setCarModelOptionCategoryName,
				isChanged);
		isChanged = updateValue(
				aGeosCarModelOptionCategory.getSortOrder(),
				aExternalCarModelOptionCategoryEO.getSortOrder(),
				aExternalCarModelOptionCategoryEO::setSortOrder,
				isChanged);
		isChanged = updateValue(
				false,
				aExternalCarModelOptionCategoryEO.isIncomplete(),
				aExternalCarModelOptionCategoryEO::setIncomplete,
				isChanged);
		isChanged = updateImportDate(aImportDate, aExternalCarModelOptionCategoryEO, isChanged);

		return isChanged;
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
	protected Class<? extends BCiGeosCarModelOptionCategory> getExportDataClass() {
		return BCcGeosCarModelOptionCategory.class;
	}

	@Override
	public BCnExternalGeosDataType getDataType() {
		return BCnExternalGeosDataType.CAR_MODEL_OPTION_CATEGORY;
	}
}
