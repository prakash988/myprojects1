package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionCarModelVersionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionOptionGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionOptionItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBaseConditionTemplateReportService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.psafs.bl.facade.admin.BCcCarModelTOHelper;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCcProtocolBaseConditionStateResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCcProtocolBaseConditionTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCiProtocolBaseConditionTOResolver;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.common.BCcgdProtocolBehaviorInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.common.BCiProtocolBehaviorInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionOptionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionOptionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiChangedProtocolBaseConditionBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiNewProtocolBaseConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCnProtocolBaseConditionSplitType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdProtocolBaseConditionHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiProtocolBaseConditionHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCcbEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionTcoEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionFacade}
 * </p>
 * <p>
 * Description: protocol base condition facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/16/2020 1:41 PM
 */
@Service
public class BCcProtocolBaseConditionFacade extends BCcCommonFacade implements BCiProtocolBaseConditionFacade {

	private static final String PROTOCOL_BASE_CONDITION_ID_PARAM_NAME = "aProtocolBaseConditionId";
	private static final String PROTOCOL_BASE_CONDITION_OPTION_ID_PARAM_NAME = "aProtocolBaseConditionOptionId";

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCcProtocolBaseConditionTOHelper protocolBaseConditionTOHelper;

	@Autowired
	private BCiProtocolBaseConditionTOResolver protocolBaseConditionTOResolver;

	@Autowired
	private BCcProtocolBaseConditionStateResolver protocolBaseConditionStateResolver;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCcCarModelTOHelper carModelTOHelper;

