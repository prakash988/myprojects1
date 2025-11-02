package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelAttributeItemOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBodyEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEngineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarFuelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarGearBoxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalFpcCarModelAttributeImportProvider}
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
public class BCcExternalFpcCarModelAttributeImportProvider extends BCcExternalCommonImportProvider
		implements BCiExternalFpcCommonAfterImportProvider {

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFpcDAO fpcDAO = daoManager.getFpcDAO();

		Set<String> attributeCodeSet = Stream.of(
						BCsCommonDaoConsts.FPC_CAR_BODY_ATTRIBUTE_CODE,
						BCsCommonDaoConsts.FPC_CAR_GEAR_BOX_ATTRIBUTE_CODE,
						BCsCommonDaoConsts.FPC_CAR_ENGINE_ATTRIBUTE_CODE,
						BCsCommonDaoConsts.FPC_CAR_FUEL_ATTRIBUTE_CODE)
				.collect(Collectors.toSet());

		BCsExternalFpcImportUtils.processData(
				() -> fpcDAO.getExternalFpcCarModelAttributeItemList(
						aConfiguration.getFpcMarketMandantId(),
						aConfiguration.getMarketMandantId(),
						aConfiguration.getVehicleTypeCode(),
						attributeCodeSet,
						aExternalSystemLogIdCollection,
						true),
				aExternalFpcCarModelVersionOptionItemList -> updateData(
						aConfiguration.getMarketMandantId(),
						aExternalSystemLogId,
						aExternalFpcCarModelVersionOptionItemList,
						aViolationCollector),
				500,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void updateData(
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemLogId,
			List<BCiExternalFpcCarModelAttributeItemOTO> aExternalFpcCarModelAttributeItemList,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		for (BCiExternalFpcCarModelAttributeItemOTO externalFpcCarModelAttributeItemOTO : aExternalFpcCarModelAttributeItemList) {

			BCnCarModelAttributeType carModelAttributeType = BCsExternalFpcImportUtils.resolveCarModelAttributeType(
					externalFpcCarModelAttributeItemOTO.getTechnicalDataTypeCode());
			if (carModelAttributeType == null) {
				continue;
			}

			BCcExternalCarLineEO externalCarLineEO = null;
			if (externalFpcCarModelAttributeItemOTO.getCarLineCode() != null) {
				externalCarLineEO = carModelDAO.findExternalCarLine(
						marketMandantEO.getMarketMandantId(),
						externalFpcCarModelAttributeItemOTO.getCarLineCode());
			}

			switch (carModelAttributeType) {
			case BODY:
				importExternalCarBody(externalFpcCarModelAttributeItemOTO, externalCarLineEO, externalSystemLogEO, aViolationCollector);
				break;
			case GEAR_BOX:
				importExternalCarGearBox(externalFpcCarModelAttributeItemOTO, externalCarLineEO, externalSystemLogEO, aViolationCollector);
				break;
			case ENGINE:
				importExternalCarEngine(externalFpcCarModelAttributeItemOTO, externalCarLineEO, externalSystemLogEO, aViolationCollector);
				break;
			case FUEL:
				importExternalCarFuel(externalFpcCarModelAttributeItemOTO, marketMandantEO, externalSystemLogEO, aViolationCollector);
				break;
			default:
			}

		}

	}

	private void importExternalCarBody(
			BCiExternalFpcCarModelAttributeItemOTO aExternalFpcCarModelAttributeItemOTO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			StringBuilder aViolationCollector) {

		if (aExternalCarLineEO == null) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalCarBodyEO externalCarBodyEO = carModelDAO.findExternalCarBody(
				aExternalCarLineEO.getExternalCarLineId(),
				aExternalFpcCarModelAttributeItemOTO.getAttributeCode());
		if (externalCarBodyEO == null) {
			externalCarBodyEO = new BCcExternalCarBodyEO();
			externalCarBodyEO.setSortOrder(1);
			externalCarBodyEO.setExternalCarLine(aExternalCarLineEO);
			externalCarBodyEO.setState(BCnCarModelAttributeState.OPEN);
		}

		boolean isChanged = updateValue(
				aExternalFpcCarModelAttributeItemOTO.getAttributeCode(),
				externalCarBodyEO.getCarBodyCode(),
				externalCarBodyEO::setCarBodyCode,
				false);
		isChanged = updateValue(
				aExternalFpcCarModelAttributeItemOTO.getAttributeName(),
				externalCarBodyEO.getCarBodyName(),
				externalCarBodyEO::setCarBodyName,
				isChanged);

		if (isChanged) {
			externalCarBodyEO.setImportDate(aExternalSystemLogEO.getPerformedAt());
		}

		validateAndInsertOrUpdate(
				externalCarBodyEO,
				aExternalFpcCarModelAttributeItemOTO.getExternalCarModelAttributeId(),
				carModelDAO::insertExternalCarBody,
				aViolationCollector);

	}

	private void importExternalCarGearBox(
			BCiExternalFpcCarModelAttributeItemOTO aExternalFpcCarModelAttributeItemOTO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			StringBuilder aViolationCollector) {

		if (aExternalCarLineEO == null) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalCarGearBoxEO externalCarGearBoxEO = carModelDAO.findExternalCarGearBox(
				aExternalCarLineEO.getExternalCarLineId(),
				aExternalFpcCarModelAttributeItemOTO.getAttributeCode());
		if (externalCarGearBoxEO == null) {
			externalCarGearBoxEO = new BCcExternalCarGearBoxEO();
			externalCarGearBoxEO.setSortOrder(1);
			externalCarGearBoxEO.setExternalCarLine(aExternalCarLineEO);
			externalCarGearBoxEO.setState(BCnCarModelAttributeState.OPEN);
		}

		boolean isChanged = updateValue(
				aExternalFpcCarModelAttributeItemOTO.getAttributeCode(),
				externalCarGearBoxEO.getCarGearBoxCode(),
				externalCarGearBoxEO::setCarGearBoxCode,
				false);
		isChanged = updateValue(
				aExternalFpcCarModelAttributeItemOTO.getAttributeName(),
				externalCarGearBoxEO.getCarGearBoxName(),
				externalCarGearBoxEO::setCarGearBoxName,
				isChanged);

		if (isChanged) {
			externalCarGearBoxEO.setImportDate(aExternalSystemLogEO.getPerformedAt());
		}

		validateAndInsertOrUpdate(
				externalCarGearBoxEO,
				aExternalFpcCarModelAttributeItemOTO.getExternalCarModelAttributeId(),
				carModelDAO::insertExternalCarGearBox,
				aViolationCollector);

	}

	private void importExternalCarEngine(
			BCiExternalFpcCarModelAttributeItemOTO aExternalFpcCarModelAttributeItemOTO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			StringBuilder aViolationCollector) {

		if (aExternalCarLineEO == null) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalCarEngineEO externalCarEngineEO = carModelDAO.findExternalCarEngine(
				aExternalCarLineEO.getExternalCarLineId(),
				aExternalFpcCarModelAttributeItemOTO.getAttributeCode());
		if (externalCarEngineEO == null) {
			externalCarEngineEO = new BCcExternalCarEngineEO();
			externalCarEngineEO.setSortOrder(1);
			externalCarEngineEO.setExternalCarLine(aExternalCarLineEO);
			externalCarEngineEO.setState(BCnCarModelAttributeState.OPEN);
		}

		boolean isChanged = updateValue(
				aExternalFpcCarModelAttributeItemOTO.getAttributeCode(),
				externalCarEngineEO.getCarEngineCode(),
				externalCarEngineEO::setCarEngineCode,
				false);
		isChanged = updateValue(
				aExternalFpcCarModelAttributeItemOTO.getAttributeName(),
				externalCarEngineEO.getCarEngineName(),
				externalCarEngineEO::setCarEngineName,
				isChanged);

		if (isChanged) {
			externalCarEngineEO.setImportDate(aExternalSystemLogEO.getPerformedAt());
		}

		validateAndInsertOrUpdate(
				externalCarEngineEO,
				aExternalFpcCarModelAttributeItemOTO.getExternalCarModelAttributeId(),
				carModelDAO::insertExternalCarEngine,
				aViolationCollector);

	}

	private void importExternalCarFuel(
			BCiExternalFpcCarModelAttributeItemOTO aExternalFpcCarModelAttributeItemOTO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalCarFuelEO externalCarFuelEO = carModelDAO.findExternalCarFuel(
				aMarketMandantEO.getMarketMandantId(),
				aExternalFpcCarModelAttributeItemOTO.getAttributeCode());
		if (externalCarFuelEO == null) {
			externalCarFuelEO = new BCcExternalCarFuelEO();
			externalCarFuelEO.setSortOrder(1);
			externalCarFuelEO.setMarketMandant(aMarketMandantEO);
			externalCarFuelEO.setState(BCnCarModelAttributeState.OPEN);
		}

		boolean isChanged = updateValue(
				aExternalFpcCarModelAttributeItemOTO.getAttributeCode(),
				externalCarFuelEO.getCarFuelCode(),
				externalCarFuelEO::setCarFuelCode,
				false);
		isChanged = updateValue(
				aExternalFpcCarModelAttributeItemOTO.getAttributeName(),
				externalCarFuelEO.getCarFuelName(),
				externalCarFuelEO::setCarFuelName,
				isChanged);

		if (isChanged) {
			externalCarFuelEO.setImportDate(aExternalSystemLogEO.getPerformedAt());
		}

		validateAndInsertOrUpdate(
				externalCarFuelEO,
				aExternalFpcCarModelAttributeItemOTO.getExternalCarModelAttributeId(),
				carModelDAO::insertExternalCarFuel,
				aViolationCollector);

	}

}
