package com.bcpraha.prj.psafs.bl.facade.customer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractReportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractItemOTO;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerContractSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelTOResolver;
import com.bcpraha.prj.psafs.bl.facade.admin.report.BCiAffectedLcdvCodesReportService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCcCustomerContractBonusTypeTOResolver;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCcCustomerContractUserRoles;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCiCustomerContractBonusTypeTOResolver;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCiCustomerContractConditionCarModelBonusData;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCiCustomerContractTOResolver;
import com.bcpraha.prj.psafs.bl.facade.customer.report.BCiCustomerContractAppendix1ReportService;
import com.bcpraha.prj.psafs.bl.facade.customer.report.BCiCustomerContractAppendixAReportService;
import com.bcpraha.prj.psafs.bl.facade.customer.report.BCiCustomerContractAppendixBReportService;
import com.bcpraha.prj.psafs.bl.facade.customer.report.BCiCustomerContractBonusReportService;
import com.bcpraha.prj.psafs.bl.facade.customer.report.BCiCustomerContractFleetCertificateReportService;
import com.bcpraha.prj.psafs.bl.facade.customer.report.BCiCustomerContractReportService;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerContractDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerContractDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractConditionBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiChangedCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCurrentCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractConditionBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractPeriodForModificationOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractFacade}
 * </p>
 * <p>
 * Description: Customer contract facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 11. 1. 2014 22:38:52
 */
@Service
public class BCcCustomerContractFacade extends BCcCommonFacade implements BCiCustomerContractFacade {

	private static final String CUSTOMER_ID_PARAM_NAME = "aCustomerId";
	private static final String CUSTOMER_CONTRACT_ID_PARAM_NAME = "aCustomerContractId";

	private static final List<BCnCustomerContractState> AVAILABLE_CUSTOMER_CONTRACT_STATE_FILTER_LIST = List.of(
			BCnCustomerContractState.APPLIED,
			BCnCustomerContractState.RECOMMENDED,
			BCnCustomerContractState.BACK_OFFICE_PROCESSING,
			BCnCustomerContractState.SENT_TO_KAM,
			BCnCustomerContractState.SENT_TO_CUSTOMER,
			BCnCustomerContractState.RELEASED,
			BCnCustomerContractState.ACTIVE,
			BCnCustomerContractState.EXPIRED,
			BCnCustomerContractState.REFUSED,
			BCnCustomerContractState.CANCELED);

	@Autowired
	private BCiCustomerContractTOResolver customerContractTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcCustomerContractTOHelper customerContractTOHelper;

	@Autowired
	private BCiCarModelTOResolver carModelTOResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiCustomerContractReportService customerContractReportService;

	@Autowired
	private BCiCustomerContractBonusReportService customerContractBonusReportService;

	@Autowired
	private BCiCustomerContractAppendix1ReportService customerContractAppendix1ReportService;

	@Autowired
	private BCiCustomerContractAppendixAReportService customerContractAppendixAReportService;

	@Autowired
	private BCiCustomerContractAppendixBReportService customerContractAppendixBReportService;

	@Autowired
	private BCiCustomerContractFleetCertificateReportService customerContractFleetCertificateReportService;

