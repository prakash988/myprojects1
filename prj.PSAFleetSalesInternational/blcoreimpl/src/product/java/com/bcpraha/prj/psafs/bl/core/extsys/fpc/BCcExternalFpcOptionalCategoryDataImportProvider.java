package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelOptionCategoryItemOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcOptionalCategoryData;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcOptionalCategoryData;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcOptionalCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcOptionalCategoryDataImportProvider}
 * </p>
 * <p>
 * Description: External fpc car model attribute import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 14:05
 */
@Service
public class BCcExternalFpcOptionalCategoryDataImportProvider
		extends BCcExternalFpcCommonImportProvider<BCiFpcOptionalCategoryData, BCcFpcOptionalCategoryEO>
		implements BCiExternalFpcCommonImportProvider<BCiFpcOptionalCategoryData>, BCiExternalFpcCommonAfterImportProvider {

	private static final Map<String, Function<BCiFpcOptionalCategoryData, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcOptionalCategoryData, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcOptionalCategoryData::getMarketCode);
		map.put(
				BCcgEntityMetadata.FPC_OPTIONAL_CATEGORY_EO.OPTIONAL_CATEGORY_CODE,
				BCiFpcOptionalCategoryData::getOptionalCategoriesCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcOptionalCategoryData, Object>> getMandatoryFieldMap(BCiFpcOptionalCategoryData aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcOptionalCategoryEO findExternalRecord(BCcDataId aMarketId, BCiFpcOptionalCategoryData aImportData) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcOptionalCategoryEO fpcOptionalCategoryDataEO = fpcDAO.findFpcOptionalCategory(
				aMarketId,
				aImportData.getOptionalCategoriesCode());
		return fpcOptionalCategoryDataEO;
	}

	@Override
	protected BCcFpcOptionalCategoryEO createNewExternalRecord(BCiFpcOptionalCategoryData aImportData, BCcMarketEO aMarketEO) {
		BCcFpcOptionalCategoryEO fpcOptionalCategoryDataEO = new BCcFpcOptionalCategoryEO();
		fpcOptionalCategoryDataEO.setMarket(aMarketEO);
		fpcOptionalCategoryDataEO.setOptionalCategoryCode(aImportData.getOptionalCategoriesCode());
		return fpcOptionalCategoryDataEO;
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcOptionalCategoryData aSource,
			BCcFpcOptionalCategoryEO aExternalRecordEO,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(
				aSource.getOptionalCategoriesDescription(),
				aExternalRecordEO.getOptionalCategoryDescription(),
				aExternalRecordEO::setOptionalCategoryDescription,
				false);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);

		if (aExternalRecordEO.getFpcOptionalCategoryId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected void insertExternalRecord(BCcFpcOptionalCategoryEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcOptionalCategory(aExternalRecord);
	}

	@Override
	protected Class<? extends BCiFpcOptionalCategoryData> getExportDataClass() {
		return BCcFpcOptionalCategoryData.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.OPTIONAL_CATEGORY;
	}

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCsExternalFpcImportUtils.processData(
				() -> {
					BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
					BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aConfiguration.getFpcMarketMandantId());
					return fpcDAO.getExternalFpcCarModelOptionCategoryItemList(
							marketMandantEO.getMarketId(),
							aConfiguration.getMarketMandantId(),
							aExternalSystemLogIdCollection,
							true);
				},
				aData -> importCarModelOptionCategories(
						aConfiguration.getMarketMandantId(),
						aExternalSystemLogId,
						aData,
						aViolationCollector),
				500,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void importCarModelOptionCategories(
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemLogId,
			List<BCiExternalFpcCarModelOptionCategoryItemOTO> aExternalFpcCarModelOptionCategoryItemList,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		for (BCiExternalFpcCarModelOptionCategoryItemOTO fpcCarModelOptionCategoryItemOTO : aExternalFpcCarModelOptionCategoryItemList) {
			BCcExternalCarModelOptionCategoryEO externalCarModelOptionCategoryEO = carModelDAO.findExternalCarModelOptionCategory(
					aMarketMandantId,
					fpcCarModelOptionCategoryItemOTO.getCarModelOptionCategoryCode());

			if (externalCarModelOptionCategoryEO == null) {
				externalCarModelOptionCategoryEO = new BCcExternalCarModelOptionCategoryEO();
				externalCarModelOptionCategoryEO.setMarketMandant(marketMandantEO);
				externalCarModelOptionCategoryEO.setCarModelOptionCategoryCode(fpcCarModelOptionCategoryItemOTO.getCarModelOptionCategoryCode());
				externalCarModelOptionCategoryEO.setSortOrder(1);
				externalCarModelOptionCategoryEO.setIncomplete(false);
			}

			boolean isChanged = updateValue(
					fpcCarModelOptionCategoryItemOTO.getCarModelOptionCategoryName(),
					externalCarModelOptionCategoryEO.getCarModelOptionCategoryName(),
					externalCarModelOptionCategoryEO::setCarModelOptionCategoryName,
					false);

			if (isChanged || externalCarModelOptionCategoryEO.getExternalCarModelOptionCategoryId() == null) {
				externalCarModelOptionCategoryEO.setImportDate(externalSystemLogEO.getPerformedAt());
			}

			validateAndInsertOrUpdate(
					externalCarModelOptionCategoryEO,
					List.of(marketMandantEO.getMarketMandantId().toString(), fpcCarModelOptionCategoryItemOTO.getCarModelOptionCategoryCode()),
					carModelDAO::insertExternalCarModelOptionCategory,
					aViolationCollector);
		}
	}

}
