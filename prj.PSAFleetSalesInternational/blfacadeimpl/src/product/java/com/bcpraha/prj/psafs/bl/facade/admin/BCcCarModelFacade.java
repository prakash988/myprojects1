package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCapReferenceGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelVersionGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCapReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.admin.BCiCarModelSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.report.BCiAffectedCarModelVersionCodesReportService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCapReferenceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCapReferenceDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCapReferenceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCapReferenceDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelDefinitionTypeFilter;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelFacade}
 * </p>
 * <p>
 * Description: Car Model facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 31.5.2018 09:14
 */
@Service
public class BCcCarModelFacade extends BCcCommonFacade implements BCiCarModelFacade {

	private static final String CAR_MODEL_SET_ID_PARAM_NAME = "aCarModelSetId";
	private static final String CAR_MODEL_ID_PARAM_NAME = "aCarModelId";
	private static final String EXTERNAL_CAR_MODEL_VERSION_ID_PARAM_NAME = "aExternalCarModelVersionId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcCarModelTOHelper carModelTOHelper;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCarModelTOResolver carModelTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiAffectedCarModelVersionCodesReportService affectedCarModelVersionCodesReportService;

	/* Car Model Set */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_SET_LIST)
	public BCiCarModelSetBrowseViewOTO getCarModelSetBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketMandantSecurityCondition carModelSetSecurityCondition = adminSecurityResolver.resolveCarModelSetSecurityCondition(
				sessionUser,
				false);

		List<BCiCarModelSetItemOTO> carModelSetItemList = carModelDAO.getCarModelSetItemList(
				carModelSetSecurityCondition.getMarketMandantCondition(),
				aDataFilter);
		Long carModelSetItemCount = carModelDAO.getCarModelSetItemCount(carModelSetSecurityCondition.getMarketMandantCondition(), aDataFilter);

		BCnPermissionLevel carModelSetListExportPermissionLevel = adminSecurityResolver.resolveCarModelListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel carModelSetCreationPermissionLevel = adminSecurityResolver.resolveCarModelCreationPermissionLevel(
				sessionUser,
				null);

		BCiCarModelSetBrowseViewOTO carModelSetBrowseViewOTO = carModelTOHelper.fillCarModelSetBrowseViewOTO(
				new BCcgdCarModelSetBrowseViewOTO(),
				carModelSetItemList,
				carModelSetItemCount,
				carModelSetListExportPermissionLevel,
				carModelSetCreationPermissionLevel);

		return carModelSetBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_SET_LIST)
	public BCiGridConfigurationOTO modifyCarModelSetGridConfiguration(
			BCnCarModelSetGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = createCarModelSetGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfigurationOTO, null, null, hiddenFieldNameSet);
		return aGridConfigurationOTO;
	}

	private Set<String> createCarModelSetGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				null,
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.MANDANT);

		return hiddenFieldNameSet;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_SET_LIST)
	public String getCarModelSetBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCarModelSetBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCarModelSetBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCiGeneralMarketMandantSecurityCondition carModelSetSecurityCondition = adminSecurityResolver.resolveCarModelSetSecurityCondition(
				getSessionUser(),
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> carModelDAO.getCarModelSetItemList(
						carModelSetSecurityCondition.getMarketMandantCondition(),
						filter));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_SET, paramName = CAR_MODEL_SET_ID_PARAM_NAME)
	public BCiCarModelSetDetailOTO getCarModelSetDetail(BCcDataId aCarModelSetId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);
		boolean isCarModelSetUsed = carModelDAO.resolveIsCarModelSetUsed(aCarModelSetId);

		List<BCiCarModelSetMemberItemOTO> carModelSetMemberItemList = resolveCarModelSetMemberItemList(
				carModelSetEO,
				(aCarModelSetEO, aCarModelEO) ->
						adminSecurityResolver.resolveCarModelSetCarModelRemovingPermissionLevel(
								sessionUser,
								aCarModelSetEO.getCarModelSetId(),
								aCarModelEO.getCarModelId()));

		BCnPermissionLevel carModelSetNamePermissionLevel = adminSecurityResolver.resolveCarModelSetNameFieldPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel descriptionFieldPermissionLevel = adminSecurityResolver.resolveCarModelSetDescriptionFieldPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel yearFieldPermissionLevel = adminSecurityResolver.resolveCarModelSetYearFieldPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel activeFieldPermissionLevel = adminSecurityResolver.resolveCarModelSetActiveFieldPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel carModelAddingPermissionLevel = adminSecurityResolver.resolveCarModelSetCarModelAddingPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveCarModelSetMarketFieldPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel mandantFieldPermissionLevel = adminSecurityResolver.resolveCarModelSetMandantFieldPermissionLevel(
				sessionUser,
				aCarModelSetId);

		BCnPermissionLevel carModelSetCopyingPermissionLevel = adminSecurityResolver.resolveCarModelSetCreationPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel carModelSetModificationPermissionLevel = adminSecurityResolver.resolveCarModelSetModificationPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel carModelSetDeletionPermissionLevel = adminSecurityResolver.resolveCarModelSetDeletionPermissionLevel(
				sessionUser,
				aCarModelSetId);
		BCnPermissionLevel carModelSetPublishingPermissionLevel = adminSecurityResolver.resolveCarModelSetPublishingPermissionLevel(
				sessionUser,
				aCarModelSetId);

		BCiCarModelSetDetailOTO carModelSetDetailOTO = carModelTOHelper.fillCarModelSetDetailOTO(
				new BCcgdCarModelSetDetailOTO(),
				carModelSetEO,
				isCarModelSetUsed,
				carModelSetMemberItemList,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				carModelSetNamePermissionLevel,
				descriptionFieldPermissionLevel,
				yearFieldPermissionLevel,
				activeFieldPermissionLevel,
				carModelAddingPermissionLevel,
				carModelSetCopyingPermissionLevel,
				carModelSetModificationPermissionLevel,
				carModelSetDeletionPermissionLevel,
				carModelSetPublishingPermissionLevel
		);

		return carModelSetDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL_SET, paramName = CAR_MODEL_SET_ID_PARAM_NAME)
	public BCiCarModelSetDetailOTO getCarModelSetDetailForNew(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aCarModelSetId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcCarModelSetEO carModelSetEO = null;
		List<BCiCarModelSetMemberItemOTO> carModelSetMemberItemList = Collections.emptyList();
		BCcMarketEO marketEO;
		BCcMandantEO mandantEO;
		if (aCarModelSetId != null) {
			BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
			carModelSetEO = carModelDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);
			marketEO = carModelSetEO.getMarket();
			mandantEO = carModelSetEO.getMandant();
			carModelSetMemberItemList = resolveCarModelSetMemberItemList(
					carModelSetEO,
					(aCarModelSetEO, aCarModelEO) -> BCnPermissionLevel.ENABLED);

			if (aMarketId != null && !BCsObjectUtils.objectsEqual(marketEO.getMarketId(), aMarketId)) {
				throw new IllegalArgumentException("Market cannot be changed for copied model set!");
			}
			if (aMandantId != null && !BCsObjectUtils.objectsEqual(mandantEO.getMandantId(), aMandantId)) {
				throw new IllegalArgumentException("Mandant cannot be changed for copied model set!");
			}
		}
		else {
			BCiGeneralMarketMandantSecurityCondition carModelSetSecurityCondition = adminSecurityResolver.resolveCarModelSetSecurityCondition(
					sessionUser,
					true);

			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			if (aMarketId != null) {
				marketEO = systemDAO.getMarket(aMarketId);
			}
			else {
				marketEO = resolveDefaultMarket(sessionUser, carModelSetSecurityCondition.getMarketMandantCondition());
			}

			if (aMandantId != null) {
				mandantEO = systemDAO.getMandant(aMandantId);
			}
			else {
				mandantEO = resolveDefaultMandant(sessionUser, carModelSetSecurityCondition.getMarketMandantCondition(), marketEO);
			}

			if (marketEO != null && mandantEO != null) {
				BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketEO.getMarketId(), mandantEO.getMandantId());
				validateMarketMandant(carModelSetSecurityCondition.getMarketMandantCondition(), marketMandantEO);
			}
		}

		int currentYear = resolveCurrentYear(sessionUser);

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveCarModelSetMarketFieldPermissionLevel(
				sessionUser,
				carModelSetEO != null ? carModelSetEO.getCarModelSetId() : null);
		BCnPermissionLevel mandantFieldPermissionLevel = adminSecurityResolver.resolveCarModelSetMandantFieldPermissionLevel(
				sessionUser,
				carModelSetEO != null ? carModelSetEO.getCarModelSetId() : null);

		BCnPermissionLevel carModelSetNameFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel descriptionFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel yearFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel activeFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel carModelAddingPermissionLevel = BCnPermissionLevel.ENABLED;

		BCnPermissionLevel carModelSetCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelSetModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelSetDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelSetPublishingPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiCarModelSetDetailOTO carModelSetDetailOTO = carModelTOHelper.fillCarModelSetDetailOTOForNew(
				new BCcgdCarModelSetDetailOTO(),
				carModelSetEO,
				marketEO,
				mandantEO,
				currentYear,
				carModelSetMemberItemList,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				carModelSetNameFieldPermissionLevel,
				descriptionFieldPermissionLevel,
				yearFieldPermissionLevel,
				activeFieldPermissionLevel,
				carModelAddingPermissionLevel,
				carModelSetCopyingPermissionLevel,
				carModelSetModificationPermissionLevel,
				carModelSetDeletionPermissionLevel,
				carModelSetPublishingPermissionLevel
		);

		return carModelSetDetailOTO;
	}

	private List<BCiCarModelSetMemberItemOTO> resolveCarModelSetMemberItemList(
			BCcCarModelSetEO aCarModelSetEO,
			BiFunction<BCcCarModelSetEO, BCcCarModelEO, BCnPermissionLevel> aCarModelRemovingPermissionResolver) {
		AtomicInteger orderInt = new AtomicInteger(1);
		List<BCiCarModelSetMemberItemOTO> carModelSetMemberItemList = aCarModelSetEO.getCarModelSetItemCollection().stream()
				.map((aCarModelSetItemEO) -> {

					BCcCarModelEO carModelEO = aCarModelSetItemEO.getCarModel();

					BCnPermissionLevel carModelRemovingPermissionLevel = aCarModelRemovingPermissionResolver.apply(aCarModelSetEO, carModelEO);
					return carModelTOHelper.fillCarModelSetMemberItemOTO(
							new BCcgdCarModelSetMemberItemOTO(),
							carModelEO,
							orderInt.getAndSet(orderInt.get() + 1),
							carModelRemovingPermissionLevel);
				})
				.collect(Collectors.toList());

		return carModelSetMemberItemList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiCarModelSetMemberItemOTO getNewCarModelSetMember(BCcDataId aCarModelId, Integer aSortOrder) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		BCnPermissionLevel carModelRemovingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCiCarModelSetMemberItemOTO carModelSetMemberItemOTO = carModelTOHelper.fillCarModelSetMemberItemOTO(
				new BCcgdCarModelSetMemberItemOTO(),
				carModelEO,
				aSortOrder,
				carModelRemovingPermissionLevel);

		return carModelSetMemberItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL_SET)
	public BCcDataId createCarModelSet(BCiNewCarModelSetITO aNewCarModelSetITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition carModelSecurityCondition = adminSecurityResolver.resolveCarModelSetSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aNewCarModelSetITO.getMarketId(), aNewCarModelSetITO.getMandantId());
		validateMarketMandant(carModelSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCcCarModelSetEO carModelSetEO = new BCcCarModelSetEO();
		carModelSetEO.setMarketMandant(marketMandantEO);
		carModelSetEO.setOriginType(BCnDataOriginType.APPLICATION);
		carModelSetEO.setAvailableForDealers(false);

		updateCarModelSetData(
				sessionUser,
				carModelSetEO,
				aNewCarModelSetITO,
				() -> BCnPermissionLevel.ENABLED,
				() -> BCnPermissionLevel.ENABLED,
				() -> BCnPermissionLevel.ENABLED,
				() -> BCnPermissionLevel.ENABLED);
		carModelSetEO = carModelDAO.insertCarModelSet(carModelSetEO);

		updateCarModelSetItemCollection(sessionUser, carModelSetEO, aNewCarModelSetITO);

		return carModelSetEO.getCarModelSetId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CAR_MODEL_SET, paramName = "aChangedCarModelSetITO.carModelSetId")
	@EntityLock(entityClass = BCcCarModelSetEO.class, idParamName = "aChangedCarModelSetITO.carModelSetId")
	public void modifyCarModelSet(BCiChangedCarModelSetITO aChangedCarModelSetITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(aChangedCarModelSetITO.getCarModelSetId(), LockMode.PESSIMISTIC_WRITE);

		updateCarModelSetData(
				sessionUser,
				carModelSetEO,
				aChangedCarModelSetITO,
				() -> adminSecurityResolver.resolveCarModelSetNameFieldPermissionLevel(sessionUser, carModelSetEO.getCarModelSetId()),
				() -> adminSecurityResolver.resolveCarModelSetDescriptionFieldPermissionLevel(sessionUser, carModelSetEO.getCarModelSetId()),
				() -> adminSecurityResolver.resolveCarModelSetYearFieldPermissionLevel(sessionUser, carModelSetEO.getCarModelSetId()),
				() -> adminSecurityResolver.resolveCarModelSetActiveFieldPermissionLevel(sessionUser, carModelSetEO.getCarModelSetId()));
		carModelSetEO.setChangeTimestamp(aChangedCarModelSetITO.getChangeTimestamp());

		boolean updated = updateCarModelSetItemCollection(sessionUser, carModelSetEO, aChangedCarModelSetITO);
		if (updated) {
			carModelSetEO.setForceDirty(true);
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CAR_MODEL_SET, paramName = CAR_MODEL_SET_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCarModelSetEO.class, idParamName = CAR_MODEL_SET_ID_PARAM_NAME)
	public void deleteCarModelSet(BCcDataId aCarModelSetId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(aCarModelSetId, LockMode.PESSIMISTIC_WRITE);

		carModelDAO.deleteCarModelSet(carModelSetEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.PUBLISH_CAR_MODEL_SET, paramName = CAR_MODEL_SET_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCarModelSetEO.class, idParamName = CAR_MODEL_SET_ID_PARAM_NAME)
	public BCiModificationResultOTO publishCarModelSet(BCcDataId aCarModelSetId, boolean aForcePublishing) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(aCarModelSetId, LockMode.PESSIMISTIC_WRITE);

		BCcCarModelSetEO publishedCarModelSetEO = carModelDAO.findCarModelSetByAvailableForDealers(carModelSetEO.getMarketMandantId());

		boolean success;
		BCiMessageOTO messageOTO;

		if (publishedCarModelSetEO != null && !aForcePublishing) {

			String carModelSetAvailableForDealersName = publishedCarModelSetEO.getCarModelSetName();
			String carModelSetName = carModelSetEO.getCarModelSetName();

			success = false;
			messageOTO = carModelTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.INFO,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.CARMODEL_FACADE_PUSHCARMODELMET,
							carModelSetAvailableForDealersName,
							carModelSetName));
		}
		else {
			BCiSessionUser sessionUser = getSessionUser();

			BCiSystemDAO systemDAO = daoManager.getSystemDAO();

			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			if (publishedCarModelSetEO != null) {
				publishedCarModelSetEO.setAvailableForDealers(false);
				publishedCarModelSetEO.setChangedBy(userEO);
				publishedCarModelSetEO.setChangedAt(currentDate);

			}
			carModelSetEO.setAvailableForDealers(true);
			carModelSetEO.setChangedBy(userEO);
			carModelSetEO.setChangedAt(currentDate);

			notifyCarModeSetPublish(carModelSetEO, publishedCarModelSetEO);

			success = true;
			messageOTO = null;
		}

		BCiModificationResultOTO carModelSetPublishingResultOTO = carModelTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				success,
				messageOTO);

		return carModelSetPublishingResultOTO;
	}

	private void notifyCarModeSetPublish(BCcCarModelSetEO aPublishedCarModelSetEO, BCcCarModelSetEO aWithdrawnCarModelSetEO) {
		Stream.of(
						aPublishedCarModelSetEO != null ? aPublishedCarModelSetEO.getCarModelSetItemCollection().stream() : null,
						aWithdrawnCarModelSetEO != null ? aWithdrawnCarModelSetEO.getCarModelSetItemCollection().stream() : null)
				.filter(Objects::nonNull)
				.flatMap(Function.identity())
				.map(e -> e.getCarModel().getCarModelId())
				.distinct()
				.forEach(e -> getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.CAR_MODEL_UPDATE, e));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiCarModelSetValidationResultOTO validateCarModelSet(List<BCcDataId> aCarModelIdList) {

		List<BCcDataId> invalidCarModelIdList = carCoreService.validateCarModelSet(aCarModelIdList, false);

		BCiMessageOTO messageOTO = null;
		boolean valid = true;

		if (invalidCarModelIdList != null && !invalidCarModelIdList.isEmpty()) {
			BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

			/* HPTASK simon.kohout 29.03.2021 16:30 to review - the message should be probably formatted... */
			List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(invalidCarModelIdList);
			String carModelNames = carModelList.stream()
					.sorted(Comparator.comparing(BCcCarModelEO::getCarModelCode))
					.map(e -> e.getCarModelCode() + " " + e.getCarModelName())
					.collect(Collectors.joining(", "));

			messageOTO = carModelTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.WARNING,
					BCsLocalizator.getText(BCrgPSAFSBundle.CARMODEL_FACADE_CARMODELSETVALIDATION, carModelNames));
			valid = false;
		}

		BCiCarModelSetValidationResultOTO carModelSetValidationResultOTO = carModelTOHelper.fillCarModelSetValidationResultOTO(
				new BCcgdCarModelSetValidationResultOTO(),
				messageOTO,
				invalidCarModelIdList,
				valid);

		return carModelSetValidationResultOTO;
	}

	/**
	 * Updates the car model set data
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelSetEO the car model set EO
	 * @param aCarModelSetITO the car model set ITO
	 */
	private void updateCarModelSetData(
			BCiSessionUser aSessionUser,
			BCcCarModelSetEO aCarModelSetEO,
			BCiCarModelSetITO aCarModelSetITO,
			Supplier<BCnPermissionLevel> aCarModelNameFieldPermissionLevelSupplier,
			Supplier<BCnPermissionLevel> aDescriptionFieldPermissionLevelSupplier,
			Supplier<BCnPermissionLevel> aYearFieldPermissionLevelSupplier,
			Supplier<BCnPermissionLevel> aActiveNameFieldPermissionLevelSupplier) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		validateCarModelSetName(
				aCarModelSetEO,
				aCarModelSetITO.getCarModelSetName(),
				aCarModelSetITO.getYear(),
				aCarModelSetEO.getMarketMandantId());

		if (!aCarModelSetITO.getYear().equals(aCarModelSetEO.getYear())) {
			String carModelSetCode = getBusinessCodeGeneratorProvider().generateCarModelSetCode(
					aCarModelSetEO.getMarketMandant().getMarketMandantId(),
					BCnCarModelType.MANUAL,
					aCarModelSetITO.getYear());
			aCarModelSetEO.setCarModelSetCode(carModelSetCode);
		}

		validateAndUpdateValue(
				aCarModelSetITO.getCarModelSetName(),
				aCarModelSetEO.getCarModelSetName(),
				!BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_NULLABLE,
				aCarModelNameFieldPermissionLevelSupplier,
				BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_FIELD_NAME,
				aCarModelSetEO::setCarModelSetName,
				false);
		validateAndUpdateValue(
				aCarModelSetITO.getDescription(),
				aCarModelSetEO.getCarModelSetDescription(),
				!BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_DESCRIPTION_NULLABLE,
				aDescriptionFieldPermissionLevelSupplier,
				BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_DESCRIPTION_FIELD_NAME,
				aCarModelSetEO::setCarModelSetDescription,
				false);
		validateAndUpdateValue(
				aCarModelSetITO.getYear(),
				aCarModelSetEO.getYear(),
				!BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_NULLABLE,
				aYearFieldPermissionLevelSupplier,
				BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_FIELD_NAME,
				aCarModelSetEO::setYear,
				false);
		validateAndUpdateValue(
				aCarModelSetITO.isActive(),
				aCarModelSetEO.isActive(),
				!BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ACTIVE_NULLABLE,
				aActiveNameFieldPermissionLevelSupplier,
				BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.ACTIVE_FIELD_NAME,
				aCarModelSetEO::setActive,
				false);
		aCarModelSetEO.setCarModelSetType(BCnCarModelType.MANUAL);

		if (aCarModelSetEO.getCarModelSetId() == null) {
			aCarModelSetEO.setCreatedBy(userEO);
			aCarModelSetEO.setCreatedAt(currentDate);
		}

		aCarModelSetEO.setChangedBy(userEO);
		aCarModelSetEO.setChangedAt(currentDate);
	}

	/**
	 * Updates the car model set item collection data
	 *
	 * @param aSessionUser sessin user
	 * @param aCarModelSetEO the car model set EO
	 * @param aCarModelSetITO the car model set ITO
	 * @return <code>true</code> if the car model set item collection have been changed; <code>false</code> otherwise
	 */
	private boolean updateCarModelSetItemCollection(
			BCiSessionUser aSessionUser,
			BCcCarModelSetEO aCarModelSetEO,
			BCiCarModelSetITO aCarModelSetITO) {

		BCnPermissionLevel carModelAddingPermissionLevel = adminSecurityResolver.resolveCarModelSetCarModelAddingPermissionLevel(
				aSessionUser,
				aCarModelSetEO.getCarModelSetId());
		boolean dataChanged = carModelTOResolver.updateCarModelSetItemCollection(
				aCarModelSetEO,
				aCarModelSetITO.getCarModelIdList(),
				carModelAddingPermissionLevel,
				aDataId -> adminSecurityResolver.resolveCarModelSetCarModelRemovingPermissionLevel(
						aSessionUser,
						aCarModelSetEO.getCarModelSetId(),
						aDataId),
				aCarModelSetEO.getOriginType().isMigration());
		return dataChanged;

	}

	/**
	 * Validates the car model set name
	 *
	 * @param aCarModelSetEO the tested car model set
	 * @param aCarModelSetName the new car model set name
	 * @param aMarketMandantId the market mandant id
	 */
	private void validateCarModelSetName(
			BCcCarModelSetEO aCarModelSetEO,
			String aCarModelSetName,
			Integer aYear,
			BCcDataId aMarketMandantId) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCsFacadeValidationUtils.validateDuplicity2(
				aCarModelSetEO,
				aCarModelSetName,
				(e) -> carModelDAO.findCarModelSetByName(aMarketMandantId, aYear, e),
				BCrgPSAFSBundle.CARMODEL_FACADE_CARMODELSETNAMEALREADYEXIST,
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_SET_ITO.CAR_MODEL_SET_NAME);
	}

	/* Car Model */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_LIST)
	public BCiCarModelBrowseViewOTO getCarModelBrowseView(
			BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter,
			BCiDataFilterITO<?> aDataFilter) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCiSessionUser sessionUser = getSessionUser();

		BCiCarModelSecurityCondition carModelSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				sessionUser,
				false);

		BCnCarModelDefinitionTypeFilter carModelDefinitionTypeFilter = aCarModelDefinitionTypeFilter;
		if (carModelDefinitionTypeFilter == null) {
			carModelDefinitionTypeFilter = resolveDefaultCarModelDefinitionTypeFilter(carModelSecurityCondition);
		}
		else {
			validateCarModelDefinitionTypeFilter(carModelSecurityCondition, carModelDefinitionTypeFilter);
		}

		List<BCiCarModelFlatItemOTO> carModelFlatItemList = carModelDAO.getCarModelItemList(
				carModelSecurityCondition.getMarketMandantCondition(),
				carModelDefinitionTypeFilter.getCarModelDefinitionType(),
				aDataFilter);
		Long carModelItemCount = carModelDAO.getCarModelItemCount(
				carModelSecurityCondition.getMarketMandantCondition(),
				carModelDefinitionTypeFilter.getCarModelDefinitionType(),
				aDataFilter);

		List<BCiCarModelItemOTO> carModelItemList = carModelFlatItemList.stream()
				.map(e -> carModelTOHelper.fillCarModelItemOTO(new BCcgdCarModelItemOTO(), e))
				.collect(Collectors.toList());

		List<BCnCarModelDefinitionTypeFilter> bCnCarModelDefinitionTypeFilterList = resolveAvailableCarModelDefinitionTypeFilterList(
				carModelSecurityCondition);

		BCnPermissionLevel carModelListExportPermissionLevel = adminSecurityResolver.resolveCarModelListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel carModelCreationPermissionLevel = adminSecurityResolver.resolveCarModelCreationPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel affectedCarModelVersionCodesReportGenerationPermissionLevel = adminSecurityResolver.resolveAffectedCarModelVersionCodesReportGenerationPermissionLevel(
				sessionUser,
				null);

		BCiCarModelBrowseViewOTO carModelBrowseViewOTO = carModelTOHelper.fillCarModelBrowseViewOTO(
				new BCcgdCarModelBrowseViewOTO(),
				carModelItemList,
				carModelItemCount,
				carModelDefinitionTypeFilter,
				bCnCarModelDefinitionTypeFilterList,
				carModelListExportPermissionLevel,
				carModelCreationPermissionLevel,
				affectedCarModelVersionCodesReportGenerationPermissionLevel);

		return carModelBrowseViewOTO;
	}

	private void validateCarModelDefinitionTypeFilter(
			BCiCarModelSecurityCondition aCarModelSecurityCondition,
			BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter) {

		Set<BCnCarModelDefinitionType> supportedCarModelDefinitionTypeSet = aCarModelSecurityCondition.getCarModelDefinitionTypeSet();
		Set<BCnCarModelDefinitionType> carModelDefinitionTypeSet;
		if (BCnCarModelDefinitionTypeFilter.ALL.equals(aCarModelDefinitionTypeFilter)) {
			carModelDefinitionTypeSet = Set.of(BCnCarModelDefinitionType.values());
		}
		else {
			carModelDefinitionTypeSet = Set.of(aCarModelDefinitionTypeFilter.getCarModelDefinitionType());
		}

		if (!supportedCarModelDefinitionTypeSet.containsAll(carModelDefinitionTypeSet)) {
			throw new IllegalArgumentException("Unsupported car model definition filter [" + aCarModelDefinitionTypeFilter + "]!");
		}
	}

	private BCnCarModelDefinitionTypeFilter resolveDefaultCarModelDefinitionTypeFilter(BCiCarModelSecurityCondition aCarModelSecurityCondition) {

		List<BCnCarModelDefinitionTypeFilter> carModelDefinitionTypeFilterList = resolveAvailableCarModelDefinitionTypeFilterList(
				aCarModelSecurityCondition);

		if (carModelDefinitionTypeFilterList.isEmpty()) {
			throw new IllegalStateException("No car model definition filter available!");
		}

		return carModelDefinitionTypeFilterList.get(0);
	}

	private List<BCnCarModelDefinitionTypeFilter> resolveAvailableCarModelDefinitionTypeFilterList(BCiCarModelSecurityCondition aCarModelSecurityCondition) {
		Set<BCnCarModelDefinitionType> carModelDefinitionTypeSet = aCarModelSecurityCondition.getCarModelDefinitionTypeSet();

		List<BCnCarModelDefinitionTypeFilter> carModelDefinitionTypeFilterList = Stream.of(BCnCarModelDefinitionTypeFilter.values())
				.filter(e -> e.getCarModelDefinitionType() != null)
				.filter(e -> carModelDefinitionTypeSet.contains(e.getCarModelDefinitionType()))
				.collect(Collectors.toList());

		if (BCnCarModelDefinitionType.values().length == carModelDefinitionTypeSet.size()) {
			carModelDefinitionTypeFilterList.add(0, BCnCarModelDefinitionTypeFilter.ALL);
		}

		return carModelDefinitionTypeFilterList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_LIST)
	public BCiGridConfigurationOTO modifyCarModelGridConfiguration(
			BCnCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnCarModelDefinitionTypeFilter carModelDefinitionTypeFilter = aCarModelDefinitionTypeFilter;
		BCiCarModelSecurityCondition carModelSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(sessionUser, false);
		if (carModelDefinitionTypeFilter == null) {
			carModelDefinitionTypeFilter = resolveDefaultCarModelDefinitionTypeFilter(carModelSecurityCondition);
		}
		else {
			validateCarModelDefinitionTypeFilter(carModelSecurityCondition, carModelDefinitionTypeFilter);
		}

		Set<String> excludedFieldNameSet = createCarModelGridExcludedFieldNameSet(sessionUser, carModelDefinitionTypeFilter);
		Set<String> hiddenFieldNameSet = createCarModelGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfigurationOTO, null, excludedFieldNameSet, hiddenFieldNameSet);
		return aGridConfigurationOTO;
	}

	private Set<String> createCarModelGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				null,
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.MARKET_NAME,
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.MANDANT);

		return hiddenFieldNameSet;
	}

	private Set<String> createCarModelGridExcludedFieldNameSet(
			BCiSessionUser aSessionUser,
			BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter) {

		Set<String> excludedFieldNameSet = new HashSet<>();
		if (!BCnCarModelDefinitionTypeFilter.ALL.equals(aCarModelDefinitionTypeFilter)) {
			if (!BCnCarModelDefinitionTypeFilter.PSA.equals(aCarModelDefinitionTypeFilter)) {
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_DESIGN_CONDITION);
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.COUNTRY_CONDITION);
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION);
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_YEAR_CONDITION);
			}
			if (!BCnCarModelDefinitionTypeFilter.FCA.equals(aCarModelDefinitionTypeFilter)) {
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.COMMERCIAL_CAR_MODEL_CONDITION);
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CONDITION);
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CONDITION);
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_SERIE_CONDITION);
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_SPECIAL_SERIE_CONDITION);
			}
		}
		return excludedFieldNameSet;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_LIST)
	public String getCarModelBrowseExportAsyncProcess(
			BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter,
			final BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCarModelBrowseExport(
				aFilter,
				aCarModelDefinitionTypeFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aCarModelDefinitionTypeFilter car modeld definition filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCarModelBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCiCarModelSecurityCondition carModelSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				getSessionUser(),
				false);
		validateCarModelDefinitionTypeFilter(carModelSecurityCondition, aCarModelDefinitionTypeFilter);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> carModelDAO.getCarModelItemList(
						carModelSecurityCondition.getMarketMandantCondition(),
						aCarModelDefinitionTypeFilter.getCarModelDefinitionType(),
						filter));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelDetailOTO getCarModelDetail(BCcDataId aCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveCarModelMarketFieldPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel mandantFieldPermissionLevel = adminSecurityResolver.resolveCarModelMandantFieldPermissionLevel(
				sessionUser,
				aCarModelId);

		BCnPermissionLevel carLineFieldPermissionLevel = adminSecurityResolver.resolveCarModelCarLineFieldPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carUtilizationFieldPermissionLevel = adminSecurityResolver.resolveCarModelCarUtilizationFieldPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelYearFieldPermissionLevel = adminSecurityResolver.resolveCarModelYearFieldPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelNameFieldPermissionLevel = adminSecurityResolver.resolveCarModelNameFieldPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelActiveFieldPermissionLevel = adminSecurityResolver.resolveCarModelActiveFieldPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelAttributeModificationPermissionLevel = adminSecurityResolver.resolveCarModelAttributeModificationPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelCopyingPermissionLevel = adminSecurityResolver.resolveCarModelCreationPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelModificationPermissionLevel = adminSecurityResolver.resolveCarModelModificationPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelDeletionPermissionLevel = adminSecurityResolver.resolveCarModelDeletionPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelVersionListViewingPermissionLevel = adminSecurityResolver.resolveCarModelVersionListViewingPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel defaultCarModelVersionModificationPermissionLevel = adminSecurityResolver.resolveDefaultCarModelVersionModificationPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel affectedCarModelVersionCodesReportGenerationPermissionLevel = adminSecurityResolver.resolveAffectedCarModelVersionCodesReportGenerationPermissionLevel(
				sessionUser,
				aCarModelId);
		BCnPermissionLevel carModelHistoryListViewingPermissionLevel = adminSecurityResolver.resolveCarModelHistoryListViewingPermissionLevel(
				sessionUser,
				aCarModelId);

		return carModelTOResolver.getCarModelDetail(
				sessionUser,
				carModelEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				carLineFieldPermissionLevel,
				carUtilizationFieldPermissionLevel,
				carModelYearFieldPermissionLevel,
				carModelNameFieldPermissionLevel,
				carModelActiveFieldPermissionLevel,
				carModelAttributeModificationPermissionLevel,
				carModelCopyingPermissionLevel,
				carModelModificationPermissionLevel,
				carModelDeletionPermissionLevel,
				carModelVersionListViewingPermissionLevel,
				defaultCarModelVersionModificationPermissionLevel,
				affectedCarModelVersionCodesReportGenerationPermissionLevel,
				carModelHistoryListViewingPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelDetailOTO getCarModelDetailForNew(
			BCcDataId aCarModelId,
			BCcDataId aMarketId,
			BCcDataId aMandantId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelEO carModelEO = null;
		BCcMarketEO marketEO;
		BCcMandantEO mandantEO;
		if (aCarModelId != null) {
			carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);
			marketEO = carModelEO.getMarket();
			mandantEO = carModelEO.getMandant();
		}
		else {
			BCiGeneralMarketMandantSecurityCondition carModelSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
					sessionUser,
					true);

			if (aMarketId != null) {
				marketEO = systemDAO.getMarket(aMarketId, LockMode.NONE);
			}
			else {
				marketEO = resolveDefaultMarket(sessionUser, carModelSecurityCondition.getMarketMandantCondition());
			}

			if (aMandantId != null) {
				if (marketEO == null) {
					throw new IllegalArgumentException("Market can not be null!");
				}
				mandantEO = systemDAO.getMandant(aMandantId);

				BCcMarketMandantEO marketMandantEO = systemDAO.findMarketMandant(marketEO.getMarketId(), mandantEO.getMandant());
				validateMarketMandant(carModelSecurityCondition.getMarketMandantCondition(), marketMandantEO);
			}
			else {
				mandantEO = resolveDefaultMandant(sessionUser, carModelSecurityCondition.getMarketMandantCondition(), marketEO);
			}

		}

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveCarModelMarketFieldPermissionLevel(sessionUser, null);
		BCnPermissionLevel mandantFieldPermissionLevel = adminSecurityResolver.resolveCarModelMandantFieldPermissionLevel(sessionUser, null);

		return carModelTOResolver.getCarModelDetailForNew(
				sessionUser,
				marketEO,
				mandantEO,
				BCnDataOriginType.APPLICATION,
				BCnCarModelType.MANUAL,
				carModelEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CAR_MODEL)
	public BCcDataId createCarModel(BCiNewCarModelITO aNewCarModelITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aNewCarModelITO.getMarketId(), aNewCarModelITO.getMandantId());
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		return carModelTOResolver.createCarModel(
				sessionUser,
				marketMandantEO,
				BCnDataOriginType.APPLICATION,
				BCnCarModelType.MANUAL,
				aNewCarModelITO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CAR_MODEL, paramName = "aChangedCarModelITO.carModelId")
	public BCiCarModelModificationResultOTO modifyCarModel(BCiChangedCarModelITO aChangedCarModelITO, boolean aUpdateUsedCarModel) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel carModelCarLineFieldPermissionLevel = adminSecurityResolver.resolveCarModelCarLineFieldPermissionLevel(
				sessionUser,
				aChangedCarModelITO.getCarModelId());
		BCnPermissionLevel carUtilizationFieldPermissionLevel = adminSecurityResolver.resolveCarModelCarUtilizationFieldPermissionLevel(
				sessionUser,
				aChangedCarModelITO.getCarModelId());
		BCnPermissionLevel carModelYearFieldPermissionLevel = adminSecurityResolver.resolveCarModelYearFieldPermissionLevel(
				sessionUser,
				aChangedCarModelITO.getCarModelId());
		BCnPermissionLevel carModelNameFieldPermissionLevel = adminSecurityResolver.resolveCarModelNameFieldPermissionLevel(
				sessionUser,
				aChangedCarModelITO.getCarModelId());
		BCnPermissionLevel carModelActiveFieldPermissionLevel = adminSecurityResolver.resolveCarModelActiveFieldPermissionLevel(
				sessionUser,
				aChangedCarModelITO.getCarModelId());
		BCnPermissionLevel carModelAttributeModificationPermissionLevel = adminSecurityResolver.resolveCarModelAttributeModificationPermissionLevel(
				sessionUser,
				aChangedCarModelITO.getCarModelId());

		return carModelTOResolver.modifyCarModel(
				sessionUser,
				aChangedCarModelITO.getCarModelId(),
				aChangedCarModelITO,
				aChangedCarModelITO.getChangeTimestamp(),
				BCnCarModelType.MANUAL,
				aUpdateUsedCarModel,
				carModelCarLineFieldPermissionLevel,
				carUtilizationFieldPermissionLevel,
				carModelYearFieldPermissionLevel,
				carModelNameFieldPermissionLevel,
				carModelActiveFieldPermissionLevel,
				carModelAttributeModificationPermissionLevel);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CAR_MODEL, paramName = CAR_MODEL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCarModelEO.class, idParamName = CAR_MODEL_ID_PARAM_NAME)
	public void deleteCarModel(BCcDataId aCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.PESSIMISTIC_WRITE);

		carModelDAO.deleteCarModel(carModelEO);
	}

	/* Car model version */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_VERSION_LIST, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelVersionListDetailOTO getCarModelVersionListDetail(BCcDataId aCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		BCnPermissionLevel defaultCarModelVersionModificationPermissionLevel = adminSecurityResolver.resolveDefaultCarModelVersionModificationPermissionLevel(
				sessionUser,
				aCarModelId);

		BCiCarModelVersionListDetailOTO carModelVersionListDetailOTO = carModelTOResolver.getCarModelVersionListDetail(
				carModelEO,
				carModelEO.getDefaultCarModelVersion(),
				defaultCarModelVersionModificationPermissionLevel);
		return carModelVersionListDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_VERSION_LIST, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelVersionBrowseViewOTO getCarModelVersionBrowseView(
			BCcDataId aCarModelId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		List<BCiCarModelVersionItemOTO> carModelVersionItemList = carModelDAO.getCarModelVersionItemList(aCarModelId, aDataFilter);
		Long carModelVersionItemCount = carModelDAO.getCarModelVersionItemCount(aCarModelId, aDataFilter);

		BCnPermissionLevel carModelVersionListExportPermissionLevel = adminSecurityResolver.resolveCarModelVersionListExportPermissionLevel(
				sessionUser,
				aCarModelId);

		BCigdCarModelVersionBrowseViewOTO carModelVersionBrowseViewOTO = carModelTOHelper.fillCarModelVersionBrowseViewOTO(
				new BCcgdCarModelVersionBrowseViewOTO(),
				carModelVersionItemList,
				carModelVersionItemCount,
				carModelVersionListExportPermissionLevel);
		return carModelVersionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_VERSION_LIST, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyCarModelVersionGridConfiguration(
			BCcDataId aCarModelId,
			BCnCarModelVersionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		BCcFilterBinaryCondition<BCnCarModelAttributeState> condition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.STATE,
				BCnComparisonOperator.EQUALS,
				BCnCarModelAttributeState.CLOSED);
		condition.setNegation(true);
		logicalNode.getChildList().add(condition);

		modifyGridConfiguration(aGridConfiguration, null, carModelTOResolver.createCarModelVersionGridExcludedFieldNameSet(aCarModelId), null);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_VERSION_LIST, paramName = CAR_MODEL_ID_PARAM_NAME)
	public String getCarModelVersionBrowseExportAsyncProcess(BCcDataId aCarModelId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createCarModelVersionBrowseExport(
				aCarModelId,
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createCarModelVersionBrowseExport(
			BCcDataId aCarModelId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> carModelDAO.getCarModelVersionItemList(aCarModelId, filter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_DEFAULT_CAR_MODEL_VERSION, paramName = CAR_MODEL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCarModelEO.class, idParamName = CAR_MODEL_ID_PARAM_NAME)
	public void modifyDefaultCarModelVersion(BCcDataId aCarModelId, BCcDataId aCarModelVersionId) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.PESSIMISTIC_WRITE);

		BCcCarModelVersionEO carModelVersionEO = null;
		if (aCarModelVersionId != null) {
			carModelVersionEO = carModelDAO.getCarModelVersion(aCarModelVersionId, LockMode.NONE);
			if (!BCsObjectUtils.objectsEqual(carModelVersionEO.getCarModel(), carModelEO)) {
				throw new IllegalArgumentException("Invalid car model version [" + aCarModelId + "/" + aCarModelVersionId + "]");
			}
		}

		carModelEO.setDefaultCarModelVersion(carModelVersionEO);
	}


	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_AFFECTED_CAR_MODEL_VERSION_CODES_REPORT, paramName = CAR_MODEL_ID_PARAM_NAME)
	public String getAffectedCarModelVersionCodesReportAsyncProcess(BCcDataId aCarModelId) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createAffectedCarModelVersionCodesReport(
				aCarModelId,
				aProcessTask));
		return pId;
	}

	private BCcDataId createAffectedCarModelVersionCodesReport(final BCcDataId aCarModelId, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				affectedCarModelVersionCodesReportService,
				aProcessTask,
				() -> carModelTOResolver.resolveAffectedCarModelVersionCodesReportData(aCarModelId));
		return docId;
	}

	/* Car Model History */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_HISTORY_LIST, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelHistoryBrowseViewOTO getCarModelHistoryBrowseView(BCcDataId aCarModelId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		List<BCiCarModelHistoryItemOTO> carModelHistoryItemList = carModelDAO.getCarModelHistoryItemList(aCarModelId, aDataFilter);
		Long carModelHistoryItemCount = carModelDAO.getCarModelHistoryItemCount(aCarModelId, aDataFilter);

		BCnPermissionLevel carModelHistoryListExportPermissionLevel = adminSecurityResolver.resolveCarModelHistoryListExportPermissionLevel(
				sessionUser,
				aCarModelId);

		BCiCarModelHistoryBrowseViewOTO carModelHistoryBrowseViewOTO = carModelTOHelper.fillCarModelHistoryBrowseViewOTO(
				new BCcgdCarModelHistoryBrowseViewOTO(),
				carModelHistoryItemList,
				carModelHistoryItemCount,
				carModelHistoryListExportPermissionLevel);

		return carModelHistoryBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAR_MODEL_HISTORY_LIST, paramName = CAR_MODEL_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyCarModelHistoryGridConfiguration(
			BCcDataId aCarModelId,
			BCnCarModelHistoryGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		modifyGridConfiguration(aGridConfigurationOTO, null, createCarModelHistoryGridExcludedFieldNameSet(aCarModelId), null);

		return aGridConfigurationOTO;
	}

	private Set<String> createCarModelHistoryGridExcludedFieldNameSet(BCcDataId aCarModelId) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		Set<String> excludedFieldNameSet = new HashSet<>();
		if (BCnCarModelDefinitionType.FCA.equals(carModelEO.getCarModelDefinitionType())) {
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_DESIGN_CONDITION);
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.COUNTRY_CONDITION);
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION);
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_YEAR_CONDITION);
		}
		else if (BCnCarModelDefinitionType.PSA.equals(carModelEO.getCarModelDefinitionType())) {
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.COMMERCIAL_CAR_MODEL_CONDITION);
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CONDITION);
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_SERIE_CONDITION);
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_SPECIAL_SERIE_CONDITION);
		}
		return excludedFieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAR_MODEL_HISTORY_LIST, paramName = CAR_MODEL_ID_PARAM_NAME)
	public String getCarModelHistoryBrowseExportAsyncProcess(BCcDataId aCarModelId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCarModelHistoryBrowseExport(
				aCarModelId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCarModelHistoryBrowseExport(
			BCcDataId aCarModelId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> carModelDAO.getCarModelHistoryItemList(
						aCarModelId,
						filter));

		return exportDocId;
	}

	/* CAP reference */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAP_REFERENCE_LIST)
	public BCiCapReferenceBrowseViewOTO getCapReferenceBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCiGeneralMarketMandantSecurityCondition capReferenceSecurityCondition = adminSecurityResolver.resolveCapReferenceSecurityCondition(
				sessionUser,
				false);

		List<BCiCapReferenceItemOTO> capReferenceItemList = carModelDAO.getCapReferenceItemList(
				capReferenceSecurityCondition.getMarketMandantCondition(),
				aDataFilter);
		Long capReferenceItemCount = carModelDAO.getCapReferenceItemCount(
				capReferenceSecurityCondition.getMarketMandantCondition(),
				aDataFilter);

		BCnPermissionLevel capReferenceListExportPermissionLevel = adminSecurityResolver.resolveCapReferenceListExportPermissionLevel(
				sessionUser);

		BCiCapReferenceBrowseViewOTO capReferenceBrowseViewOTO = carModelTOHelper.fillCapReferenceBrowseViewOTO(
				new BCcgdCapReferenceBrowseViewOTO(),
				capReferenceItemList,
				capReferenceItemCount,
				capReferenceListExportPermissionLevel);

		return capReferenceBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAP_REFERENCE_LIST)
	public BCiGridConfigurationOTO modifyCapReferenceGridConfiguration(
			BCnCapReferenceGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = createCapReferenceGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfigurationOTO, null, null, hiddenFieldNameSet);
		return aGridConfigurationOTO;
	}

	private Set<String> createCapReferenceGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				null,
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.MANDANT);

		return hiddenFieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CAP_REFERENCE_LIST)
	public String getCapReferenceBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCapReferenceBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCapReferenceBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCiGeneralMarketMandantSecurityCondition capReferenceSecurityCondition = adminSecurityResolver.resolveCapReferenceSecurityCondition(
				getSessionUser(),
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> carModelDAO.getCapReferenceItemList(
						capReferenceSecurityCondition.getMarketMandantCondition(),
						filter));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CAP_REFERENCE, paramName = EXTERNAL_CAR_MODEL_VERSION_ID_PARAM_NAME)
	public BCiCapReferenceDetailOTO getCapReferenceDetail(BCcDataId aExternalCarModelVersionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.getExternalCarModelVersion(
				aExternalCarModelVersionId,
				LockMode.NONE);

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveCapReferenceMarketFieldPermissionLevel(
				sessionUser,
				aExternalCarModelVersionId);
		BCnPermissionLevel mandantFieldPermissionLevel = adminSecurityResolver.resolveCapReferenceMandantFieldPermissionLevel(
				sessionUser,
				aExternalCarModelVersionId);

		BCiCapReferenceDetailOTO capReferenceDetailOTO = carModelTOHelper.fillCapReferenceDetailOTO(
				new BCcgdCapReferenceDetailOTO(),
				externalCarModelVersionEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel);

		return capReferenceDetailOTO;
	}

	/* Support methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarLineList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnDataOriginType aOriginType,
			String aSearchPattern) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				getSessionUser(),
				false);
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = carModelTOResolver.getAvailableCarLineList(
				marketMandantEO.getMarketMandantId(),
				aOriginType,
				aSearchPattern);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableCarModelAttributeValueList(
			BCnCarModelAttributeType aCarModelAttributeType,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnDataOriginType aOriginType,
			BCcDataId aCarLineId,
			BCcDataId aCarModelId,
			String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				getSessionUser(),
				false);
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCcCarModelEO carModelEO = null;
		if (aCarModelId != null) {
			carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);
		}

		List<BCiKeyValueOTO<String, String>> keyValueList = carModelTOResolver.getAvailableCarModelAttributeValueList(
				marketMandantEO.getMarketMandantId(),
				carModelEO,
				aCarModelAttributeType,
				aOriginType,
				aCarLineId,
				aSearchPattern);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiKeyValueOTO<String, String> getDefaultCarUtilization(BCcDataId aCarLineId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalCarLineEO externalCarLineEO = carModelDAO.getExternalCarLine(aCarLineId, LockMode.NONE);
		String attributeCode = externalCarLineEO.getAttributeCode();

		String utilizationCode = null;
		if (StringUtils.startsWith(attributeCode, "1")) {
			utilizationCode = BCsCommonDaoConsts.PRIVATE_CAR_MODEL_PSA_UTILIZATION_CODE;
		}
		else if (StringUtils.startsWith(attributeCode, "2")) {
			utilizationCode = BCsCommonDaoConsts.BUSINESS_CAR_MODEL_PSA_UTILIZATION_CODE;
		}

		BCiKeyValueOTO<String, String> defaultKeyValueOTO = null;
		if (utilizationCode != null) {
			BCcExternalCarUtilizationEO externalCarUtilizationEO = carModelDAO.findExternalCarUtilization(
					externalCarLineEO.getMarketMandantId(),
					utilizationCode);

			if (externalCarUtilizationEO != null) {
				defaultKeyValueOTO = carModelTOHelper.fillCarModelAttributeKeyValueOTO(new BCcgdKeyValueOTO<>(), externalCarUtilizationEO);
			}
		}

		return defaultKeyValueOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			Integer aYear,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aCarModelSetId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCarModelIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSetSecurityCondition(
				sessionUser,
				false);
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(
				marketMandantEO.getMarketMandantId(),
				null,
				null,
				List.of(BCnCarModelType.MANUAL),
				null,
				null,
				null, aExcludedCarModelIdList,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> carModelOTOList = carModelList.stream()
				.map(e -> carModelTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getCarModelId(), e.getCarModelName()))
				.collect(Collectors.toList());

		return carModelOTOList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<Integer> getAvailableYearList() {

		BCiSessionUser sessionUser = getSessionUser();

		int year = resolveCurrentYear(sessionUser) + 1;
		final int minYear = 2018;

		List<Integer> yearList = new ArrayList<>();
		while (minYear <= year) {
			yearList.add(year--);
		}

		return yearList;
	}

	private int resolveCurrentYear(BCiSessionUser aSessionUser) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		int year = calendar.get(Calendar.YEAR);
		return year;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiLocalizedEnumOTO> getAvailableFilterCarModelTypeList() {

		List<BCiLocalizedEnumOTO> enumList = Stream.of(
						BCnCarModelType.IMPORT,
						BCnCarModelType.MANUAL)
				.map(BCsLocalizedEnumUtils::initializeLocalizedEnumOTO)
				.collect(Collectors.toList());

		return enumList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketListForNewCarModelSet() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSetSecurityCondition(
				getSessionUser(),
				false);
		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantListForNewCarModelSet(BCcDataId aMarketId) {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSetSecurityCondition(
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
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForCarModelSet() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSetSecurityCondition(
				getSessionUser(),
				false);
		List<BCiKeyValueOTO<String, String>> marketNameList = systemTOResolver.getAvailableMarketNameList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		return marketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantListForCarModelSet() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSetSecurityCondition(
				getSessionUser(),
				false);
		List<BCnMandant> mandantList = systemTOResolver.getAvailableMandantList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				null);

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketListForNewCarModel() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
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
	public List<BCiMandantKeyValueOTO> getAvailableMandantListForNewCarModel(BCcDataId aMarketId) {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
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
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForCarModel() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				getSessionUser(),
				false);
		List<BCiKeyValueOTO<String, String>> marketNameList = systemTOResolver.getAvailableMarketNameList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		return marketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantListForCarModel() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCarModelSecurityCondition(
				getSessionUser(),
				true);
		List<BCnMandant> mandantList = systemTOResolver.getAvailableMandantList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				null);

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForCapReference() {
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCapReferenceSecurityCondition(
				getSessionUser(),
				false);
		List<BCiKeyValueOTO<String, String>> marketNameList = systemTOResolver.getAvailableMarketNameList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		return marketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantListForCapReference() {
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveCapReferenceSecurityCondition(
				getSessionUser(),
				true);
		List<BCnMandant> mandantList = systemTOResolver.getAvailableMandantList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				null);

		return mandantList;
	}
}