	@Autowired
	private BCiCarModelTOResolver carModelTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiProtocolBaseConditionTemplateReportService protocolBaseConditionTemplateReportService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_CONDITION_LIST)
	public BCiProtocolBaseConditionBrowseViewOTO getProtocolBaseConditionBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition protocolBaseConditionSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				sessionUser,
				false);

		List<BCiProtocolBaseConditionItemOTO> protocolBaseConditionItemList = protocolDAO.getProtocolBaseConditionItemList(
				protocolBaseConditionSecurityCondition.getMarketMandantCondition(),
				aDataFilter);
		Long protocolBaseConditionItemCount = protocolDAO.getProtocolBaseConditionItemCount(
				protocolBaseConditionSecurityCondition.getMarketMandantCondition(),
				aDataFilter);

		BCnPermissionLevel protocolBaseConditionCreationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel protocolBaseConditionListExportPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionListExportPermissionLevel(
				sessionUser);

		BCiProtocolBaseConditionBrowseViewOTO protocolBaseConditionBrowseViewOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionBrowseViewOTO(
				new BCcgdProtocolBaseConditionBrowseViewOTO(),
				protocolBaseConditionItemList,
				protocolBaseConditionItemCount,
				protocolBaseConditionCreationPermissionLevel,
				protocolBaseConditionListExportPermissionLevel);

		return protocolBaseConditionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_CONDITION_LIST)
	public BCiGridConfigurationOTO modifyProtocolBaseConditionGridConfiguration(
			BCnProtocolBaseConditionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();
		modifyGridConfiguration(
				aGridConfiguration,
				null,
				createProtocolBaseConditionExcludedGridFieldNameSet(sessionUser),
				createProtocolBaseConditionHiddenGridFieldNameSet(sessionUser));

		return aGridConfiguration;
	}

	private Set<String> createProtocolBaseConditionHiddenGridFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> fields = Stream.of(
						BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CREATED_AT,
						BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CREATED_BY_USER_NAME,
						BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CHANGED_AT,
						BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CHANGED_BY_USER_NAME)
				.collect(Collectors.toSet());

		appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				fields,
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.MANDANT);

		return fields;
	}

	private Set<String> createProtocolBaseConditionExcludedGridFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> fields = new HashSet<>();

		BCnPermissionLevel protocolBaseConditionScoringGroupNameFieldPermissionLevel =
				protocolSecurityResolver.resolveProtocolBaseConditionScoringGroupNameFieldPermissionLevel(aSessionUser, null);
		if (BCnPermissionLevel.HIDDEN.equals(protocolBaseConditionScoringGroupNameFieldPermissionLevel)) {
			fields.add(BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.SCORING_GROUP_NAME);
		}

		BCnPermissionLevel protocolBaseConditionScoringLevelFieldPermissionLevel =
				protocolSecurityResolver.resolveProtocolBaseConditionScoringLevelFieldPermissionLevel(aSessionUser, null);
		if (BCnPermissionLevel.HIDDEN.equals(protocolBaseConditionScoringLevelFieldPermissionLevel)) {
			fields.add(BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.SCORING_LEVEL);
		}

		if (fields.isEmpty()) {
			fields = null;
		}

		return fields;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_BASE_CONDITION_LIST)
	public String getProtocolBaseConditionBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolBaseConditionBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolBaseConditionBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition protocolBaseConditionSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolBaseConditionItemList(
						protocolBaseConditionSecurityCondition.getMarketMandantCondition(),
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_CONDITION, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiProtocolBaseConditionDetailOTO getProtocolBaseConditionDetail(BCcDataId aProtocolBaseConditionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);

		BCnPermissionLevel protocolBaseConditionDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionDeletionPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);
		BCnPermissionLevel protocolBaseConditionSplittingPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionSplittingPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionMarketFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionMandantFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel protocolBaseConditionScoringGroupNameFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionScoringGroupNameFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);
		BCnPermissionLevel protocolBaseConditionScoringLevelFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionScoringLevelFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel viewProtocolBaseConditionBaseDataPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionBaseDataViewingPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel viewProtocolBaseConditionCarModelListPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelListViewingPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel viewProtocolBaseConditionOptionListPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionOptionListViewingPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);
		BCnPermissionLevel viewProtocolCreationDescriptorListPermissionLevel = protocolSecurityResolver.resolveProtocolCreationDescriptorListViewingPermissionLevel(
				sessionUser,
				null,
				aProtocolBaseConditionId);
		BCnPermissionLevel viewProtocolMassModificationListPermissionLevel = protocolSecurityResolver.resolveProtocolMassOperationListViewingPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel protocolBaseConditionDataUploadPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionDataUploadPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel protocolBaseConditionTemplateGenerationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionTemplateGenerationPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel protocolBaseConditionStateModificationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionStateModificationPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCiProtocolBaseConditionDetailOTO protocolBaseConditionDetailOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionDetailOTO(
				new BCcgdProtocolBaseConditionDetailOTO(),
				protocolBaseConditionEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolBaseConditionScoringGroupNameFieldPermissionLevel,
				protocolBaseConditionScoringLevelFieldPermissionLevel,
				viewProtocolBaseConditionBaseDataPermissionLevel,
				viewProtocolBaseConditionCarModelListPermissionLevel,
				viewProtocolBaseConditionOptionListPermissionLevel,
				viewProtocolCreationDescriptorListPermissionLevel,
				viewProtocolMassModificationListPermissionLevel,
				protocolBaseConditionDeletionPermissionLevel,
				protocolBaseConditionSplittingPermissionLevel,
				protocolBaseConditionDataUploadPermissionLevel,
				protocolBaseConditionTemplateGenerationPermissionLevel,
				protocolBaseConditionStateModificationPermissionLevel);
		return protocolBaseConditionDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolBaseConditionDetailOTO getProtocolBaseConditionDetailForNew(
			BCcDataId aSourceProtocolBaseConditionId,
			BCnProtocolBaseConditionSplitType aProtocolBaseConditionSplitType) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		validateProtocolBaseConditionCreationAccess(sessionUser, aSourceProtocolBaseConditionId);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO;
		BCcMandantEO mandantEO;
		BCcProtocolBaseConditionEO sourceProtocolBaseConditionEO;
		BCnPermissionLevel marketFieldPermissionLevel;
		BCnPermissionLevel mandantFieldPermissionLevel;
		if (aSourceProtocolBaseConditionId != null) {

			sourceProtocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aSourceProtocolBaseConditionId, LockMode.NONE);

			BCcMarketMandantEO marketMandantEO = sourceProtocolBaseConditionEO.getProtocolType().getMarketMandant();
			validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

			marketEO = marketMandantEO.getMarket();
			mandantEO = marketMandantEO.getMandant();

			marketFieldPermissionLevel = adjustProtocolBaseConditionPermissionLevel(
					protocolSecurityResolver.resolveProtocolBaseConditionMarketFieldPermissionLevel(sessionUser, null),
					sourceProtocolBaseConditionEO);
			mandantFieldPermissionLevel = adjustProtocolBaseConditionPermissionLevel(
					protocolSecurityResolver.resolveProtocolBaseConditionMandantFieldPermissionLevel(sessionUser, null),
					sourceProtocolBaseConditionEO);

		}
		else {
			marketEO = resolveDefaultMarket(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition());
			mandantEO = resolveDefaultMandant(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition(), marketEO);
			sourceProtocolBaseConditionEO = null;

			marketFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
			mandantFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		validateSplitType(aSourceProtocolBaseConditionId, aProtocolBaseConditionSplitType);

		BCnPermissionLevel protocolBaseConditionScoringGroupNameFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolBaseConditionScoringLevelFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewProtocolBaseConditionBaseDataPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel viewProtocolBaseConditionCarModelListPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewProtocolBaseConditionOptionListPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolCreationDescriptorListPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolMassModificationListPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolBaseConditionDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolBaseConditionSplittingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolBaseConditionDataUploadPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolBaseConditionTemplateGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolBaseConditionStateModificationPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnDataOriginType originType = resolveOriginType(sourceProtocolBaseConditionEO);

		BCiProtocolBaseConditionDetailOTO protocolBaseConditionDetailOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionDetailOTOForNew(
				new BCcgdProtocolBaseConditionDetailOTO(),
				marketEO,
				mandantEO,
				originType,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolBaseConditionScoringGroupNameFieldPermissionLevel,
				protocolBaseConditionScoringLevelFieldPermissionLevel,
				viewProtocolBaseConditionBaseDataPermissionLevel,
				viewProtocolBaseConditionCarModelListPermissionLevel,
				viewProtocolBaseConditionOptionListPermissionLevel,
				protocolCreationDescriptorListPermissionLevel,
				protocolMassModificationListPermissionLevel,
				protocolBaseConditionDeletionPermissionLevel,
				protocolBaseConditionSplittingPermissionLevel,
				protocolBaseConditionDataUploadPermissionLevel,
				protocolBaseConditionTemplateGenerationPermissionLevel,
				protocolBaseConditionStateModificationPermissionLevel);
		return protocolBaseConditionDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCcDataId createProtocolBaseCondition(BCiNewProtocolBaseConditionITO aNewProtocolBaseConditionITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataId sourceProtocolBaseConditionId = aNewProtocolBaseConditionITO.getSourceProtocolBaseConditionId();
		BCnProtocolBaseConditionSplitType splitType = aNewProtocolBaseConditionITO.getProtocolBaseConditionSplitType();

		validateProtocolBaseConditionCreationAccess(sessionUser, sourceProtocolBaseConditionId);

		validateSplitType(sourceProtocolBaseConditionId, splitType);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(
				aNewProtocolBaseConditionITO.getMarketId(),
				aNewProtocolBaseConditionITO.getMandantId());
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCcProtocolBaseConditionEO sourceProtocolBaseConditionEO = null;

		if (sourceProtocolBaseConditionId != null) {
			sourceProtocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
					sourceProtocolBaseConditionId,
					LockMode.NONE);

			if (!BCsObjectUtils.objectsEqual(marketMandantEO, sourceProtocolBaseConditionEO.getProtocolType().getMarketMandant())) {
				throw new IllegalArgumentException("The context of the market/mandant has to be the same as in the source protocol base condition!");
			}
		}

		BCcProtocolBaseConditionEO newProtocolBaseConditionEO = new BCcProtocolBaseConditionEO();
		newProtocolBaseConditionEO.setOriginType(resolveOriginType(sourceProtocolBaseConditionEO));

		insertOrUpdateProtocolBaseConditionData(
				sessionUser,
				newProtocolBaseConditionEO,
				aNewProtocolBaseConditionITO,
				sourceProtocolBaseConditionEO,
				marketMandantEO.getMarketMandantId(),
				splitType);

		updatePromoCodeLists(sessionUser, newProtocolBaseConditionEO, aNewProtocolBaseConditionITO);

		protocolCoreService.generateProtocolBaseConditionHistory(newProtocolBaseConditionEO.getProtocolBaseConditionId());

		BCcDataId protocolBaseConditionId = newProtocolBaseConditionEO.getProtocolBaseConditionId();
		return protocolBaseConditionId;
	}

	private BCnDataOriginType resolveOriginType(BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO) {
		if (aSourceProtocolBaseConditionEO == null) {
			return BCnDataOriginType.APPLICATION;
		}
		return aSourceProtocolBaseConditionEO.getOriginType();
	}

	private void validateProtocolBaseConditionCreationAccess(BCiSessionUser aSessionUser, BCcDataId aSourceProtocolBaseConditionId) {

		if (aSourceProtocolBaseConditionId != null) {
			BCnPermissionLevel protocolBaseConditionSplittingPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionSplittingPermissionLevel(
					aSessionUser,
					aSourceProtocolBaseConditionId);

			if (!BCnPermissionLevel.ENABLED.equals(protocolBaseConditionSplittingPermissionLevel)) {
				throw new AccessDeniedException("The user is not allowed to split a new protocol base condition by splitting an existing one!");
			}

		}
		else {
			BCnPermissionLevel protocolBaseConditionCreationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCreationPermissionLevel(
					aSessionUser);

			if (!BCnPermissionLevel.ENABLED.equals(protocolBaseConditionCreationPermissionLevel)) {
				throw new AccessDeniedException("The user is not allowed to create a new protocol base condition!");
			}
		}
	}

	private void validateSplitType(BCcDataId aSourceBaseConditionId, BCnProtocolBaseConditionSplitType aSplitType) {
		if ((aSourceBaseConditionId == null) != (aSplitType == null)) {
			throw new IllegalArgumentException("Invalid inputs. Split parameter must be defined for source base condition!");
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_PROTOCOL_BASE_CONDITION, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolBaseConditionEO.class, idParamName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public void deleteProtocolBaseCondition(BCcDataId aProtocolBaseConditionId, Long aChangeTimestamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
				aProtocolBaseConditionId,
				LockMode.PESSIMISTIC_WRITE);
		protocolBaseConditionEO.setChangeTimestamp(aChangeTimestamp);

		protocolCoreService.deleteProtocolBaseConditionPendingTransactions(protocolBaseConditionEO.getProtocolBaseConditionId());
		protocolDAO.deleteProtocolBaseCondition(protocolBaseConditionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_CONDITION_BASE_DATA, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiProtocolBaseConditionBaseDataOTO getProtocolBaseConditionBaseData(BCcDataId aProtocolBaseConditionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionMarketFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionMandantFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel protocolTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionProtocolTypeFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionValidSinceFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel validUntilFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionValidUntilFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel carModelSetFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelSetFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel defaultDiscountTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionDefaultDiscountTypeFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel promoCodesFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionPromoCodesFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel protocolBaseConditionLeaserListFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionLeaserListFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel tcoFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionTcoFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);
		BCnPermissionLevel ccbCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCcbFieldPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel protocolBaseConditionBaseDataModificationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionBaseDataModificationPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCnPermissionLevel protocolBaseConditionDataExportPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionDataExportPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		Date minimalValidSince = resolveMinimalProtocolBaseConditionValidSince(
				protocolBaseConditionEO, protocolBaseConditionEO.getPreviousProtocolBaseCondition());
		Date maximalValidSince = resolveMaximalProtocolBaseConditionValidSince(
				protocolBaseConditionEO, protocolBaseConditionEO.getPreviousProtocolBaseCondition());
		Date minimalValidUntil = resolveMinimalProtocolBaseConditionValidUntil(
				protocolBaseConditionEO, protocolBaseConditionEO.getPreviousProtocolBaseCondition());
		Date maximalValidUntil = resolveMaximalProtocolBaseConditionValidUntil(
				protocolBaseConditionEO.getMarketMandantId(), protocolBaseConditionEO, protocolBaseConditionEO.getPreviousProtocolBaseCondition());

		BCiProtocolBaseConditionBaseDataOTO protocolBaseConditionBaseDataOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionBaseDataOTO(
				new BCcgdProtocolBaseConditionBaseDataOTO(),
				protocolBaseConditionEO,
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				maximalValidUntil,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolTypeFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				carModelSetFieldPermissionLevel,
				defaultDiscountTypeFieldPermissionLevel,
				promoCodesFieldPermissionLevel,
				protocolBaseConditionLeaserListFieldPermissionLevel,
				resolveEffectiveProtocolBaseConditionAccountingFieldPermissionLevel(
						tcoFieldPermissionLevel,
						protocolBaseConditionEO.getMandant()),
				resolveEffectiveProtocolBaseConditionAccountingFieldPermissionLevel(
						ccbCodeFieldPermissionLevel,
						protocolBaseConditionEO.getMandant()),
				protocolBaseConditionBaseDataModificationPermissionLevel, protocolBaseConditionDataExportPermissionLevel);
		return protocolBaseConditionBaseDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolBaseConditionBaseDataOTO getProtocolBaseConditionBaseDataForNew(
			BCcDataId aSourceProtocolBaseConditionId,
			BCnProtocolBaseConditionSplitType aProtocolBaseConditionSplitType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateProtocolBaseConditionCreationAccess(sessionUser, aSourceProtocolBaseConditionId);

		validateSplitType(aSourceProtocolBaseConditionId, aProtocolBaseConditionSplitType);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO;
		BCcMandantEO mandantEO;

		BCcProtocolBaseConditionEO sourceProtocolBaseConditionEO;
		Date validSince;
		BCcCarModelSetEO carModelSetEO;
		List<BCcProtocolBaseConditionPromoCodeEO> promoCodeList;
		List<BCcProtocolBaseConditionLeaserEO> leaserList;
		if (aSourceProtocolBaseConditionId != null) {

			sourceProtocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aSourceProtocolBaseConditionId, LockMode.NONE);

			BCcProtocolBaseConditionEO protocolBaseConditionEO = new BCcProtocolBaseConditionEO();
			protocolBaseConditionEO.setOriginType(sourceProtocolBaseConditionEO.getOriginType());

			BCcMarketMandantEO marketMandantEO = sourceProtocolBaseConditionEO.getProtocolType().getMarketMandant();
			validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

			marketEO = marketMandantEO.getMarket();
			mandantEO = marketMandantEO.getMandant();

			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			validSince = BCsCommonUtils.normalizeValidSince(currentDate, 1);

			carModelSetEO = sourceProtocolBaseConditionEO.getCarModelSet();
			if (carModelSetEO != null) {
				boolean valid = validateCarModelSet(
						sessionUser,
						carModelSetEO,
						sourceProtocolBaseConditionEO.getProtocolType(),
						protocolBaseConditionEO,
						marketMandantEO.getMarketMandantId(),
						validSince,
						new ArrayList<>(),
						false);
				if (!valid) {
					carModelSetEO = null;
				}
			}

			promoCodeList = sourceProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection();
			List<String> messageList = new ArrayList<>();

			Iterator<BCcProtocolBaseConditionPromoCodeEO> iterator = promoCodeList.iterator();
			while (iterator.hasNext()) {
				BCcProtocolBaseConditionPromoCodeEO protocolBaseConditionPromoCodeEO = iterator.next();

				boolean valid = validatePromoCode(
						protocolBaseConditionPromoCodeEO.getPromoCode(),
						marketMandantEO.getMarketMandantId(),
						validSince,
						sourceProtocolBaseConditionEO.getValidUntil(),
						messageList,
						false);
				if (!valid) {
					iterator.remove();
				}
			}

			leaserList = sourceProtocolBaseConditionEO.getProtocolBaseConditionLeaserCollection();
			Iterator<BCcProtocolBaseConditionLeaserEO> leaserIterator = leaserList.iterator();
			while (leaserIterator.hasNext()) {
				BCcProtocolBaseConditionLeaserEO leaserEO = leaserIterator.next();
				boolean isValid = validateLeaser(marketEO, leaserEO.getLeaserCustomer());
				if (!isValid) {
					leaserIterator.remove();
				}
			}
		}
		else {
			marketEO = resolveDefaultMarket(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition());
			mandantEO = resolveDefaultMandant(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition(), marketEO);
			sourceProtocolBaseConditionEO = null;
			validSince = null;
			carModelSetEO = null;
			promoCodeList = Collections.emptyList();
			leaserList = Collections.emptyList();
		}

		Date minimalValidSince = resolveMinimalProtocolBaseConditionValidSince(null, sourceProtocolBaseConditionEO);
		Date maximalValidSince = resolveMaximalProtocolBaseConditionValidSince(null, sourceProtocolBaseConditionEO);
		Date minimalValidUntil = resolveMinimalProtocolBaseConditionValidUntil(null, sourceProtocolBaseConditionEO);
		Date maximalValidUntil = resolveMaximalProtocolBaseConditionValidUntil(null, null, sourceProtocolBaseConditionEO);

		BCnPermissionLevel marketFieldPermissionLevel = adjustProtocolBaseConditionPermissionLevel(
				protocolSecurityResolver.resolveProtocolBaseConditionMarketFieldPermissionLevel(sessionUser, null),
				sourceProtocolBaseConditionEO);

		BCnPermissionLevel mandantFieldPermissionLevel = adjustProtocolBaseConditionPermissionLevel(
				protocolSecurityResolver.resolveProtocolBaseConditionMandantFieldPermissionLevel(sessionUser, null),
				sourceProtocolBaseConditionEO);

		BCnPermissionLevel protocolTypeFieldPermissionLevel = adjustProtocolBaseConditionPermissionLevel(
				protocolSecurityResolver.resolveProtocolBaseConditionProtocolTypeFieldPermissionLevel(sessionUser, null),
				sourceProtocolBaseConditionEO);

		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionValidSinceFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel validUntilFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionValidUntilFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel carModelSetFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelSetFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel defaultDiscountTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionDefaultDiscountTypeFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel promoCodesFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionPromoCodesFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel protocolBaseConditionLeaserListFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionLeaserListFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel tocFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionTcoFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel ccbCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCcbFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel protocolBaseConditionBaseDataModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolBaseConditionDataExportPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiProtocolBaseConditionBaseDataOTO protocolBaseConditionBaseDataOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionBaseDataOTOForNew(
				new BCcgdProtocolBaseConditionBaseDataOTO(),
				marketEO,
				mandantEO,
				sourceProtocolBaseConditionEO,
				validSince,
				carModelSetEO,
				promoCodeList,
				leaserList,
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				maximalValidUntil,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolTypeFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				carModelSetFieldPermissionLevel,
				defaultDiscountTypeFieldPermissionLevel,
				promoCodesFieldPermissionLevel,
				protocolBaseConditionLeaserListFieldPermissionLevel,
				resolveEffectiveProtocolBaseConditionAccountingFieldPermissionLevel(tocFieldPermissionLevel, mandantEO),
				resolveEffectiveProtocolBaseConditionAccountingFieldPermissionLevel(ccbCodeFieldPermissionLevel, mandantEO),
				protocolBaseConditionBaseDataModificationPermissionLevel, protocolBaseConditionDataExportPermissionLevel);
		return protocolBaseConditionBaseDataOTO;
	}

	private BCnPermissionLevel resolveEffectiveProtocolBaseConditionAccountingFieldPermissionLevel(
			BCnPermissionLevel aPermissionLevel,
			BCcMandantEO aMandantEO) {

		if (BCnPermissionLevel.HIDDEN.equals(aPermissionLevel)) {
			return aPermissionLevel;
		}

		boolean isFieldSupported = resolveIsProtocolBaseConditionAccountingFieldsSupported(aMandantEO);
		if (!isFieldSupported) {
			return BCnPermissionLevel.HIDDEN;
		}
		return aPermissionLevel;
	}

	private boolean resolveIsProtocolBaseConditionAccountingFieldsSupported(BCcMandantEO aMandantEO) {
		if (aMandantEO != null) {
			BCnMandantType mandantType = aMandantEO.getMandant().getMandantType();
			return BCnMandantType.FCA.equals(mandantType);
		}
		return false;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_BASE_CONDITION_BASE_DATA, paramName = "aChangedProtocolBaseConditionBaseDataITO.protocolBaseConditionId")
	@EntityLock(entityClass = BCcProtocolBaseConditionEO.class, idParamName = "aChangedProtocolBaseConditionBaseDataITO.protocolBaseConditionId")
	public void modifyProtocolBaseConditionBaseData(BCiChangedProtocolBaseConditionBaseDataITO aChangedProtocolBaseConditionBaseDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId protocolBaseConditionId = aChangedProtocolBaseConditionBaseDataITO.getProtocolBaseConditionId();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
				protocolBaseConditionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcDataId marketMandantId = protocolBaseConditionEO.getProtocolType().getMarketMandant().getMarketMandantId();

		/* The timestamp has to be set before update of the protocol base condition data because the method can call flush() */
		protocolBaseConditionEO.setChangeTimestamp(aChangedProtocolBaseConditionBaseDataITO.getChangeTimestamp());

		boolean conditionDataUpdated = insertOrUpdateProtocolBaseConditionData(
				sessionUser,
				protocolBaseConditionEO,
				aChangedProtocolBaseConditionBaseDataITO,
				null,
				marketMandantId,
				null);

		boolean promoCodeUpdated = updatePromoCodeLists(sessionUser, protocolBaseConditionEO, aChangedProtocolBaseConditionBaseDataITO);

		if (conditionDataUpdated || promoCodeUpdated) {
			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

			protocolBaseConditionEO.setChangedBy(modificationContext.getModificationUser());
			protocolBaseConditionEO.setChangedAt(modificationContext.getModificationDate());
			protocolBaseConditionEO.setForceDirty(true);

			protocolCoreService.generateProtocolBaseConditionHistory(protocolBaseConditionEO.getProtocolBaseConditionId());
			protocolCoreService.updateProtocolBaseConditionState(modificationContext, protocolBaseConditionId);
		}
	}

	private BCnPermissionLevel adjustProtocolBaseConditionPermissionLevel(
			BCnPermissionLevel aPermissionLevel,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO) {
		if (aSourceProtocolBaseConditionEO != null) {
			if (!BCnPermissionLevel.HIDDEN.equals(aPermissionLevel)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return aPermissionLevel;
	}

	/**
	 * Updates protocol base condition
	 *
	 * @param aSessionUser session user
	 * @param aProtocolBaseConditionEO Protocol base condition EO
	 * @param aProtocolBaseConditionITO Input data
	 * @param aSourceProtocolBaseConditionEO the source protocol base condition EO
	 * @param aMarketMandantId market mandant
	 * @param aSplitType split type
	 */
	private boolean insertOrUpdateProtocolBaseConditionData(
			BCiSessionUser aSessionUser,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCiProtocolBaseConditionITO aProtocolBaseConditionITO,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO,
			BCcDataId aMarketMandantId,
			BCnProtocolBaseConditionSplitType aSplitType) {

		BCcProtocolBaseConditionEO sourceProtocolBaseConditionEO = aSourceProtocolBaseConditionEO;
		if (sourceProtocolBaseConditionEO == null) {
			sourceProtocolBaseConditionEO = aProtocolBaseConditionEO.getPreviousProtocolBaseCondition();
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Date normalizedValidSince = normalizeValidSince(aProtocolBaseConditionITO.getValidSince());
		Date normalizedValidUntil = normalizeValidUntil(aProtocolBaseConditionITO.getValidUntil());

		BCcProtocolTypeEO newProtocolTypeEO = protocolDAO.getProtocolType(aProtocolBaseConditionITO.getProtocolTypeId(), LockMode.NONE);

		validateProtocolBaseConditionDates(
				aSessionUser,
				newProtocolTypeEO.getMarketMandantId(),
				normalizedValidSince,
				normalizedValidUntil,
				aProtocolBaseConditionEO,
				sourceProtocolBaseConditionEO);

		validateProtocolType(
				aSessionUser,
				newProtocolTypeEO,
				aProtocolBaseConditionEO,
				sourceProtocolBaseConditionEO,
				aMarketMandantId,
				normalizedValidSince,
				normalizedValidUntil,
				null,
				true);

		BCcCarModelSetEO newCarModelSetEO = null;
		if (aProtocolBaseConditionITO.getCarModelSetId() != null) {
			newCarModelSetEO = carModelDAO.getCarModelSet(aProtocolBaseConditionITO.getCarModelSetId(), LockMode.NONE);
		}
		else if (BCnProtocolCarModelSetType.CUSTOM.equals(newProtocolTypeEO.getCarModelSetType())
				&& aProtocolBaseConditionEO.getProtocolBaseConditionId() == null) {

			Set<BCnDataOriginType> compatibleOriginTypeSet = BCsFacadeValidationUtils.getCompatibleOriginTypeSet(
					aProtocolBaseConditionEO,
					false,
					true);

			Integer year = BCsDateTimeUtils.createYearOfDate(
					normalizedValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			List<BCcCarModelSetEO> carModelSetList = carModelDAO.getCarModelSetList(
					newProtocolTypeEO.getMarketMandantId(),
					compatibleOriginTypeSet,
					year,
					BCnProtocolCarModelSetType.CUSTOM.getCarModelSetType());
			if (carModelSetList.size() == 1) {
				newCarModelSetEO = carModelSetList.get(0);
			}
		}

		validateCarModelSet(
				aSessionUser,
				newCarModelSetEO,
				newProtocolTypeEO,
				aProtocolBaseConditionEO,
				aMarketMandantId,
				normalizedValidSince,
				null,
				true);

		validateAccountingData(aMarketMandantId, aProtocolBaseConditionITO);

		boolean changed = updateValue(
				aProtocolBaseConditionITO.getProtocolBaseConditionName(),
				aProtocolBaseConditionEO.getProtocolBaseConditionName(),
				aProtocolBaseConditionEO::setProtocolBaseConditionName,
				false);
		changed = updateValue(
				normalizedValidSince,
				aProtocolBaseConditionEO.getValidSince(),
				aProtocolBaseConditionEO::setValidSince,
				changed);
		changed = updateValue(
				normalizedValidUntil,
				aProtocolBaseConditionEO.getValidUntil(),
				aProtocolBaseConditionEO::setValidUntil,
				changed);
		changed = validateAndUpdateValue(
				aProtocolBaseConditionITO.getDefaultDiscountType(),
				aProtocolBaseConditionEO.getDefaultDiscountType(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.DEFAULT_DISCOUNT_TYPE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolBaseConditionDefaultDiscountTypeFieldPermissionLevel(
						aSessionUser,
						aProtocolBaseConditionEO.getProtocolBaseConditionId()),
				BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.DEFAULT_DISCOUNT_TYPE,
				aProtocolBaseConditionEO::setDefaultDiscountType,
				changed);
		changed = validateAndUpdateValue(
				aProtocolBaseConditionITO.getTcoUsageType(),
				aProtocolBaseConditionEO.getTcoUsageType(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.TCO_USAGE_TYPE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolBaseConditionTcoFieldPermissionLevel(
						aSessionUser,
						aProtocolBaseConditionEO.getProtocolBaseConditionId()),
				BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.TCO_USAGE_TYPE,
				aProtocolBaseConditionEO::setTcoUsageType,
				changed);
		changed = validateAndUpdateValue(
				aProtocolBaseConditionITO.getCcbUsageType(),
				aProtocolBaseConditionEO.getCcbUsageType(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_USAGE_TYPE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolBaseConditionCcbFieldPermissionLevel(
						aSessionUser,
						aProtocolBaseConditionEO.getProtocolBaseConditionId()),
				BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.CCB_USAGE_TYPE,
				aProtocolBaseConditionEO::setCcbUsageType,
				changed);

		boolean resetConditions = false;
		if (!BCsObjectUtils.objectsEqual(aProtocolBaseConditionEO.getProtocolType(), newProtocolTypeEO)) {
			aProtocolBaseConditionEO.setProtocolType(newProtocolTypeEO);
			resetConditions = true;
			changed = true;
		}

		if (!BCsObjectUtils.objectsEqual(aProtocolBaseConditionEO.getCarModelSet(), newCarModelSetEO)) {
			aProtocolBaseConditionEO.setCarModelSet(newCarModelSetEO);
			resetConditions = true;
			changed = true;
		}

		boolean newProtocolBaseCondition = false;
		if (aProtocolBaseConditionEO.getProtocolBaseConditionId() == null) {
			newProtocolBaseCondition = true;

			BCiSystemDAO systemDAO = daoManager.getSystemDAO();

			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
			/* Generated the protocol base condition code */
			Integer year = BCsDateTimeUtils.createYearOfDate(
					aProtocolBaseConditionEO.getValidSince(),
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());
			String protocolBaseConditionCode = getBusinessCodeGeneratorProvider().generateProtocolBaseConditionCode(
					marketMandantEO.getMarketMandantId(),
					year);

			aProtocolBaseConditionEO.setCreatedBy(userEO);
			aProtocolBaseConditionEO.setCreatedAt(currentDate);
			aProtocolBaseConditionEO.setChangedBy(userEO);
			aProtocolBaseConditionEO.setChangedAt(currentDate);
			aProtocolBaseConditionEO.setProtocolBaseConditionCode(protocolBaseConditionCode);
			aProtocolBaseConditionEO.setState(BCnProtocolBaseConditionState.IN_PROCESS);
			aProtocolBaseConditionEO.setPreviousProtocolBaseCondition(sourceProtocolBaseConditionEO);

			protocolDAO.insertProtocolBaseCondition(aProtocolBaseConditionEO);

			if (sourceProtocolBaseConditionEO != null) {
				sourceProtocolBaseConditionEO.setNextProtocolBaseCondition(aProtocolBaseConditionEO);
			}
		}

		changed = updateTcoCodeList(aSessionUser, aProtocolBaseConditionITO, aProtocolBaseConditionEO, changed);
		changed = updateCcbCodeList(
				aSessionUser,
				aProtocolBaseConditionITO.getCashCcbCodeList(),
				BCnProtocolBaseConditionCcbType.CASH,
				aProtocolBaseConditionEO,
				changed);
		changed = updateCcbCodeList(
				aSessionUser,
				aProtocolBaseConditionITO.getLeaserCcbCodeList(),
				BCnProtocolBaseConditionCcbType.LEASER,
				aProtocolBaseConditionEO,
				changed);
		changed = updateProtocolBaseConditionLeaserList(aSessionUser, aProtocolBaseConditionITO, aProtocolBaseConditionEO, changed);

		boolean copyConditions = false;
		if (newProtocolBaseCondition && sourceProtocolBaseConditionEO != null
				&& (BCnProtocolBaseConditionSplitType.COPY_ALL_CONDITIONS.equals(aSplitType)
				|| BCnProtocolBaseConditionSplitType.COPY_PROTOCOL_BASE_CAR_MODEL_CONDITIONS.equals(aSplitType))) {

			BCcCarModelSetEO sourceCarModelSetEO = sourceProtocolBaseConditionEO.getCarModelSet();
			BCcProtocolTypeEO sourceProtocolTypeEO = sourceProtocolBaseConditionEO.getProtocolType();
			if (BCsObjectUtils.objectsEqual(sourceProtocolTypeEO, newProtocolTypeEO) && newCarModelSetEO != null && sourceCarModelSetEO != null) {
				aProtocolBaseConditionEO.setDocument(sourceProtocolBaseConditionEO.getDocument());
				resetConditions = true;
				copyConditions = true;
			}
		}

		if (resetConditions) {
			if (copyConditions) {
				protocolCoreService.copyProtocolBaseConditions(
						aProtocolBaseConditionEO.getProtocolBaseConditionId(),
						sourceProtocolBaseConditionEO.getProtocolBaseConditionId(),
						BCnProtocolBaseConditionSplitType.COPY_ALL_CONDITIONS.equals(aSplitType));
			}
			else {
				aProtocolBaseConditionEO.setDocument(null);
				protocolCoreService.generateProtocolBaseConditions(aProtocolBaseConditionEO.getProtocolBaseConditionId());
			}
		}

		if (changed) {
			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_BASE_CONDITION_UPDATE,
					aProtocolBaseConditionEO.getDataId());
		}

		return changed;
	}

	private boolean updatePromoCodeLists(
			BCiSessionUser aSessionUser,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCiProtocolBaseConditionITO aProtocolBaseConditionITO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Map<BCcDataId, BCcProtocolBaseConditionPromoCodeEO> protocolBaseConditionPromoCodeMap =
				aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
						.collect(Collectors.toMap(
								aProtocolBaseConditionPromoCodeEO -> aProtocolBaseConditionPromoCodeEO.getPromoCode().getPromoCodeId(),
								aProtocolBaseConditionPromoCodeEO -> aProtocolBaseConditionPromoCodeEO));

		BCnPermissionLevel promoCodesFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionPromoCodesFieldPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionEO.getProtocolBaseConditionId());
		if (!BCnPermissionLevel.ENABLED.equals(promoCodesFieldPermissionLevel)
				&& isPromoCodesChanged(aProtocolBaseConditionEO, aProtocolBaseConditionITO, protocolBaseConditionPromoCodeMap)) {
			throw new BCxInvalidDataException(
					"The \"" + BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROMO_CODE_LIST + "\" can't be modified!");
		}

		if (aProtocolBaseConditionITO.getDefaultPromoCodeList().isEmpty()) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLBASECONDITION_FACADE_EMPTYDEFAULTPROMOCODELIST),
					BCnMessageType.WARNING);
		}

		boolean disjointPromoCodeLists = Collections.disjoint(
				aProtocolBaseConditionITO.getDefaultPromoCodeList(),
				aProtocolBaseConditionITO.getAvailablePromoCodeList());

		if (!disjointPromoCodeLists) {
			throw new IllegalArgumentException("Promo code can be in default or available list not in both!");
		}

		boolean isUpdatedDefaultPromoCode = updatePromoCodeList(
				aProtocolBaseConditionEO,
				true,
				aProtocolBaseConditionITO.getDefaultPromoCodeList(),
				protocolBaseConditionPromoCodeMap);

		boolean isUpdatedAvailablePromoCode = updatePromoCodeList(
				aProtocolBaseConditionEO,
				false,
				aProtocolBaseConditionITO.getAvailablePromoCodeList(),
				protocolBaseConditionPromoCodeMap);

		boolean changed = isUpdatedDefaultPromoCode || isUpdatedAvailablePromoCode;

		if (!protocolBaseConditionPromoCodeMap.isEmpty()) {
			changed = true;
			for (BCcProtocolBaseConditionPromoCodeEO protocolBaseConditionPromoCodeEO : protocolBaseConditionPromoCodeMap.values()) {
				BCcPromoCodeEO promoCodeEO = protocolBaseConditionPromoCodeEO.getPromoCode();

				boolean isReferenced = protocolDAO.resolveIsPromoCodeReferencedInProtocol(
						aProtocolBaseConditionEO.getProtocolBaseConditionId(),
						promoCodeEO.getPromoCodeId());

				if (isReferenced) {
					throw validationException(
							BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.DEFAULT_PROMO_CODE_LIST,
							BCsLocalizator.getText(
									BCrgPSAFSBundle.PROTOCOLBASECONDITION_FASADE_PROMOCODEISUSEDINPROTOCOLS,
									promoCodeEO.getPromoCode()),
							BCnMessageType.WARNING);
				}
				protocolDAO.deleteProtocolBaseConditionPromoCode(protocolBaseConditionPromoCodeEO);
			}
		}

		return changed;
	}

	private boolean isPromoCodesChanged(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCiProtocolBaseConditionITO aProtocolBaseConditionITO,
			Map<BCcDataId, BCcProtocolBaseConditionPromoCodeEO> aProtocolBaseConditionPromoCodeMap) {

		if (aProtocolBaseConditionITO.getDefaultPromoCodeList().size() + aProtocolBaseConditionITO.getAvailablePromoCodeList().size()
				!= aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().size()) {
			return true;
		}

		for (BCcDataId promoCodeId : aProtocolBaseConditionITO.getAvailablePromoCodeList()) {
			BCcProtocolBaseConditionPromoCodeEO protocolBaseConditionPromoCodeEO = aProtocolBaseConditionPromoCodeMap.get(promoCodeId);
			if (protocolBaseConditionPromoCodeEO == null || protocolBaseConditionPromoCodeEO.isDefault()) {
				return true;
			}
		}
		for (BCcDataId promoCodeId : aProtocolBaseConditionITO.getDefaultPromoCodeList()) {
			BCcProtocolBaseConditionPromoCodeEO protocolBaseConditionPromoCodeEO = aProtocolBaseConditionPromoCodeMap.get(promoCodeId);
			if (protocolBaseConditionPromoCodeEO == null || !protocolBaseConditionPromoCodeEO.isDefault()) {
				return true;
			}
		}

		return false;
	}

	private boolean updatePromoCodeList(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			boolean aIsDefault,
			List<BCcDataId> aPromoCodeIdList,
			Map<BCcDataId, BCcProtocolBaseConditionPromoCodeEO> aProtocolBaseConditionPromoCodeMap) {

		boolean changed = false;

		BCcDataId marketMandantId = aProtocolBaseConditionEO.getProtocolType().getMarketMandantId();

		Date validSince = aProtocolBaseConditionEO.getValidSince();
		Date validUntil = aProtocolBaseConditionEO.getValidUntil();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		for (BCcDataId promoCodeId : aPromoCodeIdList) {
			BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(promoCodeId, LockMode.NONE);
			validatePromoCode(promoCodeEO, marketMandantId, validSince, validUntil, null, true);

			BCcProtocolBaseConditionPromoCodeEO protocolBaseConditionPromoCodeEO = aProtocolBaseConditionPromoCodeMap.remove(promoCodeId);
			if (protocolBaseConditionPromoCodeEO == null) {

				protocolBaseConditionPromoCodeEO = new BCcProtocolBaseConditionPromoCodeEO();
				protocolBaseConditionPromoCodeEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
				protocolBaseConditionPromoCodeEO.setPromoCode(promoCodeEO);
				protocolBaseConditionPromoCodeEO.setDefault(aIsDefault);
				protocolDAO.insertProtocolBaseConditionPromoCode(protocolBaseConditionPromoCodeEO);
				changed = true;
			}
			else {
				if (protocolBaseConditionPromoCodeEO.isDefault() != aIsDefault) {
					protocolBaseConditionPromoCodeEO.setDefault(aIsDefault);
					changed = true;
				}
			}
		}

		return changed;
	}

	private void validateAccountingData(BCcDataId aMarketMandantId, BCiProtocolBaseConditionITO aProtocolBaseConditionITO) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCcMandantEO mandantEO = marketMandantEO.getMandant();

		boolean isProtocolBaseConditionAccountingFieldsSupported = resolveIsProtocolBaseConditionAccountingFieldsSupported(mandantEO);

		BCnProtocolBaseConditionTcoUsageType tcoUsageType = aProtocolBaseConditionITO.getTcoUsageType();
		List<String> tcoCodeList = aProtocolBaseConditionITO.getTcoCodeList();

		BCnProtocolBaseConditionCcbUsageType ccbUsageType = aProtocolBaseConditionITO.getCcbUsageType();
		List<String> cashCcbCodeList = aProtocolBaseConditionITO.getCashCcbCodeList();
		List<String> leaserCcbCodeList = aProtocolBaseConditionITO.getLeaserCcbCodeList();
		if (!isProtocolBaseConditionAccountingFieldsSupported) {
			if (!BCnProtocolBaseConditionTcoUsageType.PROTOCOL_BASE_CONDITION.equals(tcoUsageType)) {
				throw new IllegalStateException("ProtocolBaseConditionTcoUsageType can be leaser only for FCA mandant!");
			}
			if (!tcoCodeList.isEmpty()) {
				throw new IllegalStateException("Toc codes can be filled only for FCA mandant!");
			}
			if (!BCnProtocolBaseConditionCcbUsageType.SHARED.equals(ccbUsageType)) {
				throw new IllegalStateException("ProtocolBaseConditionCcbUsageType can be sepearated only for FCA mandant!");
			}
			if (!cashCcbCodeList.isEmpty() || !leaserCcbCodeList.isEmpty()) {
				throw new IllegalStateException("Ccb codes can be filled only for FCA mandant!");
			}
		}

		if (!BCnProtocolBaseConditionCcbUsageType.SEPARATED.equals(ccbUsageType) && !leaserCcbCodeList.isEmpty()) {
			throw new IllegalStateException("Leaser ccb codes can be filled only for SEPARATED usage type!");
		}

		String invalidTcoCodes = tcoCodeList.stream().filter(e -> e.length()
				> BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.TCO_CODE_LENGTH).collect(Collectors.joining(","));
		if (!StringUtils.isEmpty(invalidTcoCodes)) {
			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.TCO_CODE_LIST,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLBASECONDITION_FASADE_INVALIDTCOCODES,
							invalidTcoCodes,
							BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.TCO_CODE_LENGTH),
					BCnMessageType.WARNING);
		}

		String invalidCcbCodes = Stream.concat(cashCcbCodeList.stream(), leaserCcbCodeList.stream()).filter(e -> e.length()
				> BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_CODE_LENGTH).collect(Collectors.joining(","));
		if (!StringUtils.isEmpty(invalidCcbCodes)) {
			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.CASH_CCB_CODE_LIST,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLBASECONDITION_FASADE_INVALIDCCBCODES,
							invalidCcbCodes,
							BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_CODE_LENGTH),
					BCnMessageType.WARNING);
		}

	}

	private boolean updateTcoCodeList(
			BCiSessionUser aSessionUser,
			BCiProtocolBaseConditionITO aProtocolBaseConditionITO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			boolean aChanged) {

		boolean changed = aChanged;
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<String> tcoCodeList = aProtocolBaseConditionITO.getTcoCodeList();

		BCnPermissionLevel tcoFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionTcoFieldPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionEO.getProtocolBaseConditionId());

		List<BCcProtocolBaseConditionTcoEO> protocolBaseConditionTcoCollection = aProtocolBaseConditionEO.getProtocolBaseConditionTcoCollection();
		Map<String, BCcProtocolBaseConditionTcoEO> tocCodeMap = protocolBaseConditionTcoCollection.stream()
				.collect(Collectors.toMap(
						BCcProtocolBaseConditionTcoEO::getTcoCode,
						protocolBaseConditionTcoEO -> protocolBaseConditionTcoEO));

		for (String tocCode : tcoCodeList) {
			BCcProtocolBaseConditionTcoEO protocolBaseConditionTcoEO = tocCodeMap.remove(tocCode);

			if (protocolBaseConditionTcoEO == null) {
				if (!BCnPermissionLevel.ENABLED.equals(tcoFieldPermissionLevel)) {
					throw new IllegalArgumentException("TCO codes can not be modified!");
				}

				BCcProtocolBaseConditionTcoEO newProtocolBaseConditionTcoEO = new BCcProtocolBaseConditionTcoEO();
				newProtocolBaseConditionTcoEO.setTcoCode(tocCode);
				newProtocolBaseConditionTcoEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
				protocolDAO.insertProtocolBaseConditionTco(newProtocolBaseConditionTcoEO);
				changed = true;
			}
		}

		if (!tocCodeMap.isEmpty()) {
			if (!BCnPermissionLevel.ENABLED.equals(tcoFieldPermissionLevel)) {
				throw new IllegalArgumentException("TCO codes can not be modified!");
			}

			changed = true;
			for (BCcProtocolBaseConditionTcoEO protocolBaseConditionTcoEO : tocCodeMap.values()) {
				protocolDAO.deleteProtocolBaseConditionTco(protocolBaseConditionTcoEO);
			}
		}
		return changed;
	}

	private boolean updateCcbCodeList(
			BCiSessionUser aSessionUser,
			List<String> aCcbCodeList,
			BCnProtocolBaseConditionCcbType aCcbType,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			boolean aChanged) {

		boolean changed = aChanged;
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCnPermissionLevel ccbFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCcbFieldPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionEO.getProtocolBaseConditionId());

		List<BCcProtocolBaseConditionCcbEO> protocolBaseConditionCcbCollection = aProtocolBaseConditionEO.getProtocolBaseConditionCcbCollection();
		Map<String, BCcProtocolBaseConditionCcbEO> ccbCodeMap = protocolBaseConditionCcbCollection.stream()
				.filter(e -> BCsObjectUtils.objectsEqual(aCcbType, e.getCcbType()))
				.collect(Collectors.toMap(
						BCcProtocolBaseConditionCcbEO::getCcbCode,
						protocolBaseConditionCcbEO -> protocolBaseConditionCcbEO));

		for (String tocCode : aCcbCodeList) {
			BCcProtocolBaseConditionCcbEO protocolBaseConditionCcbEO = ccbCodeMap.remove(tocCode);

			if (protocolBaseConditionCcbEO == null) {
				if (!BCnPermissionLevel.ENABLED.equals(ccbFieldPermissionLevel)) {
					throw new IllegalArgumentException("CCB codes can not be modified!");
				}

				BCcProtocolBaseConditionCcbEO newProtocolBaseConditionCcbEO = new BCcProtocolBaseConditionCcbEO();
				newProtocolBaseConditionCcbEO.setCcbCode(tocCode);
				newProtocolBaseConditionCcbEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
				newProtocolBaseConditionCcbEO.setCcbType(aCcbType);
				protocolDAO.insertProtocolBaseConditionCcb(newProtocolBaseConditionCcbEO);
				changed = true;
			}
		}

		if (!ccbCodeMap.isEmpty()) {
			if (!BCnPermissionLevel.ENABLED.equals(ccbFieldPermissionLevel)) {
				throw new IllegalArgumentException("CCB codes can not be modified!");
			}

			changed = true;
			for (BCcProtocolBaseConditionCcbEO protocolBaseConditionCcbEO : ccbCodeMap.values()) {
				protocolDAO.deleteProtocolBaseConditionCcb(protocolBaseConditionCcbEO);
			}
		}
		return changed;
	}

	private boolean updateProtocolBaseConditionLeaserList(
			BCiSessionUser aSessionUser, BCiProtocolBaseConditionITO aProtocolBaseConditionITO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			boolean aChanged) {

		boolean changed = aChanged;

		BCiDaoManager daoManager = getDaoManager();

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCnPermissionLevel protocolBaseConditionLeaserListFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionLeaserListFieldPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionEO.getProtocolBaseConditionId());

		List<BCcDataId> protocolBaseConditionLeaserIdList = aProtocolBaseConditionITO.getProtocolBaseConditionLeaserIdList();
		List<BCcCustomerEO> customerList = customerDAO.getCustomerList(protocolBaseConditionLeaserIdList);

		Map<BCcCustomerEO, BCcProtocolBaseConditionLeaserEO> customerLeaserMap = aProtocolBaseConditionEO.getProtocolBaseConditionLeaserCollection().stream()
				.collect(Collectors.toMap(
						BCcProtocolBaseConditionLeaserEO::getLeaserCustomer,
						aProtocolBaseConditionLeaser -> aProtocolBaseConditionLeaser));

		for (BCcCustomerEO customerEO : customerList) {
			BCcProtocolBaseConditionLeaserEO protocolBaseConditionLeaserEO = customerLeaserMap.remove(customerEO);

			if (protocolBaseConditionLeaserEO == null) {
				if (!BCnPermissionLevel.ENABLED.equals(protocolBaseConditionLeaserListFieldPermissionLevel)) {
					throw new IllegalArgumentException("Leasers can not be modified!");
				}

				boolean isValid = validateLeaser(aProtocolBaseConditionEO.getMarket(), customerEO);
				if (!isValid) {
					throw new IllegalArgumentException("Invalid leaser [" + customerEO.getCustomerId() + "]!");
				}

				BCcProtocolBaseConditionLeaserEO newProtocolBaseConditionLeaserEO = new BCcProtocolBaseConditionLeaserEO();
				newProtocolBaseConditionLeaserEO.setLeaserCustomer(customerEO);
				newProtocolBaseConditionLeaserEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
				protocolDAO.insertProtocolBaseConditionLeaser(newProtocolBaseConditionLeaserEO);
				changed = true;
			}
		}

		if (!customerLeaserMap.isEmpty()) {
			if (!BCnPermissionLevel.ENABLED.equals(protocolBaseConditionLeaserListFieldPermissionLevel)) {
				throw new IllegalArgumentException("Leasers can not be modified!");
			}

			changed = true;
			for (BCcProtocolBaseConditionLeaserEO protocolBaseConditionLeaserEO : customerLeaserMap.values()) {
				protocolDAO.deleteProtocolBaseConditionLeaser(protocolBaseConditionLeaserEO);
			}
		}

		return changed;
	}

	private boolean validateLeaser(BCcMarketEO aMarketEO, BCcCustomerEO aCustomerEO) {

		if (!BCsObjectUtils.objectsEqual(aMarketEO, aCustomerEO.getMarket())) {
			return false;
		}
		return aCustomerEO.isLeaser();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiProtocolBaseConditionValidationResultOTO validateProtocolBaseConditionAttributes(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aProtocolBaseConditionId,
			Date aValidSince,
			Date aValidUntil,
			BCcDataId aProtocolTypeId,
			List<BCcDataId> aDefaultPromoCodeList,
			List<BCcDataId> aAvailablePromoCodeList,
			BCcDataId aCarModelSetId,
			List<BCcDataId> aLeaserIdList,
			BCnProtocolBaseConditionTcoUsageType aTcoUsageType,
			List<String> aTcoCodeList,
			BCnProtocolBaseConditionCcbUsageType aCcbUsageType,
			List<String> aCashCcbCodeList,
			List<String> aLeaserCcbCodeList,
			BCcDataId aSourceProtocolBaseConditionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);

		BCcProtocolBaseConditionEO sourceProtocolBaseConditionEO =
				aSourceProtocolBaseConditionId == null ? null : protocolDAO.getProtocolBaseCondition(aSourceProtocolBaseConditionId, LockMode.NONE);

		BCcProtocolBaseConditionEO protocolBaseConditionEO;
		if (aProtocolBaseConditionId == null) {
			protocolBaseConditionEO = new BCcProtocolBaseConditionEO();
			protocolBaseConditionEO.setOriginType(resolveOriginType(sourceProtocolBaseConditionEO));
		}
		else {
			protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);

			if (sourceProtocolBaseConditionEO == null) {
				sourceProtocolBaseConditionEO = protocolBaseConditionEO.getPreviousProtocolBaseCondition();
			}
		}

		BCcProtocolTypeEO protocolTypeEO = aProtocolTypeId == null ? null : protocolDAO.getProtocolType(aProtocolTypeId, LockMode.NONE);

		BCcCarModelSetEO carModelSetEO = aCarModelSetId == null ? null : carModelDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);

		List<BCcPromoCodeEO> defaultPromoCodeList = aDefaultPromoCodeList == null
				? Collections.emptyList()
				: aDefaultPromoCodeList.stream().map(e -> protocolDAO.getPromoCode(e, LockMode.NONE)).collect(
						Collectors.toList());

		List<BCcPromoCodeEO> availablePromoCodeList = aAvailablePromoCodeList == null
				? Collections.emptyList()
				: aAvailablePromoCodeList.stream().map(e -> protocolDAO.getPromoCode(e, LockMode.NONE)).collect(
						Collectors.toList());

		Date normalizedValidSince = normalizeValidSince(aValidSince);
		Date normalizedValidUntil = normalizeValidUntil(aValidUntil);

		List<String> messageList = new ArrayList<>();

		try {
			validateProtocolBaseConditionDates(
					sessionUser,
					marketMandantEO.getMarketMandantId(),
					normalizedValidSince,
					normalizedValidUntil,
					protocolBaseConditionEO,
					sourceProtocolBaseConditionEO);

			if (protocolTypeEO != null) {
				boolean valid = validateProtocolType(
						sessionUser,
						protocolTypeEO,
						protocolBaseConditionEO,
						sourceProtocolBaseConditionEO,
						marketMandantEO.getMarketMandantId(),
						normalizedValidSince,
						normalizedValidUntil,
						messageList,
						false);
				if (!valid) {
					protocolTypeEO = null;
				}
			}

			if (protocolTypeEO != null && carModelSetEO != null) {
				boolean valid = validateCarModelSet(
						sessionUser,
						carModelSetEO,
						protocolTypeEO,
						protocolBaseConditionEO,
						marketMandantEO.getMarketMandantId(),
						normalizedValidSince,
						messageList,
						false);
				if (!valid) {
					carModelSetEO = null;
				}
			}

			validatePromoCodeList(
					defaultPromoCodeList,
					marketMandantEO.getMarketMandantId(),
					normalizedValidSince,
					normalizedValidUntil,
					messageList,
					false);

			validatePromoCodeList(
					availablePromoCodeList,
					marketMandantEO.getMarketMandantId(),
					normalizedValidSince,
					normalizedValidUntil,
					messageList,
					false);
		}
		catch (BCxLocalizableException ex) {
			messageList.add(ex.getLocalizedMessage());
		}

		List<BCiProtocolBaseConditionLeaserItemOTO> protocolBaseConditionLeaserList;
		if (aLeaserIdList != null) {
			List<BCcCustomerEO> customerList = customerDAO.getCustomerList(aLeaserIdList);

			protocolBaseConditionLeaserList = customerList.stream()
					.filter(e -> validateLeaser(marketMandantEO.getMarket(), e))
					.map(e -> protocolBaseConditionTOHelper.fillProtocolBaseConditionLeaserItemOTO(new BCcgdProtocolBaseConditionLeaserItemOTO(), e))
					.collect(Collectors.toList());
		}
		else {
			protocolBaseConditionLeaserList = Collections.emptyList();
		}

		boolean isProtocolBaseConditionAccountingFieldsSupported = resolveIsProtocolBaseConditionAccountingFieldsSupported(marketMandantEO.getMandant());

		BCnProtocolBaseConditionTcoUsageType tcoUsageType = isProtocolBaseConditionAccountingFieldsSupported && aTcoUsageType != null
				? aTcoUsageType
				: BCnProtocolBaseConditionTcoUsageType.PROTOCOL_BASE_CONDITION;
		List<String> tcoCodeList =
				isProtocolBaseConditionAccountingFieldsSupported && aTcoCodeList != null ? aTcoCodeList : Collections.emptyList();

		BCnProtocolBaseConditionCcbUsageType ccbUsageType = isProtocolBaseConditionAccountingFieldsSupported && aCcbUsageType != null
				? aCcbUsageType
				: BCnProtocolBaseConditionCcbUsageType.SHARED;
		List<String> cashCcbCodeList =
				isProtocolBaseConditionAccountingFieldsSupported && aCashCcbCodeList != null ? aCashCcbCodeList : Collections.emptyList();
		List<String> leaserCcbCodeList =
				isProtocolBaseConditionAccountingFieldsSupported && aLeaserCcbCodeList != null
						&& BCnProtocolBaseConditionCcbUsageType.SHARED.equals(ccbUsageType) ? aLeaserCcbCodeList : Collections.emptyList();

		BCnPermissionLevel tcoFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionTcoFieldPermissionLevel(
				sessionUser,
				protocolBaseConditionEO.getProtocolBaseConditionId());
		BCnPermissionLevel ccbCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCcbFieldPermissionLevel(
				sessionUser,
				protocolBaseConditionEO.getProtocolBaseConditionId());

		return protocolBaseConditionTOHelper.fillProtocolBaseConditionValidationResultOTO(
				new BCcgdProtocolBaseConditionValidationResultOTO(),
				messageList.isEmpty(),
				messageList,
				protocolTypeEO,
				carModelSetEO,
				defaultPromoCodeList,
				availablePromoCodeList,
				protocolBaseConditionLeaserList,
				tcoUsageType,
				tcoCodeList,
				ccbUsageType,
				cashCcbCodeList,
				leaserCcbCodeList,
				resolveEffectiveProtocolBaseConditionAccountingFieldPermissionLevel(tcoFieldPermissionLevel, marketMandantEO.getMandant()),
				resolveEffectiveProtocolBaseConditionAccountingFieldPermissionLevel(ccbCodeFieldPermissionLevel, marketMandantEO.getMandant()));
	}

	private boolean validatePromoCodeList(
			List<BCcPromoCodeEO> aPromoCodeList,
			BCcDataId aMarketMandantId,
			Date aValidSince,
			Date aValidUntil,
			List<String> aMessageList,
			boolean aThrowException) {

		boolean validList = true;

		Iterator<BCcPromoCodeEO> iterator = aPromoCodeList.iterator();
		while (iterator.hasNext()) {
			BCcPromoCodeEO promoCodeEO = iterator.next();

			boolean valid = validatePromoCode(promoCodeEO, aMarketMandantId, aValidSince, aValidUntil, aMessageList, aThrowException);
			if (!valid) {
				validList = false;
				iterator.remove();
			}
		}

		return validList;
	}

	private boolean validatePromoCode(
			BCcPromoCodeEO aPromoCodeEO,
			BCcDataId aMarketMandantId,
			Date aValidSince,
			Date aValidUntil,
			List<String> aMessageList,
			boolean aThrowException) {
		if (!aPromoCodeEO.getMarketMandantId().equals(aMarketMandantId)) {
			throw new IllegalArgumentException("Promo code has to be connected to same market mandant as protocol base condition!");
		}

		Date promoCodeValidSince = aPromoCodeEO.getValidSince();
		Date promoCodeValidUntil = aPromoCodeEO.getValidUntil();

		String promoCodeValidSinceText = BCsCommonUtils.formatShortDate(
				promoCodeValidSince,
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());
		String promoCodeValidUntilText = BCsCommonUtils.formatShortDate(
				promoCodeValidUntil,
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		if (promoCodeValidSince.compareTo(aValidSince) > 0) {
			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROTOCOL_FACADE_PROMOCODEVALIDSINCECONDITION,
					aPromoCodeEO.getPromoCode(),
					promoCodeValidSinceText,
					promoCodeValidUntilText);

			if (aThrowException) {
				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.DEFAULT_PROMO_CODE_LIST,
						message,
						BCnMessageType.WARNING);
			}
			else {
				aMessageList.add(message);
				return false;
			}
		}

		if (promoCodeValidUntil.compareTo(aValidUntil) < 0) {
			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROTOCOL_FACADE_PROMOCODEVALIDUNTILCONDITION,
					aPromoCodeEO.getPromoCode(),
					promoCodeValidSinceText,
					promoCodeValidUntilText);

			if (aThrowException) {
				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.DEFAULT_PROMO_CODE_LIST,
						message,
						BCnMessageType.WARNING);
			}
			else {
				aMessageList.add(message);
				return false;
			}
		}

		return true;
	}

	private void validateProtocolBaseConditionDates(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Date aValidSince,
			Date aValidUntil,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO) {

		if (aValidSince.after(aValidUntil)) {
			String validSinceValue = BCsCommonUtils.formatShortDate(
					aValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());
			String validSinceUntil = BCsCommonUtils.formatShortDate(
					aValidUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLBASECONDITION_FASADE_VALIDSINCEAFTERVALIDUNTIL,
							validSinceValue,
							validSinceUntil),
					BCnMessageType.ERROR);
		}

		validateValidSince(aSessionUser, aValidSince, aProtocolBaseConditionEO, aSourceProtocolBaseConditionEO);
		validateValidUntil(aSessionUser, aMarketMandantId, aValidUntil, aProtocolBaseConditionEO, aSourceProtocolBaseConditionEO);
	}

	private void validateValidSince(
			BCiSessionUser aSessionUser,
			Date aValidSince,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO) {

		validateValue(
				aValidSince,
				aProtocolBaseConditionEO.getValidSince(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_SINCE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolBaseConditionValidSinceFieldPermissionLevel(
						aSessionUser,
						aProtocolBaseConditionEO.getProtocolBaseConditionId()),
				BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.VALID_SINCE);

		Date minimalValidSince = resolveMinimalProtocolBaseConditionValidSince(aProtocolBaseConditionEO, aSourceProtocolBaseConditionEO);

		if (minimalValidSince != null && aValidSince.before(minimalValidSince)) {
			String minimalValidSinceValue = BCsCommonUtils.formatShortDate(
					minimalValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.VALID_SINCE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLBASECONDITION_FASADE_PROTOCOLBASECONDITIONCANTSTART1,
							minimalValidSinceValue),
					BCnMessageType.WARNING);
		}

		Date maximalValidSince = resolveMaximalProtocolBaseConditionValidSince(aProtocolBaseConditionEO, aSourceProtocolBaseConditionEO);

		if (maximalValidSince != null && aValidSince.after(maximalValidSince)) {
			String maximalValidSinceValue = BCsCommonUtils.formatShortDate(
					maximalValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.VALID_SINCE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLBASECONDITION_FASADE_PROTOCOLBASECONDITIONCANTSTART,
							maximalValidSinceValue),
					BCnMessageType.WARNING);
		}
	}

	private void validateValidUntil(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Date aValidUntil,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO) {

		validateValue(
				aValidUntil,
				aProtocolBaseConditionEO.getValidUntil(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_UNTIL_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolBaseConditionValidUntilFieldPermissionLevel(
						aSessionUser,
						aProtocolBaseConditionEO.getProtocolBaseConditionId()),
				BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.VALID_UNTIL);

		Date minimalValidUntil = resolveMinimalProtocolBaseConditionValidUntil(aProtocolBaseConditionEO, aSourceProtocolBaseConditionEO);

		if (minimalValidUntil != null && aValidUntil.before(minimalValidUntil)) {
			String minimalValidUntilValue = BCsCommonUtils.formatShortDate(
					minimalValidUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.VALID_UNTIL,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLBASECONDITION_FASADE_PROTOCOLBASECONDITIONCANTENDBE,
							minimalValidUntilValue),
					BCnMessageType.WARNING);
		}

		Date maximalValidUntil = resolveMaximalProtocolBaseConditionValidUntil(
				aMarketMandantId,
				aProtocolBaseConditionEO,
				aSourceProtocolBaseConditionEO);

		if (maximalValidUntil != null && aValidUntil.after(maximalValidUntil)) {
			String maximalValidUntilValue = BCsCommonUtils.formatShortDate(
					maximalValidUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.VALID_UNTIL,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLBASECONDITION_FASADE_PROTOCOLBASECONDITIONCANTENDAF,
							maximalValidUntilValue),
					BCnMessageType.WARNING);
		}
	}

	private boolean validateProtocolType(
			BCiSessionUser aSessionUser,
			BCcProtocolTypeEO aProtocolTypeEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO,
			BCcDataId aMarketMandantId,
			Date aValidSince,
			Date aValidUntil,
			List<String> aMessageList,
			boolean aThrowException) {

		BCsFacadeValidationUtils.validateDataOriginContext(aProtocolBaseConditionEO.getOriginType(), aProtocolTypeEO, true, false);

		BCcDataId protocolBaseConditionId = aProtocolBaseConditionEO.getProtocolBaseConditionId();

		BCnPermissionLevel protocolBaseConditionProtocolTypeFieldPermissionLevel = adjustProtocolBaseConditionPermissionLevel(
				protocolSecurityResolver.resolveProtocolBaseConditionProtocolTypeFieldPermissionLevel(aSessionUser, protocolBaseConditionId),
				aSourceProtocolBaseConditionEO);

		BCcProtocolBaseConditionEO effectiveProtocolBaseConditionEO = Objects.requireNonNullElse(
				aSourceProtocolBaseConditionEO,
				aProtocolBaseConditionEO);
		BCcProtocolTypeEO oldProtocolType = effectiveProtocolBaseConditionEO.getProtocolType();

		validateValue(
				aProtocolTypeEO,
				oldProtocolType,
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_NULLABLE,
				() -> protocolBaseConditionProtocolTypeFieldPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.PROTOCOL_TYPE);

		if (!aMarketMandantId.equals(aProtocolTypeEO.getMarketMandantId())) {
			throw new IllegalArgumentException("Protocol type has to be connected to same market mandant as original protocol type!");
		}

		BCcDataId protocolTypeId = aProtocolTypeEO.getProtocolTypeId();
		List<BCcProtocolBaseConditionEO> protocolBaseConditionList = getDaoManager().getProtocolDAO().getProtocolBaseConditionList(
				null,
				protocolTypeId,
				null,
				null,
				BCcDateRange.of(null, aValidUntil),
				BCcDateRange.of(aValidSince, null),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		protocolBaseConditionList.remove(aProtocolBaseConditionEO);
		protocolBaseConditionList.remove(aSourceProtocolBaseConditionEO);

		if (!protocolBaseConditionList.isEmpty()) {
			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROTOCOL_FACADE_PROTOCOLTYPEPERIODCONDITION,
					aProtocolTypeEO.getProtocolTypeName(),
					BCsCommonUtils.formatShortDate(aValidSince, BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()),
					BCsCommonUtils.formatShortDate(aValidUntil, BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()));

			if (aThrowException) {
				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.PROTOCOL_TYPE,
						message,
						BCnMessageType.WARNING);
			}
			else {
				aMessageList.add(message);
				return false;
			}
		}

		return true;
	}

	private boolean validateCarModelSet(
			BCiSessionUser aSessionUser,
			BCcCarModelSetEO aCarModelSetEO,
			BCcProtocolTypeEO aProtocolTypeEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcDataId aMarketMandantId,
			Date aValidSince,
			List<String> aMessageList,
			boolean aThrowException) {

		BCcDataId protocolBaseConditionId = aProtocolBaseConditionEO.getProtocolBaseConditionId();

		validateValue(
				aCarModelSetEO,
				aProtocolBaseConditionEO.getCarModelSet(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CAR_MODEL_SET_ID_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolBaseConditionCarModelSetFieldPermissionLevel(
						aSessionUser,
						protocolBaseConditionId),
				BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.CAR_MODEL_SET);

		if (aCarModelSetEO != null) {
			BCsFacadeValidationUtils.validateDataOriginContext(aProtocolBaseConditionEO.getOriginType(), aCarModelSetEO, false, true);

			if (!aMarketMandantId.equals(aCarModelSetEO.getMarketMandant().getMarketMandantId())) {

				throw new IllegalArgumentException(
						"Car model set connected to protocol base condition should have same market mandant as protocol type connected to protocol base condition!");
			}

			BCnCarModelType carModelSetType = aProtocolTypeEO.getCarModelSetType().getCarModelSetType();

			if (!carModelSetType.equals(aCarModelSetEO.getCarModelSetType())) {
				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOLBASECONDITION_FACADE_INVALIDCARMODESETTYPE);

				if (aThrowException) {
					throw validationException(
							BCcgFacadeTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_BASE_DATA_OTO.CAR_MODEL_SET,
							message,
							BCnMessageType.WARNING);
				}
				else {
					aMessageList.add(message);
					return false;
				}
			}
		}

		return true;
	}

	private Date resolveMinimalProtocolBaseConditionValidSince(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		if (aSourceProtocolBaseConditionEO == null) {
			if (aProtocolBaseConditionEO != null && aProtocolBaseConditionEO.getProtocolBaseConditionId() != null) {
				boolean isReferenced = protocolDAO.resolveIsProtocolBaseConditionReferenced(aProtocolBaseConditionEO.getProtocolBaseConditionId());
				if (isReferenced) {
					Date maximalPromoCodeValidSince = aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
							.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
							.map(BCcPromoCodeEO::getValidSince)
							.max(Comparable::compareTo)
							.orElse(null);

					return maximalPromoCodeValidSince;
				}
			}
			return null;
		}
		else {
			boolean isReferenced = protocolDAO.resolveIsProtocolBaseConditionReferenced(aSourceProtocolBaseConditionEO.getProtocolBaseConditionId());

			if (isReferenced) {
				Date currentDate = BCsDateTimeUtils.createCurrentDate();
				return normalizeValidSince(currentDate, 1);
			}

			return normalizeValidSince(aSourceProtocolBaseConditionEO.getValidSince(), 1);
		}
	}

	private Date resolveMaximalProtocolBaseConditionValidSince(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		if (aSourceProtocolBaseConditionEO == null) {
			if (aProtocolBaseConditionEO != null && aProtocolBaseConditionEO.getProtocolBaseConditionId() != null) {
				boolean isReferenced = protocolDAO.resolveIsProtocolBaseConditionReferenced(aProtocolBaseConditionEO.getProtocolBaseConditionId());

				if (isReferenced) {
					return aProtocolBaseConditionEO.getValidSince();
				}
			}
			return null;
		}
		else {
			return normalizeValidSince(aSourceProtocolBaseConditionEO.getValidUntil());
		}
	}

	private Date resolveMinimalProtocolBaseConditionValidUntil(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		if (aSourceProtocolBaseConditionEO == null) {
			if (aProtocolBaseConditionEO != null && aProtocolBaseConditionEO.getProtocolBaseConditionId() != null) {
				boolean isReferenced = protocolDAO.resolveIsProtocolBaseConditionReferenced(aProtocolBaseConditionEO.getProtocolBaseConditionId());

				if (isReferenced) {
					return aProtocolBaseConditionEO.getValidUntil();
				}

				if (aProtocolBaseConditionEO.getNextProtocolBaseCondition() != null) {
					Date validSince = aProtocolBaseConditionEO.getNextProtocolBaseCondition().getValidSince();
					return normalizeValidUntil(validSince);
				}
			}
		}
		else {
			boolean isReferenced = protocolDAO.resolveIsProtocolBaseConditionReferenced(aSourceProtocolBaseConditionEO.getProtocolBaseConditionId());

			if (isReferenced) {
				Date currentDate = BCsDateTimeUtils.createCurrentDate();
				return normalizeValidUntil(currentDate, 1);
			}
		}

		return null;
	}

	private Date resolveMaximalProtocolBaseConditionValidUntil(
			BCcDataId aMarketMandantId,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		if (aSourceProtocolBaseConditionEO == null) {
			if (aProtocolBaseConditionEO != null && aProtocolBaseConditionEO.getProtocolBaseConditionId() != null) {
				boolean isReferenced = protocolDAO.resolveIsProtocolBaseConditionReferenced(aProtocolBaseConditionEO.getProtocolBaseConditionId());

				Date minimalPromoCodeValidUntil = null;
				if (isReferenced) {
					minimalPromoCodeValidUntil = aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
							.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
							.map(BCcPromoCodeEO::getValidUntil)
							.min(Comparable::compareTo)
							.orElse(null);
				}
				Date minimalValidUntilForOrigin = resolveMaximalProtocolBaseConditionValidUntilForOriginType(
						aMarketMandantId,
						aProtocolBaseConditionEO);
				return BCsCommonUtils.resolveMinValue(minimalPromoCodeValidUntil, minimalValidUntilForOrigin);
			}
		}
		Date minimalValidUntilForOrigin = resolveMaximalProtocolBaseConditionValidUntilForOriginType(
				aMarketMandantId,
				aProtocolBaseConditionEO);
		return minimalValidUntilForOrigin;
	}

	private Date resolveMaximalProtocolBaseConditionValidUntilForOriginType(
			BCcDataId aMarketMandantId,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {

		if (aProtocolBaseConditionEO == null || aProtocolBaseConditionEO.getOriginType() == null
				|| !aProtocolBaseConditionEO.getOriginType().isMigration()) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aMarketMandantId);

		return normalizeValidUntil(systemConfigurationEO.getMaximalMigratedProtocolBaseConditionValidUntil());

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.UPLOAD_PROTOCOL_BASE_CONDITION_DATA, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolBaseConditionEO.class, idParamName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public void uploadProtocolBaseConditionData(BCcDataId aProtocolBaseConditionId, BCcDataId aDocumentId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
				aProtocolBaseConditionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

		protocolBaseConditionEO.setChangeTimestamp(aChangeTimestamp);
		if (!BCsObjectUtils.objectsEqual(protocolBaseConditionEO.getDocument(), documentEO)) {
			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			protocolBaseConditionEO.setDocument(documentEO);
			protocolBaseConditionEO.setChangedBy(userEO);
			protocolBaseConditionEO.setChangedAt(currentDate);

			protocolCoreService.generateProtocolBaseConditions(aProtocolBaseConditionId);
			protocolCoreService.generateProtocolBaseConditionHistory(protocolBaseConditionEO.getProtocolBaseConditionId());

			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_BASE_CONDITION_UPDATE,
					protocolBaseConditionEO.getDataId());
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiProtocolBehaviorInfoOTO getProtocolBehaviorInfo(BCcDataId aProtocolTypeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiSessionUser sessionUser = getSessionUser();

		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolTypeId, LockMode.NONE);

		BCcMarketMandantEO marketMandantEO = protocolTypeEO.getMarketMandant();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				sessionUser,
				false);
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCiProtocolBehaviorInfoOTO protocolBehaviorInfoOTO = protocolBaseConditionTOHelper.fillProtocolBehaviorInfoOTO(
				new BCcgdProtocolBehaviorInfoOTO(),
				protocolTypeEO);

		return protocolBehaviorInfoOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.GENERATE_PROTOCOL_BASE_CONDITION_TEMPLATE, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCcDataId getProtocolBaseConditionTemplate(BCcDataId aProtocolBaseConditionId) {
		return createProtocolBaseConditionTemplate(aProtocolBaseConditionId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.GENERATE_PROTOCOL_BASE_CONDITION_TEMPLATE, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public String getProtocolBaseConditionTemplateAsyncProcess(BCcDataId aProtocolBaseConditionId) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolBaseConditionTemplate(
				aProtocolBaseConditionId,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolBaseConditionTemplate(
			BCcDataId aProtocolBaseConditionId,
			BCcProcessTask<BCcDataId> aProcessTask) {

//		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
//		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
//		BCcCarModelSetEO carModelSetEO = protocolBaseConditionEO.getCarModelSet();
//		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
//
//		final BCnProtocolBaseConditionTemplateType customerContractConditionTemplateType = BCnProtocolBaseConditionTemplateType.CAR_MODEL_SET;
//		BCcMandantEO mandantEO = protocolTypeEO.getMandant();
//
//		BCcDataId docId = getDataReportExecutor().generateReport(
//				protocolBaseConditionTemplateReportService,
//				aProcessTask,
//				() -> protocolBaseConditionTOResolver.resolveProtocolBaseConditionTemplateReportData(
//						carModelSetEO == null ? null : carModelSetEO.getCarModelSetId(),
//						mandantEO,
//						customerContractConditionTemplateType,
//						Collections.singletonList(protocolTypeEO.getProtocolTypeId())));
//		return docId;

		BCcDataId docId = getDataReportExecutor().generateReport(
				protocolBaseConditionTemplateReportService,
				aProcessTask,
				() -> protocolBaseConditionTOResolver.resolveProtocolBaseConditionTemplateReportData(aProtocolBaseConditionId));
		return docId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_BASE_CONDITION_DATA, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCcDataId getProtocolBaseConditionDataExport(BCcDataId aProtocolBaseConditionId) {
		return createProtocolBaseConditionDataExport(aProtocolBaseConditionId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_BASE_CONDITION_DATA, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public String getProtocolBaseConditionDataExportAsyncProcess(BCcDataId aProtocolBaseConditionId) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolBaseConditionDataExport(
				aProtocolBaseConditionId,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolBaseConditionDataExport(
			BCcDataId aProtocolBaseConditionId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				protocolBaseConditionTemplateReportService,
				aProcessTask,
				() -> protocolBaseConditionTOResolver.resolveProtocolBaseConditionTemplateReportData(aProtocolBaseConditionId));
		return docId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_BASE_CONDITION_STATE, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiProcessAwareModificationResultOTO modifyProtocolBaseConditionState(
			BCcDataId aProtocolBaseConditionId,
			BCnProtocolBaseConditionState aProtocolBaseConditionState,
			Long aChangeTimeStamp,
			List<String> aConfirmedMessageCodeList) {

		boolean fixInvalidProtocolCarModelsNeeded = getTransactionalConcurrencyMediator().execute(
				() -> modifyProtocolBaseConditionState(aProtocolBaseConditionId, aProtocolBaseConditionState, aChangeTimeStamp),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Protocol base condition state modification");

		BCiProcessAwareModificationResultOTO modificationResultOTO = getTransactionalConcurrencyMediator().execute(
				() -> resolveProtocolBaseConditionStateResult(aProtocolBaseConditionId, fixInvalidProtocolCarModelsNeeded),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Protocol car models invalidation");

		return modificationResultOTO;
	}

	private boolean modifyProtocolBaseConditionState(
			BCcDataId aProtocolBaseConditionId,
			BCnProtocolBaseConditionState aProtocolBaseConditionState,
			Long aChangeTimeStamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
				aProtocolBaseConditionId,
				LockMode.PESSIMISTIC_WRITE);

		boolean fixInvalidProtocolCarModelsNeeded = false;
		if (!protocolBaseConditionEO.getState().isReleased() && aProtocolBaseConditionState.isReleased()
				&& protocolBaseConditionEO.getPreviousProtocolBaseCondition() != null) {

			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			Date minimalValidSince = normalizeValidSince(currentDate, 1);
			if (protocolBaseConditionEO.getValidSince().before(minimalValidSince)) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLBASECONDITION_SPLITTEDPROTOCOLBASECONDITIONT),
						BCnMessageType.ERROR);
			}

			BCcProtocolBaseConditionEO previousProtocolBaseConditionEO = protocolBaseConditionEO.getPreviousProtocolBaseCondition();

			Date normalizedValidUntil = normalizeValidUntil(protocolBaseConditionEO.getValidSince(), -1);
			previousProtocolBaseConditionEO.setValidUntil(normalizedValidUntil);
			protocolCoreService.generateProtocolBaseConditionHistory(previousProtocolBaseConditionEO.getProtocolBaseConditionId());

			previousProtocolBaseConditionEO.setNextProtocolBaseCondition(null);
			protocolBaseConditionEO.setPreviousProtocolBaseCondition(null);
			fixInvalidProtocolCarModelsNeeded = true;
		}

		boolean changed = updateValue(
				aProtocolBaseConditionState,
				protocolBaseConditionEO.getState(),
				protocolBaseConditionEO::setState,
				false);
		if (changed) {
			BCcDataModificationContext modificationContext = createModificationContext(getSessionUser());
			protocolBaseConditionEO.setChangedAt(modificationContext.getModificationDate());
			protocolBaseConditionEO.setChangedBy(modificationContext.getModificationUser());
			protocolBaseConditionEO.setChangeTimestamp(aChangeTimeStamp);

			protocolCoreService.generateProtocolBaseConditionHistory(protocolBaseConditionEO.getProtocolBaseConditionId());
			protocolCoreService.updateProtocolBaseConditionState(modificationContext, protocolBaseConditionEO.getProtocolBaseConditionId());

			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_BASE_CONDITION_UPDATE,
					protocolBaseConditionEO.getProtocolBaseConditionId());
		}

		return fixInvalidProtocolCarModelsNeeded;

	}

	private BCiProcessAwareModificationResultOTO resolveProtocolBaseConditionStateResult(
			BCcDataId aProtocolBaseConditionId,
			boolean aFixInvalidProtocolCarModelsNeeded) {

		BCiMessageOTO messageOTO = null;
		String processId = null;

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		if (aFixInvalidProtocolCarModelsNeeded) {

			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
					aProtocolBaseConditionId,
					LockMode.NONE);

			/* HPTASK simon.kohout 18.07.2024 11:04 use only getProtocolIdList */
			List<BCcProtocolEO> affectedProtocolList = protocolDAO.getProtocolList(
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					BCcDateRange.of(protocolBaseConditionEO.getValidSince(), null),
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					List.of(protocolBaseConditionEO.getProtocolType().getProtocolTypeId()),
					null,
					null,
					null,
					true,
					BCnProtocolState.getOpenStates());

			if (!affectedProtocolList.isEmpty()) {

				List<BCcDataId> protocolIdList = affectedProtocolList.stream().map(BCcProtocolEO::getProtocolId).collect(Collectors.toList());
				processId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask -> {
					BCiProgressHolder progressHolder = new BCcProgressHolder(aProcessTask, protocolIdList.size());
					BCsConcurrencyUtils.executeInPagedBatch(
							(BCcDataId aLastId, Integer aRecordCount) -> protocolIdList,
							aProtocolId -> {
								progressHolder.update();
								protocolCoreService.fixInvalidProtocolCarModels(aProtocolId);
							},
							protocolIdList.size() + 1,
							1,
							getTransactionalOptimisticConcurrencyMediator(), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);
				});

				messageOTO = protocolBaseConditionTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.INFO,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.PROTOCOLBASECONDITION_FASADE_PROTOCOLINCONSISTENCIESFIXMESS,
								protocolBaseConditionEO.getProtocolType().getProtocolTypeName()));
			}
		}

		return protocolBaseConditionTOHelper.fillProcessAwareModificationResultOTO(
				new BCcgdProcessAwareModificationResultOTO(),
				true,
				messageOTO,
				null,
				processId,
				processId != null ? BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLBASECONDITION_FASADE_PROTOCOLCARMODELSFIXPROCESS) : null,
				processId != null);

	}

	/* Car Model */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiProtocolBaseConditionCarModelBrowseViewOTO getProtocolBaseConditionCarModelBrowseView(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateProtocolBaseConditionCarModelListTransaction(sessionUser, aTransactionId, aProtocolBaseConditionId);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		List<BCiProtocolBaseConditionCarModelFlatItemOTO> protocolBaseConditionCarModelFlatItemList = protocolDAO.getProtocolBaseConditionCarModelItemList(
				aProtocolBaseConditionId,
				aTransactionId,
				aDataFilter);
		Long protocolBaseConditionCarModelCount = protocolDAO.getProtocolBaseConditionCarModelItemCount(
				aProtocolBaseConditionId,
				aTransactionId,
				aDataFilter);

		List<BCiProtocolBaseConditionCarModelItemOTO> protocolBaseConditionCarModelItemList = protocolBaseConditionCarModelFlatItemList.stream()
				.map(e -> convertProtocolBaseConditionCarModelItem(sessionUser, protocolBaseConditionEO, aTransactionId, e))
				.collect(Collectors.toList());

		BCnCarModelDefinitionType carModelDefinitionType = BCnCarModelDefinitionType.resolveCarModelDefinitionType(protocolBaseConditionEO.getMarketMandant().getMandant().getMandant());

		BCnPermissionLevel protocolBaseConditionCarModelAddingPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelAddingPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);
		BCnPermissionLevel protocolBaseConditionCarModelDataModificationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelDataModificationPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);
		BCnPermissionLevel protocolBaseConditionCarModelListExportPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelListExportPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCiProtocolBaseConditionCarModelBrowseViewOTO protocolBaseConditionCarModelBrowseViewOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionCarModelBrowseViewOTO(
				new BCcgdProtocolBaseConditionCarModelBrowseViewOTO(),
				protocolBaseConditionCarModelItemList,
				protocolBaseConditionCarModelCount,
				carModelDefinitionType,
				protocolBaseConditionCarModelDataModificationPermissionLevel,
				protocolBaseConditionCarModelAddingPermissionLevel,
				protocolBaseConditionCarModelListExportPermissionLevel);
		return protocolBaseConditionCarModelBrowseViewOTO;
	}

	private BCiProtocolBaseConditionCarModelItemOTO convertProtocolBaseConditionCarModelItem(
			BCiSessionUser aSessionUser,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcDataId aTransactionId,
			BCiProtocolBaseConditionCarModelFlatItemOTO aProtocolBaseConditionCarModelFlatItemOTO) {

		if (aProtocolBaseConditionCarModelFlatItemOTO == null) {
			return null;
		}

		String currencySymbol = aProtocolBaseConditionEO.getMarket().getCurrency().getCurrencySymbol();

		BCcDataId protocolBaseConditionCarModelId = protocolCoreService.encodeProtocolBaseConditionCarModelDataId(
				aProtocolBaseConditionCarModelFlatItemOTO.getProtocolBaseConditionCarModelId(),
				aProtocolBaseConditionCarModelFlatItemOTO.getProtocolBaseConditionCarModelTransactionId());

		BCnPermissionLevel discountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelDefaultDiscountModificationPermissionLevel(
				aSessionUser,
				protocolBaseConditionCarModelId,
				aTransactionId);
		BCiBigDecimalCellValueOTO defaultDiscountOTO = protocolBaseConditionTOHelper.fillBigDecimalCellValueOTO(
				new BCcgdBigDecimalCellValueOTO(),
				aProtocolBaseConditionCarModelFlatItemOTO.getDefaultDiscount(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolBaseConditionCarModelFlatItemOTO.getOriginalDefaultDiscount(),
						aProtocolBaseConditionCarModelFlatItemOTO.getModifiedDefaultDiscount()),
				BCsCommonConsts.MINIMAL_DECIMAL_PROTOCOL_DISCOUNT,
				BCsCommonConsts.MAXIMAL_DECIMAL_PROTOCOL_DISCOUNT,
				aProtocolBaseConditionCarModelFlatItemOTO.getDefaultDiscountChangeDate(),
				discountModificationPermissionLevel);

		BCnPermissionLevel defaultDealerRestMarginModificationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelDefaultDealerRestMarginModificationPermissionLevel(
				aSessionUser,
				protocolBaseConditionCarModelId,
				aTransactionId);
		BCiBigDecimalCellValueOTO defaultDealerRestMarginOTO = protocolBaseConditionTOHelper.fillBigDecimalCellValueOTO(
				new BCcgdBigDecimalCellValueOTO(),
				aProtocolBaseConditionCarModelFlatItemOTO.getDefaultDealerRestMargin(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolBaseConditionCarModelFlatItemOTO.getOriginalDefaultDealerRestMargin(),
						aProtocolBaseConditionCarModelFlatItemOTO.getModifiedDefaultDealerRestMargin()),
				BCsCommonConsts.MINIMAL_DECIMAL_PROTOCOL_DEALER_REST_MARGIN,
				BCsCommonConsts.MAXIMAL_DECIMAL_PROTOCOL_DEALER_REST_MARGIN,
				aProtocolBaseConditionCarModelFlatItemOTO.getDefaultDealerRestMarginChangeDate(),
				defaultDealerRestMarginModificationPermissionLevel);

		BCnPermissionLevel defaultDealerRestMarginAmountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationPermissionLevel(
				aSessionUser,
				protocolBaseConditionCarModelId,
				aTransactionId);
		BCiBigDecimalCellValueOTO defaultDealerRestMarginAmountOTO = protocolBaseConditionTOHelper.fillBigDecimalCellValueOTO(
				new BCcgdBigDecimalCellValueOTO(),
				aProtocolBaseConditionCarModelFlatItemOTO.getDefaultDealerRestMarginAmount(),
				null,
				!BCsObjectUtils.objectsEqual(
						aProtocolBaseConditionCarModelFlatItemOTO.getOriginalDefaultDealerRestMarginAmount(),
						aProtocolBaseConditionCarModelFlatItemOTO.getModifiedDefaultDealerRestMarginAmount()),
				BCsCommonConsts.MINIMAL_DECIMAL_PROTOCOL_DEALER_REST_MARGIN_AMOUNT,
				null,
				aProtocolBaseConditionCarModelFlatItemOTO.getDefaultDealerRestMarginAmountChangeDate(),
				defaultDealerRestMarginAmountModificationPermissionLevel);

		BCnPermissionLevel protocolBaseConditionCarModelRemovingPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelRemovingPermissionLevel(
				aSessionUser,
				protocolBaseConditionCarModelId,
				aTransactionId);
		BCnPermissionLevel protocolBaseConditionCarModelVersionListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelVersionListViewingPermissionLevel(
				aSessionUser,
				protocolBaseConditionCarModelId,
				aTransactionId);
		BCnPermissionLevel protocolBaseConditionCarModelVersionModificationPermissionLevel = protocolSecurityResolver.resolveDefaultProtocolBaseConditionCarModelVersionModificationPermissionLevel(
				aSessionUser,
				protocolBaseConditionCarModelId,
				aTransactionId);

		BCigdProtocolBaseConditionCarModelItemOTO protocolBaseConditionCarModelItemOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionCarModelItemOTO(
				new BCcgdProtocolBaseConditionCarModelItemOTO(),
				aProtocolBaseConditionCarModelFlatItemOTO,
				protocolBaseConditionCarModelId,
				defaultDiscountOTO,
				defaultDealerRestMarginOTO,
				defaultDealerRestMarginAmountOTO,
				currencySymbol,
				protocolBaseConditionCarModelRemovingPermissionLevel,
				protocolBaseConditionCarModelVersionListViewingPermissionLevel, protocolBaseConditionCarModelVersionModificationPermissionLevel);

		return protocolBaseConditionCarModelItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolBaseConditionCarModelGridConfiguration(
			BCcDataId aProtocolBaseConditionId,
			BCnProtocolBaseConditionCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public String getProtocolBaseConditionCarModelBrowseExportAsyncProcess(
			BCcDataId aProtocolBaseConditionId, BCcDataId aTransactionId, BCiExportDataFilterITO<?> aFilter) {

		validateProtocolBaseConditionCarModelListTransaction(getSessionUser(), aTransactionId, aProtocolBaseConditionId);

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolBaseConditionCarModelBrowseExport(
				aProtocolBaseConditionId,
				aTransactionId,
				aFilter, aProcessTask));
		return pId;
	}

	/**
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aTransactionId transaction id
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createProtocolBaseConditionCarModelBrowseExport(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId, BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolBaseConditionCarModelItemList(
						aProtocolBaseConditionId,
						aTransactionId, dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DATA, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiStartTransactionResultOTO startProtocolBaseConditionCarModelTransaction(BCcDataId aProtocolBaseConditionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcTransactionEO transactionEO = createTransaction(
				sessionUser,
				BCnTransactionContext.PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST,
				null,
				aProtocolBaseConditionId);

		BCigdStartTransactionResultOTO startTransactionResultOTO = protocolBaseConditionTOHelper.fillStartTransactionResultOTO(
				new BCcgdStartTransactionResultOTO(),
				transactionEO,
				false);
		return startTransactionResultOTO;
	}

	private void validateProtocolBaseConditionCarModelListTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCcDataId aProtocolBaseConditionId) {
		validateTransaction(
				aSessionUser,
				aTransactionId,
				BCnTransactionContext.PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST,
				null,
				aProtocolBaseConditionId);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolBaseConditionCarModelModificationResultOTO modifyProtocolBaseConditionCarModelDefaultDiscount(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId,
			BigDecimal aDefaultDiscount,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelDefaultDiscountModificationPermissionLevel(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify discount!");
		}

		BCiProtocolBaseConditionCarModelModificationResultOTO protocolBaseConditionCarModelModificationResultOTO = modifyProtocolBaseConditionCarModelValue(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aProtocolBaseConditionCarModelTransactionEO -> {

					aProtocolBaseConditionCarModelTransactionEO.setDefaultDiscount(aDefaultDiscount);
					if (aDefaultDiscount == null) {
						aProtocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMargin(null);
						aProtocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMarginAmount(null);
					}
					return aProtocolBaseConditionCarModelTransactionEO;
				});

		return protocolBaseConditionCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolBaseConditionCarModelModificationResultOTO modifyProtocolBaseConditionCarModelDefaultDealerRestMargin(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId,
			BigDecimal aDefaultDealerRestMargin,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelDefaultDealerRestMarginModificationPermissionLevel(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify dealer rest margin!");
		}

		BCiProtocolBaseConditionCarModelModificationResultOTO protocolBaseConditionCarModelModificationResultOTO = modifyProtocolBaseConditionCarModelValue(
				getSessionUser(),
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aProtocolBaseConditionCarModelTransactionEO -> {

					if (aDefaultDealerRestMargin != null) {
						aProtocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMarginAmount(null);
					}
					aProtocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMargin(aDefaultDealerRestMargin);
					return aProtocolBaseConditionCarModelTransactionEO;
				}
		);

		return protocolBaseConditionCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolBaseConditionCarModelModificationResultOTO modifyProtocolBaseConditionCarModelDefaultDealerRestMarginAmount(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId,
			BigDecimal aDefaultDealerRestMarginAmount,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationPermissionLevel(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify dealer rest margin amount!");
		}

		BCiProtocolBaseConditionCarModelModificationResultOTO protocolBaseConditionCarModelModificationResultOTO = modifyProtocolBaseConditionCarModelValue(
				getSessionUser(),
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aProtocolBaseConditionCarModelTransactionEO -> {

					if (aDefaultDealerRestMarginAmount != null) {
						aProtocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMargin(null);
					}
					aProtocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMarginAmount(aDefaultDealerRestMarginAmount);
					return aProtocolBaseConditionCarModelTransactionEO;
				});

		return protocolBaseConditionCarModelModificationResultOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_BASE_CONDITION_CAR_MODEL, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiProtocolBaseConditionCarModelModificationResultOTO addCarModel(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aCarModelId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateProtocolBaseConditionCarModelListTransaction(sessionUser, aTransactionId, aProtocolBaseConditionId);

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);

		Set<BCcDataId> carModelIdSet = resolveEffectiveCarModelIdSet(protocolBaseConditionEO, aTransactionId);
		carModelIdSet.add(carModelEO.getCarModelId());
		carCoreService.validateCarModelSet(carModelIdSet, true);

		BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO = protocolDAO.findProtocolBaseConditionCarModelTransaction(
				aProtocolBaseConditionId,
				aCarModelId,
				aTransactionId);
		if (protocolBaseConditionCarModelTransactionEO == null) {
			protocolBaseConditionCarModelTransactionEO = new BCcProtocolBaseConditionCarModelTransactionEO();
			protocolBaseConditionCarModelTransactionEO.setProtocolBaseCondition(protocolBaseConditionEO);
			protocolBaseConditionCarModelTransactionEO.setProtocolBaseConditionCarModel(null);
			protocolBaseConditionCarModelTransactionEO.setCarModel(carModelEO);
			protocolBaseConditionCarModelTransactionEO.setTransaction(transactionEO);
		}
		else {
			if (!protocolBaseConditionCarModelTransactionEO.isDeleted()) {
				throw new IllegalArgumentException("Model is already added");
			}
		}

		protocolBaseConditionCarModelTransactionEO.setDefaultDiscount(null);
		protocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMargin(null);
		protocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMarginAmount(null);
		protocolBaseConditionCarModelTransactionEO.setDefaultCarModelVersion(null);
		protocolBaseConditionCarModelTransactionEO.setDefaultCarModelVersionDefined(false);

		if (protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModelTransactionId() == null) {
			protocolDAO.insertProtocolBaseConditionCarModelTransaction(protocolBaseConditionCarModelTransactionEO);
		}
		protocolDAO.flush();

		BCigdProtocolBaseConditionCarModelModificationResultOTO protocolBaseConditionCarModelModificationResultOTO = resolveProtocolBaseConditionCarModelModificationResult(
				sessionUser,
				protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModel(),
				protocolBaseConditionCarModelTransactionEO,
				protocolBaseConditionEO,
				transactionEO);
		return protocolBaseConditionCarModelModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_BASE_CONDITION_CAR_MODEL, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId,
			String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		validateProtocolBaseConditionCarModelListTransaction(getSessionUser(), aTransactionId, aProtocolBaseConditionId);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);

		Set<BCcDataId> carModelIdSet = resolveEffectiveCarModelIdSet(protocolBaseConditionEO, aTransactionId);
		List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(
				protocolBaseConditionEO.getMarketMandantId(),
				null,
				null,
				List.of(BCnCarModelType.MANUAL),
				null,
				null,
				null, carModelIdSet,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> carModelOTOList = carModelList.stream()
				.map(e -> protocolBaseConditionTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getCarModelId(), e.getCarModelName()))
				.collect(Collectors.toList());

		return carModelOTOList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolBaseConditionCarModelModificationResultOTO removeCarModel(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelRemovingPermissionLevel(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to remove car model!");
		}

		BCiProtocolBaseConditionCarModelModificationResultOTO protocolBaseConditionCarModelModificationResultOTO = modifyProtocolBaseConditionCarModelValue(
				getSessionUser(),
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aProtocolBaseConditionCarModelTransactionEO -> {
					if (aProtocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModel() == null) {
						BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
						protocolDAO.deleteProtocolBaseConditionCarModelTransaction(aProtocolBaseConditionCarModelTransactionEO);
						return null;
					}

					aProtocolBaseConditionCarModelTransactionEO.setDeleted(true);
					aProtocolBaseConditionCarModelTransactionEO.setDefaultDiscount(null);
					aProtocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMargin(null);
					aProtocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMarginAmount(null);
					aProtocolBaseConditionCarModelTransactionEO.setDefaultCarModelVersionDefined(null);
					aProtocolBaseConditionCarModelTransactionEO.setDefaultCarModelVersion(null);
					return aProtocolBaseConditionCarModelTransactionEO;
				});

		return protocolBaseConditionCarModelModificationResultOTO;
	}

	private Set<BCcDataId> resolveEffectiveCarModelIdSet(BCcProtocolBaseConditionEO aProtocolBaseConditionEO, BCcDataId aTransactionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		List<BCcDataId> carModelIdList = carModelDAO.getCarModelIdList(null, aProtocolBaseConditionEO.getCarModelSet().getCarModelSetId());

		List<BCcProtocolBaseConditionCarModelTransactionEO> protocolBaseConditionCarModelTransactionList = protocolDAO.getProtocolBaseConditionCarModelTransactionList(
				aProtocolBaseConditionEO.getProtocolBaseConditionId(),
				aTransactionId,
				false);

		Set<BCcDataId> carModelIdSet = Stream.of(carModelIdList.stream(), protocolBaseConditionCarModelTransactionList.stream().map(e -> {
			if (e.getCarModel() != null) {
				return e.getCarModel().getCarModelId();
			}
			return e.getProtocolBaseConditionCarModel().getCarModel().getCarModelId();
		})).flatMap(e -> e).collect(Collectors.toSet());
		return carModelIdSet;
	}

	/* Protocol base condition car model versions */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCarModelVersionListDetailOTO getProtocolBaseConditionCarModelVersionListDetail(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelVersionListViewingPermissionLevel(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to execute this action!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcDataId carModelVersionId;
		BCcCarModelEO carModelEO;
		BCcDataId protocolBaseConditionCarModelId = resolveProtocolBaseConditionCarModelId(aProtocolBaseConditionCarModelId);
		BCcDataId protocolBaseConditionCarModelTransactionId = resolveProtocolBaseConditionCarModelTransactionId(
				aProtocolBaseConditionCarModelId,
				aTransactionId);
		if (protocolBaseConditionCarModelTransactionId != null) {
			BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO = protocolDAO.getProtocolBaseConditionCarModelTransaction(
					protocolBaseConditionCarModelTransactionId,
					LockMode.NONE);

			if (protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModel() != null) {
				carModelEO = protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModel().getCarModel();
			}
			else {
				carModelEO = protocolBaseConditionCarModelTransactionEO.getCarModel();
			}

			if (Boolean.TRUE.equals(protocolBaseConditionCarModelTransactionEO.getDefaultCarModelVersionDefined())) {
				carModelVersionId = protocolBaseConditionCarModelTransactionEO.getDefaultCarModelVersion() != null
						? protocolBaseConditionCarModelTransactionEO.getDefaultCarModelVersion().getCarModelVersionId()
						: null;
			}
			else {
				carModelVersionId =
						carModelEO.getDefaultCarModelVersion() != null ? carModelEO.getDefaultCarModelVersion().getCarModelVersionId() : null;
			}
		}
		else {
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelId,
					LockMode.NONE);
			carModelEO = protocolBaseConditionCarModelEO.getCarModel();
			carModelVersionId = protocolCoreService.resolveDefaultCarModelVersion(aProtocolBaseConditionCarModelId);
		}

		BCcCarModelVersionEO carModelVersionEO =
				carModelVersionId != null ? carModelDAO.getCarModelVersion(carModelVersionId, LockMode.NONE) : null;

		BCnPermissionLevel defaultCarModelVersionModificationPermissionLevel = protocolSecurityResolver.resolveDefaultProtocolBaseConditionCarModelVersionModificationPermissionLevel(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aTransactionId);

		BCiCarModelVersionListDetailOTO carModelVersionListDetailOTO = carModelTOResolver.getCarModelVersionListDetail(
				carModelEO,
				carModelVersionEO,
				defaultCarModelVersionModificationPermissionLevel);
		return carModelVersionListDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCarModelVersionBrowseViewOTO getProtocolBaseConditionCarModelVersionBrowseView(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelVersionListViewingPermissionLevel(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to execute this action!");
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId protocolBaseConditionCarModelId = resolveProtocolBaseConditionCarModelId(aProtocolBaseConditionCarModelId);
		BCcDataId protocolBaseConditionCarModelTransactionId = resolveProtocolBaseConditionCarModelTransactionId(
				aProtocolBaseConditionCarModelId,
				aTransactionId);

		List<BCiCarModelVersionItemOTO> carModelVersionItemList = protocolDAO.getProtocolBaseConditionCarModelVersionItemList(
				protocolBaseConditionCarModelId,
				protocolBaseConditionCarModelTransactionId,
				aDataFilter);
		Long carModelVersionItemCount = protocolDAO.getProtocolBaseConditionCarModelVersionItemCount(
				protocolBaseConditionCarModelId,
				protocolBaseConditionCarModelTransactionId,
				aDataFilter);

		BCnPermissionLevel protocolBaseConditionCarModelVersionListExportPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelVersionListExportPermissionLevel(
				sessionUser,
				aProtocolBaseConditionCarModelId,
				aTransactionId);

		BCigdCarModelVersionBrowseViewOTO carModelVersionBrowseViewOTO = carModelTOHelper.fillCarModelVersionBrowseViewOTO(
				new BCcgdCarModelVersionBrowseViewOTO(),
				carModelVersionItemList,
				carModelVersionItemCount,
				protocolBaseConditionCarModelVersionListExportPermissionLevel);
		return carModelVersionBrowseViewOTO;
	}

	private BCcDataId resolveProtocolBaseConditionCarModelId(BCcDataId aProtocolBaseConditionCarModelId) {
		BCiProtocolCoreService.BCiProtocolBaseConditionCarModelDataId protocolBaseConditionCarModelDataId = protocolCoreService.decodeProtocolBaseConditionCarModelDataId(
				aProtocolBaseConditionCarModelId);
		return protocolBaseConditionCarModelDataId.getProtocolBaseConditionCarModelId();
	}

	private BCcDataId resolveProtocolBaseConditionCarModelTransactionId(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId) {

		if (aTransactionId == null) {
			return null;
		}

		BCiProtocolCoreService.BCiProtocolBaseConditionCarModelDataId protocolBaseConditionCarModelDataId = protocolCoreService.decodeProtocolBaseConditionCarModelDataId(
				aProtocolBaseConditionCarModelId);
		if (protocolBaseConditionCarModelDataId.isCompositeId()) {
			return protocolBaseConditionCarModelDataId.getProtocolBaseConditionCarModelTransactionId();
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO = protocolDAO.findProtocolBaseConditionCarModelTransaction(
				protocolBaseConditionCarModelDataId.getProtocolBaseConditionCarModelId(),
				aTransactionId);
		return protocolBaseConditionCarModelTransactionEO != null
				? protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModelTransactionId()
				: null;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifyProtocolBaseConditionCarModelVersionGridConfiguration(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCnProtocolBaseConditionCarModelVersionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		BCcFilterBinaryCondition<BCnCarModelAttributeState> condition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.STATE,
				BCnComparisonOperator.EQUALS,
				BCnCarModelAttributeState.CLOSED);
		condition.setNegation(true);
		logicalNode.getChildList().add(condition);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcCarModelEO carModelEO;
		BCiProtocolCoreService.BCiProtocolBaseConditionCarModelDataId protocolBaseConditionCarModelDataId = protocolCoreService.decodeProtocolBaseConditionCarModelDataId(
				aProtocolBaseConditionCarModelId);
		if (protocolBaseConditionCarModelDataId.isCompositeId()) {
			BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO = protocolDAO.getProtocolBaseConditionCarModelTransaction(
					protocolBaseConditionCarModelDataId.getProtocolBaseConditionCarModelTransactionId(),
					LockMode.NONE);
			carModelEO = protocolBaseConditionCarModelTransactionEO.getCarModel();
		}
		else {
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelDataId.getProtocolBaseConditionCarModelId(),
					LockMode.NONE);
			carModelEO = protocolBaseConditionCarModelEO.getCarModel();
		}

		modifyGridConfiguration(
				aGridConfiguration,
				null,
				carModelTOResolver.createCarModelVersionGridExcludedFieldNameSet(carModelEO.getCarModelId()),
				null);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getProtocolBaseConditionCarModelVersionBrowseExportAsyncProcess(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId, BCiExportDataFilterITO<?> aFilter) {

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionCarModelVersionListExportPermissionLevel(
				getSessionUser(),
				aProtocolBaseConditionCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to execute this action!");
		}

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolBaseConditionCarModelVersionBrowseExport(
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				aFilter, aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolBaseConditionCarModelVersionBrowseExport(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId, BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId protocolBaseConditionCarModelId = resolveProtocolBaseConditionCarModelId(aProtocolBaseConditionCarModelId);
		BCcDataId protocolBaseConditionCarModelTransactionId = resolveProtocolBaseConditionCarModelTransactionId(
				aProtocolBaseConditionCarModelId,
				aTransactionId);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> protocolDAO.getProtocolBaseConditionCarModelVersionItemList(
						protocolBaseConditionCarModelId,
						protocolBaseConditionCarModelTransactionId,
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolBaseConditionCarModelModificationResultOTO modifyDefaultProtocolBaseConditionCarModelVersion(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionId,
			Long aChangeTimestamp) {

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveDefaultProtocolBaseConditionCarModelVersionModificationPermissionLevel(
				getSessionUser(),
				aProtocolBaseConditionCarModelId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to execute this action!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCiProtocolBaseConditionCarModelModificationResultOTO protocolBaseConditionCarModelModificationResultOTO = modifyProtocolBaseConditionCarModelValue(
				getSessionUser(),
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aProtocolBaseConditionCarModelTransactionEO -> {
					BCcCarModelVersionEO carModelVersionEO = null;
					if (aCarModelVersionId != null) {
						BCcCarModelEO carModelEO;
						if (aProtocolBaseConditionCarModelTransactionEO.getCarModel() != null) {
							carModelEO = aProtocolBaseConditionCarModelTransactionEO.getCarModel();
						}
						else {
							carModelEO = aProtocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModel().getCarModel();
						}

						carModelVersionEO = carModelDAO.getCarModelVersion(aCarModelVersionId, LockMode.NONE);
						if (!BCsObjectUtils.objectsEqual(carModelVersionEO.getCarModel(), carModelEO)) {
							throw new IllegalArgumentException(
									"Invalid car model version [" + aProtocolBaseConditionCarModelId + "/" + aCarModelVersionId + "]");
						}
					}

					aProtocolBaseConditionCarModelTransactionEO.setDefaultCarModelVersion(carModelVersionEO);
					aProtocolBaseConditionCarModelTransactionEO.setDefaultCarModelVersionDefined(true);
					return aProtocolBaseConditionCarModelTransactionEO;
				});
		return protocolBaseConditionCarModelModificationResultOTO;
	}

	private BCiProtocolBaseConditionCarModelModificationResultOTO modifyProtocolBaseConditionCarModelValue(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId,
			Long aChangeTimestamp,
			Function<BCcProtocolBaseConditionCarModelTransactionEO, BCcProtocolBaseConditionCarModelTransactionEO> aProtocolBaseConditionCarModelValueUpdater) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO;
		BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO;
		BCcProtocolBaseConditionEO protocolBaseConditionEO;

		BCiProtocolCoreService.BCiProtocolBaseConditionCarModelDataId protocolBaseConditionCarModelDataId = protocolCoreService.decodeProtocolBaseConditionCarModelDataId(
				aProtocolBaseConditionCarModelId);
		if (protocolBaseConditionCarModelDataId.isCompositeId()) {
			protocolBaseConditionCarModelTransactionEO = protocolDAO.getProtocolBaseConditionCarModelTransaction(
					protocolBaseConditionCarModelDataId.getProtocolBaseConditionCarModelTransactionId(),
					LockMode.NONE);
			protocolBaseConditionCarModelEO = protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModel() != null
					? protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModel()
					: null;
			protocolBaseConditionEO = protocolBaseConditionCarModelTransactionEO.getProtocolBaseCondition();
		}
		else {
			protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelDataId.getProtocolBaseConditionCarModelId(),
					LockMode.NONE);
			protocolBaseConditionCarModelTransactionEO = protocolDAO.findProtocolBaseConditionCarModelTransaction(
					aProtocolBaseConditionCarModelId,
					aTransactionId);
			protocolBaseConditionEO = protocolBaseConditionCarModelEO.getProtocolBaseCondition();
		}

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				aSessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST,
				null,
				protocolBaseConditionEO.getProtocolBaseConditionId());

		if (protocolBaseConditionCarModelTransactionEO == null) {

			protocolBaseConditionCarModelTransactionEO = new BCcProtocolBaseConditionCarModelTransactionEO();
			protocolBaseConditionCarModelTransactionEO.setProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
			protocolBaseConditionCarModelTransactionEO.setProtocolBaseCondition(null);
			protocolBaseConditionCarModelTransactionEO.setCarModel(null);
			protocolBaseConditionCarModelTransactionEO.setTransaction(transactionEO);

			protocolBaseConditionCarModelTransactionEO.setDefaultCarModelVersionDefined(protocolBaseConditionCarModelEO.isDefaultCarModelVersionDefined());
			protocolBaseConditionCarModelTransactionEO.setDefaultCarModelVersion(protocolBaseConditionCarModelEO.getDefaultCarModelVersion());
			protocolBaseConditionCarModelTransactionEO.setDefaultDiscount(protocolBaseConditionCarModelEO.getDefaultDiscount());
			protocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMargin(protocolBaseConditionCarModelEO.getDefaultDealerRestMargin());
			protocolBaseConditionCarModelTransactionEO.setDefaultDealerRestMarginAmount(protocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount());

			protocolBaseConditionCarModelTransactionEO.setOriginalChangeTimestamp(aChangeTimestamp);

			protocolBaseConditionCarModelTransactionEO = protocolDAO.insertProtocolBaseConditionCarModelTransaction(
					protocolBaseConditionCarModelTransactionEO);
		}

		if (protocolBaseConditionCarModelTransactionEO.isDeleted()) {
			throw new IllegalStateException("It is not possible to modify deleted protocol car model base condition transaction!");
		}

		if (protocolBaseConditionCarModelEO != null) {
			validateTransactionOptimisticLocking(
					protocolBaseConditionCarModelEO,
					protocolBaseConditionCarModelTransactionEO.getOriginalChangeTimestamp());
		}

		protocolBaseConditionCarModelTransactionEO = aProtocolBaseConditionCarModelValueUpdater.apply(protocolBaseConditionCarModelTransactionEO);

		protocolDAO.flush();

		BCiProtocolBaseConditionCarModelModificationResultOTO protocolBaseConditionCarModelModificationResultOTO = resolveProtocolBaseConditionCarModelModificationResult(
				aSessionUser,
				protocolBaseConditionCarModelEO,
				protocolBaseConditionCarModelTransactionEO,
				protocolBaseConditionEO,
				transactionEO);
		return protocolBaseConditionCarModelModificationResultOTO;
	}

	private BCigdProtocolBaseConditionCarModelModificationResultOTO resolveProtocolBaseConditionCarModelModificationResult(
			BCiSessionUser aSessionUser,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcProtocolBaseConditionCarModelTransactionEO aProtocolBaseConditionCarModelTransactionEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcTransactionEO aTransactionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiProtocolBaseConditionCarModelItemOTO protocolBaseConditionCarModelItemOTO = null;
		if (aProtocolBaseConditionCarModelTransactionEO != null) {
			BCiProtocolBaseConditionCarModelFlatItemOTO protocolBaseConditionCarModelFlatItemOTO = protocolDAO.getProtocolBaseConditionCarModelItem(
					aProtocolBaseConditionEO.getProtocolBaseConditionId(),
					aProtocolBaseConditionCarModelEO != null ? aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId() : null,
					aProtocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModelTransactionId(),
					aTransactionEO.getTransactionId());

			protocolBaseConditionCarModelItemOTO = convertProtocolBaseConditionCarModelItem(
					aSessionUser,
					aProtocolBaseConditionEO,
					aTransactionEO.getTransactionId(),
					protocolBaseConditionCarModelFlatItemOTO);
		}

		BCigdProtocolBaseConditionCarModelModificationResultOTO protocolBaseConditionCarModelModificationResultOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionCarModelModificationResultOTO(
				new BCcgdProtocolBaseConditionCarModelModificationResultOTO(),
				protocolBaseConditionCarModelItemOTO);
		return protocolBaseConditionCarModelModificationResultOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DATA, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolBaseConditionEO.class, idParamName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public void commitProtocolBaseConditionCarModelTransaction(BCcDataId aProtocolBaseConditionId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
				aProtocolBaseConditionId,
				LockMode.PESSIMISTIC_WRITE);
		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateProtocolBaseConditionCarModelListTransaction(sessionUser, aTransactionId, aProtocolBaseConditionId);

		List<BCcProtocolBaseConditionCarModelTransactionEO> protocolBaseConditionCarModelTransactionList = protocolDAO.getProtocolBaseConditionCarModelTransactionList(
				aProtocolBaseConditionId,
				aTransactionId,
				null);

		Set<BCcProtocolBaseConditionCarModelTransactionEO> newProtocolBaseConditionCarModelTransactionSet = new HashSet<>();
		List<BCcDataId> newCarModelIdList = new ArrayList<>();
		boolean dataChanged = false;
		for (BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO : protocolBaseConditionCarModelTransactionList) {
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModel();
			if (protocolBaseConditionCarModelEO != null) {
				if (protocolBaseConditionCarModelTransactionEO.isDeleted()) {
					throw new IllegalArgumentException("Model can not be deleted");
				}
				else {
					dataChanged =
							updateProtocolBaseConditionCarModel(sessionUser, protocolBaseConditionCarModelEO, protocolBaseConditionCarModelTransactionEO)
									|| dataChanged;
				}
			}
			else {
				if (protocolBaseConditionCarModelTransactionEO.isDeleted()) {
					continue;
				}
				newProtocolBaseConditionCarModelTransactionSet.add(protocolBaseConditionCarModelTransactionEO);
				newCarModelIdList.add(protocolBaseConditionCarModelTransactionEO.getCarModel().getCarModelId());

				dataChanged = true;
			}
		}

		if (!newProtocolBaseConditionCarModelTransactionSet.isEmpty()) {
			BCcCarModelSetEO carModelSetEO = protocolBaseConditionEO.getCarModelSet();
			List<BCcDataId> carModelIdList = carModelDAO.getCarModelIdList(null, carModelSetEO.getCarModelSetId());

			carModelIdList.addAll(newCarModelIdList);
			carModelTOResolver.updateCarModelSetItemCollection(
					carModelSetEO,
					carModelIdList,
					BCnPermissionLevel.ENABLED,
					aDataId -> BCnPermissionLevel.HIDDEN,
					false);

			Map<BCcDataId, BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelMap = protocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream().filter(
					e -> e.getProtocol() == null).collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

			for (BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO : newProtocolBaseConditionCarModelTransactionSet) {
				BCcCarModelEO carModelEO = protocolBaseConditionCarModelTransactionEO.getCarModel();

				BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolBaseConditionCarModelMap.get(
						carModelEO.getCarModelId());
				if (protocolBaseConditionCarModelEO == null) {
					throw new IllegalArgumentException("Car model is not part of base condition! [" + carModelEO.getCarModelId() + "]!");
				}

				updateProtocolBaseConditionCarModel(sessionUser, protocolBaseConditionCarModelEO, protocolBaseConditionCarModelTransactionEO);
			}
		}

		systemDAO.deleteTransaction(transactionEO);
		if (dataChanged) {

			BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			protocolBaseConditionEO.setChangedBy(currentUserEO);
			protocolBaseConditionEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());

			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_BASE_CONDITION_UPDATE,
					protocolBaseConditionEO.getDataId());

			/* HPTASK simon.kohout 12.12.2022 16:46 history? */
		}

	}

	private boolean updateProtocolBaseConditionCarModel(
			BCiSessionUser aSessionUser,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcProtocolBaseConditionCarModelTransactionEO aProtocolBaseConditionCarModelTransactionEO) {

		if (aProtocolBaseConditionCarModelTransactionEO.getOriginalChangeTimestamp() != null) {
			aProtocolBaseConditionCarModelEO.setChangeTimestamp(aProtocolBaseConditionCarModelTransactionEO.getOriginalChangeTimestamp());
		}

		boolean dataChanged = validateAndUpdateValue(
				aProtocolBaseConditionCarModelTransactionEO.getDefaultDiscount(),
				aProtocolBaseConditionCarModelEO.getDefaultDiscount(),
				!BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DISCOUNT_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolBaseConditionCarModelDefaultDiscountModificationPermissionLevel(
						aSessionUser,
						aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
						null),
				BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DISCOUNT_FIELD_NAME,
				aProtocolBaseConditionCarModelEO::setDefaultDiscount,
				false);
		dataChanged = validateAndUpdateValue(
				aProtocolBaseConditionCarModelTransactionEO.getDefaultDealerRestMargin(),
				aProtocolBaseConditionCarModelEO.getDefaultDealerRestMargin(),
				!BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolBaseConditionCarModelDefaultDealerRestMarginModificationPermissionLevel(
						aSessionUser,
						aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
						null),
				BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_FIELD_NAME,
				aProtocolBaseConditionCarModelEO::setDefaultDealerRestMargin,
				dataChanged);
		dataChanged = validateAndUpdateValue(
				aProtocolBaseConditionCarModelTransactionEO.getDefaultDealerRestMarginAmount(),
				aProtocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount(),
				!BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationPermissionLevel(
						aSessionUser,
						aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
						null),
				BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_DEALER_REST_MARGIN_AMOUNT_FIELD_NAME,
				aProtocolBaseConditionCarModelEO::setDefaultDealerRestMarginAmount,
				dataChanged);
		dataChanged = validateAndUpdateValue(
				aProtocolBaseConditionCarModelTransactionEO.getDefaultCarModelVersion(),
				aProtocolBaseConditionCarModelEO.getDefaultCarModelVersion(),
				!BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE,
				() -> protocolSecurityResolver.resolveDefaultProtocolBaseConditionCarModelVersionModificationPermissionLevel(
						aSessionUser,
						aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
						null),
				BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.DEFAULT_CAR_MODEL_VERSION_ID_FIELD_NAME,
				aProtocolBaseConditionCarModelEO::setDefaultCarModelVersion,
				dataChanged);
		dataChanged = validateAndUpdateValue(
				Boolean.TRUE.equals(aProtocolBaseConditionCarModelTransactionEO.getDefaultCarModelVersionDefined()),
				aProtocolBaseConditionCarModelEO.isDefaultCarModelVersionDefined(),
				!BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.IS_DEFAULT_CAR_MODEL_VERSION_DEFINED_NULLABLE,
				() -> protocolSecurityResolver.resolveDefaultProtocolBaseConditionCarModelVersionModificationPermissionLevel(
						aSessionUser,
						aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
						null),
				BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.IS_DEFAULT_CAR_MODEL_VERSION_DEFINED_FIELD_NAME,
				aProtocolBaseConditionCarModelEO::setDefaultCarModelVersionDefined,
				dataChanged);

		return dataChanged;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DATA, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public void rollbackProtocolBaseConditionCarModelTransaction(BCcDataId aProtocolBaseConditionId, BCcDataId aTransactionId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST,
				null,
				aProtocolBaseConditionId);
		systemDAO.deleteTransaction(transactionEO);
	}

	/* Protocol base condition option */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_CONDITION_OPTION_LIST, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiProtocolBaseConditionOptionBrowseViewOTO getProtocolBaseConditionOptionBrowseView(
			BCcDataId aProtocolBaseConditionId, BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCiProtocolBaseConditionOptionItemOTO> protocolBaseConditionOptionItemList = protocolDAO.getProtocolBaseConditionOptionItemList(
				aProtocolBaseConditionId, aDataFilter);

		Long protocolBaseConditionOptionItemCount = protocolDAO.getProtocolBaseConditionOptionItemCount(
				aProtocolBaseConditionId, aDataFilter);

		BCnPermissionLevel protocolBaseConditionOptionListExportPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionOptionListExportPermissionLevel(
				sessionUser, aProtocolBaseConditionId);

		BCiProtocolBaseConditionOptionBrowseViewOTO protocolBaseConditionOptionBrowseViewOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionOptionBrowseViewOTO(
				new BCcgdProtocolBaseConditionOptionBrowseViewOTO(),
				protocolBaseConditionOptionItemList,
				protocolBaseConditionOptionItemCount,
				protocolBaseConditionOptionListExportPermissionLevel);

		return protocolBaseConditionOptionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_CONDITION_OPTION_LIST, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolBaseConditionOptionGridConfiguration(
			BCcDataId aProtocolBaseConditionId,
			BCnProtocolBaseConditionOptionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_BASE_CONDITION_OPTION_LIST, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public String getProtocolBaseConditionOptionBrowseExportAsyncProcess(
			BCcDataId aProtocolBaseConditionId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolBaseConditionOptionBrowseExport(
				aProtocolBaseConditionId, aFilter, aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolBaseConditionOptionBrowseExport(
			BCcDataId aProtocolBaseConditionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolBaseConditionOptionItemList(
						aProtocolBaseConditionId,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_CONDITION_OPTION, paramName = PROTOCOL_BASE_CONDITION_OPTION_ID_PARAM_NAME)
	public BCiProtocolBaseConditionOptionDetailOTO getProtocolBaseConditionOptionDetail(
			BCcDataId aProtocolBaseConditionOptionId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionOptionEO protocolBaseConditionOptionEO = protocolDAO.getProtocolBaseConditionOption(
				aProtocolBaseConditionOptionId,
				LockMode.NONE);

		BCnPermissionLevel protocolBaseConditionOptionModificationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionOptionModificationPermissionLevel(
				sessionUser,
				aProtocolBaseConditionOptionId);

		BCiProtocolBaseConditionOptionDetailOTO protocolBaseConditionOptionDetailOTO = protocolBaseConditionTOHelper.fillProtocolBaseConditionOptionDetailOTO(
				new BCcgdProtocolBaseConditionOptionDetailOTO(),
				protocolBaseConditionOptionEO,
				protocolBaseConditionOptionModificationPermissionLevel);
		return protocolBaseConditionOptionDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_BASE_CONDITION_OPTION, paramName = "aProtocolBaseConditionOptionITO.protocolBaseConditionOptionId")
	@EntityLock(entityClass = BCcProtocolBaseConditionOptionEO.class, idParamName = "aProtocolBaseConditionOptionITO.protocolBaseConditionOptionId")
	public void modifyProtocolBaseConditionOption(BCiProtocolBaseConditionOptionITO aProtocolBaseConditionOptionITO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataId protocolBaseConditionOptionId = aProtocolBaseConditionOptionITO.getProtocolBaseConditionOptionId();

		BCcProtocolBaseConditionOptionEO protocolBaseConditionOptionEO = protocolDAO.getProtocolBaseConditionOption(
				protocolBaseConditionOptionId,
				LockMode.PESSIMISTIC_WRITE);

		protocolBaseConditionOptionEO.setDiscount(aProtocolBaseConditionOptionITO.getDiscount());
		protocolBaseConditionOptionEO.setDiscountAmount(null);
		protocolBaseConditionOptionEO.setChangeTimestamp(aProtocolBaseConditionOptionITO.getChangeTimestamp());

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_CONDITION, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public List<BCiProtocolBaseConditionHistoryItemOTO> getProtocolBaseConditionHistoryList(BCcDataId aProtocolBaseConditionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		List<BCiProtocolBaseConditionHistoryItemOTO> protocolBaseConditionHistoryList = protocolBaseConditionEO.getProtocolBaseConditionHistoryCollection().stream()
				.map(e -> protocolBaseConditionTOHelper.fillProtocolBaseConditionHistoryItemOTO(new BCcgdProtocolBaseConditionHistoryItemOTO(), e))
				.collect(Collectors.toList());

		return protocolBaseConditionHistoryList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.UPDATE_PROTOCOL_BASE_CONDITIONS)
	public void updateProtocolBaseConditions() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
				null, null, null, true, null, null);
		Set<BCcDataId> marketMandantIdSet = systemConfigurationList.stream().map(BCiMarketMandantDependentEO::getMarketMandantId)
				.collect(Collectors.toSet());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		getParallelStreamProvider().executeParallelOperations(
				marketMandantIdSet,
				aMarketMandantId -> getTransactionalConcurrencyMediator().execute(
						() ->
								BCnProtocolBaseConditionState.getReleasedStateSet().forEach(e -> updateProtocolBaseConditionStates(
										sessionUser,
										aMarketMandantId,
										currentDate,
										e)),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Base condition update!"),
				null);

	}

	private void updateProtocolBaseConditionStates(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Date aCurrentDate,
			BCnProtocolBaseConditionState aProtocolBaseConditionState) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDateRange validSince;
		BCcDateRange validUntil;
		Set<BCnProtocolBaseConditionState> protocolBaseConditionStateSet;
		if (BCnProtocolBaseConditionState.RELEASED.equals(aProtocolBaseConditionState)) {
			protocolBaseConditionStateSet = Set.of(BCnProtocolBaseConditionState.ACTIVE, BCnProtocolBaseConditionState.EXPIRED);
			validSince = BCcDateRange.of(aCurrentDate, null);
			validUntil = null;
		}
		else if (BCnProtocolBaseConditionState.ACTIVE.equals(aProtocolBaseConditionState)) {
			protocolBaseConditionStateSet = Set.of(BCnProtocolBaseConditionState.RELEASED, BCnProtocolBaseConditionState.EXPIRED);
			validSince = BCcDateRange.of(null, aCurrentDate);
			validUntil = BCcDateRange.of(aCurrentDate, null);
		}
		else if (BCnProtocolBaseConditionState.EXPIRED.equals(aProtocolBaseConditionState)) {
			protocolBaseConditionStateSet = Set.of(BCnProtocolBaseConditionState.RELEASED, BCnProtocolBaseConditionState.ACTIVE);
			validSince = null;
			validUntil = BCcDateRange.of(null, aCurrentDate);
		}
		else {
			return;
		}

		List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
				aMarketMandantId,
				null,
				null,
				null,
				validSince,
				validUntil,
				null,
				null,
				null,
				null,
				null,
				null,
				protocolBaseConditionStateSet,
				null);

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);
		for (BCcProtocolBaseConditionEO protocolBaseConditionEO : protocolBaseConditionList) {
			protocolCoreService.updateProtocolBaseConditionState(modificationContext, protocolBaseConditionEO.getProtocolBaseConditionId());
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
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

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				getSessionUser(),
				true);
		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiGeneralMarketMandantSecurityCondition protocolBaseConditionSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				protocolBaseConditionSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition protocolBaseConditionSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				protocolBaseConditionSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnProtocolBaseConditionState> getAvailableProtocolBaseConditionStateList(BCcDataId aProtocolBaseConditionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolBaseConditionEO protocolBaseConditionEO =
				aProtocolBaseConditionId != null ? protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE) : null;

		List<BCnProtocolBaseConditionState> protocolBaseConditionStateList = protocolBaseConditionStateResolver.resolveAvailableProtocolBaseConditionStateList(
				protocolBaseConditionEO);
		return protocolBaseConditionStateList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aProtocolBaseConditionId,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Date normalizedValidSince = normalizeValidSince(aValidSince);
		Date normalizedValidUntil = normalizeValidUntil(aValidUntil);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				getSessionUser(),
				false);
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		List<BCcPromoCodeEO> promoCodeList = protocolDAO.getPromoCodeList(
				marketMandantEO.getMarketMandantId(),
				null,
				null,
				BCcDateRange.of(null, normalizedValidSince),
				BCcDateRange.of(normalizedValidUntil, null));

		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoCodeList = promoCodeList.stream()
				.map(aPromoCodeEO -> protocolBaseConditionTOHelper.fillPromoCodeKeyValue(
						new BCcgdKeyValueOTO<>(), aPromoCodeEO))
				.collect(Collectors.toList());

		return availablePromoCodeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiProtocolTypeKeyValueOTO> getAvailableProtocolTypeList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aProtocolBaseConditionId,
			String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				getSessionUser(),
				false);
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		Set<BCnDataOriginType> compatibleOriginTypeSet = resolveCompatibleOriginTypeSetForProtocolType(
				marketMandantEO,
				aProtocolBaseConditionId);

		List<BCcProtocolTypeEO> protocolTypeList = protocolDAO.getProtocolTypeList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				marketMandantEO.getMarketMandantId(),
				compatibleOriginTypeSet,
				aSearchPattern);

		List<BCiProtocolTypeKeyValueOTO> availableProtocolTypeList = protocolTypeList.stream()
				.map(aProtocolTypeEO -> protocolBaseConditionTOHelper.fillProtocolTypeKeyValueOTO(
						new BCcgdProtocolTypeKeyValueOTO(),
						aProtocolTypeEO))
				.sorted(Comparator.comparing(BCiKeyValueOTO::getText))
				.collect(Collectors.toList());

		return availableProtocolTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelSetList(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolTypeId,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCiSessionUser sessionUser = getSessionUser();

		BCcProtocolBaseConditionEO protocolBaseConditionEO =
				aProtocolBaseConditionId == null ? null : protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolTypeId, LockMode.NONE);

		BCcMarketMandantEO marketMandantEO = protocolTypeEO.getMarketMandant();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolBaseConditionSecurityCondition(
				sessionUser,
				false);
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);
		if (protocolBaseConditionEO != null) {
			validateMarketMandant(
					marketMandantSecurityCondition.getMarketMandantCondition(),
					protocolBaseConditionEO.getProtocolType().getMarketMandant());
		}

		BCnCarModelType carModelSetType = protocolTypeEO.getCarModelSetType().getCarModelSetType();

		Set<BCnDataOriginType> compatibleOriginTypeSet = BCsFacadeValidationUtils.getCompatibleOriginTypeSet(
				protocolBaseConditionEO,
				false,
				true);

		Integer yearValidSince = BCsDateTimeUtils.createYearOfDate(
				aValidSince,
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		List<BCcCarModelSetEO> carModelSetList = carModelDAO.getCarModelSetList(
				marketMandantEO.getMarketMandantId(),
				compatibleOriginTypeSet,
				null,
				carModelSetType);

		List<BCiKeyValueOTO<BCcDataId, String>> availableProtocolTypeList = carModelSetList.stream()
				.sorted(Comparator.comparing(BCcCarModelSetEO::getYear, (o1, o2) -> {
					if (BCsObjectUtils.objectsEqual(yearValidSince, o1) == BCsObjectUtils.objectsEqual(yearValidSince, o2)) {
						return 0;
					}
					if (BCsObjectUtils.objectsEqual(yearValidSince, o1)) {
						return -1;
					}
					else {
						return 1;
					}
				}).thenComparingInt(BCcCarModelSetEO::getYear))
				.map(aCarModelSetEO -> carModelTOHelper.fillCarModelSetKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aCarModelSetEO))
				.collect(Collectors.toList());

		return availableProtocolTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiProtocolBaseConditionLeaserItemOTO> getAvailableProtocolBaseConditionLeaserList(
			BCcDataId aMarketId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				sessionUser,
				false);

		BCnCustomerCareType customerCareType = customerSecurityCondition.getCustomerCareType();

		List<BCcCustomerEO> customerList = customerDAO.getCustomerList(
				customerSecurityCondition.getMarketCondition(),
				aMarketId,
				customerSecurityCondition.getCustomerProtocolCondition(),
				aExcludedCustomerIdList == null ? null : aExcludedCustomerIdList.toArray(BCcDataId[]::new),
				customerCareType,
				null,
				null,
				null,
				null,
				true,
				null,
				null,
				null,
				null,
				null,
				null,
				aSearchPattern,
				1000);

		List<BCiProtocolBaseConditionLeaserItemOTO> protocolBaseConditionLeaserList = customerList.stream()
				.map(customer -> protocolBaseConditionTOHelper.fillProtocolBaseConditionLeaserItemOTO(
						new BCcgdProtocolBaseConditionLeaserItemOTO(), customer))
				.collect(Collectors.toList());

		return protocolBaseConditionLeaserList;
	}

	private Set<BCnDataOriginType> resolveCompatibleOriginTypeSetForProtocolType(
			BCcMarketMandantEO aMarketMandantEO,
			BCcDataId aProtocolBaseConditionId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCnDataOriginType originType;
		if (aProtocolBaseConditionId != null) {
			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
			BCsFacadeValidationUtils.validateMarketMandantContext(aMarketMandantEO, protocolBaseConditionEO.getProtocolType());

			originType = protocolBaseConditionEO.getOriginType();
		}
		else {
			originType = BCnDataOriginType.APPLICATION;
		}

		Set<BCnDataOriginType> compatibleOriginTypeSet = BCsFacadeValidationUtils.getCompatibleOriginTypeSet(originType, true, false);
		return compatibleOriginTypeSet;
	}

}