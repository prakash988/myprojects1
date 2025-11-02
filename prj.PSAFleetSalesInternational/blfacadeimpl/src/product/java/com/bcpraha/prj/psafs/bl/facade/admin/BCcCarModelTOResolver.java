package com.bcpraha.prj.psafs.bl.facade.admin;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.proxy.HibernateProxyHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelAttributeAssignmentType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdAffectedCarModelVersionCodesReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdAffectedCarModelVersionCodesReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedCarModelVersionCodesReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedCarModelVersionCodesReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelTOResolver}
 * </p>
 * <p>
 * Description: Car model TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/23/2019 2:50 PM
 */
@Service
public class BCcCarModelTOResolver extends BCcCommonTOResolver implements BCiCarModelTOResolver {

	private static final BCnCarModelAttributeState[] AVAILABLE_CAR_MODEL_ATTRIBUTE_STATES = new BCnCarModelAttributeState[] {
			BCnCarModelAttributeState.OPEN,
			BCnCarModelAttributeState.DEPRECATED
	};

	private static final Integer MAX_CAR_MODEL_ATTRIBUTE_COUNT = 25;

	@Autowired
	private BCcCarModelTOHelper carModelTOHelper;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	private BCiCarModelContextStrategy resolveCarModelContextStrategy(BCnDataOriginType aOriginType) {
		if (BCnDataOriginType.APPLICATION.equals(aOriginType)) {
			return new BCcApplicationCarModelContextStrategy();
		}
		if (aOriginType.isMigration()) {
			return new BCcMigrationCarModelContextStrategy(getDaoManager());
		}
		throw new IllegalArgumentException("Unsupported origin type [" + aOriginType + "]");
	}

	@Override
	public BCiCarModelDetailOTO getCarModelDetail(
			BCiSessionUser aSessionUser,
			BCiCarModelEO aCarModelEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aCarLineFieldPermissionLevel,
			BCnPermissionLevel aCarUtilizationFieldPermissionLevel,
			BCnPermissionLevel aYearFieldPermissionLevel,
			BCnPermissionLevel aCarModelNameFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel,
			BCnPermissionLevel aCarModelCopyingPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aCarModelVersionListDetailViewingPermissionLevel,
			BCnPermissionLevel aDefaultCarModelVersionModificationPermissionLevel,
			BCnPermissionLevel aAffectedCarModelVersionCodesReportGenerationPermissionLevel,
			BCnPermissionLevel aCarModelHistoryListViewingPermissionLevel) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		boolean isCarModelUsed = false;
		if (aCarModelEO.getCarModelId() != null) {
			if (BCnCarModelType.CUSTOM.equals(aCarModelEO.getCarModelType())) {
				isCarModelUsed = true;
			}
			else {
				isCarModelUsed = carModelDAO.resolveIsCarModelUsed(aCarModelEO.getCarModelId());
			}
		}
		BCiCarModelContextStrategy contextStrategy = resolveCarModelContextStrategy(aCarModelEO.getOriginType());

		BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(aCarModelEO);
		Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> carModelAttributeDataMap = aCarModelEO.getCarModelAttributeCollection().stream()
				.map(e -> resolveCarModelAttributeData(contextStrategy, externalCarLineEO, e))
				.collect(Collectors.groupingBy(BCiCarModelAttributeData::getAttributeType));

		BCiCarModelDetailOTO carModelDetailOTO = carModelTOHelper.fillCarModelDetailOTO(
				new BCcgdCarModelDetailOTO(),
				aCarModelEO,
				externalCarLineEO,
				isCarModelUsed,
				carModelAttributeDataMap,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel,
				aCarLineFieldPermissionLevel,
				aCarUtilizationFieldPermissionLevel,
				aYearFieldPermissionLevel,
				aCarModelNameFieldPermissionLevel,
				aActiveFieldPermissionLevel,
				aCarModelAttributeModificationPermissionLevel,
				aCarModelCopyingPermissionLevel,
				aCarModelModificationPermissionLevel,
				aCarModelDeletionPermissionLevel,
				aCarModelVersionListDetailViewingPermissionLevel,
				aDefaultCarModelVersionModificationPermissionLevel,
				aAffectedCarModelVersionCodesReportGenerationPermissionLevel,
				aCarModelHistoryListViewingPermissionLevel);

