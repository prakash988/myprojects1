package com.bcpraha.prj.sdbp.bl.facade.admin;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDayMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxNotImplementedException;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureTransactionalInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryIncentiveType;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCustomerCategoryStructureGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiCustomerCategoryStructureItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiEffectiveCustomerCategoryStructureTransactionalItemOTO;
import com.bcpraha.prj.sdbp.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.budget.BCiBudgetCoreService;
import com.bcpraha.prj.sdbp.bl.core.customer.BCiCustomerCategoryCoreService;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiPlanningCoreService;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.sdbp.bl.facade.admin.customer.BCcCustomerCategoryStructureTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.sdbp.bl.facade.customer.BCcCustomerCategoryTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryKpiDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructureBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructureDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructureMemberDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructureMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructureMemberModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructurePlanningLevelTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerClusterDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdProcessingTypeDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiChangedCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiChangedCustomerCategoryStructureMemberITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryKpiDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructurePlanningLevelTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerClusterDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiNewCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiNewCustomerCategoryStructureMemberITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiProcessingTypeDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCigdCustomerCategoryStructureMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCigdCustomerCategoryStructurePlanningLevelTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCigdProcessingTypeDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCcgdStartTransactionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryKpiEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureCompatibilityEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemContextEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerClusterEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcProcessingTypeEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryFacade}
 * </p>
 * <p>
 * Description: Customer category facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/24/2023 3:24 PM
 */

@Service
public class BCcCustomerCategoryFacade extends BCcCommonFacade implements BCiCustomerCategoryFacade {

	private static final String CUSTOMER_CATEGORY_STRUCTURE_ID_PARAM_NAME = "aCustomerCategoryStructureId";

	@Autowired
	private BCcCustomerCategoryStructureTOHelper customerCategoryStructureTOHelper;

	@Autowired
	private BCcCustomerCategoryTOResolver customerCategoryTOResolver;

	@Autowired
	private BCiCustomerCategoryCoreService customerCategoryCoreService;

	@Autowired
	private BCiPlanningCoreService planningCoreService;

	@Autowired
	private BCiBudgetCoreService budgetCoreService;

