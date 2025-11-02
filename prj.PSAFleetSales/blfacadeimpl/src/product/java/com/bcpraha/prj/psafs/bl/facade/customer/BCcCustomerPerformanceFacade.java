package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPerformanceGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPerformanceItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.report.BCiCustomerPerformanceReportService;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCcgdCustomerPerformanceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCcgdCustomerSalesTargetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformaceRelevantDataType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceCustomerType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceOverviewType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesTargetEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerPerformanceFacade}
 * </p>
 * <p>
 * Description: Customer performance facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 14. 11. 2016 15:57:15
 */
@Service
public class BCcCustomerPerformanceFacade extends BCcCommonFacade implements BCiCustomerPerformanceFacade {

	private static final String CUSTOMER_ID_PARAM_NAME = "aCustomerId";

	private static final BCnCustomerType[] SUPPORTED_CUSTOMER_TYPES = new BCnCustomerType[] {
			BCnCustomerType.CUSTOMER, BCnCustomerType.FORMER_CUSTOMER
	};

	@Autowired
	private BCiCustomerPerformanceReportService customerPerformanceReportService;

	@Autowired
	private BCiCustomerPerformanceTOResolver customerPerformanceTOResolver;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiCarSecurityResolver carSecurityResolver;

	@Autowired
	private BCcCustomerPerformanceTOHelper customerPerformanceTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PERFORMANCE_OVERVIEW)
	public BCiCustomerPerformanceOverviewOTO getCustomerPerformanceOverview(
			BCnCustomerPerformaceRelevantDataType aCustomerPerformanceRelevantDataType,
			BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType,
			BCnCustomerPerformanceOverviewType aCustomerPerformanceOverviewType,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractTypeId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnCustomerPerformaceRelevantDataType customerPerformanceRelevantDataType =
				aCustomerPerformanceRelevantDataType == null ? BCnCustomerPerformaceRelevantDataType.SALES_CONTRACT_DATE
						: aCustomerPerformanceRelevantDataType;
		BCnCustomerPerformanceCustomerType customerPerformanceCustomerType =
				aCustomerPerformanceCustomerType == null ? BCnCustomerPerformanceCustomerType.ALL
						: aCustomerPerformanceCustomerType;
		BCnCustomerPerformanceOverviewType customerPerformanceOverviewType =
				aCustomerPerformanceOverviewType == null ? BCnCustomerPerformanceOverviewType.MANDANT
						: aCustomerPerformanceOverviewType;

		BCiCustomerPerformanceOverviewOTO customerPerformanceOverviewOTO = customerPerformanceTOResolver.getCustomerPerformanceOverview(
				sessionUser,
				sessionUser.getCurrentMandantId(),
				customerPerformanceRelevantDataType,
				customerPerformanceCustomerType,
				customerPerformanceOverviewType,
				aSalesAreaResponsibleKamUserId,
				aCustomerId,
				aCustomerContractTypeId,
				null);

		return customerPerformanceOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PERFORMANCE_LIST)
	public BCiCustomerPerformanceBrowseViewOTO getCustomerPerformanceBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(sessionUser, false);
		Date startDateOfPreviousYear = BCsCommonUtils.resolveStartDateOfPreviousYear(
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());

		List<BCiCustomerPerformanceItemOTO> customerPerformanceItemList = customerDAO.getCustomerPerformanceItemList(
				sessionUser.getCurrentMandantId(),
				customerSecurityCondition.getDealerIds(),
				customerSecurityCondition.getIsDealerBroker(),
				customerSecurityCondition.getExcludedCustomerIds(),
				customerSecurityCondition.getCustomerDealerConditions(),
				SUPPORTED_CUSTOMER_TYPES,
				null,
				startDateOfPreviousYear,
				aDataFilter,
				true);
		Long customerPerformanceItemCount = customerDAO.getCustomerPerformanceItemCount(
				sessionUser.getCurrentMandantId(),
				customerSecurityCondition.getDealerIds(),
				customerSecurityCondition.getIsDealerBroker(),
				customerSecurityCondition.getExcludedCustomerIds(),
				customerSecurityCondition.getCustomerDealerConditions(),
				SUPPORTED_CUSTOMER_TYPES,
				null,
				startDateOfPreviousYear,
				aDataFilter);

		BCnPermissionLevel customerPerformanceListExportPermissionLevel = customerSecurityResolver.resolveCustomerPerformanceListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel carBonusApplicationListViewingPermissionLevel = carSecurityResolver.resolveCarBonusApplicationListViewingPermissionLevel(
				sessionUser,
				null);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		calendar.setTime(currentDate);

		int currentMonth = calendar.get(Calendar.MONTH);
		int currentYear = calendar.get(Calendar.YEAR);
		Integer currentQuarter = BCsCommonUtils.resolveQuarter(currentMonth + 1);

		BCiCustomerPerformanceBrowseViewOTO customerPerformanceBrowseViewOTO = customerPerformanceTOHelper.fillCustomerPerformanceBrowseViewOTO(
				new BCcgdCustomerPerformanceBrowseViewOTO(),
				customerPerformanceItemList,
				customerPerformanceItemCount,
				currentQuarter,
				currentYear,
				customerPerformanceListExportPermissionLevel,
				carBonusApplicationListViewingPermissionLevel);

		return customerPerformanceBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PERFORMANCE_LIST)
	public BCiGridConfigurationOTO modifyCustomerPerformanceGridConfiguration(
			BCnCustomerPerformanceGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractTypeId,
			BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		if (BCnCustomerPerformanceGridViewType.OVERVIEW.equals(aViewType)) {
			if (aSalesAreaResponsibleKamUserId != null) {
				BCiSystemDAO systemDAO = daoManager.getSystemDAO();
				BCcUserEO userEO = systemDAO.getUser(aSalesAreaResponsibleKamUserId, LockMode.NONE);
				String userName = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName());

				logicalNode.getChildList().add(BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME,
						BCnComparisonOperator.EQUALS,
						userName));
			}
			if (aCustomerId != null) {
				BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

				String businessCustomerNumber = customerEO.getBusinessCustomerNumber();
				if (businessCustomerNumber != null) {
					logicalNode.getChildList().add(BCsFilterUtils.createCondition(
							BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER,
							BCnComparisonOperator.EQUALS,
							businessCustomerNumber));
				}
				else {
					logicalNode.getChildList().add(BCsFilterUtils.createCondition(
							BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CUSTOMER_NAME,
							BCnComparisonOperator.EQUALS,
							customerEO.getCustomerName()));
				}

			}
			if (aCustomerContractTypeId != null) {
				BCcCustomerContractTypeEO customerContractTypeEO = customerDAO.getCustomerContractType(aCustomerContractTypeId);

				logicalNode.getChildList().add(BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CONTRACT_TYPE_NAME,
						BCnComparisonOperator.EQUALS,
						customerContractTypeEO.getCustomerContractTypeName()));
			}
			if (aCustomerPerformanceCustomerType != null) {
				Boolean isNewCustomer = aCustomerPerformanceCustomerType.getIsNewCustomer();
				if (isNewCustomer != null) {
					logicalNode.getChildList().add(BCsFilterUtils.createCondition(
							BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.IS_NEW_CUSTOMER,
							BCnComparisonOperator.EQUALS,
							isNewCustomer));
				}
			}
		}

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_PERFORMANCE_LIST)
	public String getCustomerPerformanceBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerPerformanceBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_PERFORMANCE_LIST)
	public BCcDataId getCustomerPerformanceBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCustomerPerformanceBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerPerformanceBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(sessionUser, false);
		Date startDateOfPreviousYear = BCsCommonUtils.resolveStartDateOfPreviousYear(
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				((BCiSimpleExportDataCommand) filter -> customerDAO.getCustomerPerformanceItemList(
						sessionUser.getCurrentMandantId(),
						customerSecurityCondition.getDealerIds(),
						customerSecurityCondition.getIsDealerBroker(),
						customerSecurityCondition.getExcludedCustomerIds(),
						customerSecurityCondition.getCustomerDealerConditions(),
						SUPPORTED_CUSTOMER_TYPES,
						null,
						startDateOfPreviousYear,
						filter,
						false)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_SALES_TARGET, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerSalesTargetDetailOTO getCustomerSalesTargetDetail(BCcDataId aCustomerId, Integer aYear) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		calendar.setTime(currentDate);

		int previousYear = aYear - 1;

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		List<BCiCustomerSalesTargetItemOTO> customerSalesTargetList = customerPerformanceTOResolver.resolveCustomerSalesTargetList(
				sessionUser,
				customerEO.getCustomerId(),
				aYear);

		BCnPermissionLevel customerSalesTargetModificationPermissionLevel = customerSecurityResolver.resolveCustomerSalesTargetModificationPermissionLevel(
				sessionUser,
				customerEO.getCustomerId());

		BCiCustomerSalesTargetDetailOTO customerSalesTargetDetailOTO = customerPerformanceTOHelper.fillCustomerSalesTargetDetailOTO(
				new BCcgdCustomerSalesTargetDetailOTO(),
				customerEO,
				previousYear,
				aYear,
				customerSalesTargetList,
				customerSalesTargetModificationPermissionLevel);

		return customerSalesTargetDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_SALES_TARGET, paramName = "aCustomerSalesTargetITO.customerId")
	public void modifyCustomerSalesTarget(BCiCustomerSalesTargetITO aCustomerSalesTargetITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		calendar.setTime(currentDate);

		Integer selectedYear = aCustomerSalesTargetITO.getSelectedYear();

		if (selectedYear < calendar.get(Calendar.YEAR)) {
			throw new IllegalArgumentException("Passed year targets cant be modified!");
		}

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerSalesTargetITO.getCustomerId(), LockMode.NONE);
		List<BCcCustomerSalesTargetEO> customerSalesTargetList = customerDAO.getCustomerSalesTargetList(
				customerEO.getCustomerId(),
				selectedYear);

		Map<Integer, BCcCustomerSalesTargetEO> customerSalesTargetMap = customerSalesTargetList.stream()
				.collect(Collectors.toMap(BCcCustomerSalesTargetEO::getMonth, e -> e));

		List<BCiCustomerSalesTargetItemITO> salesTargetList = aCustomerSalesTargetITO.getSalesTargetList();

		for (BCiCustomerSalesTargetItemITO customerSalesTargetItemITO : salesTargetList) {
			Integer month = customerSalesTargetItemITO.getMonth();
			BCcCustomerSalesTargetEO customerSalesTargetEO = customerSalesTargetMap.remove(month);

			if (!BCsObjectUtils.objectsEqual(
					customerSalesTargetItemITO.getCustomerSalesTargetId(),
					customerSalesTargetEO == null ? null : customerSalesTargetEO.getCustomerSalesTargetId())) {
				throw new BCxInvalidDataException("Invalid customer sales target for month [" + month.toString()
						+ "] and customer sales target id+["
						+ customerSalesTargetItemITO.getCustomerSalesTargetId() + "] !");
			}

			if (customerSalesTargetEO == null) {
				customerSalesTargetEO = new BCcCustomerSalesTargetEO();
				customerSalesTargetEO.setCustomer(customerEO);
				customerSalesTargetEO.setYear(selectedYear);
				customerSalesTargetEO.setMonth(month);
			}
			else {
				customerSalesTargetEO.setChangeTimestamp(customerSalesTargetItemITO.getChangeTimestamp());
			}

			customerSalesTargetEO.setSalesTarget(customerSalesTargetItemITO.getSelectedYearTarget());

			if (customerSalesTargetEO.getCustomerSalesTargetId() == null) {
				customerDAO.insertCustomerSalesTarget(customerSalesTargetEO);
			}
		}

		customerDAO.flush();

		for (BCcCustomerSalesTargetEO customerSalesTargetEO : customerSalesTargetMap.values()) {
			customerDAO.deleteCustomerSalesTarget(customerSalesTargetEO);
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_SALES_TARGET, paramName = "aCustomerSalesTargetITO.customerId")
	public List<BCiCustomerSalesTargetItemOTO> calculateMonthlyCustomerSalesTargets(
			Integer aYearTarget,
			BCiCustomerSalesTargetITO aCustomerSalesTargetITO) {

		List<BCiCustomerSalesTargetItemOTO> customerSalesTargetsList = customerPerformanceTOResolver.calculateMonthlyCustomerSalesTargets(
				getSessionUser(),
				aYearTarget,
				aCustomerSalesTargetITO);

		return customerSalesTargetsList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_PERFORMANCE_REPORT)
	public BCcDataId getCustomerPerformanceReport(Integer aYear) {
		BCcDataId dataId = createCustomerPerformanceReport(aYear, null);
		return dataId;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_PERFORMANCE_REPORT)
	public String getCustomerPerformanceReportAsyncProcess(Integer aYear) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				(aProcessTask) -> createCustomerPerformanceReport(aYear, aProcessTask));

		return pId;
	}

	/**
	 * Create customer performance report
	 *
	 * @param aYear date
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createCustomerPerformanceReport(Integer aYear, BCcProcessTask<BCcDataId> aProcessTask) {
		BCcDataId docId = getDataReportExecutor().generateReport(
				customerPerformanceReportService,
				aProcessTask,
				() -> customerPerformanceTOResolver.getCustomerPerformanceReportData(getSessionUser(), aYear));

		return docId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PERFORMANCE_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> findCustomerPerformanceOverviewUsers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();

		List<BCiKeyValueOTO<BCcDataId, String>> userList;
		if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(currentUserRole)) {
			userList = new ArrayList<>();

			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			BCiKeyValueOTO<BCcDataId, String> keyValueOTO = customerPerformanceTOHelper.createUserOTO(userEO);
			userList.add(keyValueOTO);
		}
		else {
			userList = systemTOResolver.findUsers(
					sessionUser.getCurrentMandantId(),
					null,
					new BCnUserRole[] {
							BCnUserRole.KEY_ACCOUNT_MANAGER
					},
					true,
					new BCnSalesAreaResponsibilityType[] {
							BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER
					},
					aSearchPattern);

		}
		return userList;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PERFORMANCE_OVERVIEW)
	public List<BCiCustomerKeyValueOTO> findCustomerPerformanceOverviewCustomers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		Date startDateOfPreviousYear = BCsCommonUtils.resolveStartDateOfPreviousYear(
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());

		List<BCiCustomerKeyValueOTO> customers = customerTOResolver.findCustomers(
				sessionUser,
				sessionUser.getCurrentMandant(),
				null,
				null,
				null,
				startDateOfPreviousYear,
				aSearchPattern,
				false);

		return customers;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PERFORMANCE_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePerformanceOverviewCustomerContractTypeList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerContractTypeEO> customerContractTypeList = customerDAO.getCustomerContractTypeList(
				sessionUser.getCurrentMandantId(),
				null,
				null,
				true,
				null,
				null
		);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = customerPerformanceTOHelper.createLibraryItemList(customerContractTypeList);

		return keyValueList;
	}

}