	@Autowired
	private BCiAffectedLcdvCodesReportService affectedLcdvCodesReportService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT_LIST)
	public BCiCustomerContractBrowseViewOTO getCustomerContractBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiCustomerContractSecurityCondition customerContractSecurityCondition = customerSecurityResolver.resolveCustomerContractSecurityCondition(
				sessionUser,
				false);

		List<BCiCustomerContractItemOTO> customerContractItemList = customerDAO.getCustomerContractItemList(
				sessionUser.getCurrentMandantId(),
				customerContractSecurityCondition.getDealerIds(),
				customerContractSecurityCondition.getExcludedCustomerIds(),
				customerContractSecurityCondition.getCustomerDealerConditions(),
				aDataFilter);
		Long customerContractItemCount = customerDAO.getCustomerContractItemCount(
				sessionUser.getCurrentMandantId(),
				customerContractSecurityCondition.getDealerIds(),
				customerContractSecurityCondition.getExcludedCustomerIds(),
				customerContractSecurityCondition.getCustomerDealerConditions(),
				aDataFilter);

		BCnPermissionLevel customerContractListExportPermissionLevel = customerSecurityResolver.resolveCustomerContractListExportPermissionLevel(
				sessionUser);

		BCiCustomerContractBrowseViewOTO customerContractBrowseViewOTO = customerContractTOHelper.fillCustomerContractBrowseViewOTO(
				new BCcgdCustomerContractBrowseViewOTO(),
				customerContractItemList,
				customerContractItemCount,
				customerContractListExportPermissionLevel);

		return customerContractBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT_LIST)
	public BCiGridConfigurationOTO modifyCustomerContractGridConfiguration(
			BCnCustomerContractGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			BCnUserRole aResponsibleUserRole,
			String aResponsibleUserName) {

		BCiSessionUser sessionUser = getSessionUser();

		modifyCustomerContractGridFields(sessionUser, aGridConfigurationOTO);
		modifyCustomerContractFilter(
				sessionUser,
				aViewType,
				aGridConfigurationOTO.getSimpleCriteria(),
				aResponsibleUserRole,
				aResponsibleUserName);

		return aGridConfigurationOTO;
	}

	private void modifyCustomerContractGridFields(BCiSessionUser aSessionUser, BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		Set<String> excludedFieldNameSet = new HashSet<>();

		if (currentUserRole.isDealerUserRole()) {
			excludedFieldNameSet.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.KAM_SALES_AREA_NAME);
			excludedFieldNameSet.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME);
			excludedFieldNameSet.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.SALES_AREA_NAME);
			excludedFieldNameSet.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME);
		}
		else {
			BCnPermissionLevel responsibleSalesAreaB2bUserNamePermissionLevel = customerSecurityResolver.resolveCustomerCareB2bDataViewingPermissionLevel(
					aSessionUser,
					null);
			if (!BCnPermissionLevel.ENABLED.equals(responsibleSalesAreaB2bUserNamePermissionLevel)) {
				excludedFieldNameSet.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME);
			}
		}

		modifyGridConfiguration(aGridConfigurationOTO, null, excludedFieldNameSet, null);

	}

	private BCiAbstractFilterNode modifyCustomerContractFilter(
			BCiSessionUser aSessionUser,
			BCnCustomerContractGridViewType aViewType,
			BCiAbstractFilterNode aGridFilter,
			BCnUserRole aResponsibleUserRole,
			String aResponsibleUserName) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;

		boolean addOpenContractExtensionTypeCondition = false;
		boolean addValidUntilEndDateCondition = false;
		boolean addResponsibleUserRoleCondition = false;
		BCnCustomerContractState requiredContractStateCondition = null;

		switch (aViewType) {
		case APPLIED_CONTRACTS:
			requiredContractStateCondition = BCnCustomerContractState.CURRENTLY_APPLIED;
			break;
		case EXPIRED_CONTRACTS:
			requiredContractStateCondition = BCnCustomerContractState.EXPIRED;
			addOpenContractExtensionTypeCondition = true;
			break;
		case RELEASED_CONTRACTS:
			requiredContractStateCondition = BCnCustomerContractState.RELEASED;
			break;
		case ACTIVE_CONTRACTS:
			requiredContractStateCondition = BCnCustomerContractState.ACTIVE;
			break;
		case EXPIRE_IN_30_DAYS:
			requiredContractStateCondition = BCnCustomerContractState.ACTIVE;
			addValidUntilEndDateCondition = true;
			addOpenContractExtensionTypeCondition = true;
			break;
		case CURRENT_IN_PROGRESS:
			addResponsibleUserRoleCondition = true;
			break;
		case IN_PROGRESS:
			if (aResponsibleUserRole != null) {
				addResponsibleUserRoleCondition = true;
			}
			break;
		default:
			break;
		}

		if (!StringUtils.isEmpty(aResponsibleUserName)) {
			String fieldName;
			if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(aResponsibleUserRole)) {
				fieldName = BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME;
			}
			else if (BCnUserRole.B2B_SMALL_FLEET.equals(aResponsibleUserRole)) {
				fieldName = BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME;
			}
			else {
				throw new IllegalArgumentException("The responsible user name is set but the responsible user role is missing!");
			}

			BCcFilterBinaryCondition<String> responsibleSalesAreaUserCondition = BCsFilterUtils.createCondition(
					fieldName,
					BCnComparisonOperator.STARTS_WITH,
					aResponsibleUserName);
			logicalNode.getChildList().add(responsibleSalesAreaUserCondition);
		}

		if (addValidUntilEndDateCondition) {
			Date validUntilEndDate = BCsDateTimeUtils.add(BCsDateTimeUtils.createCurrentDate(), BCsDateTimeUtils.MILLISECONDS_PER_DAY * 30);
			validUntilEndDate = BCsDateTimeUtils.resolveEndOfDay(
					validUntilEndDate,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			BCcFilterBinaryCondition<Date> validUntilEndDateCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.VALID_UNTIL,
					BCnComparisonOperator.LESS_THAN_OR_EQUALS,
					validUntilEndDate);
			logicalNode.getChildList().add(validUntilEndDateCondition);
		}

		if (addOpenContractExtensionTypeCondition) {
			BCcFilterBinaryCondition<BCnCustomerContractExtensionType> openContractExtensionTypeCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_EXTENSION_TYPE,
					BCnComparisonOperator.EQUALS,
					BCnCustomerContractExtensionType.PENDING);
			logicalNode.getChildList().add(openContractExtensionTypeCondition);
		}

		if (requiredContractStateCondition != null) {
			BCcFilterBinaryCondition<BCnCustomerContractState> expiredContractStateCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_STATE,
					BCnComparisonOperator.EQUALS,
					requiredContractStateCondition);
			logicalNode.getChildList().add(expiredContractStateCondition);
		}

		if (addResponsibleUserRoleCondition) {

			BCnUserRole responsibleUserRole;
			if (BCnCustomerContractGridViewType.CURRENT_IN_PROGRESS.equals(aViewType)) {
				responsibleUserRole = aSessionUser.getCurrentUserRole();
			}
			else {
				responsibleUserRole = aResponsibleUserRole;
			}

			BCcFilterBinaryCondition<BCnUserRole> responsibleUserRoleCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_USER_ROLE,
					BCnComparisonOperator.EQUALS,
					responsibleUserRole);
			logicalNode.getChildList().add(responsibleUserRoleCondition);
		}

		return aGridFilter;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_CONTRACT_LIST)
	public String getCustomerContractBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractBrowseExport(
				aFilter,
				aProcessTask));

		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_CONTRACT_LIST)
	public BCcDataId getCustomerContractBrowseExport(BCiExportDataFilterITO<?> aFilter) {

		return createCustomerContractBrowseExport(aFilter, null);
	}

	private BCcDataId createCustomerContractBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiSessionUser sessionUser = getSessionUser();
		final BCiCustomerDAO dealerDAO = getDaoManager().getCustomerDAO();

		BCiCustomerContractSecurityCondition customerContractSecurityCondition = customerSecurityResolver.resolveCustomerContractSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return dealerDAO.getCustomerContractItemList(
								sessionUser.getCurrentMandantId(),
								customerContractSecurityCondition.getDealerIds(),
								customerContractSecurityCondition.getExcludedCustomerIds(),
								customerContractSecurityCondition.getCustomerDealerConditions(),
								aExportDataFilterITO);

					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return dealerDAO.getCustomerContractItemCount(
								sessionUser.getCurrentMandantId(),
								customerContractSecurityCondition.getDealerIds(),
								customerContractSecurityCondition.getExcludedCustomerIds(),
								customerContractSecurityCondition.getCustomerDealerConditions(),
								aExportDataFilterITO);
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> findCustomerContractOverviewUsers(
			BCnUserRole aResponsibleUserRole,
			String aSearchPattern) {
		BCiSessionUser sessionUser = getSessionUser();

		validateCustomerContractResponsibleUserRole(sessionUser, aResponsibleUserRole);

		BCnPermissionLevel customerContractOverviewForOtherUsersPermissionLevel = customerSecurityResolver.resolveCustomerContractOverviewForOtherUsersPermissionLevel(
				sessionUser);
		if (!BCnPermissionLevel.ENABLED.equals(customerContractOverviewForOtherUsersPermissionLevel)) {
			return Collections.emptyList();
		}

		List<BCiKeyValueOTO<BCcDataId, String>> userList;
		if (aResponsibleUserRole == null) {
			userList = new ArrayList<>();
		}
		else {
			userList = systemTOResolver.findUsers(sessionUser.getCurrentMandantId(), null, new BCnUserRole[] {
					aResponsibleUserRole
			}, true, new BCnSalesAreaResponsibilityType[] {
					BCnUserRole.KEY_ACCOUNT_MANAGER.equals(aResponsibleUserRole) ? BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER
							: BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET
			}, aSearchPattern);
		}

		BCiKeyValueOTO<BCcDataId, String> allItem = this.customerContractTOHelper.fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				null,
				BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL));

		userList.add(0, allItem);
		return userList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT_OVERVIEW)
	public BCiCustomerContractOverviewOTO getUserCustomerContractOverview(
			BCnUserRole aResponsibleUserRole,
			BCcDataId aSalesAreaResponsibleUserId,
			boolean aUseDefault) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();
		BCcDataId mandantId = sessionUser.getCurrentMandantId();

		BCnPermissionLevel customerContractOverviewForOtherUsersPermissionLevel = customerSecurityResolver.resolveCustomerContractOverviewForOtherUsersPermissionLevel(
				sessionUser);

		BCiCustomerContractSecurityCondition customerContractSecurityCondition = customerSecurityResolver.resolveCustomerContractSecurityCondition(
				sessionUser,
				false);

		boolean dealerUserContext = currentUserRole.isDealerUserRole();
		BCnUserRole responsibleUserRole;
		BCcDataId salesAreaResponsibleKamUserId;
		BCcDataId salesAreaResponsibleB2bUserId;

		if (aUseDefault) {
			if (dealerUserContext) {
				responsibleUserRole = null;
				salesAreaResponsibleKamUserId = null;
				salesAreaResponsibleB2bUserId = null;
			}
			else {
				if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(currentUserRole)) {
					responsibleUserRole = currentUserRole;
					salesAreaResponsibleKamUserId = sessionUser.getUserId();
					salesAreaResponsibleB2bUserId = null;
				}
				else if (BCnUserRole.B2B_SMALL_FLEET.equals(currentUserRole)) {
					responsibleUserRole = currentUserRole;
					salesAreaResponsibleKamUserId = null;
					salesAreaResponsibleB2bUserId = sessionUser.getUserId();
				}
				else if (BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(currentUserRole)) {
					responsibleUserRole = BCnUserRole.B2B_SMALL_FLEET;
					salesAreaResponsibleKamUserId = null;
					salesAreaResponsibleB2bUserId = null;
				}
				else {
					responsibleUserRole = BCnUserRole.KEY_ACCOUNT_MANAGER;
					salesAreaResponsibleKamUserId = null;
					salesAreaResponsibleB2bUserId = null;
				}
			}
		}
		else {
			responsibleUserRole = aResponsibleUserRole;

			if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(responsibleUserRole)) {
				salesAreaResponsibleKamUserId = aSalesAreaResponsibleUserId;
				salesAreaResponsibleB2bUserId = null;
			}
			else if (BCnUserRole.B2B_SMALL_FLEET.equals(responsibleUserRole)) {
				salesAreaResponsibleKamUserId = null;
				salesAreaResponsibleB2bUserId = aSalesAreaResponsibleUserId;
			}
			else {
				salesAreaResponsibleKamUserId = null;
				salesAreaResponsibleB2bUserId = null;
			}
		}

		/* Data validation */
		validateCustomerContractResponsibleUserRole(sessionUser, responsibleUserRole);

		if (dealerUserContext && (responsibleUserRole != null)) {
			throw new IllegalArgumentException("The selected \"responsible user role\" makes sense only in the non-dealer context!");
		}
		if (!dealerUserContext) {
			if (!BCsObjectUtils.objectsEqual(salesAreaResponsibleKamUserId, sessionUser.getUserId())
					&& !BCsObjectUtils.objectsEqual(salesAreaResponsibleB2bUserId, sessionUser.getUserId())
					&& !BCnPermissionLevel.ENABLED.equals(customerContractOverviewForOtherUsersPermissionLevel)) {
				throw new AccessDeniedException("The user is not allowed to see customer contracts of another user!");
			}
		}

		BCiKeyValueOTO<String, String> responsibleUserRoleOTO = resolveCustomerContractResponsibleUserRoleOTO(responsibleUserRole);

		BCcUserEO salesAreaResponsibleUserEO;
		if ((salesAreaResponsibleKamUserId != null) || (salesAreaResponsibleB2bUserId != null)) {
			salesAreaResponsibleUserEO = systemDAO.getUser(salesAreaResponsibleKamUserId != null ? salesAreaResponsibleKamUserId
					: salesAreaResponsibleB2bUserId, LockMode.NONE);

			boolean userRoleFound = systemTOResolver.resolveUserRoleExists(mandantId, salesAreaResponsibleUserEO, responsibleUserRole);
			if (!userRoleFound) {
				throw new IllegalArgumentException("The selected \"sales area responsible user\" is not a user with the role ["
						+ responsibleUserRole + "]!");
			}
		}
		else {
			salesAreaResponsibleUserEO = null;
		}

		BCiKeyValueOTO<BCcDataId, String> salesAreaResponsibleUserOTO = customerContractTOHelper.createUserOTO(salesAreaResponsibleUserEO);

		if (salesAreaResponsibleUserOTO == null) {
			salesAreaResponsibleUserOTO = this.customerContractTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					null,
					BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL));
		}

		BCcDataId[] dealerIds = customerContractSecurityCondition.getDealerIds();
		BCcDataId[] excludedCustomerIds = customerContractSecurityCondition.getExcludedCustomerIds();
		BCiCustomerDealerCondition[] customerDealerConditions = customerContractSecurityCondition.getCustomerDealerConditions();

		Date validUntilEndDate = BCsDateTimeUtils.add(BCsDateTimeUtils.createCurrentDate(), BCsDateTimeUtils.MILLISECONDS_PER_DAY * 30);
		validUntilEndDate = BCsDateTimeUtils.resolveEndOfDay(
				validUntilEndDate,
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());

		/* Customer contracts in progress */
		Integer currentCustomerContractsInProgress;
		BCnPermissionLevel currentCustomerContractsInProgressPermissionLevel;
		Integer customerContractsInProgress;
		BCnPermissionLevel customerContractsInProgressPermissionLevel;

		if (dealerUserContext) {
			currentCustomerContractsInProgress = 0;
			currentCustomerContractsInProgressPermissionLevel = BCnPermissionLevel.HIDDEN;

			customerContractsInProgress = 0;
			customerContractsInProgressPermissionLevel = BCnPermissionLevel.HIDDEN;
		}
		else {
			currentCustomerContractsInProgress = customerDAO.resolveCustomerContractCount(
					mandantId,
					dealerIds,
					excludedCustomerIds,
					customerDealerConditions,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					BCnUserRole.KEY_ACCOUNT_MANAGER.equals(currentUserRole) ? sessionUser.getUserId() : null,
					BCnUserRole.B2B_SMALL_FLEET.equals(currentUserRole) ? sessionUser.getUserId() : null,
					new BCnUserRole[] {
							currentUserRole
					},
					null);
			currentCustomerContractsInProgressPermissionLevel = BCnPermissionLevel.ENABLED;

			customerContractsInProgress = customerDAO.resolveCustomerContractCount(
					mandantId,
					dealerIds,
					excludedCustomerIds,
					customerDealerConditions,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					salesAreaResponsibleKamUserId,
					salesAreaResponsibleB2bUserId,
					responsibleUserRole == null ? null : new BCnUserRole[] {
							responsibleUserRole
					},
					null);
			customerContractsInProgressPermissionLevel = BCnPermissionLevel.ENABLED;
		}

		/* Expired customer contracts */
		Integer expiredCustomerContracts = customerDAO.resolveCustomerContractCount(
				mandantId,
				dealerIds,
				excludedCustomerIds,
				customerDealerConditions,
				null,
				null,
				null,
				null,
				new BCnCustomerContractState[] {
						BCnCustomerContractState.EXPIRED
				},
				null,
				null,
				salesAreaResponsibleKamUserId,
				salesAreaResponsibleB2bUserId,
				null,
				BCnCustomerContractExtensionType.PENDING);
		BCnPermissionLevel expiredCustomerContractsPermissionLevel = BCnPermissionLevel.ENABLED;

		/* Expired customer contracts in 30 days */
		Integer expiredCustomerContractsIn30Days = customerDAO.resolveCustomerContractCount(
				mandantId,
				dealerIds,
				excludedCustomerIds,
				customerDealerConditions,
				null,
				null,
				null,
				validUntilEndDate,
				new BCnCustomerContractState[] {
						BCnCustomerContractState.ACTIVE
				},
				null,
				null,
				salesAreaResponsibleKamUserId,
				salesAreaResponsibleB2bUserId,
				null,
				BCnCustomerContractExtensionType.PENDING);
		BCnPermissionLevel expiredCustomerContractsIn30DaysPermissionLevel = BCnPermissionLevel.ENABLED;

		Integer releasedCustomerContracts;
		BCnPermissionLevel releasedCustomerContractsPermissionLevel;
		if (dealerUserContext) {

			releasedCustomerContracts = customerDAO.resolveCustomerContractCount(
					mandantId,
					dealerIds,
					excludedCustomerIds,
					customerDealerConditions,
					null,
					null,
					null,
					null,
					new BCnCustomerContractState[] {
							BCnCustomerContractState.RELEASED
					},
					null,
					null,
					null,
					null,
					null,
					null);

			releasedCustomerContractsPermissionLevel = BCnPermissionLevel.ENABLED;
		}
		else {
			releasedCustomerContracts = 0;
			releasedCustomerContractsPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		Integer appliedCustomerContracts;
		BCnPermissionLevel appliedCustomerContractsPermissionLevel;

		if (dealerUserContext) {
			appliedCustomerContracts = customerDAO.resolveCustomerContractCount(
					mandantId,
					dealerIds,
					excludedCustomerIds,
					customerDealerConditions,
					null,
					null,
					null,
					null,
					new BCnCustomerContractState[] {
							BCnCustomerContractState.APPLIED, BCnCustomerContractState.RECOMMENDED, BCnCustomerContractState.BACK_OFFICE_PROCESSING,
							BCnCustomerContractState.SENT_TO_KAM, BCnCustomerContractState.SENT_TO_CUSTOMER
					},
					null,
					null,
					null,
					null,
					null,
					null);

			appliedCustomerContractsPermissionLevel = BCnPermissionLevel.ENABLED;
		}
		else {
			appliedCustomerContracts = 0;
			appliedCustomerContractsPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		Integer activeCustomerContracts;
		BCnPermissionLevel activeCustomerContractsPermissionLevel;

		if (dealerUserContext) {

			activeCustomerContracts = customerDAO.resolveCustomerContractCount(
					mandantId,
					dealerIds,
					excludedCustomerIds,
					customerDealerConditions,
					null,
					null,
					null,
					null,
					new BCnCustomerContractState[] {
							BCnCustomerContractState.ACTIVE
					},
					null,
					null,
					null,
					null,
					null,
					null);

			activeCustomerContractsPermissionLevel = BCnPermissionLevel.ENABLED;
		}
		else {
			activeCustomerContracts = 0;
			activeCustomerContractsPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCiCustomerContractOverviewItemOTO currentCustomerContractsInProgressItemOTO = customerContractTOHelper.fillCustomerContractOverviewItemOTO(
				new BCcgdCustomerContractOverviewItemOTO(),
				currentCustomerContractsInProgress,
				BCnCustomerContractGridViewType.CURRENT_IN_PROGRESS,
				currentCustomerContractsInProgressPermissionLevel);
		BCiCustomerContractOverviewItemOTO customerContractsInProgressItemOTO = customerContractTOHelper.fillCustomerContractOverviewItemOTO(
				new BCcgdCustomerContractOverviewItemOTO(),
				customerContractsInProgress,
				BCnCustomerContractGridViewType.IN_PROGRESS,
				customerContractsInProgressPermissionLevel);
		BCiCustomerContractOverviewItemOTO expiredCustomerContractsItemOTO = customerContractTOHelper.fillCustomerContractOverviewItemOTO(
				new BCcgdCustomerContractOverviewItemOTO(),
				expiredCustomerContracts,
				BCnCustomerContractGridViewType.EXPIRED_CONTRACTS,
				expiredCustomerContractsPermissionLevel);
		BCiCustomerContractOverviewItemOTO customerContractsExpireIn30DaysItemOTO = customerContractTOHelper.fillCustomerContractOverviewItemOTO(
				new BCcgdCustomerContractOverviewItemOTO(),
				expiredCustomerContractsIn30Days,
				BCnCustomerContractGridViewType.EXPIRE_IN_30_DAYS,
				expiredCustomerContractsIn30DaysPermissionLevel);
		BCiCustomerContractOverviewItemOTO releasedCustomerContractsItemOTO = customerContractTOHelper.fillCustomerContractOverviewItemOTO(
				new BCcgdCustomerContractOverviewItemOTO(),
				releasedCustomerContracts,
				BCnCustomerContractGridViewType.RELEASED_CONTRACTS,
				releasedCustomerContractsPermissionLevel);
		BCiCustomerContractOverviewItemOTO appliedCustomerContractsItemOTO = customerContractTOHelper.fillCustomerContractOverviewItemOTO(
				new BCcgdCustomerContractOverviewItemOTO(),
				appliedCustomerContracts,
				BCnCustomerContractGridViewType.APPLIED_CONTRACTS,
				appliedCustomerContractsPermissionLevel);
		BCiCustomerContractOverviewItemOTO activeCustomerContractsItemOTO = customerContractTOHelper.fillCustomerContractOverviewItemOTO(
				new BCcgdCustomerContractOverviewItemOTO(),
				activeCustomerContracts,
				BCnCustomerContractGridViewType.ACTIVE_CONTRACTS,
				activeCustomerContractsPermissionLevel);

		List<BCnUserRole> availableCustomerContractResponsibleUserRoleList = resolveAvailableCustomerContractResponsibleUserRoleList(sessionUser);

		List<BCiKeyValueOTO<String, String>> availableResponsibleUserRoleList = new ArrayList<>();
		for (BCnUserRole userRole : availableCustomerContractResponsibleUserRoleList) {

			BCiKeyValueOTO<String, String> userRoleOTO = resolveCustomerContractResponsibleUserRoleOTO(userRole);
			availableResponsibleUserRoleList.add(userRoleOTO);
		}

		BCiCustomerContractOverviewOTO customerContractOverviewOTO = customerContractTOHelper.fillCustomerContractOverviewOTO(
				new BCcgdCustomerContractOverviewOTO(),
				dealerUserContext,
				responsibleUserRoleOTO,
				salesAreaResponsibleUserOTO,
				currentCustomerContractsInProgressItemOTO,
				customerContractsInProgressItemOTO,
				expiredCustomerContractsItemOTO,
				customerContractsExpireIn30DaysItemOTO,
				appliedCustomerContractsItemOTO,
				releasedCustomerContractsItemOTO,
				activeCustomerContractsItemOTO,
				availableResponsibleUserRoleList,
				customerContractOverviewForOtherUsersPermissionLevel);

		return customerContractOverviewOTO;
	}

	/**
	 * Resolves the customer contract responsible user role
	 *
	 * @param aUserRole the user role
	 * @return the customer contract responsible user role
	 */
	private BCiKeyValueOTO<String, String> resolveCustomerContractResponsibleUserRoleOTO(BCnUserRole aUserRole) {

		BCiKeyValueOTO<String, String> userRoleOTO;
		if (aUserRole == null) {
			userRoleOTO = this.customerContractTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					null,
					BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL));
		}
		else {
			String localizedText;
			if (BCnUserRole.B2B_SMALL_FLEET.equals(aUserRole)) {
				localizedText = BCsLocalizator.getText(BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_B2BSMALLFLEETSHORTCUT);
			}
			else {
				localizedText = BCsLocalizator.getText(aUserRole.getLocalizationKey());
			}

			userRoleOTO = this.customerContractTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aUserRole.name(),
					localizedText);
		}

		return userRoleOTO;
	}

	/**
	 * Resolves available customer contract responsible user roles
	 *
	 * @param aSessionUser the session user
	 * @return list of available customer contract responsible user roles
	 */
	private List<BCnUserRole> resolveAvailableCustomerContractResponsibleUserRoleList(BCiSessionUser aSessionUser) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		BCnPermissionLevel customerContractOverviewForOtherUsersPermissionLevel = customerSecurityResolver.resolveCustomerContractOverviewForOtherUsersPermissionLevel(
				aSessionUser);

		List<BCnUserRole> userRoleList = new ArrayList<>();

		if (BCnPermissionLevel.ENABLED.equals(customerContractOverviewForOtherUsersPermissionLevel)) {
			userRoleList.add(BCnUserRole.KEY_ACCOUNT_MANAGER);
			userRoleList.add(BCnUserRole.B2B_SMALL_FLEET);
		}
		else {
			if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(currentUserRole) || BCnUserRole.B2B_SMALL_FLEET.equals(currentUserRole)) {
				userRoleList.add(currentUserRole);
			}
		}

		return userRoleList;
	}

	/**
	 * Validates the customer contract responsible user role
	 *
	 * @param aSessionUser the session user
	 * @param aResponsibleUserRole the customer contract responsible user role
	 */
	private void validateCustomerContractResponsibleUserRole(BCiSessionUser aSessionUser, BCnUserRole aResponsibleUserRole) {

		List<BCnUserRole> availableCustomerContractResponsibleUserRoleList = resolveAvailableCustomerContractResponsibleUserRoleList(
				aSessionUser);

		boolean userRoleFound = false;
		if (availableCustomerContractResponsibleUserRoleList.isEmpty()) {
			userRoleFound = aResponsibleUserRole == null;
		}
		else {
			for (BCnUserRole userRole : availableCustomerContractResponsibleUserRoleList) {
				if (BCsObjectUtils.objectsEqual(userRole, aResponsibleUserRole)) {
					userRoleFound = true;
					break;
				}
			}
		}

		if (!userRoleFound) {
			throw new BCxInvalidDataException("Unsupported customer contract responsible user role [" + aResponsibleUserRole + "]!");
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerContractDataOTO getCustomerContractData(BCcDataId aCustomerId, BCcDataId aCustomerContractId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcCustomerEO relevantCustomerEO;
		boolean accessibleRelevantCustomer;
		String masterCustomerContractDescription;
		BCiMessageOTO messageOTO;
		if (customerEO.getMasterCustomer() != null) {
			relevantCustomerEO = customerEO.getMasterCustomer();
			masterCustomerContractDescription = BCsLocalizator.getText(
					BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_MASTERCUSTOMERCONTRACT,
					BCsCommonUtils.resolveCustomerNameAndNumber(
							relevantCustomerEO.getCustomerName(),
							relevantCustomerEO.getBusinessCustomerNumber()));

			BCnPermissionLevel masterCustomerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
					sessionUser,
					relevantCustomerEO.getCustomerId());
			accessibleRelevantCustomer = BCnPermissionLevel.ENABLED.equals(masterCustomerViewingPermissionLevel);

			if (accessibleRelevantCustomer) {
				messageOTO = null;
			}
			else {
				messageOTO = customerContractTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.WARNING,
						BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_NOTACCESSIBLEMASTERCUSTOMERCONTRACT));
			}
		}
		else {
			relevantCustomerEO = customerEO;
			accessibleRelevantCustomer = true;
			masterCustomerContractDescription = null;
			messageOTO = null;
		}

		BCcCustomerContractEO selectedCustomerContractEO;
		if (aCustomerContractId == null) {
			selectedCustomerContractEO = accessibleRelevantCustomer ? relevantCustomerEO.getLastCustomerContract() : null;
		}
		else {
			selectedCustomerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availableCustomerContractList;
		if (accessibleRelevantCustomer) {
			availableCustomerContractList = resolveAvailableCustomerContractList(sessionUser, relevantCustomerEO);
		}
		else {
			availableCustomerContractList = Collections.emptyList();
		}

		BCiKeyValueOTO<BCcDataId, String> customerContractOTO = null;
		BCiCustomerContractDetailOTO customerContractDetailOTO = null;

		if (selectedCustomerContractEO != null) {
			BCcDataId customerContractId = selectedCustomerContractEO.getCustomerContractId();
			for (BCiKeyValueOTO<BCcDataId, String> customerContractDescriptorOTO : availableCustomerContractList) {
				if (BCsObjectUtils.objectsEqual(customerContractId, customerContractDescriptorOTO.getId())) {
					customerContractOTO = customerContractDescriptorOTO;
					customerContractDetailOTO = customerContractTOResolver.resolveCustomerContractDetail(
							sessionUser,
							customerContractId,
							masterCustomerContractDescription != null);
					break;
				}
			}

			if ((customerContractOTO == null) || (customerContractDetailOTO == null)) {
				throw new BCxDataNotFoundException("The customer contract [" + aCustomerContractId + "] hasn't been found among the customer's ["
						+ relevantCustomerEO.getCustomerId() + "] contracts!");
			}

		}

		if (customerContractDetailOTO == null) {

			customerContractDetailOTO = customerContractTOResolver.resolveCustomerContractDetailForNewCustomerContract(
					sessionUser,
					accessibleRelevantCustomer ? relevantCustomerEO.getCustomerId() : aCustomerId,
					true,
					masterCustomerContractDescription != null);
		}

		BCnPermissionLevel customerContractCreationPermissionLevel = customerSecurityResolver.resolveCustomerContractCreationPermissionLevel(
				sessionUser,
				aCustomerId);

		BCnPermissionLevel customerContractCreationIncludingCustomerModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractCreationIncludingCustomerModificationPermissionLevel(
				sessionUser,
				aCustomerId);

		BCiCustomerContractDataOTO customerContractDataOTO = customerContractTOHelper.fillCustomerContractDataOTO(
				new BCcgdCustomerContractDataOTO(),
				customerContractOTO,
				customerContractDetailOTO,
				masterCustomerContractDescription,
				messageOTO,
				customerContractCreationPermissionLevel,
				customerContractCreationIncludingCustomerModificationPermissionLevel,
				availableCustomerContractList);

		return customerContractDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public BCiCustomerContractDetailOTO getCustomerContractDetail(BCcDataId aCustomerContractId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractTOResolver.resolveCustomerContractDetail(
				sessionUser,
				aCustomerContractId,
				false);

		return customerContractDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CURRENT_CUSTOMER_CONTRACT)
	public BCiCurrentCustomerContractDetailOTO getCurrentCustomerContractDetail() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCurrentCustomerContractDetailOTO customerContractDetailOTO = customerContractTOResolver.resolveCurrentCustomerContractDetail(
				sessionUser);

		return customerContractDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCarModelDetailOTO getCustomerContractCarModelDetail(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCnPermissionLevel customerContractPeriodCarModelModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelModificationPermissionLevel(
				sessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionCarModelId);

		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodCarModelModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify custom car model!");
		}

		BCnPermissionLevel carModelCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel carModelDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel affectedLcdvCodesReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carModelAttributeModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerDAO.getCustomerContractConditionCarModel(
				aCustomerContractConditionCarModelId);

		BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();

		return carModelTOResolver.getCarModelDetail(
				sessionUser,
				carModelEO.getCarModelId(),
				carModelCopyingPermissionLevel,
				carModelModificationPermissionLevel,
				carModelDeletionPermissionLevel,
				affectedLcdvCodesReportGenerationPermissionLevel,
				carModelAttributeModificationPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCarModelDetailOTO getCustomerContractCarModelDetailForNew(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel customerContractPeriodCarModelAddingPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAddingPermissionLevel(
				sessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionId);
		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodCarModelAddingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to add new custom car model!");
		}

		return carModelTOResolver.getCarModelDetailForNew(sessionUser, BCnCarModelType.CUSTOM, null);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCcDataId getCustomerContractCarModelAffectedLcdvCodesReport(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel customerContractPeriodCarModelAffectedLcdvCodesReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAffectedLcdvCodesReportGenerationPermissionLevel(
				sessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				null,
				aCustomerContractConditionCarModelId);
		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodCarModelAffectedLcdvCodesReportGenerationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to generate affected LCDV codes report for the custom car model!");
		}

		return createCustomerContractCarModelAffectedLcdvCodesReport(aCustomerContractConditionCarModelId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getCustomerContractCarModelAffectedLcdvCodesReportAsyncProcess(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel customerContractPeriodCarModelAffectedLcdvCodesReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAffectedLcdvCodesReportGenerationPermissionLevel(
				sessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				null,
				aCustomerContractConditionCarModelId);
		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodCarModelAffectedLcdvCodesReportGenerationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to generate affected LCDV codes report for the custom car model!");
		}

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractCarModelAffectedLcdvCodesReport(
				aCustomerContractConditionCarModelId,
				aProcessTask));
		return pId;
	}

	private BCcDataId createCustomerContractCarModelAffectedLcdvCodesReport(
			final BCcDataId aCustomerContractConditionCarModelId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerDAO.getCustomerContractConditionCarModel(
				aCustomerContractConditionCarModelId);
		BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();
		BCcDataId carModelId = carModelEO.getCarModelId();

		BCcDataId docId = getDataReportExecutor().generateReport(
				affectedLcdvCodesReportService,
				aProcessTask,
				() -> carModelTOResolver.resolveAffectedLcdvCodesReportData(carModelId));
		return docId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCustomerContractCarModelBonusOTO getCustomerContractCarModelBonusForNewCarModel(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId,
			BCiCarModelITO aCarModelITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCnPermissionLevel customerContractPeriodCarModelAddingPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAddingPermissionLevel(
				sessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionId);
		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodCarModelAddingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to add new car model!");
		}

		BCcCustomerContractConditionEO customerContractConditionEO = customerDAO.getCustomerContractCondition(
				aCustomerContractConditionId,
				LockMode.NONE);

		BCcCustomerContractEO customerContractEO;
		BCcCustomerContractPeriodEO customerContractPeriodEO;

		if (aCustomerContractPeriodId != null) {
			customerContractPeriodEO = customerDAO.getCustomerContractPeriod(aCustomerContractPeriodId, LockMode.NONE);
			customerContractEO = customerContractPeriodEO.getCustomerContract();
		}
		else if (aCustomerContractId != null) {
			customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);
			customerContractPeriodEO = null;
		}
		else {
			customerContractEO = null;
			customerContractPeriodEO = null;
		}

		BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO = customerContractTOResolver.resolveNewCustomerContractCarModelBonus(
				sessionUser,
				customerContractEO,
				customerContractPeriodEO,
				customerContractConditionEO,
				null,
				aCarModelITO,
				aCustomerContractAdvertisingSubsidyDataITO);

		return customerContractCarModelBonusOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCustomerContractCarModelBonusOTO getCustomerContractCarModelBonusForAssignedCarModel(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCarModelId,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerDAO.findCustomerContractConditionCarModel(
				aCustomerContractConditionId,
				aCustomerContractPeriodId,
				aCarModelId);

		if (customerContractConditionCarModelEO == null) {
			throw new IllegalArgumentException("There must exist customer contract condition car model!");
		}

		BCnPermissionLevel customerContractPeriodCarModelAssigningPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodCarModelAssigningPermissionLevel(
				sessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				customerContractConditionCarModelEO.getCustomerContractCondition().getCustomerContractConditionId());

		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodCarModelAssigningPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to assigned car model!");
		}

		BCcCustomerContractConditionEO customerContractConditionEO = customerDAO.getCustomerContractCondition(
				aCustomerContractConditionId,
				LockMode.NONE);

		BCcCustomerContractEO customerContractEO;
		BCcCustomerContractPeriodEO customerContractPeriodEO;

		if (aCustomerContractPeriodId != null) {
			customerContractPeriodEO = customerDAO.getCustomerContractPeriod(aCustomerContractPeriodId, LockMode.NONE);
			customerContractEO = customerContractPeriodEO.getCustomerContract();
		}
		else if (aCustomerContractId != null) {
			customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);
			customerContractPeriodEO = null;
		}
		else {
			customerContractEO = null;
			customerContractPeriodEO = null;
		}

		BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO = customerContractTOResolver.resolveNewCustomerContractCarModelBonus(
				sessionUser,
				customerContractEO,
				customerContractPeriodEO,
				customerContractConditionEO,
				customerContractConditionCarModelEO,
				null,
				aCustomerContractAdvertisingSubsidyDataITO);

		return customerContractCarModelBonusOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCustomerContractBonusOTO getCustomerContractBonus(BCcDataId aCustomerContractPeriodId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(aCustomerContractPeriodId, LockMode.NONE);
		BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();

		BCnPermissionLevel customerContractViewingPermissionLevel = customerSecurityResolver.resolveCustomerContractViewingPermissionLevel(
				sessionUser,
				customerContractEO.getCustomerContractId());
		if (!BCnPermissionLevel.ENABLED.equals(customerContractViewingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to view customer contract!");
		}

		BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractTOResolver.resolveCustomerContractBonus(
				sessionUser,
				customerContractEO,
				customerContractPeriodEO,
				null,
				false,
				false,
				false,
				null,
				null);

		return customerContractBonusOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public List<BCiCustomerContractBonusOTO> getCustomerContractBonusList(
			BCcDataId aCustomerContractId,
			BCcDataId... aCustomerContractPeriodIds) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Set<BCcDataId> customerContractPeriodIdSet;
		if (aCustomerContractPeriodIds == null) {
			customerContractPeriodIdSet = null;
		}
		else {
			customerContractPeriodIdSet = new HashSet<>(Arrays.asList(aCustomerContractPeriodIds));
		}

		BCcCustomerContractEO customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);

		List<BCiCustomerContractBonusOTO> customerContractBonusList = new ArrayList<>();

		List<BCcCustomerContractPeriodEO> customerContractPeriodCollection = customerContractEO.getCustomerContractPeriodCollection();
		for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {
			if ((customerContractPeriodIdSet == null)
					|| (customerContractPeriodIdSet.remove(customerContractPeriodEO.getCustomerContractPeriodId()))) {

				BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractTOResolver.resolveCustomerContractBonus(
						sessionUser,
						customerContractEO,
						customerContractPeriodEO,
						null,
						false,
						false,
						false,
						null,
						null);
				customerContractBonusList.add(customerContractBonusOTO);
			}
		}

		if ((customerContractPeriodIdSet != null) && (!customerContractPeriodIdSet.isEmpty())) {
			throw new IllegalArgumentException("Some customer contract periods do not belong to the customer contract [" + aCustomerContractId
					+ "]!");
		}

		return customerContractBonusList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_CONTRACT, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerContractDetailOTO getCustomerContractDetailForNewCustomerContract(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractTOResolver.resolveCustomerContractDetailForNewCustomerContract(
				sessionUser,
				aCustomerId,
				false,
				false);

		return customerContractDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiNewCustomerContractPeriodForModificationOTO getNewCustomerContractPeriodForModification(
			BCiCustomerContractBonusITO aCustomerContractBonusITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel customerContractPeriodSplittingPermissionLevel = customerSecurityResolver.resolveCustomerContractPeriodSplittingPermissionLevel(
				sessionUser,
				aCustomerContractBonusITO.getCustomerContractPeriodId());
		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodSplittingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to split the customer contract period!");
		}

		BCiNewCustomerContractPeriodForModificationOTO newCustomerContractPeriodForModificationOTO = customerContractTOResolver.resolveNewCustomerContractPeriodForModification(
				sessionUser,
				aCustomerContractBonusITO,
				aCustomerContractAdvertisingSubsidyDataITO);

		return newCustomerContractPeriodForModificationOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_CONTRACT, paramName = "aNewCustomerContractITO.customerId")
	public BCcDataId createCustomerContract(BCiNewCustomerContractITO aNewCustomerContractITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerId = aNewCustomerContractITO.getCustomerId();

		/* Data loading */
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		BCcCustomerContractEO newCustomerContractEO = new BCcCustomerContractEO();
		newCustomerContractEO.setCustomer(customerEO);
		newCustomerContractEO.setDealer(customerEO.getDealer());
		newCustomerContractEO.setFollowUpContract(null);

		customerContractTOResolver.updateCustomerContract(sessionUser, newCustomerContractEO, aNewCustomerContractITO);

		return newCustomerContractEO.getCustomerContractId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_CONTRACT, paramName = "aChangedCustomerContractITO.customerContractId")
	public BCiMessageOTO modifyCustomerContract(BCiChangedCustomerContractITO aChangedCustomerContractITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerContractId = aChangedCustomerContractITO.getCustomerContractId();

		/* Data loading */
		BCcCustomerContractEO customerContractEO = customerDAO.getCustomerContract(customerContractId, LockMode.PESSIMISTIC_WRITE);

		customerContractEO.setChangeTimestamp(aChangedCustomerContractITO.getChangeTimestamp());

		BCiMessageOTO messageOTO = customerContractTOResolver.updateCustomerContract(
				sessionUser,
				customerContractEO,
				aChangedCustomerContractITO);

		return messageOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DELETE_CUSTOMER_CONTRACT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public void deleteCustomerContract(BCcDataId aCustomerContractId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcCustomerContractEO customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = customerContractEO.getCustomer();

		customerDAO.deleteCustomerContract(customerContractEO);

		customerCoreService.updateCustomerContracts(sessionUser, customerEO.getCustomerId());
		customerCoreService.updateCustomerType(customerEO.getCustomerId());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiCustomerContractValidationResultOTO validateCustomerContractAttributes(
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractId,
			Date aValidSince,
			Date aValidUntil,
			BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerContractConditionId,
			BCnCustomerContractState aCustomerContractState,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerContractValidationResultOTO customerContractValidationResultOTO = customerContractTOResolver.validateCustomerContractAttributes(
				sessionUser,
				aDealerId,
				aCustomerId,
				aCustomerContractId,
				aValidSince,
				aValidUntil,
				aCustomerContractTypeId,
				aCustomerContractConditionId,
				aCustomerContractState,
				aCustomerContractAdvertisingSubsidyDataITO);

		return customerContractValidationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public String validateBusinessCustomerNumber(BCcDataId aCustomerId, String aBusinessCustomerNumber) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO;
		if (aCustomerId == null) {
			customerEO = null;
		}
		else {
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		}

		try {
			customerContractTOResolver.validateBusinessCustomerNumber(
					customerEO == null ? sessionUser.getCurrentMandantId() : customerEO.getMandantId(),
					customerEO,
					aBusinessCustomerNumber);
		}
		catch (BCxLocalizableException ex) {
			return ex.getLocalizedMessage();
		}

		return null;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public String validateDealerNumberForCustomer(
			BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerId,
			String aDealerNumberForCustomer) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractTypeEO customerContractTypeEO = customerDAO.getCustomerContractType(aCustomerContractTypeId);

		BCcCustomerEO customerEO;
		if (aCustomerId == null) {
			customerEO = null;
		}
		else {
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		}

		try {
			customerContractTOResolver.validateDealerNumberForCustomer(
					customerEO == null ? sessionUser.getCurrentMandantId() : customerEO.getMandantId(),
					customerContractTypeEO,
					customerEO,
					aDealerNumberForCustomer);
		}
		catch (BCxLocalizableException ex) {
			return ex.getLocalizedMessage();
		}

		return null;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerContractTypeOTO> getAvailableCustomerContractTypeList(
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Date aCustomerContractValidSince) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDealerEO dealerEO;
		if (aDealerId != null) {
			dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
		}
		else if (aCustomerId != null) {
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			dealerEO = customerEO.getDealer();
		}
		else {
			throw new IllegalArgumentException("The dealer or customer is missing!");
		}

		List<BCcCustomerContractTypeEO> customerContractTypeList = customerContractTOResolver.resolveAvailableCustomerContractTypeList(
				sessionUser,
				dealerEO,
				aCustomerContractValidSince);
		List<BCiCustomerContractTypeOTO> availableCustomerContractTypeList = customerContractTOHelper.createCustomerContractTypeList(
				customerContractTypeList);

		return availableCustomerContractTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerContractTypeOTO> getAvailableCustomerContractTypeFilterList(boolean aOnlyActive) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerContractTypeEO> customerContractTypeList = customerDAO.getCustomerContractTypeList(
				sessionUser.getCurrentMandantId(),
				null,
				null,
				aOnlyActive ? true : null,
				null,
				null
		);

		List<BCiCustomerContractTypeOTO> availableCustomerContractTypeList = customerContractTOHelper.createCustomerContractTypeList(
				customerContractTypeList);

		return availableCustomerContractTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerContractStateOTO> getAvailableCustomerContractStateList(
			BCcDataId aDealerId,
			BCcDataId aCustomerKamSalesAreaId,
			BCnCustomerCareType aCustomerCareType,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractId,
			Date aValidSince,
			Date aValidUntil,
			BCcDataId aCustomerContractTypeId,
			boolean aAdvertisingSubsidySupported) {

		if ((aDealerId == null) && (aCustomerId == null)) {
			throw new IllegalArgumentException("The dealer or the customer has to be specified!");
		}

		if ((aCustomerId == null) && (aCustomerContractId != null)) {
			throw new IllegalArgumentException("The customer contract is specified but the customer is NULL!");
		}

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDealerEO dealerEO;
		BCcSalesAreaEO customerKamSalesAreaEO;
		BCcCustomerEO customerEO;
		BCcCustomerContractEO customerContractEO;

		if (aDealerId != null) {
			dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
		}
		else {
			dealerEO = null;
		}

		if (aCustomerKamSalesAreaId != null) {
			customerKamSalesAreaEO = systemDAO.getSalesArea(aCustomerKamSalesAreaId);
		}
		else {
			customerKamSalesAreaEO = null;
		}

		if (aCustomerId == null) {

			if (aCustomerCareType == null) {
				throw new IllegalArgumentException("The customer care type is mandatory if the customer is NULL!");
			}

			customerEO = null;
			customerContractEO = null;
		}
		else {
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

			if (dealerEO == null) {
				dealerEO = customerEO.getDealer();
			}

			if (customerKamSalesAreaEO == null) {
				customerKamSalesAreaEO = customerEO.getFinalKamSalesArea();
			}

			if (aCustomerContractId == null) {
				customerContractEO = null;
			}
			else {
				customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);
				if (!BCsObjectUtils.objectsEqual(customerEO, customerContractEO.getCustomer())) {
					throw new IllegalArgumentException("The customer contract belongs to another customer!");
				}
			}
		}

		BCcCustomerContractTypeEO customerContractTypeEO = customerDAO.getCustomerContractType(aCustomerContractTypeId);

		List<BCnCustomerContractState> customerContractStateList = customerContractTOResolver.resolveAvailableCustomerContractStateList(
				sessionUser,
				dealerEO,
				customerEO,
				customerContractEO,
				aValidSince,
				aValidUntil,
				customerContractTypeEO,
				aAdvertisingSubsidySupported);

		List<BCiCustomerContractStateOTO> availableCustomerContractStateList = new ArrayList<>(
				customerContractStateList.size());
		for (BCnCustomerContractState customerContractState : customerContractStateList) {

			BCcCustomerContractUserRoles availableResponsibleUserRoles = customerContractTOResolver.resolveAvailableResponsibleUserRoles(
					sessionUser,
					dealerEO,
					customerContractEO,
					customerKamSalesAreaEO,
					aCustomerCareType,
					customerContractTypeEO,
					customerContractState);

			List<BCnUserRole> availableResponsibleUserRoleList = availableResponsibleUserRoles.getAvailableUserRoleList();
			BCnUserRole defaultResponsibleUserRole = availableResponsibleUserRoles.getDefaultUserRole();

			BCiCustomerContractStateOTO customerContractStateOTO = customerContractTOHelper.fillCustomerContractStateOTO(
					new BCcgdCustomerContractStateOTO(),
					customerContractState,
					availableResponsibleUserRoleList,
					defaultResponsibleUserRole);

			availableCustomerContractStateList.add(customerContractStateOTO);
		}

		return availableCustomerContractStateList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnCustomerContractState> getAvailableCustomerContractStateFilterList() {
		return AVAILABLE_CUSTOMER_CONTRACT_STATE_FILTER_LIST;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableContractUsageTypeList(boolean aOnlyActive) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerContractTypeEO> customerContractTypeList = customerDAO.getCustomerContractTypeList(
				sessionUser.getCurrentMandantId(),
				null,
				null,
				aOnlyActive ? true : null,
				null,
				null
		);

		List<BCiKeyValueOTO<String, String>> contractUsageTypeList = customerContractTypeList.stream()
				.map(BCcCustomerContractTypeEO::getCustomerContractUsageType)
				.distinct()
				.sorted(String.CASE_INSENSITIVE_ORDER)
				.map(e -> customerContractTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e, e))
				.collect(Collectors.toList());

		return contractUsageTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiCustomerContractConditionBonusOTO calculateCustomerContractBonus(
			BCcDataId aCustomerContractConditionCarModelId,
			BigDecimal aDiscount) {

		if (aCustomerContractConditionCarModelId == null) {
			return customerContractTOHelper.fillCustomerContractConditionBonusOTO(new BCcgdCustomerContractConditionBonusOTO());
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerDAO.getCustomerContractConditionCarModel(
				aCustomerContractConditionCarModelId);

		BCiCustomerContractBonusTypeTOResolver customerContractBonusTypeTOResolver = BCcCustomerContractBonusTypeTOResolver.getResolver(
				customerContractConditionCarModelEO);
		BCnCustomerContractBonusType customerContractBonusType = customerContractBonusTypeTOResolver.getCustomerContractBonusType();
		if (!BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
			throw new IllegalStateException("Invalid customer contract bonus type [" + customerContractBonusType + "]!");
		}

		BCiCustomerContractConditionCarModelBonusData customerContractConditionCarModelBonusData = customerContractBonusTypeTOResolver.resolveCustomerContractConditionCarModelBonus(
				customerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
				aDiscount,
				false);

		return customerContractTOHelper.fillCustomerContractConditionBonusOTO(
				new BCcgdCustomerContractConditionBonusOTO(),
				customerContractConditionCarModelBonusData);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiCustomerContractConditionBonusOTO calculateDefaultCustomerContractBonus(BCcDataId aCustomerContractConditionCarModelId) {

		if (aCustomerContractConditionCarModelId == null) {
			return customerContractTOHelper.fillCustomerContractConditionBonusOTO(new BCcgdCustomerContractConditionBonusOTO());
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerDAO.getCustomerContractConditionCarModel(
				aCustomerContractConditionCarModelId);

		BCiCustomerContractConditionCarModelBonusData customerContractConditionCarModelBonusData = customerContractTOResolver.resolveCustomerContractConditionCarModelBonus(
				customerContractConditionCarModelEO,
				null,
				true);

		return customerContractTOHelper.fillCustomerContractConditionBonusOTO(
				new BCcgdCustomerContractConditionBonusOTO(),
				customerContractConditionCarModelBonusData);
	}

	/* Customer contract reports */

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public BCcDataId getCustomerContractReport(BCcDataId aCustomerContractId) {
		return createCustomerContractReport(aCustomerContractId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public String getCustomerContractReportAsyncProcess(final BCcDataId aCustomerContractId) {

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractReport(
				aCustomerContractId,
				aProcessTask));
		return pId;
	}

	/**
	 * Create customer contract reports
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createCustomerContractReport(final BCcDataId aCustomerContractId, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				customerContractReportService,
				aProcessTask,
				() -> customerContractTOResolver.resolveCustomerContractReportData(getSessionUser(), aCustomerContractId,
						BCnCustomerContractReportType.GENERAL));

		return docId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_BONUS_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public BCcDataId getCustomerContractBonusReport(BCcDataId aCustomerContractId) {
		return createCustomerContractBonusReport(aCustomerContractId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_BONUS_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public String getCustomerContractBonusReportAsyncProcess(BCcDataId aCustomerContractId) {
		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractBonusReport(
				aCustomerContractId,
				aProcessTask));
		return pId;
	}

	/**
	 * Create customer contract bonus reports
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createCustomerContractBonusReport(final BCcDataId aCustomerContractId, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				customerContractBonusReportService,
				aProcessTask,
				() -> customerContractTOResolver.resolveCustomerContractBonusReportData(getSessionUser(), aCustomerContractId,
						BCnCustomerContractReportType.BONUS));

		return docId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_APPENDIX_1_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public BCcDataId getCustomerContractAppendix1Report(BCcDataId aCustomerContractId) {
		return createCustomerContractAppendix1Report(aCustomerContractId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_APPENDIX_1_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public String getCustomerContractAppendix1ReportAsyncProcess(final BCcDataId aCustomerContractId) {

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractAppendix1Report(
				aCustomerContractId,
				aProcessTask));
		return pId;
	}

	/**
	 * Create customer contract reports
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createCustomerContractAppendix1Report(final BCcDataId aCustomerContractId, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				customerContractAppendix1ReportService,
				aProcessTask,
				() -> customerContractTOResolver.resolveCustomerContractAppendix1ReportData(getSessionUser(), aCustomerContractId));

		return docId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_APPENDIX_A_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public BCcDataId getCustomerContractAppendixAReport(BCcDataId aCustomerContractId) {
		return createCustomerContractAppendixAReport(aCustomerContractId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_APPENDIX_A_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public String getCustomerContractAppendixAReportAsyncProcess(final BCcDataId aCustomerContractId) {
		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractAppendixAReport(
				aCustomerContractId,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CURRENT_CUSTOMER_CONTRACT_APPENDIX_A_REPORT)
	public BCcDataId getCurrentCustomerContractAppendixAReport() {
		BCcCustomerContractEO customerContractEO = resolveCurrentCustomerContract(getSessionUser());

		return createCustomerContractAppendixAReport(customerContractEO.getCustomerContractId(), null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CURRENT_CUSTOMER_CONTRACT_APPENDIX_A_REPORT)
	public String getCurrentCustomerContractAppendixAReportAsyncProcess() {

		BCcCustomerContractEO customerContractEO = resolveCurrentCustomerContract(getSessionUser());

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractAppendixAReport(
				customerContractEO.getCustomerContractId(),
				aProcessTask));
		return pId;
	}

	private BCcCustomerContractEO resolveCurrentCustomerContract(BCiSessionUser aSessionUser) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId customerId = aSessionUser.getCurrentCustomerId();
		if (customerId == null) {
			throw new IllegalArgumentException("There is no current customer id!");
		}

		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
		BCcCustomerContractEO lastCustomerContractEO = customerEO.getLastCustomerContract();

		return lastCustomerContractEO;
	}

	/**
	 * Create customer contract Appendix-A report
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createCustomerContractAppendixAReport(final BCcDataId aCustomerContractId, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				customerContractAppendixAReportService,
				aProcessTask,
				() -> customerContractTOResolver.resolveCustomerContractReportData(
						getSessionUser(),
						aCustomerContractId,
						BCnCustomerContractReportType.APPENDIX_A));

		return docId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_APPENDIX_B_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public BCcDataId getCustomerContractAppendixBReport(BCcDataId aCustomerContractId) {
		return createCustomerContractAppendixBReport(aCustomerContractId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_APPENDIX_B_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public String getCustomerContractAppendixBReportAsyncProcess(final BCcDataId aCustomerContractId) {

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractAppendixBReport(
				aCustomerContractId,
				aProcessTask));
		return pId;
	}

	/**
	 * Create customer contract reports
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createCustomerContractAppendixBReport(final BCcDataId aCustomerContractId, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				customerContractAppendixBReportService,
				aProcessTask,
				() -> customerContractTOResolver.resolveCustomerContractAppendixBReportData(getSessionUser(), aCustomerContractId));

		return docId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_FLEET_CERTIFICATE_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public BCcDataId getCustomerContractFleetCertificateReport(BCcDataId aCustomerContractId) {
		return createCustomerContractFleetCertificateReport(aCustomerContractId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_FLEET_CERTIFICATE_REPORT, paramName = CUSTOMER_CONTRACT_ID_PARAM_NAME)
	public String getCustomerContractFleetCertificateReportAsyncProcess(BCcDataId aCustomerContractId) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				(aProcessTask) -> createCustomerContractFleetCertificateReport(aCustomerContractId, aProcessTask));
		return pId;
	}

	/**
	 * Create customer contract reports
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createCustomerContractFleetCertificateReport(
			final BCcDataId aCustomerContractId,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCcDataId docId = getDataReportExecutor().generateReport(
				customerContractFleetCertificateReportService,
				aProcessTask,
				() -> customerContractTOResolver.resolveCustomerContractFleetCertificateReportData(getSessionUser(), aCustomerContractId));

		return docId;
	}

	/**
	 * Resolves array of available customer contract list
	 *
	 * @param aCustomerEO Customer EO
	 * @return array of available customer contract list
	 */
	private List<BCiKeyValueOTO<BCcDataId, String>> resolveAvailableCustomerContractList(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO) {

		Collection<BCcCustomerContractEO> customerContractCollection = aCustomerEO.getCustomerContractCollection();

		List<BCiKeyValueOTO<BCcDataId, String>> availableCustomerContractList = new ArrayList<>(
				customerContractCollection.size());
		for (BCcCustomerContractEO customerContractEO : customerContractCollection) {

			BCiKeyValueOTO<BCcDataId, String> customerContractDescriptorOTO = customerContractTOHelper.fillCustomerContractDescriptorOTO(
					new BCcgdKeyValueOTO<>(),
					aSessionUser,
					customerContractEO);
			availableCustomerContractList.add(customerContractDescriptorOTO);
		}

		return availableCustomerContractList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractPeriodId,
			Boolean aOnlyOpenCarModels,
			Boolean aOnlySignificantCarModels,
			List<BCcDataId> aExcludedCustomerContractConditionCarModelList,
			String aSearchPattern) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelList = customerDAO.getCustomerContractConditionCarModelList(
				aCustomerContractConditionId,
				aCustomerContractPeriodId,
				aExcludedCustomerContractConditionCarModelList,
				Boolean.TRUE.equals(aOnlyOpenCarModels) ? BCnCarModelAttributeState.OPEN : null,
				Boolean.TRUE.equals(aOnlySignificantCarModels) ? true : null,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> carModelOTOList = customerContractConditionCarModelList.stream()
				.map(BCcCustomerContractConditionCarModelEO::getCarModel)
				.map(e -> {
					String text = StringUtils.isNotEmpty(e.getLcdvCode())
							? e.getLcdvCode() + " " + e.getCarModelName()
							: e.getCarModelName();

					return customerContractTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getCarModelId(), text);
				})
				.collect(Collectors.toList());

		return carModelOTOList;
	}
}