	@Autowired
	private BCiPromoteActionCoreService promoteActionCoreService;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_CATEGORY_STRUCTURE_LIST)
	public BCiCustomerCategoryStructureBrowseViewOTO getCustomerCategoryStructureBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCiCustomerCategoryStructureItemOTO> itemList = customerDAO.getCustomerCategoryStructureItemList(aDataFilter);
		Long itemCount = customerDAO.getCustomerCategoryStructureItemCount(aDataFilter);

		BCnPermissionLevel exportPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureExportPermissionLevel(getSessionUser());

		BCiCustomerCategoryStructureBrowseViewOTO customerCategoryStructureBrowseViewOTO = customerCategoryStructureTOHelper.fillCustomerCategoryStructureBrowseViewOTO(
				new BCcgdCustomerCategoryStructureBrowseViewOTO(),
				itemList,
				itemCount,
				exportPermissionLevel);

		return customerCategoryStructureBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_CATEGORY_STRUCTURE_LIST)
	public BCiGridConfigurationOTO modifyCustomerCategoryStructureGridConfiguration(
			BCnCustomerCategoryStructureGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_CATEGORY_STRUCTURE_LIST)
	public String getCustomerCategoryStructureBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createCustomerCategoryStructureBrowseExport(aFilter, processTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_CATEGORY_STRUCTURE_LIST)
	public BCcDataId getCustomerCategoryStructureBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCustomerCategoryStructureBrowseExport(aFilter, null);
	}

	private BCcDataId createCustomerCategoryStructureBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getCustomerDAO().getCustomerCategoryStructureItemList(filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_CATEGORY_STRUCTURE, paramName = CUSTOMER_CATEGORY_STRUCTURE_ID_PARAM_NAME)
	public BCiCustomerCategoryStructureDetailOTO getCustomerCategoryStructureDetail(BCcDataId aCustomerCategoryStructureId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiSessionUser sessionUser = getSessionUser();

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				LockMode.NONE);

		List<BCiCustomerCategoryKpiDescriptionOTO> customerCategoryKpiDescriptionList = resolveCustomerCategoryKpiDescriptionList();
		List<BCiProcessingTypeDescriptionOTO> processingTypeDescriptionList = resolveProcessingTypeDescriptionList();
		List<BCiCustomerCategoryStructureMemberItemOTO> customerCategoryStructureItemList = resolveCustomerCategoryStructureItemList(
				sessionUser,
				aCustomerCategoryStructureId,
				null);

		BCnPermissionLevel customerCategoryStructureCopyingPermissionLevel =
				adminSecurityResolver.resolveCustomerCategoryStructureCopyingPermissionLevel(sessionUser, aCustomerCategoryStructureId);
		BCnPermissionLevel customerCategoryStructureModificationPermissionLevel =
				adminSecurityResolver.resolveCustomerCategoryStructureModificationPermissionLevel(sessionUser, aCustomerCategoryStructureId);
		BCnPermissionLevel customerCategoryStructureDeletionPermissionLevel =
				adminSecurityResolver.resolveCustomerCategoryStructureDeletionPermissionLevel(sessionUser, aCustomerCategoryStructureId);
		BCnPermissionLevel customerCategoryStructurePlanningLevelModificationPermissionLevel =
				adminSecurityResolver.resolveCustomerCategoryStructurePlanningLevelsModificationPermissionLevel(
						sessionUser,
						aCustomerCategoryStructureId);

		BCiCustomerCategoryStructureDetailOTO customerCategoryStructureDetailOTO = customerCategoryStructureTOHelper.fillCustomerCategoryStructureDetailOTO(
				new BCcgdCustomerCategoryStructureDetailOTO(),
				customerCategoryStructureEO,
				customerCategoryKpiDescriptionList,
				processingTypeDescriptionList,
				customerCategoryStructureItemList,
				customerCategoryStructureCopyingPermissionLevel,
				customerCategoryStructureModificationPermissionLevel,
				customerCategoryStructureDeletionPermissionLevel,
				customerCategoryStructurePlanningLevelModificationPermissionLevel);

		return customerCategoryStructureDetailOTO;
	}

	private List<BCiCustomerCategoryStructureMemberItemOTO> resolveCustomerCategoryStructureItemList(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId) {

		Function<BCcDataId, BCigdCustomerCategoryStructureMemberItemOTO> customerCategoryDataCreator = (aCustomerCategoryId) -> customerCategoryStructureTOHelper.fillCustomerCategoryStructureMemberItemOTO(
				new BCcgdCustomerCategoryStructureMemberItemOTO(),
				aCustomerCategoryId,
				new LinkedList<>(),
				true);
		BiFunction<BCigdCustomerCategoryStructureMemberItemOTO, BCiEffectiveCustomerCategoryStructureInfo, Boolean> finalCustomerCategoryDataResolver = (aCustomerCategoryStructureMemberItemOTO, aEffectiveCustomerCategoryStructureInfo) -> {
			fillCustomerCategoryStructureMemberItem(
					aSessionUser,
					aCustomerCategoryStructureId,
					null,
					aCustomerCategoryStructureMemberItemOTO,
					aEffectiveCustomerCategoryStructureInfo);
			return true;
		};
		BiConsumer<BCigdCustomerCategoryStructureMemberItemOTO, BCigdCustomerCategoryStructureMemberItemOTO> customerCategoryDataMerger = (aParentData, aChildData) -> {
			aParentData.getChildren().add(0, aChildData);
			aParentData.setLeaf(false);
		};

		BCigdCustomerCategoryStructureMemberItemOTO itemOTO;
		if (aTransactionId == null) {
			itemOTO = customerCategoryCoreService.traverseCustomerCategoryStructure(
					aCustomerCategoryStructureId,
					customerCategoryDataCreator,
					finalCustomerCategoryDataResolver,
					customerCategoryDataMerger);
		}
		else {
			itemOTO = customerCategoryCoreService.traverseCustomerCategoryStructure(
					aCustomerCategoryStructureId,
					aTransactionId,
					customerCategoryDataCreator,
					finalCustomerCategoryDataResolver::apply,
					customerCategoryDataMerger);
		}

		BCnPermissionLevel customerCategoryStructureMemberCreationPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCreationPermissionLevel(
				aSessionUser, aCustomerCategoryStructureId, aTransactionId);

		customerCategoryStructureTOHelper.fillCustomerCategoryStructureMemberRootItemOTO(
				itemOTO,
				true,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				customerCategoryStructureMemberCreationPermissionLevel,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN);

		return List.of(itemOTO);
	}

	private void fillCustomerCategoryStructureMemberItem(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			BCigdCustomerCategoryStructureMemberItemOTO aCustomerCategoryStructureMemberItemOTO,
			BCiEffectiveCustomerCategoryStructureInfo aEffectiveCustomerCategoryStructureInfo) {

		Boolean isExpanded = true;
		Map<String, Boolean> customerCategoryKpiValueMap = resolveCustomerCategoryKpiValueMap(aEffectiveCustomerCategoryStructureInfo);
		Map<String, Boolean> customerClusterValueMap = resolveCustomerClusterValueMap(aEffectiveCustomerCategoryStructureInfo);

		BCcDataId customerCategoryId = aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryId();

		BCnPermissionLevel customerCategoryCodeFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryCodeFieldPermissionLevel(
				aSessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null);
		BCnPermissionLevel customerClusterFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerClusterFieldPermissionLevel(
				aSessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null);
		BCnPermissionLevel customerCategoryKpiFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryKpiFieldPermissionLevel(
				aSessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null);
		BCnPermissionLevel isDemoCustomerCategoryFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberIsDemoCustomerCategoryFieldPermissionLevel(
				aSessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null);
		BCnPermissionLevel incentiveTypeFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberIncentiveTypeFieldPermissionLevel(
				aSessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null);

		BCnPermissionLevel customerCategoryStructureMemberCreationPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCreationPermissionLevel(
				aSessionUser, aCustomerCategoryStructureId, aTransactionId);
		BCnPermissionLevel customerCategoryStructureMemberModificationPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberModificationPermissionLevel(
				aSessionUser,
				customerCategoryId, aCustomerCategoryStructureId, aTransactionId);
		BCnPermissionLevel customerCategoryStructureMemberDeletionPermissionLevel =
				adminSecurityResolver.resolveCustomerCategoryStructureMemberDeletionPermissionLevel(
						aSessionUser,
						customerCategoryId, aCustomerCategoryStructureId, aTransactionId);

		customerCategoryStructureTOHelper.fillCustomerCategoryStructureMemberItemOTO(
				aCustomerCategoryStructureMemberItemOTO,
				aEffectiveCustomerCategoryStructureInfo,
				isExpanded,
				customerCategoryKpiValueMap,
				customerClusterValueMap,
				customerCategoryCodeFieldPermissionLevel,
				customerClusterFieldPermissionLevel,
				customerCategoryKpiFieldPermissionLevel,
				isDemoCustomerCategoryFieldPermissionLevel,
				incentiveTypeFieldPermissionLevel,
				customerCategoryStructureMemberCreationPermissionLevel,
				customerCategoryStructureMemberModificationPermissionLevel,
				customerCategoryStructureMemberDeletionPermissionLevel);
	}

	private Map<String, Boolean> resolveCustomerCategoryKpiValueMap(BCiEffectiveCustomerCategoryStructureInfo aEffectiveCustomerCategoryStructureInfo) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcDataId customerCategoryKpiId = aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryKpiId();

		Map<String, Boolean> map = new HashMap<>();
		if (customerCategoryKpiId != null) {
			/* HPTASK simon.kohout 19.10.2023 17:28 add code to BCiEffectiveCustomerCategoryStructureInfo */
			BCcCustomerCategoryKpiEO customerCategoryKpiEO = customerDAO.getCustomerCategoryKpi(customerCategoryKpiId, LockMode.NONE);
			map.put(customerCategoryKpiEO.getKpiCode(), true);
		}
		return map;
	}

	private Map<String, Boolean> resolveCustomerClusterValueMap(BCiEffectiveCustomerCategoryStructureInfo aEffectiveCustomerCategoryStructureInfo) {

		String customerClusterCode = aEffectiveCustomerCategoryStructureInfo.getCustomerClusterCode();
		Map<String, Boolean> map = new HashMap<>();
		if (StringUtils.isNotEmpty(customerClusterCode)) {
			map.put(customerClusterCode, true);
		}

		return map;
	}

	private List<BCiCustomerCategoryKpiDescriptionOTO> resolveCustomerCategoryKpiDescriptionList() {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerCategoryKpiEO> customerCategoryKpiList = customerDAO.getCustomerCategoryKpiList();

		List<BCiCustomerCategoryKpiDescriptionOTO> customerCategoryKpiDescriptionOTOList = customerCategoryKpiList.stream()
				.map((aCustomerCategoryKpiEO -> customerCategoryStructureTOHelper
						.fillCustomerCategoryKpiDescriptionOTO(
								new BCcgdCustomerCategoryKpiDescriptionOTO(),
								aCustomerCategoryKpiEO)))
				.collect(Collectors.toList());

		return customerCategoryKpiDescriptionOTOList;
	}

	private List<BCiProcessingTypeDescriptionOTO> resolveProcessingTypeDescriptionList() {

		//Get all processing type EOs
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcProcessingTypeEO> processingTypeList = customerDAO.getProcessingTypeList();

		//Go through processingTypeEO List and create List of processingDescriptionOTOs
		List<BCiProcessingTypeDescriptionOTO> processingTypeDescriptionOTOList = processingTypeList.stream()
				.sorted(Comparator.comparing(BCcProcessingTypeEO::getSortOrder))
				.map((aProcessingTypeEO) -> {

					//Create CustomerClusterDescriptionOTOs from list of CustomerClusterEOs in processingTypeEO
					List<BCiCustomerClusterDescriptionOTO> customerClusterDescriptionList = aProcessingTypeEO.getCustomerClusterCollection().stream()
							.map((aCustomerClusterItem) -> {
								BCcgdCustomerClusterDescriptionOTO customerClusterDescriptionOTO =
										customerCategoryStructureTOHelper.fillCustomerClusterDescriptionOTO(
												new BCcgdCustomerClusterDescriptionOTO(),
												aCustomerClusterItem);

								return customerClusterDescriptionOTO;
							})
							.collect(Collectors.toList());

					//Fill ProcessingTypeDescriptionOTO
					BCigdProcessingTypeDescriptionOTO processingTypeDescriptionOTO = customerCategoryStructureTOHelper.fillProcessingTypeDescriptionOTO(
							new BCcgdProcessingTypeDescriptionOTO(),
							aProcessingTypeEO,
							customerClusterDescriptionList);

					return processingTypeDescriptionOTO;
				})
				.collect(Collectors.toList());

		return processingTypeDescriptionOTOList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCustomerCategoryStructureDetailOTO getCustomerCategoryStructureDetailForNew(BCcDataId aSourceCustomerCategoryStructureId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCnPermissionLevel permissionLevel;
		if (aSourceCustomerCategoryStructureId == null) {
			permissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureCreationPermissionLevel(sessionUser);
		}
		else {
			permissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureCopyingPermissionLevel(
					sessionUser,
					aSourceCustomerCategoryStructureId);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not create/copy customer category structure!");
		}

		BCcTransactionEO transactionEO = createTransaction(
				sessionUser,
				BCnTransactionContext.CUSTOMER_CATEGORY_STRUCTURE,
				null);

		List<BCiCustomerCategoryStructureMemberItemOTO> structureMemberList = new ArrayList<>();

		if (aSourceCustomerCategoryStructureId != null) {
			BCcCustomerCategoryStructureEO sourceCustomerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
					aSourceCustomerCategoryStructureId,
					LockMode.NONE);

			for (BCcCustomerCategoryStructureItemEO customerCategoryStructureItemEO : sourceCustomerCategoryStructureEO.getCustomerCategoryStructureItemCollection()) {
				BCcCustomerCategoryStructureItemTransactionEO itemTransactionEO = copyCustomerCategoryStructureItemData(
						new BCcCustomerCategoryStructureItemTransactionEO(),
						customerCategoryStructureItemEO,
						transactionEO);
				customerDAO.insertCustomerCategoryStructureItemTransaction(itemTransactionEO);
			}
			customerDAO.flush();
			structureMemberList = resolveCustomerCategoryStructureItemList(sessionUser, null, transactionEO.getTransactionId());
		}

		List<BCiCustomerCategoryKpiDescriptionOTO> customerCategoryKpiDescriptionList = resolveCustomerCategoryKpiDescriptionList();
		List<BCiProcessingTypeDescriptionOTO> processingTypeDescriptionList = resolveProcessingTypeDescriptionList();

		BCnPermissionLevel customerCategoryStructureCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerCategoryStructureModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerCategoryStructureDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerCategoryStructurePlanningLevelModificationPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiCustomerCategoryStructureDetailOTO customerCategoryStructureDetailOTO = customerCategoryStructureTOHelper.fillCustomerCategoryStructureDetailOTOForNew(
				new BCcgdCustomerCategoryStructureDetailOTO(),
				transactionEO,
				customerCategoryKpiDescriptionList,
				processingTypeDescriptionList,
				structureMemberList,
				customerCategoryStructureCopyingPermissionLevel,
				customerCategoryStructureModificationPermissionLevel,
				customerCategoryStructureDeletionPermissionLevel,
				customerCategoryStructurePlanningLevelModificationPermissionLevel);

		return customerCategoryStructureDetailOTO;
	}

	private BCcCustomerCategoryStructureItemTransactionEO copyCustomerCategoryStructureItemData(
			BCcCustomerCategoryStructureItemTransactionEO aCustomerCategoryStructureItemTransactionEO,
			BCcCustomerCategoryStructureItemEO aCustomerCategoryStructureItemEO,
			BCcTransactionEO aTransactionEO) {

		aCustomerCategoryStructureItemTransactionEO.setCustomerCategoryStructureItem(null);
		aCustomerCategoryStructureItemTransactionEO.setCustomerCategoryStructure(null);
		aCustomerCategoryStructureItemTransactionEO.setCustomerCategory(aCustomerCategoryStructureItemEO.getCustomerCategory());
		aCustomerCategoryStructureItemTransactionEO.setTransaction(aTransactionEO);
		aCustomerCategoryStructureItemTransactionEO.setParentCustomerCategory(aCustomerCategoryStructureItemEO.getParentCustomerCategory());
		aCustomerCategoryStructureItemTransactionEO.setCustomerCluster(aCustomerCategoryStructureItemEO.getCustomerCluster());
		aCustomerCategoryStructureItemTransactionEO.setCustomerCategoryKpi(aCustomerCategoryStructureItemEO.getCustomerCategoryKpi());
		aCustomerCategoryStructureItemTransactionEO.setDescription(aCustomerCategoryStructureItemEO.getDescription());
		aCustomerCategoryStructureItemTransactionEO.setInternal(aCustomerCategoryStructureItemEO.isInternal());
		aCustomerCategoryStructureItemTransactionEO.setDemoCarCustomerCategory(aCustomerCategoryStructureItemEO.isDemoCarCustomerCategory());
		aCustomerCategoryStructureItemTransactionEO.setDefaultPlanningCustomerCategory(aCustomerCategoryStructureItemEO.isDefaultPlanningCustomerCategory());
		aCustomerCategoryStructureItemTransactionEO.setValidSince(aCustomerCategoryStructureItemEO.getValidSince());
		aCustomerCategoryStructureItemTransactionEO.setValidUntil(aCustomerCategoryStructureItemEO.getValidUntil());
		aCustomerCategoryStructureItemTransactionEO.setPublished(aCustomerCategoryStructureItemEO.isPublished());
		aCustomerCategoryStructureItemTransactionEO.setActive(aCustomerCategoryStructureItemEO.isActive());
		aCustomerCategoryStructureItemTransactionEO.setSortOrder(aCustomerCategoryStructureItemEO.getSortOrder());
		aCustomerCategoryStructureItemTransactionEO.setDeleted(false);
		aCustomerCategoryStructureItemTransactionEO.setOriginalChangeDate(null);

		return aCustomerCategoryStructureItemTransactionEO;
	}

	private BCcCustomerCategoryStructureItemTransactionEO fillCustomerCategoryStructureItemDataForNewMember(
			BCcCustomerCategoryStructureItemTransactionEO aCustomerCategoryStructureItemTransactionEO,
			boolean aIsChannel) {

		aCustomerCategoryStructureItemTransactionEO.setActive(true);
		aCustomerCategoryStructureItemTransactionEO.setPublished(true);
		aCustomerCategoryStructureItemTransactionEO.setInternal(false);
		aCustomerCategoryStructureItemTransactionEO.setDemoCarCustomerCategory(false);
		aCustomerCategoryStructureItemTransactionEO.setDefaultPlanningCustomerCategory(false);
		aCustomerCategoryStructureItemTransactionEO.setValidSince(null);
		aCustomerCategoryStructureItemTransactionEO.setValidUntil(null);
		aCustomerCategoryStructureItemTransactionEO.setSortOrder(null);

		if (aIsChannel) {
			aCustomerCategoryStructureItemTransactionEO.setIncentiveType(null);
		}
		else {
			aCustomerCategoryStructureItemTransactionEO.setIncentiveType(BCnCustomerCategoryIncentiveType.PRIVATE);
		}

		return aCustomerCategoryStructureItemTransactionEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCcDataId createCustomerCategoryStructure(BCiNewCustomerCategoryStructureITO aNewCustomerCategoryStructureITO) {

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = new BCcCustomerCategoryStructureEO();

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel;
		if (aNewCustomerCategoryStructureITO.getSourceCustomerCategoryStructureId() == null) {
			permissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureCreationPermissionLevel(sessionUser);
		}
		else {
			permissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureCopyingPermissionLevel(
					sessionUser,
					aNewCustomerCategoryStructureITO.getSourceCustomerCategoryStructureId());
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not create/copy Customer category structure");
		}

		updateCustomerCategoryStructure(
				getSessionUser(),
				customerCategoryStructureEO,
				aNewCustomerCategoryStructureITO);

		return customerCategoryStructureEO.getCustomerCategoryStructureId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CUSTOMER_CATEGORY_STRUCTURE, paramName = "aChangedCustomerCategoryStructureITO.customerCategoryStructureId")
	public void modifyCustomerCategoryStructure(BCiChangedCustomerCategoryStructureITO aChangedCustomerCategoryStructureITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
				aChangedCustomerCategoryStructureITO.getCustomerCategoryStructureId(),
				LockMode.NONE);

		customerCategoryStructureEO.setChangeTimestamp(aChangedCustomerCategoryStructureITO.getChangeTimestamp());
		updateCustomerCategoryStructure(
				sessionUser,
				customerCategoryStructureEO,
				aChangedCustomerCategoryStructureITO);
	}

	private void updateCustomerCategoryStructure(
			BCiSessionUser aSessionUser,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			BCiCustomerCategoryStructureITO aCustomerCategoryStructureITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(
				aCustomerCategoryStructureITO.getTransactionId(),
				LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				aSessionUser,
				transactionEO,
				BCnTransactionContext.CUSTOMER_CATEGORY_STRUCTURE,
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId());

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		boolean dataChanged = false;
		BCnCustomerCategoryStructureState customerCategoryStructureState = aCustomerCategoryStructureITO.getCustomerStructureState();
		BCcCustomerCategoryStructureEO comparedCustomerCategoryStructureEO = null;
		boolean isCustomerCategoryStructureActivation = false;
		if (!BCsObjectUtils.objectsEqual(customerCategoryStructureState, aCustomerCategoryStructureEO.getCustomerCategoryStructureState())) {
			List<BCnCustomerCategoryStructureState> availableCustomerCategoryStructureStateList = resolveAvailableCustomerCategoryStructureStateList(
					aCustomerCategoryStructureEO.getCustomerCategoryStructureId());
			if (!availableCustomerCategoryStructureStateList.contains(customerCategoryStructureState)) {
				throw new IllegalArgumentException("Invalid state [" + customerCategoryStructureState + "]!");
			}

			dataChanged = true;
			if (BCnCustomerCategoryStructureState.ACTIVE.equals(customerCategoryStructureState)) {
				isCustomerCategoryStructureActivation = true;

				Date validSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate());

				comparedCustomerCategoryStructureEO = customerDAO.getActiveCustomerCategoryStructure();
				comparedCustomerCategoryStructureEO.setActive(false);
				comparedCustomerCategoryStructureEO.setCustomerCategoryStructureState(BCnCustomerCategoryStructureState.EXPIRED);
				comparedCustomerCategoryStructureEO.setValidUntil(BCsCommonUtils.normalizeValidUntil(validSince, -1));
				comparedCustomerCategoryStructureEO.setChangedBy(modificationContext.getCurrentUser());
				comparedCustomerCategoryStructureEO.setChangedAt(modificationContext.getCurrentDate());

				customerDAO.flush();

				List<BCcCustomerCategoryStructureEO> customerCategoryStructureList = customerDAO.getCustomerCategoryStructureList(
						null,
						Set.of(BCnCustomerCategoryStructureState.IN_PROCESS));

				customerCategoryStructureList.stream()
						.filter(e -> !BCsObjectUtils.objectsEqual(e, aCustomerCategoryStructureEO))
						.forEach(e -> {
							e.setCustomerCategoryStructureState(BCnCustomerCategoryStructureState.CANCELED);
							e.setChangedBy(modificationContext.getCurrentUser());
							e.setChangedAt(modificationContext.getCurrentDate());
						});

				Date validUntil = resolveDefaultValidUntil(aSessionUser);

				aCustomerCategoryStructureEO.setActive(true);
				aCustomerCategoryStructureEO.setValidSince(validSince);
				aCustomerCategoryStructureEO.setValidUntil(validUntil);
			}
			else if (BCnCustomerCategoryStructureState.IN_PROCESS.equals(customerCategoryStructureState)) {
				aCustomerCategoryStructureEO.setActive(false);
				aCustomerCategoryStructureEO.setValidSince(null);
				aCustomerCategoryStructureEO.setValidUntil(null);
			}
			else {
				throw new IllegalArgumentException("Unsupported state [" + customerCategoryStructureState + "]!");
			}
			aCustomerCategoryStructureEO.setCustomerCategoryStructureState(customerCategoryStructureState);
		}

		boolean createMode = false;
		//fill EO0
		if (aCustomerCategoryStructureEO.getCustomerCategoryStructureId() == null) {
			createMode = true;
			dataChanged = true;

			String currentDateHashString = String.valueOf(BCsDateTimeUtils.createCurrentDate().hashCode());

			aCustomerCategoryStructureEO.setCustomerCategoryStructureCode(currentDateHashString);
			aCustomerCategoryStructureEO.setCustomerCategoryStructureName(currentDateHashString);
			aCustomerCategoryStructureEO.setCreatedBy(modificationContext.getCurrentUser());
			aCustomerCategoryStructureEO.setCreatedAt(modificationContext.getCurrentDate());
			aCustomerCategoryStructureEO.setChangedBy(modificationContext.getCurrentUser());
			aCustomerCategoryStructureEO.setChangedAt(modificationContext.getCurrentDate());

			customerDAO.insertCustomerCategoryStructure(aCustomerCategoryStructureEO);
		}

		Pair<Boolean, Boolean> customerCategoryStructureItemModificationResult = updateCustomerCategoryStructureItems(
				modificationContext,
				createMode ? null : aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
				aCustomerCategoryStructureITO.getTransactionId(),
				aCustomerCategoryStructureEO,
				comparedCustomerCategoryStructureEO);

		dataChanged = customerCategoryStructureItemModificationResult.getKey() || dataChanged;

		if (dataChanged) {
			aCustomerCategoryStructureEO.setChangedBy(modificationContext.getCurrentUser());
			aCustomerCategoryStructureEO.setChangedAt(modificationContext.getCurrentDate());
		}

		if (comparedCustomerCategoryStructureEO != null) {
			updateCustomerCategoryStructureData(
					aSessionUser,
					aCustomerCategoryStructureEO,
					comparedCustomerCategoryStructureEO,
					!customerCategoryStructureItemModificationResult.getValue());
		}

		if (isCustomerCategoryStructureActivation) {
			budgetCoreService.generateBaselineBudgetContextsForCustomerCategoryStructure(
					aCustomerCategoryStructureEO.getCustomerCategoryStructureId());
			promoteActionCoreService.generatePromoteActionParametersForCustomerCategoryStructure(
					aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
					comparedCustomerCategoryStructureEO.getCustomerCategoryStructureId());
		}

		systemDAO.deleteTransaction(transactionEO);

	}

	private void updateCustomerCategoryStructureData(
			BCiSessionUser aSessionUser,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			BCcCustomerCategoryStructureEO aComparedCustomerCategoryStructureEO,
			boolean aIsCustomerCategoryStructureCompatible) {

		if (aIsCustomerCategoryStructureCompatible) {
			aComparedCustomerCategoryStructureEO.getCustomerCategoryStructureCompatibilityCollection().forEach(e -> createCustomerCategoryStructureCompatibilityRelation(
					aCustomerCategoryStructureEO,
					e.getCompatibleCustomerCategoryStructure()));
			createCustomerCategoryStructureCompatibilityRelation(aCustomerCategoryStructureEO, aComparedCustomerCategoryStructureEO);
		}

		Integer comparedYear = aComparedCustomerCategoryStructureEO.getYear();
		Integer year = BCsDateTimeUtils.createYearOfDate(
				aCustomerCategoryStructureEO.getValidSince(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		int majorVersion;
		int minorVersion;
		if (BCsObjectUtils.objectsEqual(comparedYear, year)) {
			majorVersion = BCsCommonUtils.coalesce(aComparedCustomerCategoryStructureEO.getMajorVersion(), 0);
			minorVersion = BCsCommonUtils.coalesce(aComparedCustomerCategoryStructureEO.getMinorVersion(), 0);
			if (aIsCustomerCategoryStructureCompatible) {
				minorVersion += 1;
			}
			else {
				majorVersion += 1;
				minorVersion = 0;
			}
		}
		else {
			majorVersion = 0;
			minorVersion = 0;
		}

		aCustomerCategoryStructureEO.setYear(year);
		aCustomerCategoryStructureEO.setMajorVersion(majorVersion);
		aCustomerCategoryStructureEO.setMinorVersion(minorVersion);
	}

	private void createCustomerCategoryStructureCompatibilityRelation(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			BCcCustomerCategoryStructureEO aOtherCustomerCategoryStructureEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerCategoryStructureCompatibilityEO customerCategoryStructureCompatibilityEO = new BCcCustomerCategoryStructureCompatibilityEO();
		customerCategoryStructureCompatibilityEO.setCustomerCategoryStructure(aCustomerCategoryStructureEO);
		customerCategoryStructureCompatibilityEO.setCompatibleCustomerCategoryStructure(aOtherCustomerCategoryStructureEO);
		customerDAO.insertCustomerCategoryStructureCompatibility(customerCategoryStructureCompatibilityEO);

		BCcCustomerCategoryStructureCompatibilityEO otherCustomerCategoryStructureCompatibilityEO = new BCcCustomerCategoryStructureCompatibilityEO();
		otherCustomerCategoryStructureCompatibilityEO.setCustomerCategoryStructure(aOtherCustomerCategoryStructureEO);
		otherCustomerCategoryStructureCompatibilityEO.setCompatibleCustomerCategoryStructure(aCustomerCategoryStructureEO);

		customerDAO.insertCustomerCategoryStructureCompatibility(otherCustomerCategoryStructureCompatibilityEO);
	}

	private Date resolveDefaultValidUntil(BCiSessionUser aSessionUser) {
		Date validUntil = BCsCommonUtils.normalizeValidUntil(BCsDateTimeUtils.convertDayMonthYearToDate(
				new BCcDayMonthYear(31, 12, 2099),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale()));

		return validUntil;
	}

	private Pair<Boolean, Boolean> updateCustomerCategoryStructureItems(
			BCcDataModificationContext aModificationContext,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			BCcCustomerCategoryStructureEO aComparedCustomerCategoryStructureEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Map<BCcDataId, BCcDataId> comparedCustomerCategoryRelationMap;
		if (aComparedCustomerCategoryStructureEO != null) {
			List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
					aComparedCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
					null,
					false);
			comparedCustomerCategoryRelationMap = effectiveCustomerCategoryStructureList.stream()
					.collect(HashMap::new, (m, v) -> m.put(v.getCustomerCategoryId(), v.getParentCustomerCategoryId()), HashMap::putAll);
		}
		else {
			comparedCustomerCategoryRelationMap = null;
		}

		AtomicInteger tempSortOrder = new AtomicInteger(Integer.MAX_VALUE);
		Map<BCcDataId, BCcCustomerCategoryStructureItemEO> customerCategoryStructureItemMap = aCustomerCategoryStructureEO.getCustomerCategoryStructureItemCollection().stream()
				.collect(Collectors.toMap(e -> e.getCustomerCategory().getCustomerCategoryId(), e -> e));

		AtomicBoolean dataChanged = new AtomicBoolean(false);
		AtomicBoolean isComparedCustomerCategoryStructureCompatible = new AtomicBoolean(true);
		List<Pair<BCcCustomerCategoryStructureItemEO, Integer>> customerCategoryStructureItemOrderList = new ArrayList<>();
		customerCategoryCoreService.traverseCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				aTransactionId,
				(aCustomerCategoryId) -> {
					/* Root node */
					if (aCustomerCategoryId == null) {
						return null;
					}
					else {
						BCcCustomerCategoryStructureItemEO customerCategoryStructureItemEO = customerCategoryStructureItemMap.get(
								aCustomerCategoryId);
						if (customerCategoryStructureItemEO == null) {
							BCcCustomerCategoryEO customerCategoryEO = customerDAO.getCustomerCategory(aCustomerCategoryId, LockMode.NONE);

							customerCategoryStructureItemEO = new BCcCustomerCategoryStructureItemEO();
							customerCategoryStructureItemEO.setCustomerCategory(customerCategoryEO);
							customerCategoryStructureItemEO.setCustomerCategoryStructure(aCustomerCategoryStructureEO);
						}

						return customerCategoryStructureItemEO;
					}
				},
				(aCustomerCategoryStructureItemEO, aEffectiveCustomerCategoryStructureTransactionalInfo) -> {

					BCcDataId customerCategoryId = aEffectiveCustomerCategoryStructureTransactionalInfo.getCustomerCategoryId();
					BCcDataId parentCustomerCategoryId = aEffectiveCustomerCategoryStructureTransactionalInfo.getParentCustomerCategoryId();

					if (comparedCustomerCategoryRelationMap != null && isComparedCustomerCategoryStructureCompatible.get()) {
						boolean comparedCustomerCategoryExist = comparedCustomerCategoryRelationMap.containsKey(customerCategoryId);
						boolean comparedCustomerCategoryRelationExist = false;
						if (comparedCustomerCategoryExist) {
							BCcDataId comparedParentCustomerCategoryId = comparedCustomerCategoryRelationMap.remove(customerCategoryId);
							if (BCsObjectUtils.objectsEqual(parentCustomerCategoryId, comparedParentCustomerCategoryId, true)) {
								comparedCustomerCategoryRelationExist = true;
							}
						}
						if (!comparedCustomerCategoryRelationExist) {
							isComparedCustomerCategoryStructureCompatible.set(false);
						}
					}

					customerCategoryStructureItemOrderList.add(Pair.of(
							aCustomerCategoryStructureItemEO,
							aCustomerCategoryStructureItemEO.getSortOrder()));
					aCustomerCategoryStructureItemEO.setSortOrder(tempSortOrder.decrementAndGet());
					boolean itemDataChanged = updateCustomerCategoryStructureItem(
							aModificationContext,
							aCustomerCategoryStructureItemEO,
							aEffectiveCustomerCategoryStructureTransactionalInfo);
					customerCategoryStructureItemMap.remove(customerCategoryId);

					if (parentCustomerCategoryId == null) {
						itemDataChanged = updateValue(
								null,
								aCustomerCategoryStructureItemEO.getParentCustomerCategory(),
								aCustomerCategoryStructureItemEO::setParentCustomerCategory,
								itemDataChanged);

						if (itemDataChanged) {
							dataChanged.set(true);
						}
						/* We do not need to process the root node */
						return false;
					}

					if (itemDataChanged) {
						dataChanged.set(true);
					}

					return true;
				},
				(aParentData, aChildData) -> {
					BCcCustomerCategoryEO parentCustomerCategoryEO = aParentData != null ? aParentData.getCustomerCategory() : null;
					boolean itemDataChanged = updateValue(
							parentCustomerCategoryEO,
							aChildData.getParentCustomerCategory(),
							aChildData::setParentCustomerCategory,
							false);

					if (itemDataChanged) {
						dataChanged.set(true);
					}

				}
		);

		List<BCcCustomerCategoryStructureItemTransactionEO> customerCategoryStructureItemTransactionToDeleteList = customerDAO.getCustomerCategoryStructureItemTransactionList(
				aTransactionId,
				true);

		customerCategoryStructureItemTransactionToDeleteList.forEach(
				(aItem) -> {
					BCcCustomerCategoryStructureItemEO customerCategoryStructureItemEO = aItem.getCustomerCategoryStructureItem();
					customerCategoryStructureItemMap.remove(customerCategoryStructureItemEO.getCustomerCategory().getCustomerCategoryId());
					customerDAO.deleteCustomerCategoryStructureItem(customerCategoryStructureItemEO);
				}
		);

		List<BCcCustomerCategoryStructureItemEO> hiddenCustomerCategoryStructureItemList = new ArrayList<>();
		List<BCcDataId> unresolvedCustomerCategoryIdList = new ArrayList<>();
		customerCategoryStructureItemMap.values().forEach(e -> {
			if (e.isPublished()) {
				unresolvedCustomerCategoryIdList.add(e.getCustomerCategoryStructureItemId());
			}
			else {
				e.setSortOrder(tempSortOrder.decrementAndGet());
				hiddenCustomerCategoryStructureItemList.add(e);
			}
		});

		if (!unresolvedCustomerCategoryIdList.isEmpty()) {
			throw new BCxInvalidDataException("Following IDs are not deleted, but should not be in a customer category structure: "
					+ unresolvedCustomerCategoryIdList);
		}

		customerDAO.flush();
		int sortOrderStep = 5;
		int newSortOrder = sortOrderStep;

		for (int i = customerCategoryStructureItemOrderList.size(); i-- > 0; ) {
			Pair<BCcCustomerCategoryStructureItemEO, Integer> pair = customerCategoryStructureItemOrderList.get(
					i);
			BCcCustomerCategoryStructureItemEO customerCategoryStructureItemEO = pair.getLeft();
			Integer originalSortOrder = pair.getRight();

			if (!BCsObjectUtils.objectsEqual(newSortOrder, originalSortOrder)) {
				dataChanged.set(true);
			}
			customerCategoryStructureItemEO.setSortOrder(newSortOrder);
			newSortOrder += sortOrderStep;
		}
		for (BCcCustomerCategoryStructureItemEO customerCategoryStructureItemEO : hiddenCustomerCategoryStructureItemList) {
			customerCategoryStructureItemEO.setSortOrder(newSortOrder);
			newSortOrder += sortOrderStep;
		}

		if (isComparedCustomerCategoryStructureCompatible.get() && comparedCustomerCategoryRelationMap != null
				&& comparedCustomerCategoryRelationMap.isEmpty()) {
			return Pair.of(dataChanged.get(), false);
		}

		return Pair.of(dataChanged.get(), true);
	}

	private boolean updateCustomerCategoryStructureItem(
			BCcDataModificationContext aModificationContext,
			BCcCustomerCategoryStructureItemEO aCustomerCategoryStructureItemEO,
			BCiEffectiveCustomerCategoryStructureTransactionalInfo aEffectiveCustomerCategoryStructureInfo) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerClusterEO customerClusterEO = null;
		if (aEffectiveCustomerCategoryStructureInfo.getCustomerClusterId() != null) {
			customerClusterEO = customerDAO.getCustomerCluster(
					aEffectiveCustomerCategoryStructureInfo.getCustomerClusterId(),
					LockMode.NONE);
		}
		BCcCustomerCategoryKpiEO customerCategoryKpiEO = null;
		if (aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryKpiId() != null) {
			customerCategoryKpiEO = customerDAO.getCustomerCategoryKpi(
					aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryKpiId(), LockMode.NONE);
		}

		boolean changed = updateValue(
				customerClusterEO,
				aCustomerCategoryStructureItemEO.getCustomerCluster(),
				aCustomerCategoryStructureItemEO::setCustomerCluster,
				false);
		changed = updateValue(
				customerCategoryKpiEO,
				aCustomerCategoryStructureItemEO.getCustomerCategoryKpi(),
				aCustomerCategoryStructureItemEO::setCustomerCategoryKpi,
				changed);
		changed = updateValue(
				aEffectiveCustomerCategoryStructureInfo.getDescription(),
				aCustomerCategoryStructureItemEO.getDescription(),
				aCustomerCategoryStructureItemEO::setDescription,
				changed);
		changed = updateValue(
				aEffectiveCustomerCategoryStructureInfo.getDescription(),
				aCustomerCategoryStructureItemEO.getDescription(),
				aCustomerCategoryStructureItemEO::setDescription,
				changed);
		changed = updateValue(
				aEffectiveCustomerCategoryStructureInfo.isDemoCarCustomerCategory(),
				aCustomerCategoryStructureItemEO.isDemoCarCustomerCategory(),
				aCustomerCategoryStructureItemEO::setDemoCarCustomerCategory,
				changed);
		changed = updateValue(
				aEffectiveCustomerCategoryStructureInfo.getIncentiveType(),
				aCustomerCategoryStructureItemEO.getIncentiveType(),
				aCustomerCategoryStructureItemEO::setIncentiveType,
				changed);
		/* HPTASK martin.jurcik 12.09.2023 12:31 dummy value of isInternal */
		changed = updateValue(
				false,
				aCustomerCategoryStructureItemEO.isInternal(),
				aCustomerCategoryStructureItemEO::setInternal,
				changed);
		changed = updateValue(
				aEffectiveCustomerCategoryStructureInfo.isDemoCarCustomerCategory(),
				aCustomerCategoryStructureItemEO.isDemoCarCustomerCategory(),
				aCustomerCategoryStructureItemEO::setDemoCarCustomerCategory,
				changed);
		changed = updateValue(
				aEffectiveCustomerCategoryStructureInfo.getValidSince(),
				aCustomerCategoryStructureItemEO.getValidSince(),
				aCustomerCategoryStructureItemEO::setValidSince,
				changed);
		changed = updateValue(
				aEffectiveCustomerCategoryStructureInfo.getValidUntil(),
				aCustomerCategoryStructureItemEO.getValidUntil(),
				aCustomerCategoryStructureItemEO::setValidUntil,
				changed);
		changed = updateValue(
				aEffectiveCustomerCategoryStructureInfo.isActive(),
				aCustomerCategoryStructureItemEO.isActive(),
				aCustomerCategoryStructureItemEO::setActive,
				changed);
		aCustomerCategoryStructureItemEO.setPublished(true);

		if (aCustomerCategoryStructureItemEO.getCustomerCategoryStructureItemId() == null) {
			aCustomerCategoryStructureItemEO.setCreatedBy(aModificationContext.getCurrentUser());
			aCustomerCategoryStructureItemEO.setCreatedAt(aModificationContext.getCurrentDate());
			aCustomerCategoryStructureItemEO.setChangedBy(aModificationContext.getCurrentUser());
			aCustomerCategoryStructureItemEO.setChangedAt(aModificationContext.getCurrentDate());

			customerDAO.insertCustomerCategoryStructureItem(aCustomerCategoryStructureItemEO);
		}
		else if (changed) {
			aCustomerCategoryStructureItemEO.setChangedBy(aModificationContext.getCurrentUser());
			aCustomerCategoryStructureItemEO.setChangedAt(aModificationContext.getCurrentDate());
		}

		return changed;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CUSTOMER_CATEGORY_STRUCTURE, paramName = CUSTOMER_CATEGORY_STRUCTURE_ID_PARAM_NAME)
	public void deleteCustomerCategoryStructure(BCcDataId aCustomerCategoryStructureId, Long aChangeTimestamp) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				LockMode.PESSIMISTIC_WRITE);
		customerCategoryStructureEO.setChangeTimestamp(aChangeTimestamp);

		customerDAO.deleteCustomerCategoryStructure(customerCategoryStructureEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiStartTransactionResultOTO startCustomerCategoryStructureTransaction(BCcDataId aCustomerCategoryStructureId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcTransactionEO transactionEO = createTransaction(
				sessionUser,
				BCnTransactionContext.CUSTOMER_CATEGORY_STRUCTURE,
				aCustomerCategoryStructureId);

		BCiStartTransactionResultOTO startTransactionResultOTO = customerCategoryStructureTOHelper.fillStartTransactionResultOTO(
				new BCcgdStartTransactionResultOTO(),
				transactionEO,
				false);

		return startTransactionResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void rollbackCustomerCategoryStructureTransaction(BCcDataId aCustomerCategoryStructureId, BCcDataId aTransactionId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiSessionUser sessionUser = getSessionUser();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateTransaction(sessionUser, transactionEO, BCnTransactionContext.CUSTOMER_CATEGORY_STRUCTURE, aCustomerCategoryStructureId);

		systemDAO.deleteTransaction(transactionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCustomerCategoryStructureMemberDetailOTO getCustomerCategoryStructureMemberDetail(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberViewingPermissionLevel(
				sessionUser,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not view customer category structure member!");
		}

		BCiEffectiveCustomerCategoryStructureInfo effectiveCustomerCategoryStructureInfo = customerDAO.getEffectiveCustomerCategoryStructureTransactionItem(
				aCustomerCategoryStructureId,
				aTransactionId,
				aCustomerCategoryId);

		BCcDataId customerCategoryId = effectiveCustomerCategoryStructureInfo.getCustomerCategoryId();
		BCnPermissionLevel customerCategoryCodeFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryCodeFieldPermissionLevel(
				sessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null);
		BCnPermissionLevel customerCategoryNameFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryNameFieldPermissionLevel(
				sessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId);
		BCnPermissionLevel parentCustomerCategoryFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberParentCustomerCategoryFieldPermissionLevel(
				sessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId);
		BCnPermissionLevel customerClusterFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerClusterFieldPermissionLevel(
				sessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null);
		BCnPermissionLevel customerCategoryKpiFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryKpiFieldPermissionLevel(
				sessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null);
		BCnPermissionLevel isDemoCustomerCategoryFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberIsDemoCustomerCategoryFieldPermissionLevel(
				sessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null);
		BCnPermissionLevel incentiveTypeFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberIncentiveTypeFieldPermissionLevel(
				sessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null);
		BCnPermissionLevel activityFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberActivityFieldPermissionLevel(
				sessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId);

		BCnPermissionLevel customerCategoryStructureMemberModificationPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberModificationPermissionLevel(
				sessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId);
		BCnPermissionLevel customerCategoryStructureMemberDeletionPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberDeletionPermissionLevel(
				sessionUser,
				customerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId);

		BCiCustomerCategoryStructureMemberDetailOTO customerCategoryStructureMemberDetailOTO = customerCategoryStructureTOHelper.fillCustomerCategoryStructureMemberDetailOTO(
				new BCcgdCustomerCategoryStructureMemberDetailOTO(),
				effectiveCustomerCategoryStructureInfo,
				customerCategoryCodeFieldPermissionLevel,
				customerCategoryNameFieldPermissionLevel,
				parentCustomerCategoryFieldPermissionLevel,
				customerClusterFieldPermissionLevel,
				customerCategoryKpiFieldPermissionLevel,
				isDemoCustomerCategoryFieldPermissionLevel,
				incentiveTypeFieldPermissionLevel,
				activityFieldPermissionLevel,
				customerCategoryStructureMemberModificationPermissionLevel,
				customerCategoryStructureMemberDeletionPermissionLevel);

		return customerCategoryStructureMemberDetailOTO;
	}

	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCustomerCategoryStructureMemberDetailOTO getCustomerCategoryStructureMemberDetailForNew(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aParentCustomerCategoryId,
			boolean aIsCustomerCategoryChannel,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCreationPermissionLevel(
				sessionUser,
				aCustomerCategoryStructureId,
				aTransactionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not create customer category structure member!");
		}

		BCcCustomerCategoryEO parentCustomerCategoryEO = null;
		if (aParentCustomerCategoryId != null) {
			parentCustomerCategoryEO = customerDAO.getCustomerCategory(aParentCustomerCategoryId, LockMode.NONE);
		}

		BCnPermissionLevel customerCategoryCodeFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryCodeFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerCategoryStructureId,
				aTransactionId,
				aIsCustomerCategoryChannel);
		BCnPermissionLevel customerCategoryNameFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryNameFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerCategoryStructureId,
				aTransactionId);
		BCnPermissionLevel parentCustomerCategoryFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberParentCustomerCategoryFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerCategoryStructureId,
				aTransactionId);
		BCnPermissionLevel customerClusterFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerClusterFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerCategoryStructureId,
				aTransactionId,
				aIsCustomerCategoryChannel);
		BCnPermissionLevel customerCategoryKpiFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryKpiFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerCategoryStructureId,
				aTransactionId,
				aIsCustomerCategoryChannel);
		BCnPermissionLevel isDemoCustomerCategoryFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberIsDemoCustomerCategoryFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerCategoryStructureId,
				aTransactionId,
				aIsCustomerCategoryChannel);
		BCnPermissionLevel incentiveTypeFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberIncentiveTypeFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerCategoryStructureId,
				aTransactionId,
				aIsCustomerCategoryChannel);
		BCnPermissionLevel activityFieldPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberActivityFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerCategoryStructureId,
				aTransactionId);

		BCnPermissionLevel customerCategoryStructureMemberModificationPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberModificationPermissionLevel(
				sessionUser,
				null,
				aCustomerCategoryStructureId,
				aTransactionId);
		BCnPermissionLevel customerCategoryStructureMemberDeletionPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberDeletionPermissionLevel(
				sessionUser,
				null,
				aCustomerCategoryStructureId,
				aTransactionId);

		BCcCustomerCategoryStructureItemTransactionEO customerCategoryStructureItemTransactionEO = fillCustomerCategoryStructureItemDataForNewMember(
				new BCcCustomerCategoryStructureItemTransactionEO(),
				aIsCustomerCategoryChannel);

		BCiCustomerCategoryStructureMemberDetailOTO customerCategoryStructureMemberDetailOTO = customerCategoryStructureTOHelper.fillCustomerCategoryStructureMemberDetailOTOForNew(
				new BCcgdCustomerCategoryStructureMemberDetailOTO(),
				parentCustomerCategoryEO,
				customerCategoryStructureItemTransactionEO,
				aIsCustomerCategoryChannel,
				/* channel code is not editable so we have to fill some dummy value... */
				aIsCustomerCategoryChannel ? BCsCommonConsts.CUSTOMER_CATEGORY_CHANEL_CODE_PREFIX : null,
				customerCategoryCodeFieldPermissionLevel,
				customerCategoryNameFieldPermissionLevel,
				parentCustomerCategoryFieldPermissionLevel,
				customerClusterFieldPermissionLevel,
				customerCategoryKpiFieldPermissionLevel,
				isDemoCustomerCategoryFieldPermissionLevel,
				incentiveTypeFieldPermissionLevel,
				activityFieldPermissionLevel,
				customerCategoryStructureMemberModificationPermissionLevel, customerCategoryStructureMemberDeletionPermissionLevel);

		return customerCategoryStructureMemberDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCustomerCategoryStructureMemberModificationResultOTO createCustomerCategoryStructureMember(
			BCiNewCustomerCategoryStructureMemberITO aNewCustomerCategoryStructureMemberITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberCreationPermissionLevel(
				sessionUser,
				aNewCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
				aNewCustomerCategoryStructureMemberITO.getTransactionId());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not create customer category structure member!");
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerCategoryEO customerCategoryEO;
		String customerCategoryCode;
		String customerCategoryName = aNewCustomerCategoryStructureMemberITO.getCustomerCategoryName();
		if (aNewCustomerCategoryStructureMemberITO.isChannel()) {
			customerCategoryCode = customerDAO.generateCustomerCategoryChannelCode();
			customerCategoryEO = new BCcCustomerCategoryEO();
			customerCategoryEO.setChannel(true);
			customerCategoryEO.setSystem(false);
			customerCategoryEO.setCustomerCategoryCode(customerCategoryCode);
		}
		else {
			customerCategoryCode = aNewCustomerCategoryStructureMemberITO.getCustomerCategoryCode();

			customerCategoryEO = customerDAO.findCustomerCategory(aNewCustomerCategoryStructureMemberITO.getCustomerCategoryCode());
			if (customerCategoryEO == null) {
				customerCategoryEO = new BCcCustomerCategoryEO();
				customerCategoryEO.setChannel(false);
				customerCategoryEO.setSystem(false);
			}
			else {
				BCiEffectiveCustomerCategoryStructureTransactionalItemOTO effectiveCustomerCategoryStructureTransactionItemOTO = customerDAO.findEffectiveCustomerCategoryStructureTransactionItem(
						aNewCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
						aNewCustomerCategoryStructureMemberITO.getTransactionId(),
						customerCategoryEO.getCustomerCategoryId());
				if (effectiveCustomerCategoryStructureTransactionItemOTO != null) {
					throw localizableException(
							BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey(
									"$$facade.customercategory.customerCategoryAlreadyExists|||The customer category ["
											+ effectiveCustomerCategoryStructureTransactionItemOTO.getCustomerCategoryCode()
											+ "] is already part of this strucutre!##")),
							BCnMessageType.ERROR);
				}
			}
		}

		BCiCustomerCategoryStructureMemberModificationResultOTO result = updateCustomerCategoryStructureItemTransaction(
				sessionUser,
				aNewCustomerCategoryStructureMemberITO,
				customerCategoryCode,
				customerCategoryName,
				customerCategoryEO);

		return result;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCustomerCategoryStructureMemberModificationResultOTO modifyCustomerCategoryStructureMember(
			BCiChangedCustomerCategoryStructureMemberITO aChangedCustomerCategoryStructureMemberITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureMemberModificationPermissionLevel(
				sessionUser,
				aChangedCustomerCategoryStructureMemberITO.getCustomerCategoryId(),
				aChangedCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
				aChangedCustomerCategoryStructureMemberITO.getTransactionId());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not modify customer category structure member!");
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerCategoryEO customerCategoryEO = customerDAO.getCustomerCategory(
				aChangedCustomerCategoryStructureMemberITO.getCustomerCategoryId(),
				LockMode.PESSIMISTIC_WRITE);

		BCiCustomerCategoryStructureMemberModificationResultOTO result = updateCustomerCategoryStructureItemTransaction(
				sessionUser,
				aChangedCustomerCategoryStructureMemberITO,
				aChangedCustomerCategoryStructureMemberITO.getCustomerCategoryCode(),
				aChangedCustomerCategoryStructureMemberITO.getCustomerCategoryName(),
				customerCategoryEO);
		return result;
	}

	private boolean updateCustomerCategory(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerStructureId,
			BCcDataId aTransactionId,
			BCcCustomerCategoryEO aCustomerCategoryEO,
			String aCustomerCategoryCode,
			String aCustomerCategoryName) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCsFacadeValidationUtils.validateDuplicity2(
				aCustomerCategoryEO,
				aCustomerCategoryCode,
				(e) -> customerDAO.findCustomerCategory(aCustomerCategoryCode),
				BCsResourceManagementUtils.createDummyResourceKey(
						"$$customercategory.facade.customercategoryalreadyexists|||The customer category %s already exists##"),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_MEMBER_DETAIL_OTO.CUSTOMER_CATEGORY_CODE);

		boolean changed = validateAndUpdateValue(
				aCustomerCategoryCode,
				aCustomerCategoryEO.getCustomerCategoryCode(),
				!BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE,
				() -> adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryCodeFieldPermissionLevel(
						aSessionUser,
						aCustomerCategoryEO.getCustomerCategoryId(),
						aCustomerStructureId,
						aTransactionId,
						aCustomerCategoryEO.isChannel()),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_MEMBER_DETAIL_OTO.CUSTOMER_CATEGORY_CODE,
				aCustomerCategoryEO::setCustomerCategoryCode,
				false);
		changed = validateAndUpdateValue(
				aCustomerCategoryName,
				aCustomerCategoryEO.getCustomerCategoryName(),
				!BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_NULLABLE,
				() -> adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryNameFieldPermissionLevel(
						aSessionUser,
						aCustomerCategoryEO.getCustomerCategoryId(),
						aCustomerStructureId,
						aTransactionId),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_MEMBER_DETAIL_OTO.CUSTOMER_CATEGORY_NAME,
				aCustomerCategoryEO::setCustomerCategoryName,
				changed);

		if (aCustomerCategoryEO.getCustomerCategoryId() == null) {
			changed = true;
			customerDAO.insertCustomerCategory(aCustomerCategoryEO);
			planningCoreService.generateValueLevelsForCustomerCategories(List.of(aCustomerCategoryEO.getCustomerCategoryId()));
		}

		return changed;
	}

	private BCiCustomerCategoryStructureMemberModificationResultOTO updateCustomerCategoryStructureItemTransaction(
			BCiSessionUser aSessionUser,
			BCiCustomerCategoryStructureMemberITO aCustomerCategoryStructureMemberITO,
			String aCustomerCategoryCode, String aCustomerCategoryName,
			BCcCustomerCategoryEO aCustomerCategoryEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(
				aCustomerCategoryStructureMemberITO.getTransactionId(),
				LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				aSessionUser,
				transactionEO,
				BCnTransactionContext.CUSTOMER_CATEGORY_STRUCTURE,
				aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId());

		updateCustomerCategory(
				aSessionUser,
				aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
				aCustomerCategoryStructureMemberITO.getTransactionId(),
				aCustomerCategoryEO,
				aCustomerCategoryCode,
				aCustomerCategoryName);

		modifyCustomerCategoryStructureItemTransactionData(
				transactionEO,
				aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
				aCustomerCategoryEO.getCustomerCategoryId(),
				aCustomerCategoryStructureItemTransactionEO -> updateCustomerCategoryStructureItemTransaction(
						aSessionUser,
						aCustomerCategoryStructureItemTransactionEO,
						aCustomerCategoryStructureMemberITO));

		systemDAO.flush();

		BCiCustomerCategoryStructureMemberModificationResultOTO result = resolveCustomerCategoryStructureMemberModificationResult(
				aSessionUser,
				aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
				transactionEO,
				aCustomerCategoryEO.getCustomerCategoryId());
		return result;
	}

	private BCiCustomerCategoryStructureMemberModificationResultOTO resolveCustomerCategoryStructureMemberModificationResult(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId,
			BCcTransactionEO aTransactionEO,
			BCcDataId aCurrentCustomerCategoryId) {

		List<BCiCustomerCategoryStructureMemberItemOTO> customerCategoryStructureMemberList = resolveCustomerCategoryStructureItemList(
				aSessionUser,
				aCustomerCategoryStructureId,
				aTransactionEO.getTransactionId());

		BCiCustomerCategoryStructureMemberModificationResultOTO result = customerCategoryStructureTOHelper.fillCustomerCategoryStructureMemberModificationResult(
				new BCcgdCustomerCategoryStructureMemberModificationResultOTO(),
				true,
				null,
				aCurrentCustomerCategoryId,
				customerCategoryStructureMemberList);

		return result;

	}

	private void modifyCustomerCategoryStructureItemTransactionData(
			BCcTransactionEO aTransactionEO,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId,
			Consumer<BCcCustomerCategoryStructureItemTransactionEO> aUpdater) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerCategoryStructureItemTransactionEO customerCategoryStructureItemTransactionEO = customerDAO.findCustomerCategoryStructureItemTransactionEO(
				aTransactionEO.getTransactionId(),
				aCustomerCategoryStructureId,
				aCustomerCategoryId);
		if (customerCategoryStructureItemTransactionEO == null) {

			BCcCustomerCategoryStructureItemEO customerCategoryStructureItemEO = null;
			BCcCustomerCategoryStructureEO customerCategoryStructureEO = null;
			BCcCustomerCategoryEO customerCategoryEO = null;

			customerCategoryStructureItemTransactionEO = new BCcCustomerCategoryStructureItemTransactionEO();

			if (aCustomerCategoryStructureId != null) {
				customerCategoryStructureItemEO = customerDAO.findCustomerCategoryStructureItem(
						aCustomerCategoryStructureId,
						aCustomerCategoryId);
				if (customerCategoryStructureItemEO == null) {
					customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
							aCustomerCategoryStructureId,
							LockMode.NONE);
				}
			}
			if (customerCategoryStructureItemEO == null) {
				customerCategoryEO = customerDAO.getCustomerCategory(aCustomerCategoryId, LockMode.NONE);
				fillCustomerCategoryStructureItemDataForNewMember(customerCategoryStructureItemTransactionEO, customerCategoryEO.isChannel());
			}
			else {
				copyCustomerCategoryStructureItemData(
						customerCategoryStructureItemTransactionEO,
						customerCategoryStructureItemEO,
						aTransactionEO);
			}

			customerCategoryStructureItemTransactionEO.setTransaction(aTransactionEO);
			customerCategoryStructureItemTransactionEO.setCustomerCategoryStructureItem(customerCategoryStructureItemEO);
			customerCategoryStructureItemTransactionEO.setCustomerCategoryStructure(customerCategoryStructureEO);
			customerCategoryStructureItemTransactionEO.setCustomerCategory(customerCategoryEO);
			customerCategoryStructureItemTransactionEO.setOriginalChangeDate(
					customerCategoryStructureItemEO != null ? customerCategoryStructureItemEO.getChangeDate() : null);
			customerCategoryStructureItemTransactionEO.setSortOrder(
					customerCategoryStructureItemEO != null ? customerCategoryStructureItemEO.getSortOrder() : null);
		}

		aUpdater.accept(customerCategoryStructureItemTransactionEO);

		if (customerCategoryStructureItemTransactionEO.getCustomerCategoryStructureItemTransactionId() == null) {
			customerDAO.insertCustomerCategoryStructureItemTransaction(customerCategoryStructureItemTransactionEO);
		}

	}

	private void updateCustomerCategoryStructureItemTransaction(
			BCiSessionUser aSessionUser,
			BCcCustomerCategoryStructureItemTransactionEO aCustomerCategoryStructureItemTransactionEO,
			BCiCustomerCategoryStructureMemberITO aCustomerCategoryStructureMemberITO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerCategoryEO parentCustomerCategoryEO =
				aCustomerCategoryStructureMemberITO.getParentCustomerCategoryId() != null ? customerDAO.getCustomerCategory(
						aCustomerCategoryStructureMemberITO.getParentCustomerCategoryId(),
						LockMode.NONE)
						: null;
		BCcCustomerClusterEO customerClusterEO =
				aCustomerCategoryStructureMemberITO.getCustomerClusterId() != null ? customerDAO.getCustomerCluster(
						aCustomerCategoryStructureMemberITO.getCustomerClusterId(),
						LockMode.NONE)
						: null;
		BCcCustomerCategoryKpiEO customerCategoryKpiEO =
				aCustomerCategoryStructureMemberITO.getCustomerCategoryKpiId() != null ? customerDAO.getCustomerCategoryKpi(
						aCustomerCategoryStructureMemberITO.getCustomerCategoryKpiId(), LockMode.NONE)
						: null;

		BCcDataId customerCategoryId = aCustomerCategoryStructureItemTransactionEO.getCustomerCategory()
				!= null ? aCustomerCategoryStructureItemTransactionEO.getCustomerCategory().getCustomerCategoryId() :
				aCustomerCategoryStructureItemTransactionEO.getCustomerCategoryStructureItem().getCustomerCategory().getCustomerCategoryId();

		boolean changed = validateAndUpdateValue(
				customerClusterEO,
				aCustomerCategoryStructureItemTransactionEO.getCustomerCluster(),
				!BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CLUSTER_ID_NULLABLE,
				() -> adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerClusterFieldPermissionLevel(
						aSessionUser,
						customerCategoryId,
						aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
						aCustomerCategoryStructureMemberITO.getTransactionId(),
						null),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_MEMBER_DETAIL_OTO.CUSTOMER_CLUSTER,
				aCustomerCategoryStructureItemTransactionEO::setCustomerCluster,
				false);
		changed = validateAndUpdateValue(
				customerCategoryKpiEO,
				aCustomerCategoryStructureItemTransactionEO.getCustomerCategoryKpi(),
				!BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE,
				() -> adminSecurityResolver.resolveCustomerCategoryStructureMemberCustomerCategoryKpiFieldPermissionLevel(
						aSessionUser,
						customerCategoryId,
						aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
						aCustomerCategoryStructureMemberITO.getTransactionId(),
						null),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_MEMBER_DETAIL_OTO.CUSTOMER_CATEGORY_KPI,
				aCustomerCategoryStructureItemTransactionEO::setCustomerCategoryKpi,
				changed);
		changed = updateValue(
				aCustomerCategoryStructureMemberITO.getDescription(),
				aCustomerCategoryStructureItemTransactionEO.getDescription(),
				aCustomerCategoryStructureItemTransactionEO::setDescription,
				changed);
		changed = validateAndUpdateValue(
				aCustomerCategoryStructureMemberITO.isDemoCarCustomerCategory(),
				aCustomerCategoryStructureItemTransactionEO.getDemoCarCustomerCategory(),
				!BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_DEMO_CAR_CUSTOMER_CATEGORY_NULLABLE,
				() -> adminSecurityResolver.resolveCustomerCategoryStructureMemberIsDemoCustomerCategoryFieldPermissionLevel(
						aSessionUser,
						customerCategoryId,
						aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
						aCustomerCategoryStructureMemberITO.getTransactionId(),
						null),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_MEMBER_DETAIL_OTO.DEMO_CAR_CUSTOMER_CATEGORY,
				aCustomerCategoryStructureItemTransactionEO::setDemoCarCustomerCategory,
				changed);
		changed = validateAndUpdateValue(
				aCustomerCategoryStructureMemberITO.getIncentiveType(),
				aCustomerCategoryStructureItemTransactionEO.getIncentiveType(),
				!BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.INCENTIVE_TYPE_NULLABLE,
				() -> adminSecurityResolver.resolveCustomerCategoryStructureMemberIncentiveTypeFieldPermissionLevel(
						aSessionUser,
						customerCategoryId,
						aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
						aCustomerCategoryStructureMemberITO.getTransactionId(),
						null),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_MEMBER_DETAIL_OTO.INCENTIVE_TYPE,
				aCustomerCategoryStructureItemTransactionEO::setIncentiveType,
				changed);
		boolean activeFieldChanged = validateAndUpdateValue(
				aCustomerCategoryStructureMemberITO.isActive(),
				aCustomerCategoryStructureItemTransactionEO.getActive(),
				!BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.INCENTIVE_TYPE_NULLABLE,
				() -> adminSecurityResolver.resolveCustomerCategoryStructureMemberActivityFieldPermissionLevel(
						aSessionUser,
						customerCategoryId,
						aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
						aCustomerCategoryStructureMemberITO.getTransactionId()),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_MEMBER_DETAIL_OTO.INCENTIVE_TYPE,
				aCustomerCategoryStructureItemTransactionEO::setActive,
				false);
		changed = activeFieldChanged || changed;

		if (activeFieldChanged) {
			if (BooleanUtils.toBoolean(aCustomerCategoryStructureItemTransactionEO.getActive())) {
				BCcCustomerCategoryStructureItemEO customerCategoryStructureItemEO = aCustomerCategoryStructureItemTransactionEO.getCustomerCategoryStructureItem();
				if (customerCategoryStructureItemEO != null && customerCategoryStructureItemEO.isActive()) {
					aCustomerCategoryStructureItemTransactionEO.setValidSince(customerCategoryStructureItemEO.getValidSince());
					aCustomerCategoryStructureItemTransactionEO.setValidUntil(customerCategoryStructureItemEO.getValidUntil());
				}
				else {
					aCustomerCategoryStructureItemTransactionEO.setValidSince(BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate()));
					aCustomerCategoryStructureItemTransactionEO.setValidUntil(resolveDefaultValidUntil(aSessionUser));
				}
			}
			else {
				aCustomerCategoryStructureItemTransactionEO.setValidUntil(BCsCommonUtils.normalizeValidUntil(
						BCsDateTimeUtils.createCurrentDate(),
						-1));
			}
		}
		aCustomerCategoryStructureItemTransactionEO.setDeleted(false);

		boolean invalidSortOrder = false;
		boolean defaultSortOrder = false;
		if (aCustomerCategoryStructureItemTransactionEO.getSortOrder() == null) {
			invalidSortOrder = true;
			defaultSortOrder = true;
			aCustomerCategoryStructureItemTransactionEO.setSortOrder(Integer.MAX_VALUE);
		}

		if (aCustomerCategoryStructureItemTransactionEO.getCustomerCategoryStructureItemTransactionId() == null) {
			customerDAO.insertCustomerCategoryStructureItemTransaction(aCustomerCategoryStructureItemTransactionEO);
			customerDAO.flush();
		}

		if (!BCsObjectUtils.objectsEqual(parentCustomerCategoryEO, aCustomerCategoryStructureItemTransactionEO.getParentCustomerCategory())) {
			invalidSortOrder = true;
		}

		if (invalidSortOrder) {

			/* Find siblings */
			List<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> effectiveCustomerCategoryStructureTransactionItemList = customerDAO.getEffectiveCustomerCategoryStructureTransactionItemList(
					aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
					aCustomerCategoryStructureMemberITO.getTransactionId(),
					null,
					parentCustomerCategoryEO != null ? parentCustomerCategoryEO.getCustomerCategoryId() : null,
					true,
					true);
			if (defaultSortOrder) {

				int sortOrder = effectiveCustomerCategoryStructureTransactionItemList.stream().mapToInt(BCiEffectiveCustomerCategoryStructureInfo::getSortOrder).max().orElse(
						1);
				aCustomerCategoryStructureItemTransactionEO.setSortOrder(sortOrder);

				customerDAO.flush();
			}

			List<BCcDataId> customerCategoryIdList = effectiveCustomerCategoryStructureTransactionItemList.stream().map(BCiCustomerCategoryInfo::getCustomerCategoryId).collect(
					Collectors.toList());
			customerCategoryIdList.add(customerCategoryId);

			reorderCustomerCategories(
					aCustomerCategoryStructureMemberITO.getCustomerCategoryStructureId(),
					parentCustomerCategoryEO != null ? parentCustomerCategoryEO.getCustomerCategoryId() : null,
					customerCategoryIdList,
					aCustomerCategoryStructureItemTransactionEO.getTransaction());

		}

	}

	private void validateParentCustomerCategory(
			BCcCustomerCategoryEO aCustomerCategoryEO,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId) {

		if (aCustomerCategoryEO == null) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiEffectiveCustomerCategoryStructureTransactionalItemOTO effectiveCustomerCategoryStructureTransactionItemEO = customerDAO.findEffectiveCustomerCategoryStructureTransactionItem(
				aCustomerCategoryStructureId,
				aTransactionId,
				aCustomerCategoryEO.getCustomerCategoryId());

		if (effectiveCustomerCategoryStructureTransactionItemEO == null) {
			throw new IllegalArgumentException("Parent category is not part of the structure!");
		}

		if (!effectiveCustomerCategoryStructureTransactionItemEO.isChannel()) {
			throw new IllegalArgumentException("Only channel can be parent!");
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void deleteCustomerCategoryStructureMember(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId,
			BCcDataId aTransactionId) {

		/* HPTASK simon.kohout 19.10.2023 17:38 do we still need it?*/
		throw new BCxNotImplementedException();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCustomerCategoryStructureMemberModificationResultOTO orderCustomerCategoryStructureMembers(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aParentCustomerCategoryId,
			List<BCcDataId> aCustomerCategoryIdList,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(
				aTransactionId,
				LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.CUSTOMER_CATEGORY_STRUCTURE,
				aCustomerCategoryStructureId);

		reorderCustomerCategories(aCustomerCategoryStructureId, aParentCustomerCategoryId, aCustomerCategoryIdList, transactionEO);
		systemDAO.flush();

		BCiCustomerCategoryStructureMemberModificationResultOTO customerCategoryStructureMemberModificationResultOTO = resolveCustomerCategoryStructureMemberModificationResult(
				sessionUser,
				aCustomerCategoryStructureId,
				transactionEO,
				aParentCustomerCategoryId);
		return customerCategoryStructureMemberModificationResultOTO;
	}

	private void reorderCustomerCategories(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aParentCustomerCategoryId,
			List<BCcDataId> aCustomerCategoryIdList,
			BCcTransactionEO aTransactionEO) {

		if (aParentCustomerCategoryId != null) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			BCcCustomerCategoryEO customerCategoryEO = customerDAO.getCustomerCategory(aParentCustomerCategoryId, LockMode.NONE);
			validateParentCustomerCategory(customerCategoryEO, aCustomerCategoryStructureId, aTransactionEO.getTransactionId());
		}

		Set<BCcDataId> customerCategoryIdSet = new HashSet<>(aCustomerCategoryIdList);

		BCcCustomerCategoryStructureTreeItem parentItem = new BCcCustomerCategoryStructureTreeItem();
		Map<BCcCustomerCategoryStructureTreeItem, BCcCustomerCategoryStructureTreeItem> originalParentRelationMap = new HashMap<>();
		customerCategoryCoreService.traverseCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				aTransactionEO.getTransactionId(),
				aDataId -> {
					if (BCsObjectUtils.objectsEqual(aParentCustomerCategoryId, aDataId)) {
						return parentItem;
					}
					else {
						return new BCcCustomerCategoryStructureTreeItem();
					}

				},
				(aTreeItem, aEffectiveCustomerCategoryStructureTransactionalInfo) -> {
					aTreeItem.setInfo(aEffectiveCustomerCategoryStructureTransactionalInfo);
					if (customerCategoryIdSet.contains(aEffectiveCustomerCategoryStructureTransactionalInfo.getCustomerCategoryId())) {
						parentItem.getChildList().add(0, aTreeItem);
					}
					return true;
				}, (aParent, aChild) -> {
					if (!customerCategoryIdSet.contains(aChild.getInfo().getCustomerCategoryId())) {
						aParent.getChildList().add(0, (aChild));
					}
					originalParentRelationMap.put(aChild, aParent);
				});

		parentItem.getChildList().sort(Comparator.comparing(e -> {
			BCcDataId customerCategoryId = e.getInfo().getCustomerCategoryId();
			int indexOf = aCustomerCategoryIdList.indexOf(customerCategoryId);
			if (indexOf < 0) {
				throw new IllegalStateException("Current child category is missing in input [" + customerCategoryId + "]!");
			}
			return indexOf;
		}));

		parentItem.getChildList().stream().map(BCcCustomerCategoryStructureTreeItem::getCustomerCategoryId).forEach(customerCategoryIdSet::remove);
		if (!customerCategoryIdSet.isEmpty()) {
			throw new IllegalArgumentException("Some customer categories are not part of the structure [" + customerCategoryIdSet + "]");
		}

		BCcCustomerCategoryStructureTreeItem relevantItem = resolveCustomerCategoryReorderTopRelevantItem(
				originalParentRelationMap,
				parentItem);

		BCiEffectiveCustomerCategoryStructureTransactionalInfo customerCategoryStructureTransactionalInfo = relevantItem.getInfo();
		updateCustomerCategoryStructureTreeData(
				aTransactionEO,
				aCustomerCategoryStructureId,
				customerCategoryStructureTransactionalInfo != null
						? customerCategoryStructureTransactionalInfo.getParentCustomerCategoryId()
						: null,
				relevantItem,
				customerCategoryStructureTransactionalInfo == null ? 1 : customerCategoryStructureTransactionalInfo.getSortOrder(),
				new HashSet<>());
	}

	/**
	 * Fix cycled ancestor and identify top item for which is necessary to execute sort order recalculation
	 *
	 * @param aOriginalParentRelationMap original relation map
	 * @param aCategoryStructureTreeItem modified parent item
	 * @return relevant item
	 */
	private BCcCustomerCategoryStructureTreeItem resolveCustomerCategoryReorderTopRelevantItem(
			Map<BCcCustomerCategoryStructureTreeItem, BCcCustomerCategoryStructureTreeItem> aOriginalParentRelationMap,
			BCcCustomerCategoryStructureTreeItem aCategoryStructureTreeItem) {

		BCcCustomerCategoryStructureTreeItem item = aOriginalParentRelationMap.get(aCategoryStructureTreeItem);
		BCcCustomerCategoryStructureTreeItem inconsistentAncestorItem = null;
		Set<BCcDataId> customerCategoryIdSet = aCategoryStructureTreeItem.getChildList().stream()
				.map(BCcCustomerCategoryStructureTreeItem::getCustomerCategoryId)
				.collect(Collectors.toSet());
		while (item != null) {
			if (customerCategoryIdSet.contains(item.getCustomerCategoryId())) {
				inconsistentAncestorItem = item;
				inconsistentAncestorItem.getChildList().remove(aCategoryStructureTreeItem);
			}
			item = aOriginalParentRelationMap.get(item);
		}

		BCcCustomerCategoryStructureTreeItem relevantItem = aCategoryStructureTreeItem;
		if (inconsistentAncestorItem != null) {
			BCcCustomerCategoryStructureTreeItem customerCategoryStructureTreeItem = aOriginalParentRelationMap.get(inconsistentAncestorItem);
			if (customerCategoryStructureTreeItem == null) {
				throw new IllegalStateException("Root (null) category cannot be inconsistent!");
			}
			customerCategoryStructureTreeItem.getChildList().add(aCategoryStructureTreeItem);
			relevantItem = customerCategoryStructureTreeItem;
		}

		return relevantItem;
	}

	private void updateCustomerCategoryStructureTreeData(
			BCcTransactionEO aTransactionEO,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aParentCustomerCategoryId,
			BCcCustomerCategoryStructureTreeItem aTreeItem,
			int aNewSortOrder, Set<BCcDataId> aProcessedCustomerCategoryIdSet) {

		BCiEffectiveCustomerCategoryStructureTransactionalInfo customerCategoryStructureTransactionalInfo = aTreeItem.getInfo();
		if (customerCategoryStructureTransactionalInfo != null
				&& (!BCsObjectUtils.objectsEqual(customerCategoryStructureTransactionalInfo.getSortOrder(), aNewSortOrder)
				|| !BCsObjectUtils.objectsEqual(
				customerCategoryStructureTransactionalInfo.getParentCustomerCategoryId(),
				aParentCustomerCategoryId))) {

			modifyCustomerCategoryStructureItemTransactionData(
					aTransactionEO,
					aCustomerCategoryStructureId,
					customerCategoryStructureTransactionalInfo.getCustomerCategoryId(),
					customerCategoryStructureItemTransactionEO -> {
						BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
						BCcCustomerCategoryEO customerCategoryEO =
								aParentCustomerCategoryId != null ? customerDAO.getCustomerCategory(aParentCustomerCategoryId, LockMode.NONE) : null;

						customerCategoryStructureItemTransactionEO.setParentCustomerCategory(customerCategoryEO);
						customerCategoryStructureItemTransactionEO.setSortOrder(aNewSortOrder);
					});
		}

		if (customerCategoryStructureTransactionalInfo != null && customerCategoryStructureTransactionalInfo.getCustomerCategoryId() != null
				&& !aProcessedCustomerCategoryIdSet.add(customerCategoryStructureTransactionalInfo.getCustomerCategoryId())) {
			throw new IllegalArgumentException("Cycle detected!");
		}

		int prevSortOrder = aNewSortOrder;
		for (BCcCustomerCategoryStructureTreeItem treeItem : aTreeItem.getChildList()) {
			BCiEffectiveCustomerCategoryStructureTransactionalInfo itemInfo = treeItem.getInfo();
			Integer sortOrder = itemInfo.getSortOrder();
			if (sortOrder == null || sortOrder.compareTo(prevSortOrder) <= 0) {
				sortOrder = prevSortOrder + 1;
			}

			updateCustomerCategoryStructureTreeData(
					aTransactionEO,
					aCustomerCategoryStructureId,
					customerCategoryStructureTransactionalInfo != null ? customerCategoryStructureTransactionalInfo.getCustomerCategoryId() : null,
					treeItem,
					sortOrder,
					aProcessedCustomerCategoryIdSet);
			prevSortOrder = sortOrder;
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_CATEGORY_STRUCTURE, paramName = CUSTOMER_CATEGORY_STRUCTURE_ID_PARAM_NAME)
	public BCcDataId getCustomerCategoryStructureExport(BCcDataId aCustomerCategoryStructureId) {
		throw new BCxNotImplementedException();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_CATEGORY_STRUCTURE, paramName = CUSTOMER_CATEGORY_STRUCTURE_ID_PARAM_NAME)
	public String getCustomerCategoryStructureExportAsyncProcess(BCcDataId aCustomerCategoryStructureId) {
		throw new BCxNotImplementedException();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CUSTOMER_CATEGORY_STRUCTURE_PLANNING_LEVELS, paramName = CUSTOMER_CATEGORY_STRUCTURE_ID_PARAM_NAME)
	public List<BCiCustomerCategoryStructurePlanningLevelTreeItemOTO> getCustomerCategoryStructurePlanningLevelList(
			BCcDataId aCustomerCategoryStructureId,
			BCnDataSourceType aDataSourceType) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				LockMode.NONE);

		List<BCcCustomerCategoryStructureItemContextEO> customerCategoryStructureItemContextList = customerDAO.getCustomerCategoryStructureItemContextList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				aDataSourceType);

		Map<BCcDataId, BCcCustomerCategoryStructureItemContextEO> customerCategoryStructureItemContextMap = customerCategoryStructureItemContextList.stream().collect(
				Collectors.toMap(
						aItem -> aItem.getCustomerCategoryStructureItem().getCustomerCategory().getCustomerCategoryId(),
						aItem -> aItem));

		//build result tree
		BCiCustomerCategoryStructurePlanningLevelTreeItemOTO itemOTO = customerCategoryCoreService.traverseCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				(aCustomerCategoryId) -> {

					if (aCustomerCategoryId == null) {
						return customerCategoryStructureTOHelper.fillCustomerCategoryStructurePlanningLevelTreeItemOTO(
								new BCcgdCustomerCategoryStructurePlanningLevelTreeItemOTO(),
								null,
								false,
								false);
					}

					BCcCustomerCategoryStructureItemContextEO customerCategoryStructureItemContextEO = customerCategoryStructureItemContextMap.get(
							aCustomerCategoryId);
					BCigdCustomerCategoryStructurePlanningLevelTreeItemOTO result = customerCategoryStructureTOHelper.fillCustomerCategoryStructurePlanningLevelTreeItemOTO(
							new BCcgdCustomerCategoryStructurePlanningLevelTreeItemOTO(),
							aCustomerCategoryId,
							true,
							customerCategoryStructureItemContextEO != null && customerCategoryStructureItemContextEO.isDefaultPlanningCustomerCategory());
					return result;
				},
				(aCustomerCategoryStructurePlanningLevelTreeItemOTO, aEffectiveCustomerCategoryStructureInfo) -> {
					aCustomerCategoryStructurePlanningLevelTreeItemOTO.setItemName(aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryName());
					return true;
				},
				(aParentData, aChildData) -> {
					aParentData.getChildren().add(0, aChildData);
					aParentData.setLeaf(false);
				}
		);

		return itemOTO.getChildren();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CUSTOMER_CATEGORY_STRUCTURE_PLANNING_LEVELS, paramName = CUSTOMER_CATEGORY_STRUCTURE_ID_PARAM_NAME)
	public void modifyCustomerCategoryStructurePlanningLevels(
			BCcDataId aCustomerCategoryStructureId,
			BCnDataSourceType aDataSourceType,
			List<BCcDataId> aCustomerCategoryIdList) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		//Check whether parent and child are selected at the same time
		customerCategoryTOResolver.validateCustomerCategorySelection(
				aCustomerCategoryIdList,
				aCustomerCategoryStructureId,
				true,
				false,
				null);

		List<BCcCustomerCategoryStructureItemEO> customerCategoryStructureItemList = customerDAO.getCustomerCategoryStructureItemList(
				aCustomerCategoryStructureId,
				aCustomerCategoryIdList,
				null);
		Map<BCcDataId, BCcCustomerCategoryStructureItemEO> customerCategoryStructureItemMap = customerCategoryStructureItemList.stream()
				.collect(Collectors.toMap(e -> e.getCustomerCategory().getCustomerCategoryId(), e -> e));

		List<BCcCustomerCategoryStructureItemContextEO> customerCategoryStructureItemContextList = customerDAO.getCustomerCategoryStructureItemContextList(
				aCustomerCategoryStructureId,
				aDataSourceType);
		Map<BCcDataId, BCcCustomerCategoryStructureItemContextEO> customerCategoryContextMap = customerCategoryStructureItemContextList.stream().collect(
				Collectors.toMap(
						e -> e.getCustomerCategoryStructureItem().getCustomerCategory().getCustomerCategoryId(),
						e -> e
				));

		//Set / Create context with correct value
		aCustomerCategoryIdList.forEach(
				e -> {
					BCcCustomerCategoryStructureItemContextEO customerCategoryStructureItemContextEO = customerCategoryContextMap.remove(e);
					if (customerCategoryStructureItemContextEO != null) {
						customerCategoryStructureItemContextEO.setDefaultPlanningCustomerCategory(true);
					}
					else {
						BCcCustomerCategoryStructureItemContextEO customerCategoryStructureItemContext = new BCcCustomerCategoryStructureItemContextEO();
						customerCategoryStructureItemContext.setDefaultPlanningCustomerCategory(true);
						customerCategoryStructureItemContext.setCustomerCategoryStructureItem(customerCategoryStructureItemMap.get(e));
						customerCategoryStructureItemContext.setDataSourceType(aDataSourceType);
						customerDAO.insertCustomerCategoryStructureItemContext(customerCategoryStructureItemContext);
					}
				});
		customerCategoryContextMap.values().forEach(e -> e.setDefaultPlanningCustomerCategory(false));
	}

	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableParentCustomerCategoryList(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId,
			BCcDataId aTransactionId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> customerCategoryList = customerDAO.getEffectiveCustomerCategoryStructureTransactionItemList(
				aCustomerCategoryStructureId,
				aTransactionId,
				true,
				null,
				false,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> availableParentCustomerCategoryList = customerCategoryList.stream()
				.filter(e -> !BCsObjectUtils.objectsEqual(aCustomerCategoryId, e.getCustomerCategoryId()))
				.map((aItem) -> customerCategoryStructureTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aItem.getCustomerCategoryId(),
						aItem.getCustomerCategoryName()))
				.collect(Collectors.toList());
		availableParentCustomerCategoryList.add(0, customerCategoryStructureTOHelper.createAllItemOTO());

		return availableParentCustomerCategoryList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnCustomerCategoryStructureState> getAvailableCustomerCategoryStructureStateList(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId) {

		List<BCnCustomerCategoryStructureState> availableCustomerCategoryStructureStateList = resolveAvailableCustomerCategoryStructureStateList(
				aCustomerCategoryStructureId);
		return availableCustomerCategoryStructureStateList;
	}

	private List<BCnCustomerCategoryStructureState> resolveAvailableCustomerCategoryStructureStateList(BCcDataId aCustomerCategoryStructureId) {
		BCnCustomerCategoryStructureState customerCategoryStructureState;
		if (aCustomerCategoryStructureId == null) {
			customerCategoryStructureState = BCnCustomerCategoryStructureState.IN_PROCESS;
		}
		else {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
					aCustomerCategoryStructureId,
					LockMode.NONE);
			customerCategoryStructureState = customerCategoryStructureEO.getCustomerCategoryStructureState();
		}

		List<BCnCustomerCategoryStructureState> availableCustomerCategoryStructureStateList = new ArrayList<>();
		availableCustomerCategoryStructureStateList.add(customerCategoryStructureState);
		if (BCnCustomerCategoryStructureState.IN_PROCESS.equals(customerCategoryStructureState)) {
			availableCustomerCategoryStructureStateList.add(BCnCustomerCategoryStructureState.ACTIVE);
		}

		return availableCustomerCategoryStructureStateList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerClusterList() {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcProcessingTypeEO> processingTypeList = customerDAO.getProcessingTypeList();

		List<BCiKeyValueOTO<BCcDataId, String>> list = processingTypeList.stream()
				.flatMap(e -> e.getCustomerClusterCollection().stream())
				.map(e -> customerCategoryStructureTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCustomerClusterId(),
						/* HPTASK simon.kohout 23.10.2023 12:03 the text should processingTypeName/cluster name, but this needs to be changed in the member detail as well... */
						e.getCustomerClusterName()))
				.collect(Collectors.toList());

		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerCategoryKpiList() {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerCategoryKpiEO> customerCategoryKpiList = customerDAO.getCustomerCategoryKpiList();

		List<BCiKeyValueOTO<BCcDataId, String>> list = customerCategoryKpiList.stream().map(e -> customerCategoryStructureTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCustomerCategoryKpiId(),
						e.getKpiName()))
				.collect(Collectors.toList());
		return list;
	}

	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnDataSourceType> getAvailableDataSourceList(BCcDataId aCustomerCategoryStructureId) {
		return BCsCommonConsts.SUPPORTED_VOLUME_FORECAST_PLANNING__DATA_SOURCE_TYPES;
	}

	private static final class BCcCustomerCategoryStructureTreeItem {

		private BCiEffectiveCustomerCategoryStructureTransactionalInfo info = null;
		private final List<BCcCustomerCategoryStructureTreeItem> childList = new ArrayList<>();

		private BCcCustomerCategoryStructureTreeItem() {
		}

		private void setInfo(BCiEffectiveCustomerCategoryStructureTransactionalInfo aInfo) {
			info = aInfo;
		}

		private BCiEffectiveCustomerCategoryStructureTransactionalInfo getInfo() {
			return info;
		}

		private List<BCcCustomerCategoryStructureTreeItem> getChildList() {
			return childList;
		}

		private BCcDataId getCustomerCategoryId() {
			BCiEffectiveCustomerCategoryStructureTransactionalInfo info = getInfo();
			if (info == null) {
				return null;
			}
			return info.getCustomerCategoryId();
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcCustomerCategoryStructureTreeItem that = (BCcCustomerCategoryStructureTreeItem) aO;

			return new EqualsBuilder().append(getCustomerCategoryId(), that.getCustomerCategoryId()).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(getCustomerCategoryId()).toHashCode();
		}
	}
}