		return carModelDetailOTO;
	}

	@Override
	public BCiCarModelDetailOTO getCarModelDetailForNew(
			BCiSessionUser aSessionUser,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnDataOriginType aOriginType,
			BCnCarModelType aCarModelType,
			BCcCarModelEO aCarModelEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> carModelAttributeDataMap = Collections.emptyMap();

		BCcExternalCarLineEO externalCarLineEO;
		if (aCarModelEO != null) {
			BCsFacadeValidationUtils.validateMarketMandantContext(aMarketEO, aMandantEO, aCarModelEO);
			/* Copying for migrated data is allowed */

			externalCarLineEO = resolveExternalCarLine(aCarModelEO);
			BCiCarModelContextStrategy carModelContextStrategy = resolveCarModelContextStrategy(aOriginType);

			carModelAttributeDataMap = aCarModelEO.getCarModelAttributeCollection().stream()
					.map(e -> resolveCarModelAttributeData(carModelContextStrategy, externalCarLineEO, e))
					.collect(Collectors.groupingBy(BCiCarModelAttributeData::getAttributeType));
		}
		else {
			externalCarLineEO = null;
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		int currentYear = calendar.get(Calendar.YEAR);

		BCnPermissionLevel carLineFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel carUtilizationFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel yearFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel carModelNameFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel activeFieldPermissionLevel = BCnCarModelType.CUSTOM.equals(aCarModelType)
				? BCnPermissionLevel.DISABLED
				: BCnPermissionLevel.ENABLED;
		BCnPermissionLevel carModelAttributeModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel carModelCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelVersionListDetailViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelDefaultVersionModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel affectedCarModelVersionCodesReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelHistoryListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiCarModelDetailOTO carModelDetailOTO = carModelTOHelper.fillCarModelDetailOTOForNew(
				new BCcgdCarModelDetailOTO(),
				aMarketEO,
				aMandantEO,
				aOriginType,
				aCarModelType,
				aCarModelEO,
				externalCarLineEO,
				carModelAttributeDataMap,
				currentYear,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel,
				carModelAttributeModificationPermissionLevel,
				carLineFieldPermissionLevel,
				carUtilizationFieldPermissionLevel,
				yearFieldPermissionLevel,
				carModelNameFieldPermissionLevel,
				activeFieldPermissionLevel,
				carModelCopyingPermissionLevel,
				carModelModificationPermissionLevel,
				carModelDeletionPermissionLevel,
				carModelVersionListDetailViewingPermissionLevel,
				carModelDefaultVersionModificationPermissionLevel,
				affectedCarModelVersionCodesReportGenerationPermissionLevel,
				carModelHistoryListViewingPermissionLevel);

		return carModelDetailOTO;
	}

	@Override
	public BCcDataId createCarModel(
			BCiSessionUser aSessionUser,
			BCcMarketMandantEO aMarketMandantEO,
			BCnDataOriginType aOriginType,
			BCnCarModelType aCarModelType,
			BCiCarModelITO aCarModelITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);
		BCnCarModelDefinitionType carModelDefinitionType = BCnCarModelDefinitionType.resolveCarModelDefinitionType(aMarketMandantEO.getMandant().getMandant());

		BCcCarModelEO carModelEO = new BCcCarModelEO();
		carModelEO.setMarketMandant(aMarketMandantEO);
		carModelEO.setOriginType(aOriginType);
		carModelEO.setCarModelDefinitionType(carModelDefinitionType);
		carModelEO.setActive(true);
		updateCarModelData(
				modificationContext,
				carModelEO,
				carModelEO,
				aCarModelITO,
				aCarModelType,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED);
		carModelEO = carModelDAO.insertCarModel(carModelEO);

		updateCarModelAttributes(
				carModelEO,
				aCarModelITO,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCcCarModelAttributeEO::setCarModel);

		carCoreService.generateCarModelHistory(carModelEO.getCarModelId());

		externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.CAR_MODEL_UPDATE, carModelEO.getCarModelId());

		return carModelEO.getCarModelId();
	}

	@Override
	public BCcCarModelEO createCarModel(
			BCiSessionUser aSessionUser,
			BCiCarModelEO aSourceCarModelEO,
			boolean aCreateIdenticalCopy) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelEO carModelEO = new BCcCarModelEO();

		copyCarModelFields(aSessionUser, carModelEO, aSourceCarModelEO, aCreateIdenticalCopy);
		carModelEO = carModelDAO.insertCarModel(carModelEO);

		copyCarModelAttributes(carModelEO, aSourceCarModelEO);
		carModelEO.setUpdateEnabled(true);

		carCoreService.generateCarModelHistory(carModelEO.getCarModelId());
		externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.CAR_MODEL_UPDATE, carModelEO.getCarModelId());

		return carModelEO;
	}

	private void copyCarModelFields(
			BCiSessionUser aSessionUser,
			BCcCarModelEO aCarModelEO,
			BCiCarModelEO aSourceCarModelEO,
			boolean aIsIdenticalCopy) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		String carModelCode;
		if (aIsIdenticalCopy) {
			carModelCode = aSourceCarModelEO.getCarModelCode();
		}
		else {
			carModelCode = getBusinessCodeGeneratorProvider().generateCarModelCode(
					aSourceCarModelEO.getMarketMandant().getMarketMandantId(),
					aSourceCarModelEO.getCarModelType(),
					aSourceCarModelEO.getYear());
		}

		aCarModelEO.setOriginType(aSourceCarModelEO.getOriginType());
		aCarModelEO.setCarModelCode(carModelCode);

		aCarModelEO.setMarketMandant(aSourceCarModelEO.getMarketMandant());
		aCarModelEO.setYear(aSourceCarModelEO.getYear());
		aCarModelEO.setCarModelName(aSourceCarModelEO.getCarModelName());
		aCarModelEO.setCarModelDescription(aSourceCarModelEO.getCarModelDescription());
		aCarModelEO.setCarModelType(aSourceCarModelEO.getCarModelType());
		aCarModelEO.setCarModelDefinitionType(aSourceCarModelEO.getCarModelDefinitionType());
		aCarModelEO.setCarModelVersionCode(aSourceCarModelEO.getCarModelVersionCode());
		aCarModelEO.setFullCarModelVersionCode(aSourceCarModelEO.getFullCarModelVersionCode());
		aCarModelEO.setSpecificCarModel(aSourceCarModelEO.isSpecificCarModel());
		aCarModelEO.setActive(aSourceCarModelEO.isActive());
		aCarModelEO.setState(aSourceCarModelEO.getState());
		aCarModelEO.setSignificant(aSourceCarModelEO.getSignificant());
		aCarModelEO.setUpdateEnabled(aSourceCarModelEO.isUpdateEnabled());

		if (aIsIdenticalCopy) {
			aCarModelEO.setCreatedBy(aSourceCarModelEO.getCreatedBy());
			aCarModelEO.setCreatedAt(aSourceCarModelEO.getCreatedAt());
			aCarModelEO.setChangedBy(aSourceCarModelEO.getChangedBy());
			aCarModelEO.setChangedAt(aSourceCarModelEO.getChangedAt());
		}
		else {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			aCarModelEO.setCreatedBy(userEO);
			aCarModelEO.setCreatedAt(currentDate);
			aCarModelEO.setChangedBy(userEO);
			aCarModelEO.setChangedAt(currentDate);
		}

	}

	private void copyCarModelAttributes(BCcCarModelEO aCarModelEO, BCiCarModelEO aSourceCarModelEO) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		for (BCcCarModelAttributeEO carModelAttributeEO : aSourceCarModelEO.getCarModelAttributeCollection()) {
			BCcCarModelAttributeEO newCarModelAttributeEO = new BCcCarModelAttributeEO();
			newCarModelAttributeEO.setIncluded(carModelAttributeEO.isIncluded());
			newCarModelAttributeEO.setAttributeType(carModelAttributeEO.getAttributeType());
			newCarModelAttributeEO.setCarModel(aCarModelEO);
			newCarModelAttributeEO.setValue(carModelAttributeEO.getValue());

			carModelDAO.insertCarModelAttribute(newCarModelAttributeEO);
		}

		carCoreService.calculateCarModelAttributeConditions(aCarModelEO.getCarModelId());
		carCoreService.updateCarModelVersionsAndOptions(aCarModelEO.getCarModelId(), true);
	}

	@Override
	public BCcDataId createCarModelTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCnDataOriginType aOriginType,
			BCcMarketMandantEO aMarketMandantEO,
			BCnCarModelType aCarModelType,
			BCiCarModelITO aCarModelITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);
		BCcCarModelTransactionEO carModelTransactionEO = new BCcCarModelTransactionEO();

		carModelTransactionEO.setMarketMandant(aMarketMandantEO);
		carModelTransactionEO.setOriginType(aOriginType);
		carModelTransactionEO.setCarModelDefinitionType(BCnCarModelDefinitionType.resolveCarModelDefinitionType(aMarketMandantEO.getMandant().getMandant()));
		carModelTransactionEO.setCarModel(null);
		carModelTransactionEO.setTransaction(transactionEO);
		carModelTransactionEO.setOriginalChangeDate(null);
		carModelTransactionEO.setActive(true);

		updateCarModelData(
				modificationContext,
				carModelTransactionEO,
				null,
				aCarModelITO,
				aCarModelType,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED);

		carModelTransactionEO = carModelDAO.insertCarModelTransaction(carModelTransactionEO);

		updateCarModelAttributes(
				carModelTransactionEO,
				aCarModelITO,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED, BCcCarModelAttributeEO::setCarModelTransaction);

		return carModelTransactionEO.getCarModelTransactionId();
	}

	@Override
	public BCiCarModelModificationResultOTO modifyCarModel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId,
			BCiCarModelITO aCarModelITO,
			Long aChangeTimestamp,
			BCnCarModelType aCarModelType,
			boolean aUpdateUsedCarModel,
			BCnPermissionLevel aCarLineModificationPermissionLevel,
			BCnPermissionLevel aCarUtilizationModificationPermissionLevel,
			BCnPermissionLevel aYearFieldPermissionLevel,
			BCnPermissionLevel aCarModelNameFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.PESSIMISTIC_WRITE);

		if (!aUpdateUsedCarModel) {
			int protocolBaseConditionCount = BCsCommonUtils.coalesce(
					protocolDAO.getProtocolBaseConditionCount(carModelEO.getCarModelId()),
					0L).intValue();
			int protocolCount = BCsCommonUtils.coalesce(
					protocolDAO.getProtocolCount(null, null, null, null, carModelEO.getCarModelId()),
					0L).intValue();

			if (protocolBaseConditionCount > 0) {
				boolean isCarModelDefinitionReduced = resolveIsCarModelDefinitionReduced(carModelEO, aCarModelITO);
				BCiCarModelModificationResultOTO carModelModificationResultOTO = carModelTOHelper.fillCarModelModificationResultOTO(
						new BCcgdCarModelModificationResultOTO(),
						false,
						true,
						isCarModelDefinitionReduced,
						protocolBaseConditionCount,
						protocolCount);

				return carModelModificationResultOTO;
			}
		}

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		boolean basicDataUpdated = updateCarModelData(
				modificationContext,
				carModelEO,
				carModelEO,
				aCarModelITO,
				aCarModelType,
				aYearFieldPermissionLevel,
				aCarModelNameFieldPermissionLevel,
				aActiveFieldPermissionLevel);

		if (aChangeTimestamp != null) {
			carModelEO.setChangeTimestamp(aChangeTimestamp);
		}

		boolean attributesUpdated = updateCarModelAttributes(
				carModelEO,
				aCarModelITO,
				aCarLineModificationPermissionLevel,
				aCarUtilizationModificationPermissionLevel,
				aCarModelAttributeModificationPermissionLevel, BCcCarModelAttributeEO::setCarModel);

		if (attributesUpdated) {
			carModelEO.setForceDirty(true);
			carModelDAO.flush();

			carCoreService.validateCarModel(carModelEO.getCarModelId());

			externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.CAR_MODEL_UPDATE, carModelEO.getCarModelId());
		}

		if (basicDataUpdated || attributesUpdated) {
			carModelEO.setChangedBy(modificationContext.getModificationUser());
			carModelEO.setChangedAt(modificationContext.getModificationDate());

			carCoreService.generateCarModelHistory(carModelEO.getCarModelId());
		}

		BCiCarModelModificationResultOTO carModelModificationResultOTO = carModelTOHelper.fillCarModelModificationResultOTO(
				new BCcgdCarModelModificationResultOTO(),
				true,
				false,
				false,
				null,
				null);

		return carModelModificationResultOTO;
	}

	@Override
	public boolean resolveIsCarModelDefinitionReduced(BCcCarModelEO aCarModelEO, BCiCarModelITO aCarModelITO) {

		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> changedCarModelConditionMap = resolveChangedCarModelConditionMap(
				aCarModelITO);
		boolean isCarModelLcdvDefinitionSuperior = carCoreService.resolveIsCarModelLcdvDefinitionSuperior(
				aCarModelEO.getCarModelId(),
				changedCarModelConditionMap);

		return !isCarModelLcdvDefinitionSuperior;
	}

	private Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> resolveChangedCarModelConditionMap(BCiCarModelITO aCarModelITO) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcExternalCarLineEO externalCarLineEO = carModelDAO.getExternalCarLine(aCarModelITO.getCarLineId(), LockMode.NONE);

		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> map = new HashMap<>();

		map.put(BCnCarModelAttributeType.CAR_LINE, new BCcCarModelAttributeCondition(true, List.of(externalCarLineEO.getCarLineCode())));
		map.put(BCnCarModelAttributeType.UTILIZATION, new BCcCarModelAttributeCondition(true, List.of(aCarModelITO.getCarUtilization())));
		appendCarModelAttributeCondition(map, BCnCarModelAttributeType.BODY, aCarModelITO.getCarBody());
		appendCarModelAttributeCondition(map, BCnCarModelAttributeType.DESIGN, aCarModelITO.getCarDesign());
		appendCarModelAttributeCondition(map, BCnCarModelAttributeType.ENGINE, aCarModelITO.getCarEngine());
		appendCarModelAttributeCondition(map, BCnCarModelAttributeType.GEAR_BOX, aCarModelITO.getCarGearBox());
		appendCarModelAttributeCondition(map, BCnCarModelAttributeType.COUNTRY, aCarModelITO.getCarCountry());
		appendCarModelAttributeCondition(map, BCnCarModelAttributeType.CUSTOMER_SEGMENT, aCarModelITO.getCarCustomerSegment());
		appendCarModelAttributeCondition(map, BCnCarModelAttributeType.MODEL_YEAR, aCarModelITO.getCarModelYear());
		appendCarModelAttributeCondition(map, BCnCarModelAttributeType.FUEL, aCarModelITO.getCarFuel());

		return map;
	}

	private void appendCarModelAttributeCondition(
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aCarModelConditionMap,
			BCnCarModelAttributeType aCarModelAttributeType,
			BCiCarModelAttributeITO aCarModelAttributeITO) {

		if (aCarModelAttributeITO == null) {
			return;
		}

		BCnCarModelAttributeAssignmentType carModelAttributeAssignmentType = aCarModelAttributeITO.getCarModelAttributeAssignmentType();
		List<String> valueList = aCarModelAttributeITO.getValueList();
		if (BCnCarModelAttributeAssignmentType.IGNORE.equals(carModelAttributeAssignmentType) || valueList.isEmpty()) {
			return;
		}

		BCcCarModelAttributeCondition carModelAttributeCondition;
		if (BCnCarModelAttributeAssignmentType.INCLUDE.equals(carModelAttributeAssignmentType)) {
			carModelAttributeCondition = new BCcCarModelAttributeCondition(true, valueList);
		}
		else if (BCnCarModelAttributeAssignmentType.EXCLUDE.equals(carModelAttributeAssignmentType)) {
			carModelAttributeCondition = new BCcCarModelAttributeCondition(false, valueList);
		}
		else {
			throw new IllegalArgumentException("Unsupported assignemtn type");
		}

		aCarModelConditionMap.put(aCarModelAttributeType, carModelAttributeCondition);
	}

	@Override
	public void modifyCarModel(
			BCiSessionUser aSessionUser,
			BCcCarModelTransactionEO aCarModelTransactionEO) {

		BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(aCarModelTransactionEO);
		BCiCarModelContextStrategy contextStrategy = resolveCarModelContextStrategy(aCarModelTransactionEO.getOriginType());

		Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> carModelAttributeDataMap = aCarModelTransactionEO.getCarModelAttributeCollection().stream()
				.map(e -> resolveCarModelAttributeData(contextStrategy, externalCarLineEO, e))
				.collect(Collectors.groupingBy(BCiCarModelAttributeData::getAttributeType));

		BCigdCarModelITO carModelITO = carModelTOHelper.fillCarModelITO(
				new BCcgdCarModelITO(),
				externalCarLineEO,
				aCarModelTransactionEO,
				carModelAttributeDataMap);

		BCiCarModelModificationResultOTO modelModificationResultOTO = modifyCarModel(
				aSessionUser,
				aCarModelTransactionEO.getCarModelId(),
				carModelITO,
				aCarModelTransactionEO.getOriginalChangeDate() != null ? aCarModelTransactionEO.getOriginalChangeDate().getTime() : null,
				aCarModelTransactionEO.getCarModelType(),
				true,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED);

		if (!modelModificationResultOTO.isSuccess()) {
			throw new IllegalArgumentException("The car modification was unsuccessful![" + aCarModelTransactionEO.getCarModelId() + "]!");
		}
	}

	@Override
	public void modifyCarModelTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelTransactionId,
			BCiCarModelITO aCarModelITO,
			Long aChangeTimestamp,
			BCnCarModelType aCarModelType) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelTransactionEO carModelTransactionEO = carModelDAO.getCarModelTransaction(
				aCarModelTransactionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		boolean basicDataUpdated = updateCarModelData(
				modificationContext,
				carModelTransactionEO,
				null,
				aCarModelITO,
				aCarModelType,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED);
		if (aChangeTimestamp != null) {
			carModelTransactionEO.setChangeTimestamp(aChangeTimestamp);
		}

		boolean attributesUpdated = updateCarModelAttributes(
				carModelTransactionEO,
				aCarModelITO,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED, BCcCarModelAttributeEO::setCarModelTransaction);

		if (basicDataUpdated || attributesUpdated) {
			carModelTransactionEO.setChangedBy(modificationContext.getModificationUser());
			carModelTransactionEO.setChangedAt(modificationContext.getModificationDate());
		}
		if (attributesUpdated) {
			carModelTransactionEO.setForceDirty(true);
		}
	}

	@Override
	public BCiCarModelVersionListDetailOTO getCarModelVersionListDetail(
			BCiCarModelEO aCarModelEO,
			BCcCarModelVersionEO aDefaultCarModelVersionEO,
			BCnPermissionLevel aDefaultCarModelVersionModificationPermissionLevel) {

		BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(aCarModelEO);
		BCigdCarModelVersionListDetailOTO carModelVersionListDetailOTO = carModelTOHelper.fillCarModelVersionListDetailOTO(
				new BCcgdCarModelVersionListDetailOTO(),
				aCarModelEO,
				externalCarLineEO,
				aDefaultCarModelVersionEO,
				aDefaultCarModelVersionModificationPermissionLevel);
		return carModelVersionListDetailOTO;
	}

	@Override
	public Set<String> createCarModelVersionGridExcludedFieldNameSet(BCcDataId aCarModelId) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		Set<String> excludedFieldNameSet = new HashSet<>();
		if (BCnCarModelDefinitionType.FCA.equals(carModelEO.getCarModelDefinitionType())) {
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_DESIGN_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COUNTRY_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CUSTOMER_SEGMENT_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_YEAR_CODE);
		}
		else if (BCnCarModelDefinitionType.PSA.equals(carModelEO.getCarModelDefinitionType())) {
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_SERIE_CODE);
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_SPECIAL_SERIE_CODE);
		}
		return excludedFieldNameSet;
	}

	@Override
	public BCiAffectedCarModelVersionCodesReportDataOTO resolveAffectedCarModelVersionCodesReportData(BCcDataId aCarModelId) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		List<BCiAffectedCarModelVersionCodesReportItemOTO> reportItemList = carModelEO.getCarModelVersionCollection().stream()
				.filter(e -> !e.isDeleted())
				.map(BCcCarModelVersionEO::getExternalCarModelVersion)
				.filter(e -> BCnCarModelAttributeState.OPEN.equals(e.getState()) || BCnCarModelAttributeState.DEPRECATED.equals(e.getState()))
				.map(e -> carModelTOHelper.fillAffectedCarModelVersionCodesReportItemOTO(
						new BCcgdAffectedCarModelVersionCodesReportItemOTO(), e))
				.collect(Collectors.toList());

		BCiAffectedCarModelVersionCodesReportDataOTO affectedCarModelVersionCodesReportDataOTO = carModelTOHelper.fillAffectedCarModelVersionCodesReportDataOTO(
				new BCcgdAffectedCarModelVersionCodesReportDataOTO(),
				carModelEO,
				reportItemList);

		return affectedCarModelVersionCodesReportDataOTO;
	}

	@Override
	public BCcExternalCarLineEO resolveExternalCarLine(BCiCarModelEO aCarModelEO) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelAttributeEO carModelCarLineAttributeEO = aCarModelEO.getCarModelAttributeCollection().stream()
				.filter((aCarModelAttribute) -> BCnCarModelAttributeType.CAR_LINE.equals(aCarModelAttribute.getAttributeType()))
				.findFirst()
				.orElse(null);

		BCcExternalCarLineEO carLineEO = null;
		if (carModelCarLineAttributeEO != null) {
			carLineEO = carModelDAO.findExternalCarLine(
					aCarModelEO.getMarketMandant().getMarketMandantId(),
					carModelCarLineAttributeEO.getValue());
		}

		return carLineEO;
	}

	@Override
	public String resolveCarModelUtilizationCode(BCiCarModelEO aCarModelEO) {
		BCcCarModelAttributeEO carModelCarLineAttributeEO = aCarModelEO.getCarModelAttributeCollection().stream()
				.filter((aCarModelAttribute) -> BCnCarModelAttributeType.UTILIZATION.equals(aCarModelAttribute.getAttributeType()))
				.findFirst()
				.orElse(null);

		if (carModelCarLineAttributeEO == null) {
			return null;
		}

		return carModelCarLineAttributeEO.getValue();
	}

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarLineList(
			BCcDataId aMarketMandantId,
			BCnDataOriginType aOriginType,
			String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCiCarModelContextStrategy contextStrategy = resolveCarModelContextStrategy(aOriginType);

		List<BCcExternalCarLineEO> externalCarLineList = carModelDAO.getExternalCarLineList(
				null,
				contextStrategy.getSupportedCarLineMarketMandantIdList(aMarketMandantId),
				null,
				null,
				false,
				AVAILABLE_CAR_MODEL_ATTRIBUTE_STATES,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = externalCarLineList.stream()
				.map(e -> carModelTOHelper.fillCarLineAttributeKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> getAvailableCarModelAttributeValueList(
			BCcDataId aMarketMandantId,
			BCiCarModelEO aCarModelEO,
			BCnCarModelAttributeType aCarModelAttributeType,
			BCnDataOriginType aOriginType,
			BCcDataId aCarLineId,
			String aSearchPattern) {

		if (BCnCarModelAttributeType.CAR_LINE.equals(aCarModelAttributeType)) {
			throw new IllegalArgumentException("Unsupported attribute type - use getAvailableCarLineList instead!");
		}

		BCiCarModelContextStrategy contextStrategy = resolveCarModelContextStrategy(aOriginType);

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcExternalCarLineEO externalCarLineEO = aCarLineId != null ? carModelDAO.getExternalCarLine(aCarLineId, LockMode.NONE) : null;

		BCcMarketMandantEO carModelAttributeMarketMandantEO = contextStrategy.resolveCarModelAttributeMarketMandant(
				marketMandantEO,
				externalCarLineEO);

		BCsFacadeValidationUtils.validateMarketContext(marketMandantEO.getMarket(), carModelAttributeMarketMandantEO);

		List<? extends BCiExternalCarModelAttributeEO> externalCarModelAttributeList = resolveExternalCarModelAttributeList(
				carModelAttributeMarketMandantEO.getMarketMandantId(),
				aCarModelAttributeType,
				aCarLineId,
				AVAILABLE_CAR_MODEL_ATTRIBUTE_STATES,
				aSearchPattern);

		List<BCiKeyValueOTO<String, String>> keyValueList = externalCarModelAttributeList.stream()
				.map(e -> carModelTOHelper.fillCarModelAttributeKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		if (aCarModelEO != null) {
			Set<String> carModelAttributeCodeSet = externalCarModelAttributeList.stream().map(BCiExternalCarModelAttributeEO::getAttributeCode).collect(
					Collectors.toSet());

			aCarModelEO.getCarModelAttributeCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getAttributeType(), aCarModelAttributeType))
					.map(e -> resolveCarModelAttributeData(contextStrategy, externalCarLineEO, e))
					.map(BCiCarModelAttributeData::getExternalAttribute).filter(Objects::nonNull)
					.filter(e -> carModelAttributeCodeSet.add(e.getAttributeCode()))
					.forEach(e -> keyValueList.add(carModelTOHelper.fillCarModelAttributeKeyValueOTO(new BCcgdKeyValueOTO<>(), e)));
		}

		return keyValueList;
	}

	/**
	 * Resolve car model attribute data
	 *
	 * @param aStrategy strategy
	 * @param aExternalCarLineEO Identifier of the car line
	 * @param aCarModelAttributeEO car model attribute data
	 * @return car model attribute data
	 */
	private BCiCarModelAttributeData resolveCarModelAttributeData(
			BCiCarModelContextStrategy aStrategy,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCcCarModelAttributeEO aCarModelAttributeEO) {

		BCiCarModelEO carModelEO = aCarModelAttributeEO.getEffectiveCarModel();

		BCiExternalCarModelAttributeEO externalCarModelAttributeEO = null;
		if (BCnCarModelAttributeType.CAR_LINE.equals(aCarModelAttributeEO.getAttributeType())
				&& aExternalCarLineEO != null && StringUtils.equals(aCarModelAttributeEO.getValue(), aExternalCarLineEO.getAttributeCode())) {
			externalCarModelAttributeEO = aExternalCarLineEO;
		}
		else if (!BCnCarModelAttributeType.MODEL_YEAR.equals(aCarModelAttributeEO.getAttributeType())) {
			BCcMarketMandantEO marketMandantEO = aStrategy.resolveCarModelAttributeMarketMandant(
					carModelEO.getMarketMandant(),
					aExternalCarLineEO);
			externalCarModelAttributeEO = resolveExternalCarModelAttribute(
					marketMandantEO.getMarketMandantId(),
					aExternalCarLineEO != null ? aExternalCarLineEO.getExternalCarLineId() : null,
					aCarModelAttributeEO.getAttributeType(),
					aCarModelAttributeEO.getValue());
		}

		return new BCcCarModelAttributeData(aCarModelAttributeEO.getAttributeType(), aCarModelAttributeEO, externalCarModelAttributeEO);

	}

	/**
	 * Resolves external car model attribute
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aCarLineId Identifier of the car line
	 * @param aCarModelAttributeType car model attribute type
	 * @param aAttributeCode attribute code
	 * @return external car model attribute
	 */
	private BCiExternalCarModelAttributeEO resolveExternalCarModelAttribute(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			BCnCarModelAttributeType aCarModelAttributeType,
			String aAttributeCode) {

		if (aCarModelAttributeType == null || aAttributeCode == null) {
			throw new IllegalArgumentException("Attribute type and atribute code can not be null!");
		}

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCiExternalCarModelAttributeEO externalCarModelAttribute;

		boolean isCarLineIdNull = aCarLineId == null;

		switch (aCarModelAttributeType) {

		case CAR_LINE:
			externalCarModelAttribute = carModelDAO.findExternalCarLine(aMarketMandantId, aAttributeCode);
			break;
		case BODY:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalCarBody(aCarLineId, aAttributeCode);
			break;
		case COUNTRY:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalCarCountry(aCarLineId, aAttributeCode);
			break;
		case CUSTOMER_SEGMENT:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalCarCustomerSegment(aCarLineId, aAttributeCode);
			break;
		case DESIGN:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalCarDesign(aCarLineId, aAttributeCode);
			break;
		case ENGINE:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalCarEngine(aCarLineId, aAttributeCode);
			break;
		case FUEL:
			externalCarModelAttribute = carModelDAO.findExternalCarFuel(aMarketMandantId, aAttributeCode);
			break;
		case GEAR_BOX:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalCarGearBox(aCarLineId, aAttributeCode);
			break;
		case UTILIZATION:
			externalCarModelAttribute = carModelDAO.findExternalCarUtilization(aMarketMandantId, aAttributeCode);
			break;
		case COMMERCIAL_CAR_MODEL:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalCommercialCarModel(aCarLineId, aAttributeCode);
			break;
		case COMMERCIAL_CAR_MODEL_VERSION:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalCommercialCarModelVersion(aCarLineId, aAttributeCode);
			break;
		case LOGISTIC_CAR_MODEL_VERSION:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalLogisticCarModelVersion(aCarLineId, aAttributeCode);
			break;
		case SERIE:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalCarModelSerie(aCarLineId, aAttributeCode);
			break;
		case SPECIAL_SERIE:
			externalCarModelAttribute = isCarLineIdNull ? null : carModelDAO.findExternalCarModelSpecialSerie(aCarLineId, aAttributeCode);
			break;
		default:
			throw new IllegalArgumentException("Unsupported car model attribute type [" + aCarModelAttributeType + "]");
		}

		return externalCarModelAttribute;
	}

	private List<? extends BCiExternalCarModelAttributeEO> resolveExternalCarModelAttributeList(
			BCcDataId aMarketMandantId,
			BCnCarModelAttributeType aCarModelAttributeType,
			BCcDataId aCarLineId,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		List<? extends BCiExternalCarModelAttributeEO> externalCarModelAttributeList;
		switch (aCarModelAttributeType) {

		case CAR_LINE:
			externalCarModelAttributeList = carModelDAO.getExternalCarLineList(
					aMarketMandantId,
					null,
					null,
					null,
					false,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case BODY:
			externalCarModelAttributeList = carModelDAO.getExternalCarBodyList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case COUNTRY:
			externalCarModelAttributeList = carModelDAO.getExternalCarCountryList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case CUSTOMER_SEGMENT:
			externalCarModelAttributeList = carModelDAO.getExternalCarCustomerSegmentList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case DESIGN:
			externalCarModelAttributeList = carModelDAO.getExternalCarDesignList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case ENGINE:
			externalCarModelAttributeList = carModelDAO.getExternalCarEngineList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case FUEL:
			externalCarModelAttributeList = carModelDAO.getExternalCarFuelList(
					aMarketMandantId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case GEAR_BOX:
			externalCarModelAttributeList = carModelDAO.getExternalCarGearBoxList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case UTILIZATION:
			externalCarModelAttributeList = carModelDAO.getExternalCarUtilizationList(
					aMarketMandantId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case COMMERCIAL_CAR_MODEL:
			externalCarModelAttributeList = carModelDAO.getExternalCommercialCarModelList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case COMMERCIAL_CAR_MODEL_VERSION:
			externalCarModelAttributeList = carModelDAO.getExternalCommercialCarModelVersionList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case LOGISTIC_CAR_MODEL_VERSION:
			externalCarModelAttributeList = carModelDAO.getExternalLogisticCarModelVersionList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case SERIE:
			externalCarModelAttributeList = carModelDAO.getExternalCarModelSerieList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case SPECIAL_SERIE:
			externalCarModelAttributeList = carModelDAO.getExternalCarModelSpecialSerieList(
					aMarketMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		default:
			throw new IllegalArgumentException("Unsupported car model attribute type [" + aCarModelAttributeType + "]");
		}

		return externalCarModelAttributeList;
	}

	/**
	 * Updates the car model data
	 *
	 * @param aModificationContext modification context
	 * @param aCarModelEO the car model EO
	 * @param aCarModelITO the car model ITO
	 * @param aYearFieldPermissionLevel permission
	 * @param aCarModelNameFieldPermissionLevel permission
	 * @param aActiveFieldPermissionLevel permission
	 */
	private <T extends BCiCarModelEO> boolean updateCarModelData(
			BCcDataModificationContext aModificationContext,
			T aCarModelEO,
			BCcCarModelEO aCarModelToValidateName,
			BCiCarModelITO aCarModelITO,
			BCnCarModelType aCarModelType,
			BCnPermissionLevel aYearFieldPermissionLevel,
			BCnPermissionLevel aCarModelNameFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		validateCarModelName(
				aCarModelToValidateName,
				aCarModelEO.getMarketMandantId(),
				aCarModelITO.getYear(),
				aCarModelType,
				aCarModelITO.getCarModelName());

		boolean changed = false;
		if (!BCsObjectUtils.objectsEqual(aCarModelITO.getYear(), aCarModelEO.getYear())) {
			aCarModelEO.setCarModelCode(getBusinessCodeGeneratorProvider().generateCarModelCode(
					aCarModelEO.getMarketMandant().getMarketMandantId(),
					aCarModelType,
					aCarModelITO.getYear()));
			changed = true;
		}

		changed = validateAndUpdateValue(
				aCarModelITO.getYear(),
				aCarModelEO.getYear(),
				BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_NULLABLE,
				() -> aYearFieldPermissionLevel,
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITO.CAR_MODEL_NAME,
				aCarModelEO::setYear,
				changed);
		changed = validateAndUpdateValue(
				aCarModelITO.getCarModelName(),
				aCarModelEO.getCarModelName(),
				BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_NULLABLE,
				() -> aCarModelNameFieldPermissionLevel,
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITO.CAR_MODEL_NAME,
				aCarModelEO::setCarModelName,
				changed);
		changed = validateAndUpdateValue(
				aCarModelITO.isActive(),
				aCarModelEO.isActive(),
				BCcgMetadata.LCA_CAR_MODEL_ENTITY.ACTIVE_NULLABLE,
				() -> aActiveFieldPermissionLevel,
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITO.ACTIVE,
				aCarModelEO::setActive,
				changed);

		changed = updateValue(
				aCarModelITO.getDescription(),
				aCarModelEO.getCarModelDescription(),
				aCarModelEO::setCarModelDescription,
				changed);
		changed = updateValue(null, aCarModelEO.getCarModelVersionCode(), aCarModelEO::setCarModelVersionCode, changed);
		changed = updateValue(null, aCarModelEO.getFullCarModelVersionCode(), aCarModelEO::setFullCarModelVersionCode, changed);
		changed = updateValue(false, aCarModelEO.isSpecificCarModel(), aCarModelEO::setSpecificCarModel, changed);
		changed = updateValue(null, aCarModelEO.getState(), aCarModelEO::setState, changed);
		changed = updateValue(null, aCarModelEO.getSignificant(), aCarModelEO::setSignificant, changed);

		if (aCarModelEO.getCarModelId() == null) {
			aCarModelEO.setCarModelType(aCarModelType);
			aCarModelEO.setUpdateEnabled(true);
			aCarModelEO.setCreatedBy(aModificationContext.getModificationUser());
			aCarModelEO.setCreatedAt(aModificationContext.getModificationDate());
			aCarModelEO.setChangedBy(aModificationContext.getModificationUser());
			aCarModelEO.setChangedAt(aModificationContext.getModificationDate());

			changed = true;
		}

		return changed;
	}

	/**
	 * Validates the car model name
	 *
	 * @param aCarModelEO the tested car model
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aYear the year
	 * @param aCarModelType the car model type
	 * @param aCarModelName the new car model name
	 */
	private void validateCarModelName(
			BCcCarModelEO aCarModelEO,
			BCcDataId aMarketMandantId,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelName) {

		if (BCnCarModelType.CUSTOM.equals(aCarModelType)) {
			/* There can be many custom car models with the same name but in different context. The unique names are ensured in the context of the particular customer contract period. */
			return;
		}

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aCarModelEO,
				aCarModelName,
				(e) -> carModelDAO.getCarModelList(aMarketMandantId, aYear, aCarModelType, e),
				BCrgPSAFSBundle.CARMODEL_FACADE_CARMODELNAMEALREADYEXIST,
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITO.CAR_MODEL_NAME);
	}

	private <T extends BCiCarModelEO> boolean updateCarModelAttributes(
			T aCarModelEO,
			BCiCarModelITO aCarModelITO,
			BCnPermissionLevel aCarLineModificationPermissionLevel,
			BCnPermissionLevel aCarUtilizationPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel,
			BiConsumer<BCcCarModelAttributeEO, T> aSetCarModelConsumer) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcExternalCarLineEO externalCarLineEO = carModelDAO.getExternalCarLine(aCarModelITO.getCarLineId(), LockMode.NONE);

		Map<BCnCarModelAttributeType, Map<String, BCcCarModelAttributeEO>> carModelAttributeTypeMap = aCarModelEO.getCarModelAttributeCollection().stream()
				.collect(Collectors.groupingBy(
						BCcCarModelAttributeEO::getAttributeType,
						Collectors.toMap(BCcCarModelAttributeEO::getValue, Function.identity())));

		BCiCarModelContextStrategy strategy = resolveCarModelContextStrategy(aCarModelEO.getOriginType());
		validateCarLine(strategy, aCarModelEO, externalCarLineEO);

		boolean carLineUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				BCnCarModelAttributeAssignmentType.INCLUDE,
				BCnCarModelAttributeType.CAR_LINE,
				Collections.singletonList(externalCarLineEO.getCarLineCode()),
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarLineModificationPermissionLevel);
		boolean carUtilizationUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				BCnCarModelAttributeAssignmentType.INCLUDE,
				BCnCarModelAttributeType.UTILIZATION,
				Collections.singletonList(aCarModelITO.getCarUtilization()),
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarUtilizationPermissionLevel);
		boolean carBodyUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCarBody(),
				BCnCarModelAttributeType.BODY,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean carDesignUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCarDesign(),
				BCnCarModelAttributeType.DESIGN,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean carEngineUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCarEngine(),
				BCnCarModelAttributeType.ENGINE,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean carGearBoxUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCarGearBox(),
				BCnCarModelAttributeType.GEAR_BOX,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean carCountryUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCarCountry(),
				BCnCarModelAttributeType.COUNTRY,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean carCustomerSegmentUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCarCustomerSegment(),
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean carModelYearUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCarModelYear(),
				BCnCarModelAttributeType.MODEL_YEAR,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean carFuelUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCarFuel(),
				BCnCarModelAttributeType.FUEL,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean commercialCarModelUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCommercialCarModel(),
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean commercialCarModelVersionUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCommercialCarModelVersion(),
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean logisticCarModelVersionUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getLogisticCarModelVersion(),
				BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean carSerieUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCarSerie(),
				BCnCarModelAttributeType.SERIE,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);
		boolean carSpecialSerieUpdated = updateCarModelAttribute(
				strategy,
				aCarModelEO,
				externalCarLineEO,
				aCarModelITO.getCarSpecialSerie(),
				BCnCarModelAttributeType.SPECIAL_SERIE,
				carModelAttributeTypeMap,
				aSetCarModelConsumer,
				aCarModelAttributeModificationPermissionLevel);

		boolean updated = carLineUpdated || carBodyUpdated || carDesignUpdated || carEngineUpdated || carGearBoxUpdated || carCountryUpdated
				|| carCustomerSegmentUpdated || carModelYearUpdated || carFuelUpdated || carUtilizationUpdated || commercialCarModelUpdated
				|| commercialCarModelVersionUpdated || logisticCarModelVersionUpdated || carSerieUpdated || carSpecialSerieUpdated;

		if (updated) {
			Class<?> carModelEOClass = HibernateProxyHelper.getClassWithoutInitializingProxy(aCarModelEO);
			if (carModelEOClass.isAssignableFrom(BCcCarModelEO.class)) {
				carCoreService.calculateCarModelAttributeConditions(aCarModelEO.getCarModelId());
				carCoreService.updateCarModelVersionsAndOptions(aCarModelEO.getCarModelId(), true);
			}
			if (carModelEOClass.isAssignableFrom(BCcCarModelTransactionEO.class)) {
				carCoreService.updateCarModelTransactionVersionsAndOptions(aCarModelEO.getDataId());
			}
		}

		return updated;
	}

	private <T extends BCiCarModelEO> void validateCarLine(
			BCiCarModelContextStrategy aStrategy,
			T aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO) {

		List<BCcDataId> supportedCarLineMarketMandantIdList = aStrategy.getSupportedCarLineMarketMandantIdList(aCarModelEO.getMarketMandantId());
		if (!supportedCarLineMarketMandantIdList.contains(aExternalCarLineEO.getMarketMandantId())) {
			throw new IllegalArgumentException("Unsupported car line market mandant id! [" + aExternalCarLineEO.getMarketMandantId() + "]");
		}

	}

	private <T extends BCiCarModelEO> boolean updateCarModelAttribute(
			BCiCarModelContextStrategy aStrategy, T aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCiCarModelAttributeITO aCarModelAttributeITO,
			BCnCarModelAttributeType aCarModelAttributeType,
			Map<BCnCarModelAttributeType, Map<String, BCcCarModelAttributeEO>> aCarModelAttributeTypeMap,
			BiConsumer<BCcCarModelAttributeEO, T> aSetCarModelConsumer,
			BCnPermissionLevel aModificationPermissionLevel) {

		BCnCarModelAttributeAssignmentType carModelAttributeAssignmentType;
		List<String> valueList;
		if (aCarModelAttributeITO != null) {
			carModelAttributeAssignmentType = aCarModelAttributeITO.getCarModelAttributeAssignmentType();
			valueList = aCarModelAttributeITO.getValueList();
		}
		else {
			carModelAttributeAssignmentType = BCnCarModelAttributeAssignmentType.IGNORE;
			valueList = null;
		}

		return updateCarModelAttribute(
				aStrategy,
				aCarModelEO,
				aExternalCarLineEO,
				carModelAttributeAssignmentType,
				aCarModelAttributeType,
				valueList,
				aCarModelAttributeTypeMap,
				aSetCarModelConsumer,
				aModificationPermissionLevel);

	}

	private <T extends BCiCarModelEO> boolean updateCarModelAttribute(
			BCiCarModelContextStrategy aStrategy, T aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCnCarModelAttributeAssignmentType aCarModelAttributeAssignmentType,
			BCnCarModelAttributeType aCarModelAttributeType,
			List<String> aValueList,
			Map<BCnCarModelAttributeType, Map<String, BCcCarModelAttributeEO>> aCarModelAttributeTypeMap,
			BiConsumer<BCcCarModelAttributeEO, T> aSetCarModelConsumer,
			BCnPermissionLevel aModificationPermissionLevel) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		boolean updated = false;
		boolean newIncludedValue = resolveIsAttributeIncluded(aCarModelAttributeAssignmentType, aValueList);

		Map<String, BCcCarModelAttributeEO> carModelAttributeMap = aCarModelAttributeTypeMap.getOrDefault(
				aCarModelAttributeType,
				Collections.emptyMap());

		if (aValueList != null) {

			if (aValueList.size() > MAX_CAR_MODEL_ATTRIBUTE_COUNT) {
				throw localizableException(BCsLocalizator.getText(BCrgPSAFSBundle.CARMODEL_FACADE_TOOMANYATTRIBUTES), BCnMessageType.WARNING);
			}

			HashSet<String> carModelAttributeSet = new HashSet<>();

			for (String attributeValue : aValueList) {
				BCcCarModelAttributeEO carModelAttributeEO = carModelAttributeMap.remove(attributeValue);

				if (carModelAttributeEO == null) {
					validateCarModelAttribute(
							aStrategy,
							aCarModelEO,
							aExternalCarLineEO,
							aCarModelAttributeType,
							attributeValue,
							carModelAttributeSet,
							true);

					carModelAttributeEO = new BCcCarModelAttributeEO();
					aSetCarModelConsumer.accept(carModelAttributeEO, aCarModelEO);
					carModelAttributeEO.setAttributeType(aCarModelAttributeType);
					carModelAttributeEO.setValue(attributeValue);
					carModelAttributeEO.setIncluded(newIncludedValue);
					carModelDAO.insertCarModelAttribute(carModelAttributeEO);
					updated = true;
				}
				else {
					validateCarModelAttribute(
							aStrategy,
							aCarModelEO,
							aExternalCarLineEO,
							aCarModelAttributeType,
							attributeValue,
							carModelAttributeSet,
							false);

					if (newIncludedValue != carModelAttributeEO.isIncluded()) {
						updated = true;
					}
					carModelAttributeEO.setIncluded(newIncludedValue);
				}
			}
		}

		if (!carModelAttributeMap.isEmpty()) {
			updated = true;
		}

		for (BCcCarModelAttributeEO carModelAttributeEO : carModelAttributeMap.values()) {
			carModelDAO.deleteCarModelAttribute(carModelAttributeEO);
		}

		if (updated && !BCnPermissionLevel.ENABLED.equals(aModificationPermissionLevel)) {
			throw new IllegalArgumentException(
					"The car attribute [" + aCarModelAttributeType + "] of [" + aCarModelEO.getCarModelId() + "] can not be modified!");
		}

		return updated;
	}

	private boolean resolveIsAttributeIncluded(BCnCarModelAttributeAssignmentType aCarModelAttributeAssignmentType, List<String> aValueList) {

		if (BCnCarModelAttributeAssignmentType.IGNORE.equals(aCarModelAttributeAssignmentType) && !(aValueList == null
				|| aValueList.isEmpty())) {
			throw new IllegalArgumentException("The attribute value list must be empty!");
		}

		return aCarModelAttributeAssignmentType.isIncluded();
	}

	private void validateCarModelAttribute(
			BCiCarModelContextStrategy aStrategy,
			BCiCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCnCarModelAttributeType aCarModelAttributeType,
			String aAttributeValue,
			Set<String> aCarModelAttributeSet,
			boolean aValidateExternalAttribute) {

		boolean isValidAttributType = aCarModelAttributeType.resolveIsSupportedCarModelAttribute(aCarModelEO.getCarModelDefinitionType());
		if (!isValidAttributType) {
			throw new IllegalArgumentException(
					"Attribute type [" + aCarModelAttributeType + "] is not supported for [+" + aCarModelEO.getCarModelDefinitionType() + "]!");
		}

		if (StringUtils.isEmpty(aAttributeValue)) {
			throw new IllegalArgumentException("Car model attribute cant be empty!");
		}

		boolean isAttributeUnique = aCarModelAttributeSet.add(aAttributeValue);
		if (!isAttributeUnique) {
			throw new IllegalArgumentException("The car model attribute is duplicated [" + aAttributeValue + "] !");
		}

		if (BCnCarModelAttributeType.MODEL_YEAR.equals(aCarModelAttributeType)) {

			if (aAttributeValue.length() != 2 || aAttributeValue.startsWith("*")) {
				throw new IllegalArgumentException("Car model year attribute code must have 2 characters and can't start with star!!");
			}

		}
		else if (aValidateExternalAttribute) {
			BCcMarketMandantEO marketMandantEO = aStrategy.resolveCarModelAttributeMarketMandant(
					aCarModelEO.getMarketMandant(),
					aExternalCarLineEO);
			BCsFacadeValidationUtils.validateMarketContext(aCarModelEO.getMarket(), marketMandantEO);

			/* HPTASK simon.kohout 14.06.2021 14:21 car line as EO */
			BCiExternalCarModelAttributeEO externalCarModelAttributeEO = resolveExternalCarModelAttribute(
					marketMandantEO.getMarketMandantId(),
					aExternalCarLineEO != null ? aExternalCarLineEO.getExternalCarLineId() : null,
					aCarModelAttributeType,
					aAttributeValue);

			if (externalCarModelAttributeEO == null) {
				throw new IllegalArgumentException("There does not exist external car model attribute for [" + aAttributeValue + "]!");
			}
		}
	}

	@Override
	public boolean updateCarModelSetItemCollection(
			BCcCarModelSetEO aCarModelSetEO,
			Collection<BCcDataId> aCarModelIdCollection,
			BCnPermissionLevel aCarModelAddingPermissionLevel,
			Function<BCcDataId, BCnPermissionLevel> aCarModelRemovingPermissionLevel,
			boolean aCarModelOverlappingSupported) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Collection<BCcCarModelSetItemEO> carModelSetItemCollection = aCarModelSetEO.getCarModelSetItemCollection();
		Map<BCcDataId, BCcCarModelSetItemEO> carModelMap = carModelSetItemCollection.stream()
				.collect(Collectors.toMap((aItem) -> aItem.getCarModel().getCarModelId(), item -> item));

		boolean updated = false;

		int startSortOrderNumber;
		int[] sortOrderValues = BCsCommonDaoUtils.resolveMinAndMaxSortOrder(carModelSetItemCollection);
		if ((sortOrderValues[0] == 0 && sortOrderValues[1] == 0) // if collection is empty
				|| (aCarModelIdCollection.size() < sortOrderValues[0])) { // if there is enough space
			startSortOrderNumber = 0;
		}
		else {
			startSortOrderNumber = sortOrderValues[1];
		}

		for (BCcDataId carModelId : aCarModelIdCollection) {
			BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);
			BCsFacadeValidationUtils.validateMarketMandantContext(aCarModelSetEO.getMarketMandant(), carModelEO);

			if (!BCsObjectUtils.objectsEqual(carModelEO.getCarModelType(), aCarModelSetEO.getCarModelSetType())) {
				throw new BCxInvalidDataException("Incompatible car model/set type! The car model+[" + carModelEO.getCarModelId()
						+ "] must have the same type as car model set!");
			}
