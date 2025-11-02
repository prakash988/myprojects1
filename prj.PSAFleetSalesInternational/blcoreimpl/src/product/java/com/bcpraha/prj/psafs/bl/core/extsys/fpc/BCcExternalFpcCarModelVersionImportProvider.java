package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalFpcCarModelVersionImportProvider}
 * </p>
 * <p>
 * Description: External FPC car model version import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.01.2023 12:55
 */
@Service
public class BCcExternalFpcCarModelVersionImportProvider extends BCcExternalCommonImportProvider
		implements BCiExternalFpcCommonAfterImportProvider {

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		executeBatchImport(
				(externalSystemLogIdCollection, lastCronosCf1xId, recordCount, violationCollector) ->
						this.importData(
								aConfiguration,
								aExternalSystemLogId,
								externalSystemLogIdCollection,
								lastCronosCf1xId,
								recordCount,
								aViolationCollector),
				aExternalSystemLogIdCollection, 1000);

	}

	private BCcDataId importData(
			BCiExternalFpcAfterImportConfiguration aConfiguration,
			BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			BCcDataId aLastDataId,
			Integer aRecordCount,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFpcDAO fpcDAO = daoManager.getFpcDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aConfiguration.getMarketMandantId());
		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		List<BCiExternalFpcCarModelVersionItemOTO> externalFpcCarModelVersionItemList = fpcDAO.getExternalFpcCarModelVersionItemList(
				aConfiguration.getFpcMarketMandantId(),
				aConfiguration.getMarketMandantId(),
				aConfiguration.getVehicleTypeCode(),
				aExternalSystemLogIdCollection,
				true,
				aLastDataId,
				aRecordCount);

		BCcDataId lastDataId = null;
		for (BCiExternalFpcCarModelVersionItemOTO externalFpcCarModelVersionItemOTO : externalFpcCarModelVersionItemList) {
			lastDataId = externalFpcCarModelVersionItemOTO.getFpcVehicleId();

			if (externalFpcCarModelVersionItemOTO.getCommercialCarModelCode() == null
					|| externalFpcCarModelVersionItemOTO.getCommercialCarModelVersionCode() == null
					|| externalFpcCarModelVersionItemOTO.getLogisticCarModelVersionCode() == null
					|| externalFpcCarModelVersionItemOTO.getCarModelSerieCode() == null
					|| externalFpcCarModelVersionItemOTO.getCarModelSpecialSerieCode() == null) {
				continue;
			}

			BCcExternalCarModelVersionEO externalCarModelVersionEO;
			if (externalFpcCarModelVersionItemOTO.getExternalCarModelVersionId() == null) {
				externalCarModelVersionEO = new BCcExternalCarModelVersionEO();
				externalCarModelVersionEO.setMarketMandant(marketMandantEO);
				externalCarModelVersionEO.setCarModelDefinitionType(BCnCarModelDefinitionType.FCA);
			}
			else {
				externalCarModelVersionEO = carModelDAO.getExternalCarModelVersion(
						externalFpcCarModelVersionItemOTO.getExternalCarModelVersionId(),
						LockMode.PESSIMISTIC_WRITE);
			}

			if (BCnCarModelDefinitionType.PSA.equals(externalCarModelVersionEO.getCarModelDefinitionType())) {
				handleViolations(
						"Invalid car model definition",
						List.of(externalCarModelVersionEO.getExternalCarModelVersionId().toString()),
						aViolationCollector);
				continue;
			}

			fillRecord(
					externalCarModelVersionEO,
					externalFpcCarModelVersionItemOTO,
					externalSystemLogEO,
					externalSystemLogEO.getPerformedAt());

			validateAndInsertOrUpdate(
					externalCarModelVersionEO,
					externalFpcCarModelVersionItemOTO.getFpcVehicleId(),
					carModelDAO::insertExternalCarModelVersion,
					aViolationCollector);
		}

		return lastDataId;
	}

	private void fillRecord(
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO,
			BCiExternalFpcCarModelVersionItemOTO aExternalFpcCarModelVersionItemOTO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			Date aImportDate) {

		BCnCarModelAttributeState state = BCsExternalFpcImportUtils.resolveCarModelAttributeState(
				aExternalFpcCarModelVersionItemOTO.getStartDateOrder(),
				aExternalFpcCarModelVersionItemOTO.getEndDateOrder(),
				aExternalFpcCarModelVersionItemOTO.getStartDateSales(),
				aExternalFpcCarModelVersionItemOTO.getEndDateSales());

		boolean isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCarModelVersionCode(),
				aExternalCarModelVersionEO.getCarModelVersionCode(),
				aExternalCarModelVersionEO::setCarModelVersionCode,
				false);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCarLineCode(),
				aExternalCarModelVersionEO.getCarLineCode(),
				aExternalCarModelVersionEO::setCarLineCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCarBodyCode(),
				aExternalCarModelVersionEO.getCarBodyCode(),
				aExternalCarModelVersionEO::setCarBodyCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCarEngineCode(),
				aExternalCarModelVersionEO.getCarEngineCode(),
				aExternalCarModelVersionEO::setCarEngineCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCarGearBoxCode(),
				aExternalCarModelVersionEO.getCarGearBoxCode(),
				aExternalCarModelVersionEO::setCarGearBoxCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCarUtilizationCode(),
				aExternalCarModelVersionEO.getCarUtilizationCode(),
				aExternalCarModelVersionEO::setCarUtilizationCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCarFuelCode(),
				aExternalCarModelVersionEO.getCarFuelCode(),
				aExternalCarModelVersionEO::setCarFuelCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCommercialCarModelCode(),
				aExternalCarModelVersionEO.getCommercialCarModelCode(),
				aExternalCarModelVersionEO::setCommercialCarModelCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCommercialCarModelVersionCode(),
				aExternalCarModelVersionEO.getCommercialCarModelVersionCode(),
				aExternalCarModelVersionEO::setCommercialCarModelVersionCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getLogisticCarModelVersionCode(),
				aExternalCarModelVersionEO.getLogisticCarModelVersionCode(),
				aExternalCarModelVersionEO::setLogisticCarModelVersionCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCarModelSerieCode(),
				aExternalCarModelVersionEO.getCarModelSerieCode(),
				aExternalCarModelVersionEO::setCarModelSerieCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCarModelSpecialSerieCode(),
				aExternalCarModelVersionEO.getCarModelSpecialSerieCode(),
				aExternalCarModelVersionEO::setCarModelSpecialSerieCode,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getCarModelVersionName(),
				aExternalCarModelVersionEO.getCarModelVersionName(),
				aExternalCarModelVersionEO::setCarModelVersionName,
				isChanged);
		isChanged = updateValue(
				state,
				aExternalCarModelVersionEO.getState(),
				aExternalCarModelVersionEO::setState,
				isChanged);
		isChanged = updateValue(
				aExternalFpcCarModelVersionItemOTO.getSortOrder(),
				aExternalCarModelVersionEO.getSortOrder(),
				aExternalCarModelVersionEO::setSortOrder,
				isChanged);
		isChanged = updateValue(
				false,
				aExternalCarModelVersionEO.isIncomplete(),
				aExternalCarModelVersionEO::setIncomplete,
				isChanged);

		if (isChanged) {
			aExternalCarModelVersionEO.setLastExternalSystemLog(aExternalSystemLogEO);
			aExternalCarModelVersionEO.setImportDate(aImportDate);
		}

	}

}
