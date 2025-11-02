package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationInconsistencyGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationRestrictionHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolAuthorizationPromoCodeFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationStatisticsType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCcgdProtocolAuthorizationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCcgdProtocolAuthorizationRestrictionCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationInconsistencyItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService.BCiProtocolAuthorizationRestrictionDataId;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.authorization.BCcProtocolAuthorizationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.authorization.BCiProtocolAuthorizationTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.authorization.BCiProtocolAuthorizationTemplateReportService;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationCarModelTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationInconsistencyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationPromoCodeTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationRestrictionConflictOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationRestrictionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationRestrictionHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationRestrictionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationRestrictionSearchResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationRestrictionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiChangedProtocolAuthorizationRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationInconsistencyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionConflictOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionSearchResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationExportType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationProtocolLevel;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationRestrictionType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationFacade}
 * </p>
 * <p>
 * Description: Protocol authorization facade
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/11/2021 09:18 AM
 */
@Service
public class BCcProtocolAuthorizationFacade extends BCcCommonFacade implements BCiProtocolAuthorizationFacade {

	private static final String PROTOCOL_AUTHORIZATION_RESTRICTION_ID_PARAM_NAME = "aProtocolAuthorizationRestrictionId";
	private static final long DEFAULT_CHANGE_TIMESTAMP = 0L;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiCarModelTOResolver carModelTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiProtocolAuthorizationTOResolver protocolAuthorizationTOResolver;

	@Autowired
	private BCcProtocolAuthorizationTOHelper protocolAuthorizationTOHelper;

	@Autowired
	private BCiProtocolAuthorizationTemplateReportService protocolAuthorizationTemplateReportService;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolAuthorizationDataOTO getProtocolAuthorizationData(
			BCcDataId aProtocolAuthorizationId,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();
		validateViewProtocolAuthorizationDataAccess(sessionUser, aProtocolAuthorizationType);

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolAuthorizationDataOTO protocolAuthorizationDataOTO;
		if (aProtocolAuthorizationFilterITO != null) {

			if (!BCsObjectUtils.objectsEqual(aProtocolAuthorizationFilterITO.getProtocolAuthorizationType(), aProtocolAuthorizationType)) {
				throw new IllegalArgumentException("Authorization type can not be changed!");
			}

			BCcProtocolAuthorizationEO protocolAuthorizationEO = findAndValidateProtocolAuthorization(
					sessionUser,
					aProtocolAuthorizationFilterITO,
					(aSessionUser, aDataId) -> BCnPermissionLevel.ENABLED,
					false);

			if (protocolAuthorizationEO == null) {
				BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(
						aProtocolAuthorizationFilterITO.getMarketId(),
						aProtocolAuthorizationFilterITO.getMandantId());

				BCnProtocolAuthorizationLevel protocolAuthorizationLevel = aProtocolAuthorizationFilterITO.getProtocolAuthorizationLevel();
				BCnProtocolBehavior protocolBehavior = aProtocolAuthorizationFilterITO.getProtocolBehavior();

				protocolAuthorizationEO = createProtocolAuthorization(
						sessionUser,
						marketMandantEO,
						aProtocolAuthorizationType,
						protocolAuthorizationLevel,
						protocolBehavior);
			}
			protocolCoreService.updateProtocolAuthorizationCarModels(protocolAuthorizationEO.getProtocolAuthorizationId());

			protocolAuthorizationDataOTO = createProtocolAuthorizationDataOTO(
					sessionUser,
					protocolAuthorizationEO,
					aProtocolAuthorizationFilterITO);
		}
		else if (aProtocolAuthorizationId != null) {
			BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolDAO.getProtocolAuthorization(aProtocolAuthorizationId, LockMode.NONE);

			protocolCoreService.updateProtocolAuthorizationCarModels(protocolAuthorizationEO.getProtocolAuthorizationId());

			protocolAuthorizationDataOTO = createProtocolAuthorizationDataOTO(
					sessionUser,
					protocolAuthorizationEO,
					null);
		}
		else {
			BCiProtocolAuthorizationFilterOTO protocolAuthorizationFilterOTO = resolvePrefilledProtocolAuthorizationFilter(
					sessionUser,
					null,
					null,
					aProtocolAuthorizationType,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null);
			BCnPermissionLevel protocolAuthorizationDataExportPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationDataExportPermissionLevel(
					sessionUser,
					null);
			BCnPermissionLevel protocolAuthorizationDataImportPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationDataImportPermissionLevel(
					sessionUser,
					null);
			BCnPermissionLevel protocolAuthorizationInconsistencyListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;

			protocolAuthorizationDataOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationDataOTO(
					new BCcgdProtocolAuthorizationDataOTO(),
					null,
					protocolAuthorizationFilterOTO,
					0,
					0,
					0,
					null,
					null,
					null,
					null,
					protocolAuthorizationDataExportPermissionLevel,
					protocolAuthorizationDataImportPermissionLevel,
					protocolAuthorizationInconsistencyListViewingPermissionLevel);

		}

		return protocolAuthorizationDataOTO;
	}