//			if (BCnDataOriginType.APPLICATION.equals(originType)) {
//				/* HPTASK simon.kohout 06.09.2021 16:07 corrupted test data... */
//				BCcExternalCarLineEO externalCarLineEO = carModelTOResolver.resolveExternalCarLine(carModelEO);
//				if (externalCarLineEO == null) {
//					throw new BCxInvalidDataException("Unknow car model line+[" + carModelEO.getCarModelId()
//							+ "]");
//				}
//
//			}

			BCcCarModelSetItemEO carModelSetItemEO = carModelMap.remove(carModelId);
			++startSortOrderNumber;
			if (carModelSetItemEO == null) {
				if (!BCnPermissionLevel.ENABLED.equals(aCarModelAddingPermissionLevel)) {
					throw new IllegalStateException("Adding a car model " + carModelEO.getCarModelId() + "is not permitted");
				}

				carModelSetItemEO = new BCcCarModelSetItemEO();
				carModelSetItemEO.setCarModel(carModelEO);
				carModelSetItemEO.setCarModelSet(aCarModelSetEO);
				carModelSetItemEO.setSortOrder(startSortOrderNumber);
				carModelDAO.insertCarModelSetItem(carModelSetItemEO);

				updated = true;
			}
			else {
				if (carModelSetItemEO.getSortOrder() != startSortOrderNumber) {
					carModelSetItemEO.setSortOrder(startSortOrderNumber);
					updated = true;
				}
			}
		}

		carModelDAO.flush();

		if (!carModelMap.isEmpty()) {
			for (BCcCarModelSetItemEO carModelSetItemEO : carModelMap.values()) {
				BCnPermissionLevel carModelRemovingPermissionLevel = aCarModelRemovingPermissionLevel.apply(carModelSetItemEO.getCarModel().getCarModelId());

				if (!BCnPermissionLevel.ENABLED.equals(carModelRemovingPermissionLevel)) {
					throw new IllegalStateException("Removing a car model " + carModelSetItemEO.getCarModel().getCarModelId() + "is not permitted");
				}
				carModelDAO.deleteCarModelSetItem(carModelSetItemEO);
			}
			updated = true;
		}

		carCoreService.normalizeCarModelsSortOrder(aCarModelSetEO.getCarModelSetId());

		if (!aCarModelOverlappingSupported) {
			carCoreService.validateCarModelSet(aCarModelIdCollection, true);
		}

		/* Generate the protocol base condition car models */

		if (updated) {
			protocolCoreService.updateProtocolBaseConditionCarModels(aCarModelSetEO.getMarketMandantId(), aCarModelSetEO.getCarModelSetId());
		}

		return updated;

	}

	private static final class BCcApplicationCarModelContextStrategy implements BCiCarModelContextStrategy {

		@Override
		public List<BCcDataId> getSupportedCarLineMarketMandantIdList(BCcDataId aMarketMandantId) {
			return List.of(aMarketMandantId);
		}

		@Override
		public BCcMarketMandantEO resolveCarModelAttributeMarketMandant(
				BCcMarketMandantEO aMarketMandantEO,
				BCcExternalCarLineEO aExternalCarLineEO) {
			return aMarketMandantEO;
		}
	}

	private static final class BCcMigrationCarModelContextStrategy implements BCiCarModelContextStrategy {

		private final BCiDaoManager daoManager;

		private BCcMigrationCarModelContextStrategy(BCiDaoManager aDaoManager) {
			daoManager = aDaoManager;
		}

		@Override
		public List<BCcDataId> getSupportedCarLineMarketMandantIdList(BCcDataId aMarketMandantId) {
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
			BCcMarketEO marketEO = marketMandantEO.getMarket();
			BCnMandant mandant = marketMandantEO.getMandant().getMandant();

			List<BCcDataId> marketMandantIdList = new ArrayList<>();
			marketMandantIdList.add(marketMandantEO.getMarketMandantId());

			if (BCnMandant.CITROEN.equals(mandant)) {
				BCcMarketMandantEO dsMarketMandantEO = systemDAO.findMarketMandant(marketEO.getMarketId(), BCnMandant.DS);
				if (dsMarketMandantEO != null) {
					marketMandantIdList.add(dsMarketMandantEO.getMarketMandantId());
				}
			}

			return marketMandantIdList;
		}

		@Override
		public BCcMarketMandantEO resolveCarModelAttributeMarketMandant(
				BCcMarketMandantEO aMarketMandantEO,
				BCcExternalCarLineEO aExternalCarLineEO) {

			if (aExternalCarLineEO != null) {
				return aExternalCarLineEO.getMarketMandant();
			}
			return aMarketMandantEO;
		}

	}

	private static final class BCcCarModelAttributeData implements BCiCarModelAttributeData {

		private final BCnCarModelAttributeType attributeType;
		private final BCcCarModelAttributeEO attributeEO;
		private final BCiExternalCarModelAttributeEO externalAttributeEO;

		private BCcCarModelAttributeData(
				BCnCarModelAttributeType aAttributeType,
				BCcCarModelAttributeEO aAttributeEO, BCiExternalCarModelAttributeEO aExternalAttributeEO) {

			attributeType = aAttributeType;
			attributeEO = aAttributeEO;
			externalAttributeEO = aExternalAttributeEO;
		}

		@Override
		public BCnCarModelAttributeType getAttributeType() {
			return attributeType;
		}

		@Override
		public BCcCarModelAttributeEO getAttribute() {
			return attributeEO;
		}

		@Override
		public BCiExternalCarModelAttributeEO getExternalAttribute() {
			return externalAttributeEO;
		}
	}

	private static final class BCcCarModelAttributeCondition implements BCiCarModelAttributeCondition {

		private final List<String> codeList;
		private final boolean isIncluded;

		BCcCarModelAttributeCondition(boolean aIsIncluded, List<String> aCodeList) {
			isIncluded = aIsIncluded;
			codeList = aCodeList;
		}

		/**
		 * Gets includeCodeSet
		 *
		 * @return value of includeCodeSet
		 */
		public Collection<String> getIncludeCodeCollection() {
			return isIncluded ? Collections.unmodifiableList(codeList) : Collections.emptyList();
		}

		/**
		 * Gets excludeCodeSet
		 *
		 * @return value of excludeCodeSet
		 */
		public Collection<String> getExcludeCodeCollection() {
			return isIncluded ? Collections.emptyList() : Collections.unmodifiableList(codeList);
		}
	}

}