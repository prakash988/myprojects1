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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCommercialCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcCommercialVersion;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcCommercialVersion;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCommercialCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcCommercialVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcCommercialVersionImportProvider}
 * </p>
 * <p>
 * Description: FPC commercial car model version import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 14:56
 */
@Service
public class BCcExternalFpcCommercialVersionImportProvider
		extends BCcExternalFpcMarketMandantDependantDataImportProvider<BCiFpcCommercialVersion, BCcFpcCommercialVersionEO>
		implements BCiExternalFpcCommonAfterImportProvider {

	private static final Map<String, Function<BCiFpcCommercialVersion, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcCommercialVersion, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcCommercialVersion::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiFpcCommercialVersion::getMandantCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_EO.COMMERCIAL_MODEL_CODE,
				BCiFpcCommercialVersion::getCommercialModelCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_EO.COMMERCIAL_VERSION_CODE,
				BCiFpcCommercialVersion::getCommercialVersionCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcCommercialVersion, Object>> getMandatoryFieldMap(BCiFpcCommercialVersion aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcCommercialVersionEO findExternalRecord(
			BCcDataId aMarketMandantId,
			BCiFpcCommercialVersion aImportData) {

		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcCommercialVersionEO fpcCommercialVersionEO = fpcDAO.findFpcCommercialVersion(
				aMarketMandantId,
				aImportData.getCommercialModelCode(),
				aImportData.getCommercialVersionCode());

		return fpcCommercialVersionEO;
	}

	@Override
	protected BCcFpcCommercialVersionEO createNewExternalRecord(BCiFpcCommercialVersion aImportData, BCcMarketMandantEO aMarketMandantEO) {
		BCcFpcCommercialVersionEO fpcCommercialVersionEO = new BCcFpcCommercialVersionEO();
		fpcCommercialVersionEO.setMarketMandant(aMarketMandantEO);
		fpcCommercialVersionEO.setCommercialModelCode(aImportData.getCommercialModelCode());
		fpcCommercialVersionEO.setCommercialVersionCode(aImportData.getCommercialVersionCode());

		return fpcCommercialVersionEO;
	}

	@Override
	protected void insertExternalRecord(BCcFpcCommercialVersionEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcCommercialVersion(aExternalRecord);
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcCommercialVersion aSource,
			BCcFpcCommercialVersionEO aExternalRecordEO,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(
				aSource.getCommercialVersionDescription(),
				aExternalRecordEO.getCommercialVersionDescription(),
				aExternalRecordEO::setCommercialVersionDescription,
				false);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);

		if (aExternalRecordEO.getFpcCommercialModelVersionId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected Class<? extends BCiFpcCommercialVersion> getExportDataClass() {
		return BCcFpcCommercialVersion.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.COMMERCIAL_VERSION;
	}

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCsExternalFpcImportUtils.processData(
				() -> fpcDAO.getExternalFpcCommercialCarModelVersionItemList(
						aConfiguration.getFpcMarketMandantId(),
						aConfiguration.getMarketMandantId(),
						aConfiguration.getVehicleTypeCode(),
						aExternalSystemLogIdCollection, true),
				aExternalFpcCarModelVersionOptionItemList -> updateImportedData(
						aExternalSystemLogId,
						aExternalFpcCarModelVersionOptionItemList,
						aViolationCollector),
				500,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void updateImportedData(
			BCcDataId aExternalSystemLogId,
			List<BCiExternalFpcCommercialCarModelVersionItemOTO> aExternalFpcCommercialCarModelVersionItemList,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		for (BCiExternalFpcCommercialCarModelVersionItemOTO externalFpcCommercialCarModelVersionItemOTO : aExternalFpcCommercialCarModelVersionItemList) {

			BCcExternalCommercialCarModelVersionEO externalCommercialCarModelVersionEO = null;
			if (externalFpcCommercialCarModelVersionItemOTO.getExternalCarLineId() != null) {
				externalCommercialCarModelVersionEO = carModelDAO.findExternalCommercialCarModelVersion(
						externalFpcCommercialCarModelVersionItemOTO.getExternalCarLineId(),
						externalFpcCommercialCarModelVersionItemOTO.getCommercialCarModelVersionCode());
			}

			if (externalCommercialCarModelVersionEO == null) {
				externalCommercialCarModelVersionEO = new BCcExternalCommercialCarModelVersionEO();

				if (externalFpcCommercialCarModelVersionItemOTO.getExternalCarLineId() != null) {
					BCcExternalCarLineEO externalCarLineEO = carModelDAO.getExternalCarLine(
							externalFpcCommercialCarModelVersionItemOTO.getExternalCarLineId(),
							LockMode.NONE);
					externalCommercialCarModelVersionEO.setExternalCarLine(externalCarLineEO);
					externalCommercialCarModelVersionEO.setState(BCnCarModelAttributeState.OPEN);
					externalCommercialCarModelVersionEO.setSortOrder(1);
					externalCommercialCarModelVersionEO.setCommercialCarModelVersionCode(externalFpcCommercialCarModelVersionItemOTO.getCommercialCarModelVersionCode());
				}

				boolean changed = updateValue(
						externalFpcCommercialCarModelVersionItemOTO.getCommercialCarModelVersionName(),
						externalCommercialCarModelVersionEO.getCommercialCarModelVersionName(),
						externalCommercialCarModelVersionEO::setCommercialCarModelVersionName,
						false);
				if (changed || externalCommercialCarModelVersionEO.getExternalCommercialCarModelVersionId() == null) {
					externalCommercialCarModelVersionEO.setImportDate(externalSystemLogEO.getPerformedAt());
				}

				validateAndInsertOrUpdate(
						externalCommercialCarModelVersionEO,
						List.of(externalFpcCommercialCarModelVersionItemOTO.getCommercialCarModelVersionCode()),
						carModelDAO::insertExternalCommercialCarModelVersion,
						aViolationCollector);
			}
		}

	}

}