	private void validateViewProtocolAuthorizationDataAccess(
			BCiSessionUser aSessionUser,
			BCnProtocolAuthorizationType aProtocolAuthorizationType) {

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationDataViewingPermissionLevel(
				aSessionUser,
				aProtocolAuthorizationType);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("Protocol authorization access is not enabled!");
		}

	}

	private BCiProtocolAuthorizationDataOTO createProtocolAuthorizationDataOTO(
			BCiSessionUser aSessionUser,
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO) {
		BCcDataId protocolAuthorizationId = aProtocolAuthorizationEO.getProtocolAuthorizationId();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCnProtocolAuthorizationRestrictionType> availableProtocolAuthorizationRestrictionTypeList = resolveAvailableRestrictionTypeList(
				aProtocolAuthorizationEO.getMarketMandant());

		Set<BCnProtocolAuthorizationRestrictionValueType> restrictionValueTypeSet = availableProtocolAuthorizationRestrictionTypeList.stream()
				.map(BCnProtocolAuthorizationRestrictionType::getSupportedRestrictionValueTypeList)
				.flatMap(List::stream)
				.collect(Collectors.toSet());

		Integer emptyDiscountCount = protocolDAO.getProtocolAuthorizationRestrictionCount(
				aProtocolAuthorizationEO.getProtocolAuthorizationId(),
				restrictionValueTypeSet,
				BCnProtocolAuthorizationStatisticsType.EMPTY_DISCOUNT);

		Integer conflictCount = protocolDAO.getProtocolAuthorizationRestrictionCount(
				aProtocolAuthorizationEO.getProtocolAuthorizationId(),
				restrictionValueTypeSet,
				BCnProtocolAuthorizationStatisticsType.CONFLICT);

		Integer importErrorCount = protocolDAO.getProtocolAuthorizationRestrictionCount(
				aProtocolAuthorizationEO.getProtocolAuthorizationId(),
				restrictionValueTypeSet,
				BCnProtocolAuthorizationStatisticsType.IMPORT_ERROR);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationMarketFieldPermissionLevel(
				aSessionUser,
				protocolAuthorizationId);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationMandantFieldPermissionLevel(
				aSessionUser,
				protocolAuthorizationId);

		BCnPermissionLevel protocolAuthorizationDataExportPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationDataExportPermissionLevel(
				aSessionUser,
				protocolAuthorizationId);
		BCnPermissionLevel protocolAuthorizationDataImportPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationDataImportPermissionLevel(
				aSessionUser,
				protocolAuthorizationId);
		BCnPermissionLevel protocolAuthorizationInconsistencyListViewingPermissionLevel = BCnProtocolAuthorizationType.MARGIN.equals(
				aProtocolAuthorizationEO.getProtocolAuthorizationType())
				? BCnPermissionLevel.HIDDEN
				: protocolSecurityResolver.resolveProtocolAuthorizationInconsistencyListViewingPermissionLevel(aSessionUser);

		BCnProtocolAuthorizationProtocolLevel protocolLevel;
		BCnProtocolAuthorizationRestrictionType restrictionType;
		boolean onlyActivePromoCodes;
		boolean unusedPromoCodesIncluded;
		boolean procolBaseConditionFilterActive;
		Date protocolBaseConditionReferenceDate;
		BCnProtocolAuthorizationExportType exportType;
		if (aProtocolAuthorizationFilterITO != null) {
			protocolLevel = aProtocolAuthorizationFilterITO.getProtocolLevel();
			restrictionType = aProtocolAuthorizationFilterITO.getRestrictionType();
			onlyActivePromoCodes = aProtocolAuthorizationFilterITO.isOnlyActivePromoCodes();
			unusedPromoCodesIncluded = aProtocolAuthorizationFilterITO.isUnusedPromoCodesIncluded();
			procolBaseConditionFilterActive = aProtocolAuthorizationFilterITO.isProtocolBaseConditionFilterActive();
			protocolBaseConditionReferenceDate = aProtocolAuthorizationFilterITO.getProtocolBaseConditionReferenceDate();
			exportType = aProtocolAuthorizationFilterITO.getExportType();
		}
		else {
			protocolLevel = BCnProtocolAuthorizationProtocolLevel.ALL;

			if (availableProtocolAuthorizationRestrictionTypeList.contains(BCnProtocolAuthorizationRestrictionType.ALL)) {
				restrictionType = BCnProtocolAuthorizationRestrictionType.ALL;
			}
			else {
				restrictionType = availableProtocolAuthorizationRestrictionTypeList.stream().findFirst().orElse(null);
			}

			onlyActivePromoCodes = false;
			unusedPromoCodesIncluded = true;
			procolBaseConditionFilterActive = false;
			protocolBaseConditionReferenceDate = null;
			exportType = BCnProtocolAuthorizationExportType.ALL;
		}

		BCnPermissionLevel protocolBaseConditionReferenceDateFieldPermissionLevel = resolveProtocolBaseConditionReferenceDateFieldPermissionLevel(
				aProtocolAuthorizationEO.getProtocolBehavior());

		BCigdProtocolAuthorizationFilterOTO protocolAuthorizationFilterOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationFilterOTO(
				new BCcgdProtocolAuthorizationFilterOTO(),
				aProtocolAuthorizationEO,
				protocolLevel,
				restrictionType,
				onlyActivePromoCodes,
				unusedPromoCodesIncluded,
				procolBaseConditionFilterActive,
				protocolBaseConditionReferenceDate,
				exportType,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel, protocolBaseConditionReferenceDateFieldPermissionLevel);
		BCiProtocolAuthorizationDataOTO protocolAuthorizationDataOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationDataOTO(
				new BCcgdProtocolAuthorizationDataOTO(),
				aProtocolAuthorizationEO,
				protocolAuthorizationFilterOTO,
				conflictCount,
				emptyDiscountCount,
				importErrorCount,
				protocolAuthorizationDataExportPermissionLevel,
				protocolAuthorizationDataImportPermissionLevel,
				protocolAuthorizationInconsistencyListViewingPermissionLevel);

		return protocolAuthorizationDataOTO;
	}

	private BCcProtocolAuthorizationEO createProtocolAuthorization(
			BCiSessionUser aSessionUser,
			BCcMarketMandantEO aMarketMandantEO,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = new BCcProtocolAuthorizationEO();
		protocolAuthorizationEO.setMarketMandant(aMarketMandantEO);
		protocolAuthorizationEO.setProtocolAuthorizationType(aProtocolAuthorizationType);
		protocolAuthorizationEO.setProtocolAuthorizationLevel(aProtocolAuthorizationLevel);
		protocolAuthorizationEO.setProtocolBehavior(aProtocolBehavior);
		protocolAuthorizationEO.setCreatedBy(userEO);
		protocolAuthorizationEO.setCreatedAt(currentDate);
		protocolAuthorizationEO.setChangedBy(userEO);
		protocolAuthorizationEO.setChangedAt(currentDate);

		return protocolDAO.insertProtocolAuthorization(protocolAuthorizationEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolAuthorizationFilterOTO getProtocolAuthorizationFilter(
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();
		validateViewProtocolAuthorizationDataAccess(sessionUser, aProtocolAuthorizationFilterITO.getProtocolAuthorizationType());

		BCiProtocolAuthorizationFilterOTO protocolAuthorizationFilterOTO = resolvePrefilledProtocolAuthorizationFilter(
				sessionUser,
				aProtocolAuthorizationFilterITO.getMarketId(),
				aProtocolAuthorizationFilterITO.getMandantId(),
				aProtocolAuthorizationFilterITO.getProtocolAuthorizationType(),
				aProtocolAuthorizationFilterITO.getProtocolAuthorizationLevel(),
				aProtocolAuthorizationFilterITO.getProtocolBehavior(),
				aProtocolAuthorizationFilterITO.getProtocolLevel(),
				aProtocolAuthorizationFilterITO.getRestrictionType(),
				aProtocolAuthorizationFilterITO.isOnlyActivePromoCodes(),
				aProtocolAuthorizationFilterITO.isUnusedPromoCodesIncluded(),
				aProtocolAuthorizationFilterITO.isProtocolBaseConditionFilterActive(),
				aProtocolAuthorizationFilterITO.getProtocolBaseConditionReferenceDate(),
				aProtocolAuthorizationFilterITO.getExportType());
		return protocolAuthorizationFilterOTO;
	}

	private BCiProtocolAuthorizationFilterOTO resolvePrefilledProtocolAuthorizationFilter(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior,
			BCnProtocolAuthorizationProtocolLevel aProtocolLevel,
			BCnProtocolAuthorizationRestrictionType aRestrictionType,
			Boolean aIsOnlyActivePromoCodes,
			Boolean aIsUnusedPromoCodesIncluded,
			Boolean aIsProtocolBaseConditionFilterActive,
			Date aProtocolBaseConditionReferenceDate,
			BCnProtocolAuthorizationExportType aExportType) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolAuthorizationSecurityCondition(
				aSessionUser,
				true);

		BCcMarketEO marketEO;
		if (aMarketId != null) {
			marketEO = systemDAO.getMarket(aMarketId);
		}
		else {
			marketEO = resolveDefaultMarket(aSessionUser, marketMandantSecurityCondition.getMarketMandantCondition());
		}

		BCcMandantEO mandantEO;
		if (aMandantId != null) {
			mandantEO = systemDAO.getMandant(aMandantId);
		}
		else {
			mandantEO = resolveDefaultMandant(aSessionUser, marketMandantSecurityCondition.getMarketMandantCondition(), marketEO);
		}

		BCnProtocolBehavior protocolBehavior = aProtocolBehavior;
		if (protocolBehavior == null) {
			protocolBehavior = BCnProtocolBehavior.STANDARD;
		}

		BCnProtocolAuthorizationProtocolLevel protocolLevel = aProtocolLevel;
		if (protocolLevel == null && aProtocolAuthorizationLevel != null) {
			if (BCnProtocolAuthorizationLevel.ZONE_MANAGER.equals(aProtocolAuthorizationLevel)) {
				protocolLevel = BCnProtocolAuthorizationProtocolLevel.LOCAL;
			}
			else if (BCnProtocolAuthorizationLevel.KEY_ACCOUNT_MANAGER.equals(aProtocolAuthorizationLevel)) {
				protocolLevel = BCnProtocolAuthorizationProtocolLevel.NATIONAL;
			}
			else {
				protocolLevel = BCnProtocolAuthorizationProtocolLevel.ALL;
			}
		}

		BCnProtocolAuthorizationRestrictionType restrictionType = aRestrictionType;
		if (restrictionType == null && marketEO != null && mandantEO != null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketEO.getMarketId(), mandantEO.getMandantId());

			List<BCnProtocolAuthorizationRestrictionType> protocolAuthorizationRestrictionTypeList = resolveAvailableRestrictionTypeList(
					marketMandantEO);
			if (protocolAuthorizationRestrictionTypeList.size() == 1) {
				restrictionType = protocolAuthorizationRestrictionTypeList.get(0);
			}
			else {
				if (protocolAuthorizationRestrictionTypeList.contains(BCnProtocolAuthorizationRestrictionType.PERCENTAGE)) {
					restrictionType = BCnProtocolAuthorizationRestrictionType.PERCENTAGE;
				}
			}
		}

		boolean isOnlyActivePromoCodes = Boolean.TRUE.equals(aIsOnlyActivePromoCodes);
		boolean isUnusedPromoCodesIncluded = Boolean.TRUE.equals(aIsUnusedPromoCodesIncluded);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationMarketFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationMandantFieldPermissionLevel(
				aSessionUser,
				null);

		BCnPermissionLevel protocolBaseConditionReferenceDateFieldPermissionLevel = resolveProtocolBaseConditionReferenceDateFieldPermissionLevel(
				protocolBehavior);
		Date protocolBaseConditionReferenceDate;
		boolean isProtocolBaseConditionFilterActive;
		if (BCnPermissionLevel.ENABLED.equals(protocolBaseConditionReferenceDateFieldPermissionLevel)) {
			isProtocolBaseConditionFilterActive = Boolean.TRUE.equals(aIsProtocolBaseConditionFilterActive);
			protocolBaseConditionReferenceDate = aProtocolBaseConditionReferenceDate != null
					? aProtocolBaseConditionReferenceDate
					: normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		}
		else {
			protocolBaseConditionReferenceDate = null;
			isProtocolBaseConditionFilterActive = false;
		}

		BCnProtocolAuthorizationExportType exportType = aExportType == null ? BCnProtocolAuthorizationExportType.ALL : aExportType;

		BCiProtocolAuthorizationFilterOTO protocolAuthorizationFilterOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationFilterOTO(
				new BCcgdProtocolAuthorizationFilterOTO(),
				marketEO,
				mandantEO,
				aProtocolAuthorizationType,
				aProtocolAuthorizationLevel,
				protocolBehavior,
				protocolLevel,
				restrictionType,
				isOnlyActivePromoCodes,
				isUnusedPromoCodesIncluded,
				isProtocolBaseConditionFilterActive,
				protocolBaseConditionReferenceDate,
				exportType,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolBaseConditionReferenceDateFieldPermissionLevel);

		return protocolAuthorizationFilterOTO;
	}

	private BCnPermissionLevel resolveProtocolBaseConditionReferenceDateFieldPermissionLevel(BCnProtocolBehavior aProtocolBehavior) {
		if (BCnProtocolBehavior.STANDARD.equals(aProtocolBehavior)) {
			return BCnPermissionLevel.ENABLED;
		}
		return BCnPermissionLevel.HIDDEN;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getProtocolAuthorizationDataExportAsyncProcess(
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCiDataFilterITO<?> aDataFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = findAndValidateProtocolAuthorization(
				sessionUser,
				aProtocolAuthorizationFilterITO,
				protocolSecurityResolver::resolveProtocolAuthorizationDataExportPermissionLevel,
				true);

		String pId = this.getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolAuthorizationDataExport(
				sessionUser,
				protocolAuthorizationEO.getProtocolAuthorizationId(),
				aProtocolAuthorizationFilterITO,
				aDataFilterITO,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aProtocolAuthorizationFilterITO protocol authorization filter ITO
	 * @param aDataFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createProtocolAuthorizationDataExport(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCiDataFilterITO<?> aDataFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				protocolAuthorizationTemplateReportService,
				aProcessTask,
				() -> resolveProtocolAuthorizationTemplateReportDataOTO(
						aSessionUser,
						aProtocolAuthorizationId,
						aProtocolAuthorizationFilterITO,
						aDataFilter));
		return docId;
	}

	private BCiProtocolAuthorizationTemplateReportDataOTO resolveProtocolAuthorizationTemplateReportDataOTO(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCiDataFilterITO<?> aDataFilter) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolDAO.getProtocolAuthorization(aProtocolAuthorizationId, LockMode.NONE);

		Collection<BCnProtocolLevel> protocolLevelCollection;
		BCnDataLifecycleState promoCodeState;
		if (BCnProtocolAuthorizationExportType.FILTERED.equals(aProtocolAuthorizationFilterITO.getExportType())) {
			protocolLevelCollection = aProtocolAuthorizationFilterITO.isUnusedPromoCodesIncluded()
					? null
					: aProtocolAuthorizationFilterITO.getProtocolLevel().getSupportedProtocolLevelSet();
			promoCodeState = aProtocolAuthorizationFilterITO.isOnlyActivePromoCodes() ? BCnDataLifecycleState.ACTIVE : null;
		}
		else {
			protocolLevelCollection = null;
			promoCodeState = null;
		}

		List<BCcPromoCodeEO> promoCodeList = protocolDAO.getPromoCodeList(
				protocolAuthorizationEO.getMarketMandantId(),
				protocolLevelCollection,
				promoCodeState);

		List<String> duplicatePromoCodeList = promoCodeList.stream().collect(Collectors.groupingBy(BCcPromoCodeEO::getPromoCode))
				.entrySet().stream().filter(aEntry -> aEntry.getValue().size() > 1).map(Map.Entry::getKey).collect(Collectors.toList());

		List<BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO> promoCodeItemList = promoCodeList.stream()
				.map(aPromoCodeEO -> protocolAuthorizationTOHelper.fillProtocolAuthorizationPromoCodeTemplateReportItemOTO(
						new BCcgdProtocolAuthorizationPromoCodeTemplateReportItemOTO(),
						aPromoCodeEO,
						BCsCommonUtils.formatShortDate(
								aPromoCodeEO.getValidSince(),
								aSessionUser.getCurrentTimeZone(),
								aSessionUser.getCurrentLocale()),
						BCsCommonUtils.formatShortDate(
								aPromoCodeEO.getValidUntil(),
								aSessionUser.getCurrentTimeZone(),
								aSessionUser.getCurrentLocale()),
						duplicatePromoCodeList.contains(aPromoCodeEO.getPromoCode())))
				.collect(Collectors.toList());

		List<BCiProtocolAuthorizationPromoCodeFieldDefinition> fieldDefinitionList = resolveProtocolAuthorizationPromoCodeFieldDefinitionList(
				aProtocolAuthorizationFilterITO.getRestrictionType(),
				promoCodeList);

		BCiDataFilterITO<?> dataFilterITO;
		Date protocolBaseConditionReferenceDate;
		if (BCnProtocolAuthorizationExportType.ALL.equals(aProtocolAuthorizationFilterITO.getExportType())) {
			dataFilterITO = null;
			protocolBaseConditionReferenceDate = null;
		}
		else if (BCnProtocolAuthorizationExportType.FILTERED.equals(aProtocolAuthorizationFilterITO.getExportType())) {
			dataFilterITO = aDataFilter;
			protocolBaseConditionReferenceDate = resolveProtocolBaseConditionReferenceDate(aProtocolAuthorizationFilterITO);
		}
		else {
			throw new IllegalArgumentException("Invalid export type [" + aProtocolAuthorizationFilterITO.getExportType() + "]!");
		}

		List<BCiProtocolAuthorizationCarModelFlatItemOTO> protocolAuthorizationCarModelFlatItemList = protocolDAO.getProtocolAuthorizationCarModelItemList(
				protocolAuthorizationEO.getProtocolAuthorizationId(),
				protocolBaseConditionReferenceDate,
				fieldDefinitionList,
				getNonTotalProtocolAuthorizationCarModelTypeList(),
				dataFilterITO);

		List<BCiProtocolAuthorizationCarModelTemplateReportItemOTO> protocolAuthorizationCarModelTemplateReportItemList = protocolAuthorizationCarModelFlatItemList.stream()
				.map(e -> convertProtocolAuthorizationCarModelTemplateReportItem(e, fieldDefinitionList))
				.collect(Collectors.toList());

		BCnProtocolAuthorizationType protocolAuthorizationType = aProtocolAuthorizationFilterITO.getProtocolAuthorizationType();
		BCiProtocolAuthorizationCarModelTemplateReportItemOTO totalProtocolAuthorizationCarModelTemplateReportItemOTO = null;
		if (BCnProtocolAuthorizationType.MARGIN.equals(protocolAuthorizationType)) {
			List<BCiProtocolAuthorizationCarModelFlatItemOTO> totalProtocolAuthorizationCarModelFlatItemList = protocolDAO.getProtocolAuthorizationCarModelItemList(
					protocolAuthorizationEO.getProtocolAuthorizationId(),
					null, /* The TOTAL row is not limited by any protocol base condition rule */
					fieldDefinitionList,
					Collections.singletonList(BCnProtocolAuthorizationCarModelType.TOTAL),
					null);

			if (totalProtocolAuthorizationCarModelFlatItemList.size() != 1) {
				throw new IllegalArgumentException("There must be exactly one total car model!");
			}

			BCiProtocolAuthorizationCarModelFlatItemOTO totalProtocolAuthorizationCarModelFlatItemOTO =
					totalProtocolAuthorizationCarModelFlatItemList.get(0);

			totalProtocolAuthorizationCarModelTemplateReportItemOTO = convertProtocolAuthorizationCarModelTemplateReportItem(
					totalProtocolAuthorizationCarModelFlatItemOTO,
					fieldDefinitionList);

		}

		BCiProtocolAuthorizationTemplateReportDataOTO protocolAuthorizationTemplateReportDataOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationTemplateReportDataOTO(
				new BCcgdProtocolAuthorizationTemplateReportDataOTO(),
				protocolAuthorizationEO,
				aProtocolAuthorizationFilterITO.getRestrictionType(),
				totalProtocolAuthorizationCarModelTemplateReportItemOTO,
				promoCodeItemList,
				protocolAuthorizationCarModelTemplateReportItemList);

		return protocolAuthorizationTemplateReportDataOTO;
	}

	private Date resolveProtocolBaseConditionReferenceDate(BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO) {
		if (!aProtocolAuthorizationFilterITO.isProtocolBaseConditionFilterActive()) {
			return null;
		}
		Date referenceDate = aProtocolAuthorizationFilterITO.getProtocolBaseConditionReferenceDate();
		if (referenceDate == null) {
			throw new IllegalArgumentException("Reference date can not be null");
		}
		return referenceDate;
	}

	private BCiProtocolAuthorizationCarModelTemplateReportItemOTO convertProtocolAuthorizationCarModelTemplateReportItem(
			BCiProtocolAuthorizationCarModelFlatItemOTO aProtocolAuthorizationCarModelFlatItemOTO,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aFieldDefinitionList) {

		Map<String, BCiProtocolAuthorizationRestrictionFlatCellValueOTO> originalRestrictionValueMap = aProtocolAuthorizationCarModelFlatItemOTO.getRestrictionValueMap();

		List<BCiProtocolAuthorizationRestrictionTemplateReportItemOTO> restrictionValueList = aFieldDefinitionList.stream().map(fieldDefinition -> {

			BCiProtocolAuthorizationRestrictionFlatCellValueOTO protocolAuthorizationRestrictionFlatCellValueOTO = originalRestrictionValueMap.get(
					fieldDefinition.getFieldIdent());

			if (protocolAuthorizationRestrictionFlatCellValueOTO != null) {
				return protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionTemplateReportItemOTO(
						new BCcgdProtocolAuthorizationRestrictionTemplateReportItemOTO(),
						protocolAuthorizationRestrictionFlatCellValueOTO.getRestrictionValueType(),
						protocolAuthorizationRestrictionFlatCellValueOTO.getRestrictionValue(),
						protocolAuthorizationRestrictionFlatCellValueOTO.getPromoCodeId());
			}
			else {
				return protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionTemplateReportItemOTO(
						new BCcgdProtocolAuthorizationRestrictionTemplateReportItemOTO(),
						fieldDefinition.getRestrictionValueType(),
						null,
						fieldDefinition.getPromoCodeId());
			}
		}).collect(Collectors.toList());

		BCiProtocolAuthorizationCarModelTemplateReportItemOTO protocolAuthorizationCarModelItemOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationCarModelTemplateReportItemOTO(
				new BCcgdProtocolAuthorizationCarModelTemplateReportItemOTO(),
				aProtocolAuthorizationCarModelFlatItemOTO,
				restrictionValueList);

		return protocolAuthorizationCarModelItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getImportProtocolAuthorizationDataAsyncProcess(
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCcDataId aDocumentId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = findAndValidateProtocolAuthorization(
				sessionUser,
				aProtocolAuthorizationFilterITO,
				protocolSecurityResolver::resolveProtocolAuthorizationDataImportPermissionLevel,
				true);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask ->
				importProtocolAuthorizationData(sessionUser, protocolAuthorizationEO, aProtocolAuthorizationFilterITO, aDocumentId, aProcessTask));
		return pId;
	}

	private void importProtocolAuthorizationData(
			BCiSessionUser aSessionUser,
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCcDataId aDocumentId,
			BCcProcessTask<Void> aProcessTask) {

		protocolAuthorizationTOResolver.updateProtocolAuthorizationData(
				aSessionUser,
				aProtocolAuthorizationEO.getProtocolAuthorizationId(),
				aProtocolAuthorizationFilterITO,
				aDocumentId,
				aProcessTask);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolAuthorizationCarModelBrowseViewOTO getProtocolAuthorizationCarModelBrowseView(
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = findAndValidateProtocolAuthorization(
				sessionUser,
				aProtocolAuthorizationFilterITO,
				protocolSecurityResolver::resolveProtocolAuthorizationCarModelListViewingPermissionLevel,
				true);

		List<BCiProtocolAuthorizationPromoCodeFieldDefinition> fieldDefinitionList = resolveProtocolAuthorizationPromoCodeFieldDefinitionList(
				protocolAuthorizationEO,
				aProtocolAuthorizationFilterITO.getProtocolLevel(),
				aProtocolAuthorizationFilterITO.getRestrictionType(),
				aProtocolAuthorizationFilterITO.isOnlyActivePromoCodes(),
				aProtocolAuthorizationFilterITO.isUnusedPromoCodesIncluded());

		Date protocolBaseConditionReferenceDate = resolveProtocolBaseConditionReferenceDate(aProtocolAuthorizationFilterITO);

		List<BCiProtocolAuthorizationCarModelFlatItemOTO> protocolAuthorizationCarModelFlatItemList = protocolDAO.getProtocolAuthorizationCarModelItemList(
				protocolAuthorizationEO.getProtocolAuthorizationId(),
				protocolBaseConditionReferenceDate,
				fieldDefinitionList,
				getNonTotalProtocolAuthorizationCarModelTypeList(),
				aDataFilter);
		Long protocolAuthorizationCarModelCount = protocolDAO.getProtocolAuthorizationCarModelItemCount(
				protocolAuthorizationEO.getProtocolAuthorizationId(),
				protocolBaseConditionReferenceDate,
				fieldDefinitionList,
				getNonTotalProtocolAuthorizationCarModelTypeList(),
				aDataFilter);

		List<BCiProtocolAuthorizationCarModelItemOTO> protocolAuthorizationCarModelItemList = protocolAuthorizationCarModelFlatItemList.stream()
				.map(e -> convertProtocolAuthorizationCarModelItem(sessionUser, e, fieldDefinitionList))
				.collect(Collectors.toList());

		BCnProtocolAuthorizationType protocolAuthorizationType = aProtocolAuthorizationFilterITO.getProtocolAuthorizationType();
		BCiProtocolAuthorizationCarModelItemOTO totalProtocolAuthorizationCarModelItemOTO = null;
		if (BCnProtocolAuthorizationType.MARGIN.equals(protocolAuthorizationType)) {
			List<BCiProtocolAuthorizationCarModelFlatItemOTO> totalProtocolAuthorizationCarModelFlatItemList = protocolDAO.getProtocolAuthorizationCarModelItemList(
					protocolAuthorizationEO.getProtocolAuthorizationId(),
					null, /* The TOTAL row is not limited by any protocol base condition rule */
					fieldDefinitionList,
					Collections.singletonList(BCnProtocolAuthorizationCarModelType.TOTAL),
					null);

			if (totalProtocolAuthorizationCarModelFlatItemList.size() != 1) {
				throw new IllegalArgumentException("There must be exactly one total car model!");
			}

			BCiProtocolAuthorizationCarModelFlatItemOTO totalProtocolAuthorizationCarModelFlatItemOTO =
					totalProtocolAuthorizationCarModelFlatItemList.get(0);
			totalProtocolAuthorizationCarModelItemOTO = convertProtocolAuthorizationCarModelItem(
					sessionUser,
					totalProtocolAuthorizationCarModelFlatItemOTO,
					fieldDefinitionList);

		}

		BCnPermissionLevel protocolAuthorizationCarModelListExportPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationCarModelListExportPermissionLevel(
				sessionUser,
				protocolAuthorizationEO.getProtocolAuthorizationId());

		BCiProtocolAuthorizationCarModelBrowseViewOTO protocolAuthorizationCarModelBrowseViewOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationCarModelBrowseViewOTO(
				new BCcgdProtocolAuthorizationCarModelBrowseViewOTO(),
				protocolAuthorizationCarModelItemList,
				protocolAuthorizationCarModelCount,
				totalProtocolAuthorizationCarModelItemOTO,
				protocolAuthorizationCarModelListExportPermissionLevel);

		return protocolAuthorizationCarModelBrowseViewOTO;
	}

	private List<BCnProtocolAuthorizationCarModelType> getNonTotalProtocolAuthorizationCarModelTypeList() {
		ArrayList<BCnProtocolAuthorizationCarModelType> protocolAuthorizationCarModelTypeList = new ArrayList<>(Arrays.asList(
				BCnProtocolAuthorizationCarModelType.values()));
		protocolAuthorizationCarModelTypeList.remove(BCnProtocolAuthorizationCarModelType.TOTAL);
		return protocolAuthorizationCarModelTypeList;
	}

	private BCiProtocolAuthorizationCarModelItemOTO convertProtocolAuthorizationCarModelItem(
			BCiSessionUser aSessionUser,
			BCiProtocolAuthorizationCarModelFlatItemOTO aProtocolAuthorizationCarModelFlatItemOTO,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aFieldDefinitionList) {

		Map<String, BCiProtocolAuthorizationRestrictionFlatCellValueOTO> originalDiscountValueMap = aProtocolAuthorizationCarModelFlatItemOTO.getRestrictionValueMap();

		Map<String, BCiProtocolAuthorizationRestrictionCellValueOTO> restrictionValueMap = new HashMap<>();

		for (BCiProtocolAuthorizationPromoCodeFieldDefinition fieldDefinition : aFieldDefinitionList) {

			BCcDataId protocolAuthorizationRestrictionId;
			BCiProtocolAuthorizationRestrictionCellValueOTO protocolAuthorizationRestrictionCellValueOTO;

			BCiProtocolAuthorizationRestrictionFlatCellValueOTO protocolAuthorizationRestrictionFlatCellValueOTO = originalDiscountValueMap.get(
					fieldDefinition.getFieldIdent());
			if (protocolAuthorizationRestrictionFlatCellValueOTO != null) {
				protocolAuthorizationRestrictionId = protocolAuthorizationRestrictionFlatCellValueOTO.getProtocolAuthorizationRestrictionId();
			}
			else {
				protocolAuthorizationRestrictionId = protocolCoreService.encodeProtocolAuthorizationRestrictionDataId(
						null,
						aProtocolAuthorizationCarModelFlatItemOTO.getProtocolAuthorizationCarModelId(),
						fieldDefinition.getPromoCodeId(),
						fieldDefinition.getRestrictionValueType());
			}

			BCnPermissionLevel protocolAuthorizationRestrictionViewingPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationRestrictionViewingPermissionLevel(
					aSessionUser,
					protocolAuthorizationRestrictionId);
			BCnPermissionLevel protocolAuthorizationRestrictionModificationPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationRestrictionModificationPermissionLevel(
					aSessionUser,
					protocolAuthorizationRestrictionId);

			if (protocolAuthorizationRestrictionFlatCellValueOTO != null) {
				protocolAuthorizationRestrictionCellValueOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionCellValueOTO(
						new BCcgdProtocolAuthorizationRestrictionCellValueOTO(),
						protocolAuthorizationRestrictionFlatCellValueOTO,
						protocolAuthorizationRestrictionViewingPermissionLevel,
						protocolAuthorizationRestrictionModificationPermissionLevel);
			}
			else {
				protocolAuthorizationRestrictionCellValueOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionCellValueOTO(
						new BCcgdProtocolAuthorizationRestrictionCellValueOTO(),
						protocolAuthorizationRestrictionId,
						fieldDefinition.getRestrictionValueType(),
						null,
						false,
						false,
						null,
						protocolAuthorizationRestrictionViewingPermissionLevel,
						protocolAuthorizationRestrictionModificationPermissionLevel);
			}

			restrictionValueMap.put(fieldDefinition.getFieldIdent(), protocolAuthorizationRestrictionCellValueOTO);
		}

		BCiProtocolAuthorizationCarModelItemOTO protocolAuthorizationCarModelItemOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationCarModelItemOTO(
				new BCcgdProtocolAuthorizationCarModelItemOTO(),
				aProtocolAuthorizationCarModelFlatItemOTO,
				restrictionValueMap);

		return protocolAuthorizationCarModelItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolAuthorizationCarModelGridConfigurationOTO modifyProtocolAuthorizationCarModelGridConfiguration(
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCnProtocolAuthorizationCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = findAndValidateProtocolAuthorization(
				sessionUser,
				aProtocolAuthorizationFilterITO,
				protocolSecurityResolver::resolveProtocolAuthorizationCarModelListViewingPermissionLevel,
				true);

		List<BCiProtocolAuthorizationPromoCodeFieldDefinition> fieldDefinitionList = resolveProtocolAuthorizationPromoCodeFieldDefinitionList(
				protocolAuthorizationEO,
				aProtocolAuthorizationFilterITO.getProtocolLevel(),
				aProtocolAuthorizationFilterITO.getRestrictionType(),
				aProtocolAuthorizationFilterITO.isOnlyActivePromoCodes(),
				aProtocolAuthorizationFilterITO.isUnusedPromoCodesIncluded());

		Map<BCcDataId, List<BCiProtocolAuthorizationPromoCodeFieldDefinition>> promoCodeGroupFieldDefinitionMap = fieldDefinitionList.stream()
				.collect(Collectors.groupingBy(BCiProtocolAuthorizationPromoCodeFieldDefinition::getPromoCodeId));

		List<BCiProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO> promoCodeGroupFieldDefinitionList = new ArrayList<>();

		for (Map.Entry<BCcDataId, List<BCiProtocolAuthorizationPromoCodeFieldDefinition>> entry : promoCodeGroupFieldDefinitionMap.entrySet()) {
			BCcDataId promoCodeId = entry.getKey();
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> promoCodeFieldDefinitionList = entry.getValue();

			BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(promoCodeId, LockMode.NONE);

			List<BCiGridFieldDefinitionOTO> gridFieldDefinitionList = new ArrayList<>();

			for (BCiProtocolAuthorizationPromoCodeFieldDefinition fieldDefinition : promoCodeFieldDefinitionList) {

				BCiGridFieldDefinitionOTO gridFieldDefinitionOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationPromoCodeGridFieldDefinitionOTO(
						new BCcgdGridFieldDefinitionOTO(),
						fieldDefinition);
				gridFieldDefinitionList.add(gridFieldDefinitionOTO);

				BCigdGridConfigFieldOTO gridConfigFieldOTO = protocolAuthorizationTOHelper.fillGridConfigFieldOTO(
						new BCcgdGridConfigFieldOTO(),
						gridFieldDefinitionOTO);
				aGridConfigurationOTO.getFields().add(gridConfigFieldOTO);
			}

			BCiProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO promoCodeGroupFieldDefinitionOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO(
					new BCcgdProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO(),
					promoCodeEO,
					gridFieldDefinitionList);
			promoCodeGroupFieldDefinitionList.add(promoCodeGroupFieldDefinitionOTO);
		}

		promoCodeGroupFieldDefinitionList.sort(Comparator.comparing(BCiProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO::getPromoCode));

		BCiProtocolAuthorizationCarModelGridConfigurationOTO protocolAuthorizationCarModelGridConfigurationOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationCarModelGridConfigurationOTO(
				new BCcgdProtocolAuthorizationCarModelGridConfigurationOTO(),
				aGridConfigurationOTO,
				promoCodeGroupFieldDefinitionList);

		BCnProtocolBehavior protocolBehavior = aProtocolAuthorizationFilterITO.getProtocolBehavior();

		Set<String> excludedFieldSetName = new HashSet<>();
		if (BCnProtocolBehavior.STANDARD.equals(protocolBehavior)) {
			excludedFieldSetName.add(BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_UTILIZATION);
		}
		else if (BCnProtocolBehavior.TENDER.equals(protocolBehavior)) {
			excludedFieldSetName.add(BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE);
			excludedFieldSetName.add(BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME);

		}
		else {
			throw new IllegalStateException("Unsupported protocol behavior [" + protocolBehavior + "]!");
		}

		modifyGridConfiguration(protocolAuthorizationCarModelGridConfigurationOTO, null, excludedFieldSetName, null);

		return protocolAuthorizationCarModelGridConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getProtocolAuthorizationCarModelBrowseExportAsyncProcess(
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = findAndValidateProtocolAuthorization(
				sessionUser,
				aProtocolAuthorizationFilterITO,
				protocolSecurityResolver::resolveProtocolAuthorizationCarModelListExportPermissionLevel,
				true);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolAuthorizationCarModelBrowseExport(
						protocolAuthorizationEO,
						aProtocolAuthorizationFilterITO,
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolAuthorizationCarModelBrowseExport(
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		List<BCiProtocolAuthorizationPromoCodeFieldDefinition> fieldDefinitionList = resolveProtocolAuthorizationPromoCodeFieldDefinitionList(
				aProtocolAuthorizationEO,
				aProtocolAuthorizationFilterITO.getProtocolLevel(),
				aProtocolAuthorizationFilterITO.getRestrictionType(),
				aProtocolAuthorizationFilterITO.isOnlyActivePromoCodes(),
				aProtocolAuthorizationFilterITO.isUnusedPromoCodesIncluded());

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		/* HPTASK simon.kohout 29.04.2022 11:52 we need to export the total row as well (on first position, we will have to modify the filter and its sort order) */
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> protocolDAO.getProtocolAuthorizationCarModelItemList(
						aProtocolAuthorizationEO.getProtocolAuthorizationId(),
						resolveProtocolBaseConditionReferenceDate(aProtocolAuthorizationFilterITO),
						fieldDefinitionList,
						getNonTotalProtocolAuthorizationCarModelTypeList(),
						filter)));

		return exportDocId;
	}

	private List<BCiProtocolAuthorizationPromoCodeFieldDefinition> resolveProtocolAuthorizationPromoCodeFieldDefinitionList(
			BCnProtocolAuthorizationRestrictionType aProtocolAuthorizationRestrictionType,
			List<BCcPromoCodeEO> aPromoCodeList) {

		List<BCnProtocolAuthorizationRestrictionValueType> supportedRestrictionValueTypeList = aProtocolAuthorizationRestrictionType.getSupportedRestrictionValueTypeList();

		List<BCiProtocolAuthorizationPromoCodeFieldDefinition> fieldDefinitionList = new ArrayList<>();

		int i = 0;
		for (BCcPromoCodeEO promoCodeEO : aPromoCodeList) {
			for (BCnProtocolAuthorizationRestrictionValueType restrictionValueType : supportedRestrictionValueTypeList) {

				BCcProtocolAuthorizationPromoCodeFieldDefinition fieldDefinition = new BCcProtocolAuthorizationPromoCodeFieldDefinition(
						"promocode" + (i++),
						promoCodeEO.getPromoCodeId(),
						restrictionValueType);
				fieldDefinitionList.add(fieldDefinition);
			}
		}

		return fieldDefinitionList;
	}

	private List<BCiProtocolAuthorizationPromoCodeFieldDefinition> resolveProtocolAuthorizationPromoCodeFieldDefinitionList(
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			BCnProtocolAuthorizationProtocolLevel aProtocolAuthorizationProtocolLevel,
			BCnProtocolAuthorizationRestrictionType aProtocolAuthorizationRestrictionType,
			boolean aOnlyActivePromoCodes,
			boolean aUnusedPromoCodesIncluded) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCcPromoCodeEO> promoCodeList = protocolDAO.getPromoCodeList(
				aProtocolAuthorizationEO.getMarketMandantId(),
				aUnusedPromoCodesIncluded ? null : aProtocolAuthorizationProtocolLevel.getSupportedProtocolLevelSet(),
				aOnlyActivePromoCodes ? BCnDataLifecycleState.ACTIVE : null);

		return resolveProtocolAuthorizationPromoCodeFieldDefinitionList(aProtocolAuthorizationRestrictionType, promoCodeList);
	}

	private BCcProtocolAuthorizationEO findAndValidateProtocolAuthorization(
			BCiSessionUser aSessionUser,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BiFunction<BCiSessionUser, BCcDataId, BCnPermissionLevel> aPermissionLevelSupplier,
			boolean aProtocolAuthorizationRequired) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolDAO.findProtocolAuthorization(
				aProtocolAuthorizationFilterITO.getMarketId(),
				aProtocolAuthorizationFilterITO.getMandantId(),
				aProtocolAuthorizationFilterITO.getProtocolAuthorizationType(),
				aProtocolAuthorizationFilterITO.getProtocolAuthorizationLevel(),
				aProtocolAuthorizationFilterITO.getProtocolBehavior());

		BCnPermissionLevel permissionLevel = aPermissionLevelSupplier.apply(
				aSessionUser,
				protocolAuthorizationEO == null ? null : protocolAuthorizationEO.getProtocolAuthorizationId());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to access the protocol authorization!");
		}

		BCcMarketMandantEO marketMandantEO;
		if (protocolAuthorizationEO == null) {
			if (aProtocolAuthorizationRequired) {
				throw new IllegalStateException("The protocol authorization doesn't exist but it's required!");
			}
			marketMandantEO = systemDAO.getMarketMandant(
					aProtocolAuthorizationFilterITO.getMarketId(),
					aProtocolAuthorizationFilterITO.getMandantId());

			BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolAuthorizationSecurityCondition(
					aSessionUser,
					false);
			validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);
		}
		else {
			marketMandantEO = protocolAuthorizationEO.getMarketMandant();
		}

		validateProtocolAuthorizationRestrictionType(marketMandantEO, aProtocolAuthorizationFilterITO.getRestrictionType());

		if (!BCnProtocolAuthorizationProtocolLevel.ALL.equals(aProtocolAuthorizationFilterITO.getProtocolLevel())
				&& aProtocolAuthorizationFilterITO.isUnusedPromoCodesIncluded()) {
			throw new IllegalArgumentException(
					"Unused promo codes can be included only in the protocol level is [" + BCnProtocolAuthorizationProtocolLevel.ALL + "]!");
		}

		return protocolAuthorizationEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolAuthorizationRestrictionSearchResultOTO findProtocolAuthorizationRestriction(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCiDataFilterITO<?> aFilter) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = protocolDAO.getProtocolAuthorizationRestriction(
				aProtocolAuthorizationRestrictionId,
				LockMode.NONE);
		BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = protocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = findAndValidateProtocolAuthorization(
				getSessionUser(),
				aProtocolAuthorizationFilterITO,
				(aSessionUser, aDataId) -> BCnPermissionLevel.ENABLED,
				true);

		if (!BCsObjectUtils.objectsEqual(protocolAuthorizationEO, protocolAuthorizationCarModelEO.getProtocolAuthorization())) {
			throw new IllegalArgumentException(
					"Invalid filter and the protocol authorization discount [" + aProtocolAuthorizationRestrictionId + " ]!");
		}

		List<BCiProtocolAuthorizationPromoCodeFieldDefinition> fieldDefinitionList = resolveProtocolAuthorizationPromoCodeFieldDefinitionList(
				protocolAuthorizationEO,
				aProtocolAuthorizationFilterITO.getProtocolLevel(),
				aProtocolAuthorizationFilterITO.getRestrictionType(),
				aProtocolAuthorizationFilterITO.isOnlyActivePromoCodes(),
				aProtocolAuthorizationFilterITO.isUnusedPromoCodesIncluded());

		BCiProtocolAuthorizationPromoCodeFieldDefinition protocolAuthorizationPromoCodeFieldDefinition = fieldDefinitionList.stream().filter(
				e -> BCsObjectUtils.objectsEqual(
						e.getPromoCodeId(),
						protocolAuthorizationRestrictionEO.getPromoCode().getPromoCodeId())).findFirst().orElseThrow(() -> new IllegalArgumentException(
				"Invalid filter. The required discount is not part of the requested columns"));

		BCiRecordPositionInResultSetOTO protocolAuthorizationRestrictionPositionByFilter = protocolDAO.getProtocolAuthorizationCarModelPositionByFilter(
				protocolAuthorizationEO.getProtocolAuthorizationId(),
				protocolAuthorizationCarModelEO.getProtocolAuthorizationCarModelId(),
				resolveProtocolBaseConditionReferenceDate(aProtocolAuthorizationFilterITO),
				fieldDefinitionList,
				getNonTotalProtocolAuthorizationCarModelTypeList(),
				aFilter);

		BCiProtocolAuthorizationRestrictionSearchResultOTO protocolAuthorizationRestrictionSearchResultOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionSearchResultOTO(
				new BCcgdProtocolAuthorizationRestrictionSearchResultOTO(),
				aProtocolAuthorizationRestrictionId,
				protocolAuthorizationPromoCodeFieldDefinition,
				protocolAuthorizationRestrictionPositionByFilter);

		return protocolAuthorizationRestrictionSearchResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_AUTHORIZATION_RESTRICTION, paramName = PROTOCOL_AUTHORIZATION_RESTRICTION_ID_PARAM_NAME)
	public BCiProtocolAuthorizationRestrictionDetailOTO getProtocolAuthorizationRestrictionDetail(BCcDataId aProtocolAuthorizationRestrictionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolAuthorizationRestrictionDataId protocolAuthorizationRestrictionDataId = protocolCoreService.decodeProtocolAuthorizationRestrictionDataId(
				aProtocolAuthorizationRestrictionId);

		BCnPermissionLevel carModelCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationRestrictionCarModelCodeFieldPermissionLevel(
				sessionUser,
				aProtocolAuthorizationRestrictionId);
		BCnPermissionLevel carModelNameFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationRestrictionCarModelNameFieldPermissionLevel(
				sessionUser,
				aProtocolAuthorizationRestrictionId);
		BCnPermissionLevel carLineNameFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationRestrictionCarLineNameFieldPermissionLevel(
				sessionUser,
				aProtocolAuthorizationRestrictionId);
		BCnPermissionLevel carUtilizationFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationRestrictionCarUtilizationFieldPermissionLevel(
				sessionUser,
				aProtocolAuthorizationRestrictionId);
		BCnPermissionLevel protocolAuthorizationRestrictionModificationPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationRestrictionModificationPermissionLevel(
				sessionUser,
				aProtocolAuthorizationRestrictionId);
		BCnPermissionLevel protocolAuthorizationRestrictionHistoryListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationRestrictionHistoryListViewingPermissionLevel(
				sessionUser,
				aProtocolAuthorizationRestrictionId);

		BCiProtocolAuthorizationRestrictionDetailOTO protocolAuthorizationRestrictionDetailOTO;

		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO;
		if (protocolAuthorizationRestrictionDataId.isCompositeId()) {
			protocolAuthorizationRestrictionEO = protocolDAO.findProtocolAuthorizationRestriction(
					protocolAuthorizationRestrictionDataId.getProtocolAuthorizationCarModelId(),
					protocolAuthorizationRestrictionDataId.getPromoCodeId(),
					protocolAuthorizationRestrictionDataId.getRestrictionValueType());
		}
		else {
			protocolAuthorizationRestrictionEO = protocolDAO.getProtocolAuthorizationRestriction(
					aProtocolAuthorizationRestrictionId,
					LockMode.NONE);
		}

		if (protocolAuthorizationRestrictionEO == null) {
			BCcDataId protocolAuthorizationCarModelId = protocolAuthorizationRestrictionDataId.getProtocolAuthorizationCarModelId();
			BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = protocolDAO.getProtocolAuthorizationCarModel(
					protocolAuthorizationCarModelId,
					LockMode.NONE);
			BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolAuthorizationCarModelEO.getProtocolAuthorization();
			BCcMarketMandantEO marketMandantEO = protocolAuthorizationEO.getMarketMandant();

			BCcDataId promoCodeId = protocolAuthorizationRestrictionDataId.getPromoCodeId();
			BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(promoCodeId, LockMode.NONE);
			BCnProtocolAuthorizationRestrictionValueType restrictionValueType = protocolAuthorizationRestrictionDataId.getRestrictionValueType();
			BCnProtocolAuthorizationType protocolAuthorizationType = protocolAuthorizationEO.getProtocolAuthorizationType();

			BCsFacadeValidationUtils.validateMarketMandantContext(marketMandantEO, promoCodeEO);
			validateProtocolAuthorizationRestrictionType(marketMandantEO, restrictionValueType);

			BigDecimal minimalRestrictionValue = protocolAuthorizationTOResolver.resolveMinimalRestrictionValue(
					protocolAuthorizationType,
					restrictionValueType);
			BigDecimal maximalRestrictionValue = protocolAuthorizationTOResolver.resolveMaximalRestrictionValue(
					protocolAuthorizationType,
					restrictionValueType);

			protocolAuthorizationRestrictionDetailOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionDetailOTO(
					new BCcgdProtocolAuthorizationRestrictionDetailOTO(),
					aProtocolAuthorizationRestrictionId,
					protocolAuthorizationCarModelEO,
					promoCodeEO,
					restrictionValueType,
					null,
					DEFAULT_CHANGE_TIMESTAMP,
					carModelTOResolver::resolveExternalCarLine,
					minimalRestrictionValue,
					maximalRestrictionValue,
					Collections.emptyList(),
					carModelCodeFieldPermissionLevel,
					carModelNameFieldPermissionLevel,
					carLineNameFieldPermissionLevel,
					carUtilizationFieldPermissionLevel,
					protocolAuthorizationRestrictionModificationPermissionLevel,
					protocolAuthorizationRestrictionHistoryListViewingPermissionLevel);
		}
		else {
			BCnProtocolAuthorizationType protocolAuthorizationType = protocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel().getProtocolAuthorization().getProtocolAuthorizationType();

			BigDecimal minimalRestrictionValue = protocolAuthorizationTOResolver.resolveMinimalRestrictionValue(
					protocolAuthorizationType,
					protocolAuthorizationRestrictionEO.getRestrictionValueType());
			BigDecimal maximalRestrictionValue = protocolAuthorizationTOResolver.resolveMaximalRestrictionValue(
					protocolAuthorizationType,
					protocolAuthorizationRestrictionEO.getRestrictionValueType());

			List<BCcDataId> protocolAuthorizationRestrictionConflictIdList = protocolCoreService.getProtocolAuthorizationRestrictionConflictIdList(
					protocolAuthorizationRestrictionEO.getProtocolAuthorizationRestrictionId(),
					false);

			List<BCiProtocolAuthorizationRestrictionConflictOTO> protocolAuthorizationRestrictionConflictList =
					resolveProtocolAuthorizationRestrictionConflicts(protocolAuthorizationRestrictionConflictIdList);

			protocolAuthorizationRestrictionDetailOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionDetailOTO(
					new BCcgdProtocolAuthorizationRestrictionDetailOTO(),
					protocolAuthorizationRestrictionEO,
					carModelTOResolver::resolveExternalCarLine,
					minimalRestrictionValue,
					maximalRestrictionValue,
					protocolAuthorizationRestrictionConflictList,
					carModelCodeFieldPermissionLevel,
					carModelNameFieldPermissionLevel,
					carLineNameFieldPermissionLevel,
					carUtilizationFieldPermissionLevel,
					protocolAuthorizationRestrictionModificationPermissionLevel,
					protocolAuthorizationRestrictionHistoryListViewingPermissionLevel);
		}

		return protocolAuthorizationRestrictionDetailOTO;
	}

	private List<BCiProtocolAuthorizationRestrictionConflictOTO> resolveProtocolAuthorizationRestrictionConflicts(List<BCcDataId> aProtocolAuthorizationRestrictionConflictIdList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCiProtocolAuthorizationRestrictionConflictOTO> protocolAuthorizationRestrictionConflictList = aProtocolAuthorizationRestrictionConflictIdList.stream()
				.map(e -> protocolDAO.getProtocolAuthorizationRestriction(e, LockMode.NONE))
				.map(e -> protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionConflict(
						new BCcgdProtocolAuthorizationRestrictionConflictOTO(),
						e))
				.sorted(Comparator.comparing(BCiProtocolAuthorizationRestrictionConflictOTO::getProtocolAuthorizationLevel))
				.collect(Collectors.toList());

		return protocolAuthorizationRestrictionConflictList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_AUTHORIZATION_RESTRICTION, paramName = "aChangedProtocolAuthorizationRestrictionITO.getProtocolAuthorizationRestrictionId()")
	public BCiProtocolAuthorizationRestrictionModificationResultOTO modifyProtocolAuthorizationRestriction(
			BCiChangedProtocolAuthorizationRestrictionITO aChangedProtocolAuthorizationRestrictionITO,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			boolean aForceUpdate) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolAuthorizationRestrictionDataId protocolAuthorizationRestrictionDataId = protocolCoreService.decodeProtocolAuthorizationRestrictionDataId(
				aChangedProtocolAuthorizationRestrictionITO.getProtocolAuthorizationRestrictionId());

		BCcProtocolAuthorizationEO filterProtocolAuthorizationEO = findAndValidateProtocolAuthorization(
				sessionUser,
				aProtocolAuthorizationFilterITO,
				(aSessionUser, aProtocolAuthorizationId) -> BCnPermissionLevel.ENABLED,
				true);

		boolean changed = false;
		BCcDataId protocolAuthorizationRestrictionId;
		if (protocolAuthorizationRestrictionDataId.isCompositeId()) {
			BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = protocolDAO.findProtocolAuthorizationRestriction(
					protocolAuthorizationRestrictionDataId.getProtocolAuthorizationCarModelId(),
					protocolAuthorizationRestrictionDataId.getPromoCodeId(),
					protocolAuthorizationRestrictionDataId.getRestrictionValueType());
			protocolAuthorizationRestrictionId =
					protocolAuthorizationRestrictionEO == null ? null : protocolAuthorizationRestrictionEO.getProtocolAuthorizationRestrictionId();
		}
		else {
			protocolAuthorizationRestrictionId = protocolAuthorizationRestrictionDataId.getProtocolAuthorizationRestrictionId();
		}

		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO;
		boolean protocolAuthorizationRestrictionCreated;
		if (protocolAuthorizationRestrictionId != null) {
			protocolAuthorizationRestrictionEO = protocolDAO.getProtocolAuthorizationRestriction(
					protocolAuthorizationRestrictionId,
					LockMode.PESSIMISTIC_WRITE);

			protocolAuthorizationRestrictionEO.setChangeTimestamp(aChangedProtocolAuthorizationRestrictionITO.getChangeTimestamp());
			protocolAuthorizationRestrictionCreated = false;
		}
		else {
			protocolAuthorizationRestrictionEO = createProtocolAuthorizationRestriction(
					protocolAuthorizationRestrictionDataId,
					aChangedProtocolAuthorizationRestrictionITO);
			protocolAuthorizationRestrictionCreated = true;
			changed = true;
		}

		BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = protocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel();
		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolAuthorizationCarModelEO.getProtocolAuthorization();

		if (!BCsObjectUtils.objectsEqual(filterProtocolAuthorizationEO, protocolAuthorizationEO)) {
			throw new IllegalArgumentException("Invalid filter and the protocol authorization restriction ["
					+ aChangedProtocolAuthorizationRestrictionITO.getProtocolAuthorizationRestrictionId() + " ]!");
		}

		validateRestrictionValue(
				protocolAuthorizationEO.getProtocolAuthorizationType(),
				aChangedProtocolAuthorizationRestrictionITO.getRestrictionValue(),
				protocolAuthorizationRestrictionEO.getRestrictionValueType());

		BigDecimal originalRestrictionValue = protocolAuthorizationRestrictionEO.getRestrictionValue();
		changed = updateValue(
				aChangedProtocolAuthorizationRestrictionITO.getRestrictionValue(),
				originalRestrictionValue,
				protocolAuthorizationRestrictionEO::setRestrictionValue,
				changed);

		boolean success = true;
		List<BCcDataId> protocolAuthorizationRestrictionConflictIdList = new ArrayList<>();
		if (changed) {

			if (!aForceUpdate) {
				protocolAuthorizationRestrictionConflictIdList = protocolCoreService.getProtocolAuthorizationRestrictionConflictIdList(
						protocolAuthorizationRestrictionEO.getProtocolAuthorizationRestrictionId(),
						false);

				if (!protocolAuthorizationRestrictionConflictIdList.isEmpty()) {
					success = false;
					if (protocolAuthorizationRestrictionCreated) {
						protocolDAO.deleteProtocolAuthorizationRestriction(protocolAuthorizationRestrictionEO);
					}
					else {
						protocolAuthorizationRestrictionEO.setRestrictionValue(originalRestrictionValue);
					}
				}
			}

			if (success) {
				protocolAuthorizationRestrictionEO.setImportError(false);

				updateProtocolAuthorizationData(sessionUser, protocolAuthorizationEO);
				protocolCoreService.updateProtocolAuthorizationRestrictionConflicts(protocolAuthorizationRestrictionEO.getProtocolAuthorizationRestrictionId());
				protocolCoreService.generateProtocolAuthorizationRestrictionHistory(
						sessionUser,
						protocolAuthorizationRestrictionEO.getProtocolAuthorizationRestrictionId());
			}

			protocolDAO.flush();
		}

		BCiProtocolAuthorizationDataOTO protocolAuthorizationDataOTO = createProtocolAuthorizationDataOTO(
				sessionUser,
				protocolAuthorizationEO,
				aProtocolAuthorizationFilterITO);

		List<BCiProtocolAuthorizationPromoCodeFieldDefinition> fieldDefinitionList = resolveProtocolAuthorizationPromoCodeFieldDefinitionList(
				protocolAuthorizationEO,
				aProtocolAuthorizationFilterITO.getProtocolLevel(),
				aProtocolAuthorizationFilterITO.getRestrictionType(),
				aProtocolAuthorizationFilterITO.isOnlyActivePromoCodes(),
				aProtocolAuthorizationFilterITO.isUnusedPromoCodesIncluded());

		BCiProtocolAuthorizationCarModelFlatItemOTO protocolAuthorizationCarModelFlatItemOTO = protocolDAO.getProtocolAuthorizationCarModelItem(
				protocolAuthorizationCarModelEO.getProtocolAuthorizationCarModelId(),
				fieldDefinitionList,
				null);

		BCiProtocolAuthorizationCarModelItemOTO protocolAuthorizationCarModelItemOTO = convertProtocolAuthorizationCarModelItem(
				sessionUser,
				protocolAuthorizationCarModelFlatItemOTO,
				fieldDefinitionList);

		List<BCiProtocolAuthorizationRestrictionConflictOTO> protocolAuthorizationRestrictionConflictList =
				resolveProtocolAuthorizationRestrictionConflicts(protocolAuthorizationRestrictionConflictIdList);

		BCiProtocolAuthorizationRestrictionModificationResultOTO protocolAuthorizationRestrictionModificationResultOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionModificationResultOTO(
				new BCcgdProtocolAuthorizationRestrictionModificationResultOTO(),
				success,
				protocolAuthorizationRestrictionConflictList,
				protocolAuthorizationDataOTO,
				protocolAuthorizationCarModelItemOTO,
				protocolAuthorizationRestrictionCreated ? DEFAULT_CHANGE_TIMESTAMP : protocolAuthorizationRestrictionEO.getChangeTimestamp());

		return protocolAuthorizationRestrictionModificationResultOTO;
	}

	private void validateRestrictionValue(
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BigDecimal aValue,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {

		if (aValue == null) {
			return;
		}

		BigDecimal minimalRestrictionValue = protocolAuthorizationTOResolver.resolveMinimalRestrictionValue(
				aProtocolAuthorizationType,
				aRestrictionValueType);
		if (minimalRestrictionValue != null && aValue.compareTo(minimalRestrictionValue) < 0) {
			throw new IllegalArgumentException(
					"The restriction value [" + aValue + "] is lesser than minimal value [" + minimalRestrictionValue + "]!");
		}

		BigDecimal maximalRestrictionValue = protocolAuthorizationTOResolver.resolveMaximalRestrictionValue(
				aProtocolAuthorizationType,
				aRestrictionValueType);
		if (maximalRestrictionValue != null && aValue.compareTo(maximalRestrictionValue) > 0) {
			throw new IllegalArgumentException(
					"The restriction value [" + aValue + "] is greater than maximal value [" + maximalRestrictionValue + "]!");
		}
	}

	private BCcProtocolAuthorizationRestrictionEO createProtocolAuthorizationRestriction(
			BCiProtocolAuthorizationRestrictionDataId aProtocolAuthorizationRestrictionDataId,
			BCiChangedProtocolAuthorizationRestrictionITO aChangedProtocolAuthorizationRestrictionITO) {

		if (!BCsObjectUtils.objectsEqual(DEFAULT_CHANGE_TIMESTAMP, aChangedProtocolAuthorizationRestrictionITO.getChangeTimestamp())) {
			throw new IllegalArgumentException("Invalid change timestamp for the new protocol authorization restriction!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataId protocolAuthorizationCarModelId = aProtocolAuthorizationRestrictionDataId.getProtocolAuthorizationCarModelId();
		BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = protocolDAO.getProtocolAuthorizationCarModel(
				protocolAuthorizationCarModelId,
				LockMode.NONE);

		BCcDataId promoCodeId = aProtocolAuthorizationRestrictionDataId.getPromoCodeId();
		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(promoCodeId, LockMode.NONE);
		BCnProtocolAuthorizationRestrictionValueType restrictionValueType = aProtocolAuthorizationRestrictionDataId.getRestrictionValueType();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolAuthorizationCarModelEO.getProtocolAuthorization();
		BCcMarketMandantEO marketMandantEO = protocolAuthorizationEO.getMarketMandant();

		BCsFacadeValidationUtils.validateMarketMandantContext(marketMandantEO, promoCodeEO);
		validateProtocolAuthorizationRestrictionType(marketMandantEO, restrictionValueType);

		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = new BCcProtocolAuthorizationRestrictionEO();
		protocolAuthorizationRestrictionEO.setProtocolAuthorizationCarModel(protocolAuthorizationCarModelEO);
		protocolAuthorizationRestrictionEO.setPromoCode(promoCodeEO);
		protocolAuthorizationRestrictionEO.setRestrictionValueType(restrictionValueType);
		protocolAuthorizationRestrictionEO.setRestrictionValue(aChangedProtocolAuthorizationRestrictionITO.getRestrictionValue());
		protocolAuthorizationRestrictionEO.setConflict(false);
		protocolAuthorizationRestrictionEO.setImportError(false);

		protocolAuthorizationRestrictionEO = protocolDAO.insertProtocolAuthorizationRestriction(protocolAuthorizationRestrictionEO);

		return protocolAuthorizationRestrictionEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_LIST, paramName = PROTOCOL_AUTHORIZATION_RESTRICTION_ID_PARAM_NAME)
	public BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO getProtocolAuthorizationRestrictionHistoryBrowseView(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolAuthorizationRestrictionDataId protocolAuthorizationRestrictionDataId = protocolCoreService.decodeProtocolAuthorizationRestrictionDataId(
				aProtocolAuthorizationRestrictionId);

		List<BCiProtocolAuthorizationRestrictionHistoryItemOTO> protocolAuthorizationRestrictionHistoryList;
		Long protocolAuthorizationRestrictionHistoryCount;
		if (protocolAuthorizationRestrictionDataId.isCompositeId()) {
			protocolAuthorizationRestrictionHistoryList = Collections.emptyList();
			protocolAuthorizationRestrictionHistoryCount = 0L;
		}
		else {
			protocolAuthorizationRestrictionHistoryList = protocolDAO.getProtocolAuthorizationRestrictionHistoryItemList(
					aProtocolAuthorizationRestrictionId,
					aDataFilter);
			protocolAuthorizationRestrictionHistoryCount = protocolDAO.getProtocolAuthorizationRestrictionHistoryItemCount(
					aProtocolAuthorizationRestrictionId,
					aDataFilter);
		}

		BCnPermissionLevel protocolAuthorizationRestrictionHistoryListExportPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationRestrictionHistoryListExportPermissionLevel(
				sessionUser,
				aProtocolAuthorizationRestrictionId);

		BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO protocolAuthorizationRestrictionHistoryBrowseViewOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionHistoryBrowseViewOTO(
				new BCcgdProtocolAuthorizationRestrictionHistoryBrowseViewOTO(),
				protocolAuthorizationRestrictionHistoryList,
				protocolAuthorizationRestrictionHistoryCount,
				protocolAuthorizationRestrictionHistoryListExportPermissionLevel);

		return protocolAuthorizationRestrictionHistoryBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_LIST, paramName = PROTOCOL_AUTHORIZATION_RESTRICTION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolAuthorizationRestrictionHistoryGridConfiguration(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCnProtocolAuthorizationRestrictionHistoryGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		modifyGridConfiguration(aGridConfigurationOTO, null, null, null);

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_LIST, paramName = PROTOCOL_AUTHORIZATION_RESTRICTION_ID_PARAM_NAME)
	public String getProtocolAuthorizationRestrictionHistoryBrowseExportAsyncProcess(
			BCcDataId aProtocolAuthorizationRestrictionId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolAuthorizationRestrictionHistoryBrowseExport(
						aProtocolAuthorizationRestrictionId,
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolAuthorizationRestrictionHistoryBrowseExport(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolAuthorizationRestrictionDataId protocolAuthorizationRestrictionDataId = protocolCoreService.decodeProtocolAuthorizationRestrictionDataId(
				aProtocolAuthorizationRestrictionId);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> protocolAuthorizationRestrictionDataId.isCompositeId()
						? Collections.emptyList()
						: protocolDAO.getProtocolAuthorizationRestrictionHistoryItemList(
								protocolAuthorizationRestrictionDataId.getProtocolAuthorizationRestrictionId(),
								filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_AUTHORIZATION_INCONSISTENCY_LIST)
	public BCiProtocolAuthorizationInconsistencyBrowseViewOTO getProtocolAuthorizationInconsistencyBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition protocolAuthorizationSecurityCondition = protocolSecurityResolver.resolveProtocolAuthorizationSecurityCondition(
				sessionUser,
				false);

		List<BCiProtocolAuthorizationInconsistencyItemOTO> protocolAuthorizationInconsistencyItemList = protocolDAO.getProtocolAuthorizationInconsistencyItemList(
				protocolAuthorizationSecurityCondition.getMarketMandantCondition(),
				aDataFilter);
		Long protocolAuthorizationInconsistencyItemCount = protocolDAO.getProtocolAuthorizationInconsistencyItemCount(
				protocolAuthorizationSecurityCondition.getMarketMandantCondition(),
				aDataFilter);

		BCnPermissionLevel protocolAuthorizationInconsistencyExportListPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationInconsistencyListExportPermissionLevel(
				sessionUser);

		BCiProtocolAuthorizationInconsistencyBrowseViewOTO protocolAuthorizationInconsistencyBrowseViewOTO = protocolAuthorizationTOHelper.fillProtocolAuthorizationInconsistencyBrowseViewOTO(
				new BCcgdProtocolAuthorizationInconsistencyBrowseViewOTO(),
				protocolAuthorizationInconsistencyItemList,
				protocolAuthorizationInconsistencyItemCount,
				protocolAuthorizationInconsistencyExportListPermissionLevel);

		return protocolAuthorizationInconsistencyBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_AUTHORIZATION_INCONSISTENCY_LIST)
	public BCiGridConfigurationOTO modifyProtocolAuthorizationInconsistencyGridConfiguration(
			BCcDataId aProtocolAuthorizationId,
			BCnProtocolAuthorizationInconsistencyGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		if (aProtocolAuthorizationId != null) {
			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

			BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolDAO.getProtocolAuthorization(aProtocolAuthorizationId, LockMode.NONE);

			BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

			BCcFilterBinaryCondition<BCnProtocolAuthorizationLevel> protocolAuthorizationLevelCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROTOCOL_AUTHORIZATION_LEVEL,
					BCnComparisonOperator.EQUALS,
					protocolAuthorizationEO.getProtocolAuthorizationLevel());
			logicalNode.getChildList().add(protocolAuthorizationLevelCondition);

			BCcFilterBinaryCondition<String> marketCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.MARKET_NAME,
					BCnComparisonOperator.EQUALS,
					protocolAuthorizationEO.getMarket().getMarketName());
			logicalNode.getChildList().add(marketCondition);

			BCcFilterBinaryCondition<BCnMandant> mandantCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.MANDANT,
					BCnComparisonOperator.EQUALS,
					protocolAuthorizationEO.getMandant().getMandant());
			logicalNode.getChildList().add(mandantCondition);
		}

		Set<String> fields = new HashSet<>();

		appendHiddenMarketAndMandantGridFields(
				sessionUser,
				fields,
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.MANDANT);

		modifyGridConfiguration(aGridConfiguration, null, null, fields);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_AUTHORIZATION_INCONSISTENCY_LIST)
	public String getProtocolAuthorizationInconsistencyBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolAuthorizationInconsistencyBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolAuthorizationInconsistencyBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition securityCondition = protocolSecurityResolver.resolveProtocolAuthorizationSecurityCondition(
				getSessionUser(),
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> protocolDAO.getProtocolAuthorizationInconsistencyItemList(
						securityCondition.getMarketMandantCondition(),
						filter));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolAuthorizationSecurityCondition(
				getSessionUser(),
				true);
		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId) {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolAuthorizationSecurityCondition(
				getSessionUser(),
				true);

		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnProtocolAuthorizationLevel> getAvailableProtocolAuthorizationLevelList() {
		return List.of(
				BCnProtocolAuthorizationLevel.ZONE_MANAGER,
				BCnProtocolAuthorizationLevel.KEY_ACCOUNT_MANAGER,
				BCnProtocolAuthorizationLevel.HEAD_OF_ZONE_MANAGER,
				BCnProtocolAuthorizationLevel.HEAD_OF_KEY_ACCOUNT_MANAGER,
				BCnProtocolAuthorizationLevel.BACK_OFFICE,
				BCnProtocolAuthorizationLevel.SUPERVISOR);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	/* HPTASK marketa.jarkovska 4/13/2022 2:41 PM rename? getAvailableRestrictionTypeList*/
	public List<BCnProtocolAuthorizationRestrictionType> getAvailableDiscountTypeList(BCcDataId aMarketId, BCcDataId aMandantId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolAuthorizationSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		List<BCnProtocolAuthorizationRestrictionType> protocolAuthorizationRestrictionTypeList = resolveAvailableRestrictionTypeList(
				marketMandantEO);
		return protocolAuthorizationRestrictionTypeList;
	}

	private List<BCnProtocolAuthorizationRestrictionType> resolveAvailableRestrictionTypeList(BCcMarketMandantEO aMarketMandantEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aMarketMandantEO.getMarketMandantId());

		List<BCnProtocolAuthorizationRestrictionType> protocolAuthorizationRestrictionTypeList = new ArrayList<>();

		if (systemConfigurationEO.isDiscountAmountSupported()) {
			protocolAuthorizationRestrictionTypeList.add(BCnProtocolAuthorizationRestrictionType.ALL);
			protocolAuthorizationRestrictionTypeList.add(BCnProtocolAuthorizationRestrictionType.AMOUNT);
		}

		protocolAuthorizationRestrictionTypeList.add(BCnProtocolAuthorizationRestrictionType.PERCENTAGE);

		return protocolAuthorizationRestrictionTypeList;
	}

	private void validateProtocolAuthorizationRestrictionType(
			BCcMarketMandantEO aMarketMandantEO,
			BCnProtocolAuthorizationRestrictionType aProtocolAuthorizationRestrictionType) {
		List<BCnProtocolAuthorizationRestrictionType> availableProtocolAuthorizationRestrictionTypeList = resolveAvailableRestrictionTypeList(
				aMarketMandantEO);
		if (!availableProtocolAuthorizationRestrictionTypeList.contains(aProtocolAuthorizationRestrictionType)) {
			throw new IllegalArgumentException(
					"The restriction type [" + aProtocolAuthorizationRestrictionType + "] is not supported for the market mandant ["
							+ aMarketMandantEO.getMarketMandantId() + "]!");
		}
	}

	private void validateProtocolAuthorizationRestrictionType(
			BCcMarketMandantEO aMarketMandantEO,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {
		List<BCnProtocolAuthorizationRestrictionType> availableProtocolAuthorizationRestrictionTypeList = resolveAvailableRestrictionTypeList(
				aMarketMandantEO);

		boolean valid = availableProtocolAuthorizationRestrictionTypeList.stream()
				.anyMatch(e -> e.getSupportedRestrictionValueTypeList().contains(aRestrictionValueType));

		if (!valid) {
			throw new IllegalArgumentException(
					"The restriction value type [" + aRestrictionValueType + "] is not supported for the market mandant ["
							+ aMarketMandantEO.getMarketMandantId() + "]!");
		}
	}

//	private void validateProtocolBaseConditionFilter(
//			BCnProtocolBehavior aProtocolBehavior,
//			boolean aIsProtocolBaseConditionActive,
//			Date aProtocolBaseConditionReferenceDate) {
//
//		if (!aIsProtocolBaseConditionActive) {
//			if (aProtocolBaseConditionReferenceDate != null) {
//				throw new IllegalArgumentException("Reference date must be null!");
//			}
//			return;
//		}
//
//		BCnPermissionLevel protocolBaseConditionReferenceDateFieldPermissionLevel = resolveProtocolBaseConditionReferenceDateFieldPermissionLevel(
//				aProtocolBehavior);
//		if (!BCnPermissionLevel.ENABLED.equals(protocolBaseConditionReferenceDateFieldPermissionLevel)) {
//			throw new IllegalArgumentException("Base condition filter is not supported!!");
//		}
//
//		if (aProtocolBaseConditionReferenceDate == null) {
//			throw new IllegalArgumentException("Reference date is madnantory!");
//		}
//
//	}

	private void updateProtocolAuthorizationData(BCiSessionUser aSessionUser, BCcProtocolAuthorizationEO aProtocolAuthorizationEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		aProtocolAuthorizationEO.setChangedBy(userEO);
		aProtocolAuthorizationEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolAuthorizationSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				protocolSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolAuthorizationSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				protocolSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}

	private static final class BCcProtocolAuthorizationPromoCodeFieldDefinition implements BCiProtocolAuthorizationPromoCodeFieldDefinition {

		private final String fieldIdent;
		private final BCcDataId promoCodeId;
		private final BCnProtocolAuthorizationRestrictionValueType restrictionValueType;

		private BCcProtocolAuthorizationPromoCodeFieldDefinition(
				String aFieldIdent,
				BCcDataId aPromoCodeId,
				BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {
			fieldIdent = aFieldIdent;
			promoCodeId = aPromoCodeId;
			restrictionValueType = aRestrictionValueType;
		}

		@Override
		public String getFieldIdent() {
			return fieldIdent;
		}

		@Override
		public BCcDataId getPromoCodeId() {
			return promoCodeId;
		}

		@Override
		public BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType() {
			return restrictionValueType;
		}

	}

}
