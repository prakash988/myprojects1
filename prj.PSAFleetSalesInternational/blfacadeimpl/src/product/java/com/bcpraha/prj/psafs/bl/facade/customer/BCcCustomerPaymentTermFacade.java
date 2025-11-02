package com.bcpraha.prj.psafs.bl.facade.customer;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationFieldType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPaymentTermApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPaymentTermGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermApprovalAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermApprovalFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.BCcCustomerPaymentTermTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalAuthorizationDateCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalAuthorizationStateCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalAuthorizationStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiChangedCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationDateCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationStateCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiNewCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermItemOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermFacade}
 * </p>
 * <p>
 * Description: Customer payment term facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.03.2023 14:10
 */
@Service
public class BCcCustomerPaymentTermFacade extends BCcCommonFacade implements BCiCustomerPaymentTermFacade {

	private static final String CUSTOMER_ID_PARAM_NAME = "aCustomerId";
	private static final String CUSTOMER_PAYMENT_TERM_ID_PARAM_NAME = "aCustomerPaymentTermId";

	private static final String CUSTOMER_PAYMENT_TERM_APPROVAL_ID_PARAM_NAME = "aCustomerPaymentTermApprovalId";

	@Autowired
	private BCcCustomerPaymentTermTOHelper customerPaymentTermTOHelper;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PAYMENT_TERM_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerPaymentTermBrowseViewOTO getCustomerPaymentTermBrowseView(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		List<BCiCustomerPaymentTermFlatItemOTO> customerPaymentTermFlatItemList = customerDAO.getCustomerPaymentTermFlatItemList(
				customerEO.getCustomerId(),
				aDataFilter);
		Long itemCount = customerDAO.getCustomerPaymentTermFlatItemCount(customerEO.getCustomerId(), aDataFilter);
		List<BCiCustomerPaymentTermItemOTO> customerPaymentTermItemList = customerPaymentTermFlatItemList.stream()
				.map(e -> convertCustomerPaymentTermItem(sessionUser, e))
				.collect(Collectors.toList());

		BCnPermissionLevel customerPaymentTermCreationPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermCreationPermissionLevel(
				sessionUser,
				customerEO.getCustomerId());
		BCnPermissionLevel customerPaymentTermListExportPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermListExportPermissionLevel(
				sessionUser,
				aCustomerId);

		List<String> customerPaymentCreationProblemList = new ArrayList<>();
		if (BCnPermissionLevel.DISABLED.equals(customerPaymentTermCreationPermissionLevel) && customerEO.getCustomerVatIdent() == null) {
			customerPaymentCreationProblemList.add(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_MISSINGVATIDENT));
		}

		String customerVatIdentWarningMessage = resolveCustomerVatIdentWarningMessage(customerEO);

		BCiCustomerPaymentTermBrowseViewOTO customerPaymentTermBrowseViewOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermBrowseViewOTO(
				new BCcgdCustomerPaymentTermBrowseViewOTO(),
				customerEO,
				customerPaymentTermItemList,
				itemCount,
				customerPaymentCreationProblemList,
				customerVatIdentWarningMessage,
				customerPaymentTermCreationPermissionLevel,
				customerPaymentTermListExportPermissionLevel);

		return customerPaymentTermBrowseViewOTO;
	}

	private String resolveCustomerVatIdentWarningMessage(BCcCustomerEO aCustomerEO) {
		Optional<BCcCustomerPaymentTermEO> customerPaymentTermOptional = aCustomerEO.getCustomerPaymentTermCollection().stream()
				.filter(e -> BCnCustomerPaymentTermState.HOLD.equals(e.getState()))
				.findFirst();
		return customerPaymentTermOptional.map(aCustomerPaymentTermEO -> BCsLocalizator.getText(
				BCrgPSAFSBundle.FACADE_CUSTOMER_INCONSITENTVATIDS,
				aCustomerPaymentTermEO.getCustomerVatIdent())).orElse(null);

	}

	private BCiCustomerPaymentTermItemOTO convertCustomerPaymentTermItem(
			BCiSessionUser aSessionUser,
			BCiCustomerPaymentTermFlatItemOTO aCustomerPaymentTermFlatItemOTO) {

		boolean isDefault = aCustomerPaymentTermFlatItemOTO.isDefaultPaymentTermLeadType();

		BCnPermissionLevel customerPaymentTermViewingPermissionLevel;
		BCnPermissionLevel customerPaymentTermReleasingPermissionLevel;
		BCnPermissionLevel customerPaymentTermCancellationPermissionLevel;
		BCnPermissionLevel customerPaymentTermTerminationPermissionLevel;
		if (isDefault) {
			customerPaymentTermViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerPaymentTermReleasingPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerPaymentTermCancellationPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerPaymentTermTerminationPermissionLevel = BCnPermissionLevel.HIDDEN;
		}
		else {
			customerPaymentTermViewingPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermViewingPermissionLevel(
					aSessionUser,
					aCustomerPaymentTermFlatItemOTO.getCustomerPaymentTermId());
			customerPaymentTermReleasingPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermReleasingPermissionLevel(
					aSessionUser,
					aCustomerPaymentTermFlatItemOTO.getCustomerPaymentTermId());
			customerPaymentTermCancellationPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermCancellationPermissionLevel(
					aSessionUser,
					aCustomerPaymentTermFlatItemOTO.getCustomerPaymentTermId());
			customerPaymentTermTerminationPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermTerminationPermissionLevel(
					aSessionUser,
					aCustomerPaymentTermFlatItemOTO.getCustomerPaymentTermId());

		}

		Date minimalTerminationDate = null;
		if (BCnPermissionLevel.ENABLED.equals(customerPaymentTermTerminationPermissionLevel)) {
			minimalTerminationDate = resolveMinimalTerminationDate();
		}
		BCnPermissionLevel customerPaymentTermApprovalListViewingPermissionLevel =
				aCustomerPaymentTermFlatItemOTO.getCustomerPaymentTermApprovalId() != null
						? customerSecurityResolver.resolveCustomerPaymentTermApprovalListViewingPermissionLevel(
						aSessionUser,
						aCustomerPaymentTermFlatItemOTO.getCustomerPaymentTermApprovalId())
						: BCnPermissionLevel.HIDDEN;

		BCigdCustomerPaymentTermItemOTO customerPaymentTermItemOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermItemOTO(
				new BCcgdCustomerPaymentTermItemOTO(),
				aCustomerPaymentTermFlatItemOTO,
				minimalTerminationDate,
				BCnCustomerPaymentTermState.HOLD.equals(aCustomerPaymentTermFlatItemOTO.getState()),
				customerPaymentTermViewingPermissionLevel,
				customerPaymentTermReleasingPermissionLevel,
				customerPaymentTermCancellationPermissionLevel,
				customerPaymentTermTerminationPermissionLevel,
				customerPaymentTermApprovalListViewingPermissionLevel);
		return customerPaymentTermItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PAYMENT_TERM_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyCustomerPaymentTermGridConfiguration(
			BCcDataId aCustomerId,
			BCnCustomerPaymentTermGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PAYMENT_TERM_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getCustomerPaymentTermBrowseExportAsyncProcess(BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerPaymentTermBrowseExport(
				aCustomerId,
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createCustomerPaymentTermBrowseExport(
			BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) aFilter1 -> customerDAO.getCustomerPaymentTermFlatItemList(aCustomerId, aFilter1));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PAYMENT_TERM, paramName = CUSTOMER_PAYMENT_TERM_ID_PARAM_NAME)
	public BCiCustomerPaymentTermDetailOTO getCustomerPaymentTermDetail(BCcDataId aCustomerPaymentTermId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(aCustomerPaymentTermId, LockMode.NONE);

		Date minimalValidSince = resolveMinimalValidSince(customerPaymentTermEO);
		Date maximalValidSince = resolveMaximalValidSince(customerPaymentTermEO);

		BCnPermissionLevel customerPaymentTermModificationPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermModificationPermissionLevel(
				sessionUser,
				customerPaymentTermEO.getCustomerPaymentTermId());

		BCiCustomerPaymentTermDetailOTO customerPaymentTermDetailOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermDetailOTO(
				new BCcgdCustomerPaymentTermDetailOTO(),
				customerPaymentTermEO,
				minimalValidSince,
				maximalValidSince,
				customerPaymentTermModificationPermissionLevel);
		return customerPaymentTermDetailOTO;
	}

	private Date resolveMinimalValidSince(BCcCustomerPaymentTermEO aCustomerPaymentTermEO) {

		if (aCustomerPaymentTermEO == null || BCnCustomerPaymentTermState.IN_PROCESS.equals(aCustomerPaymentTermEO.getState())) {
			return normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		}
		return normalizeValidSince(aCustomerPaymentTermEO.getValidSince());
	}

	private Date resolveMaximalValidSince(BCcCustomerPaymentTermEO aCustomerPaymentTermEO) {
		return null;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_PAYMENT_TERM, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerPaymentTermDetailOTO getCustomerPaymentTermDetailForNew(BCcDataId aCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		Date minimalValidSince = resolveMinimalValidSince(null);
		Date maximalValidSince = resolveMaximalValidSince(null);

		BCnPermissionLevel customerPaymentTermModificationPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCigdCustomerPaymentTermDetailOTO customerPaymentTermDetailOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermDetailOTOForNew(
				new BCcgdCustomerPaymentTermDetailOTO(),
				customerEO,
				resolveDefaultValidUntil(),
				minimalValidSince,
				maximalValidSince,
				customerPaymentTermModificationPermissionLevel);

		return customerPaymentTermDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_PAYMENT_TERM, paramName = "aNewCustomerPaymentTermITO.customerId")
	@EntityLock(entityClass = BCcCustomerEO.class, idParamName = "aNewCustomerPaymentTermITO.customerId")
	public BCcDataId createCustomerPaymentTerm(BCiNewCustomerPaymentTermITO aNewCustomerPaymentTermITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aNewCustomerPaymentTermITO.getCustomerId(), LockMode.PESSIMISTIC_WRITE);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCcCustomerPaymentTermEO customerPaymentTermEO = new BCcCustomerPaymentTermEO();
		customerPaymentTermEO.setCustomer(customerEO);
		customerPaymentTermEO.setState(BCnCustomerPaymentTermState.IN_PROCESS);

		updateCustomerPaymentTerm(modificationContext, customerPaymentTermEO, aNewCustomerPaymentTermITO);
		customerCoreService.updateCustomerPaymentTerm(sessionUser, customerEO.getCustomerId());

		return customerPaymentTermEO.getCustomerPaymentTermId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PAYMENT_TERM, paramName = "aChangedCustomerPaymentTermITO.customerPaymentTermId")
	@EntityLock(entityClass = BCcCustomerPaymentTermEO.class, idParamName = "aChangedCustomerPaymentTermITO.customerPaymentTermId")
	public void modifyCustomerPaymentTerm(BCiChangedCustomerPaymentTermITO aChangedCustomerPaymentTermITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(
				aChangedCustomerPaymentTermITO.getCustomerPaymentTermId(),
				LockMode.PESSIMISTIC_WRITE);
		customerPaymentTermEO.setChangeTimestamp(aChangedCustomerPaymentTermITO.getChangeTimestamp());

		updateCustomerPaymentTerm(createModificationContext(sessionUser), customerPaymentTermEO, aChangedCustomerPaymentTermITO);
		customerCoreService.updateCustomerPaymentTerm(sessionUser, customerPaymentTermEO.getCustomer().getCustomerId());
	}

	private boolean updateCustomerPaymentTerm(
			BCcDataModificationContext aModificationContext,
			BCcCustomerPaymentTermEO aCustomerPaymentTermEO,
			BCiCustomerPaymentTermITO aCustomerPaymentTermITO) {

		Date validSince = normalizeValidSince(aCustomerPaymentTermITO.getValidSince());
		Date validUntil = normalizeValidUntil(aCustomerPaymentTermITO.getValidUntil());

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = aCustomerPaymentTermITO.getPaymentTermLeadTimeTypeId() != null
				? systemDAO.getPaymentTermLeadTimeType(aCustomerPaymentTermITO.getPaymentTermLeadTimeTypeId(), LockMode.NONE) : null;
		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = aCustomerPaymentTermITO.getPaymentTermLeadTimeId() != null
				? systemDAO.getPaymentTermLeadTime(aCustomerPaymentTermITO.getPaymentTermLeadTimeId(), LockMode.NONE) : null;

		validateDate(
				validSince,
				resolveMinimalValidSince(aCustomerPaymentTermEO),
				resolveMaximalValidSince(aCustomerPaymentTermEO),
				BCcgFacadeTOMetadata.CUSTOMER_PAYMENTTERM_CUSTOMER_PAYMENT_TERM_DETAIL_OTO.VALID_SINCE);

		validatePaymentTermLeadTimeType(aCustomerPaymentTermEO, paymentTermLeadTimeTypeEO);
		validatePaymentTermLeadTime(aCustomerPaymentTermEO, paymentTermLeadTimeEO);

		boolean changed = updateValue(
				validSince,
				aCustomerPaymentTermEO.getValidSince(),
				aCustomerPaymentTermEO::setValidSince,
				false);
		changed = updateValue(
				validUntil,
				aCustomerPaymentTermEO.getValidUntil(),
				aCustomerPaymentTermEO::setValidUntil,
				changed);
		changed = updateValue(
				paymentTermLeadTimeTypeEO,
				aCustomerPaymentTermEO.getPaymentTermLeadTimeType(),
				aCustomerPaymentTermEO::setPaymentTermLeadTimeType,
				changed);
		changed = updateValue(
				paymentTermLeadTimeEO,
				aCustomerPaymentTermEO.getPaymentTermLeadTime(),
				aCustomerPaymentTermEO::setPaymentTermLeadTime,
				changed);

		if (aCustomerPaymentTermEO.getCustomerPaymentTermId() == null) {
			aCustomerPaymentTermEO.setCustomerNationalIdent(aCustomerPaymentTermEO.getCustomer().getCustomerNationalIdent());
			aCustomerPaymentTermEO.setCustomerVatIdent(aCustomerPaymentTermEO.getCustomer().getCustomerVatIdent());

			aCustomerPaymentTermEO.setCreatedAt(aModificationContext.getModificationDate());
			aCustomerPaymentTermEO.setCreatedBy(aModificationContext.getModificationUser());
			aCustomerPaymentTermEO.setChangedAt(aModificationContext.getModificationDate());
			aCustomerPaymentTermEO.setChangedBy(aModificationContext.getModificationUser());

			customerDAO.insertCustomerPaymentTerm(aCustomerPaymentTermEO);
		}
		else if (changed) {
			aCustomerPaymentTermEO.setChangedAt(aModificationContext.getModificationDate());
			aCustomerPaymentTermEO.setChangedBy(aModificationContext.getModificationUser());
		}

		return changed;

	}

	private void validatePaymentTermLeadTime(
			BCcCustomerPaymentTermEO aCustomerPaymentTermEO,
			BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO) {

		if (aPaymentTermLeadTimeEO == null || BCsObjectUtils.objectsEqual(
				aCustomerPaymentTermEO.getPaymentTermLeadTime(),
				aPaymentTermLeadTimeEO)) {
			return;
		}

		if (!aPaymentTermLeadTimeEO.isActive()) {
			throw new IllegalArgumentException("Not active");
		}

		boolean noMarketRestrictionExist = aPaymentTermLeadTimeEO.getPaymentTermLeadTimeRestrictionCollection().stream()
				.noneMatch(e -> BCsObjectUtils.objectsEqual(e.getMarket(), aCustomerPaymentTermEO.getCustomer().getMarket()));
		if (noMarketRestrictionExist) {
			throw new IllegalArgumentException("Not active for current market");
		}
	}

	private void validatePaymentTermLeadTimeType(
			BCcCustomerPaymentTermEO aCustomerPaymentTermEO,
			BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO) {

		if (aPaymentTermLeadTimeTypeEO == null || BCsObjectUtils.objectsEqual(
				aCustomerPaymentTermEO.getPaymentTermLeadTimeType(),
				aPaymentTermLeadTimeTypeEO)) {
			return;
		}

		if (!aPaymentTermLeadTimeTypeEO.isActive()) {
			throw new IllegalArgumentException("Not active");
		}

		boolean noMarketRestrictionExist = aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeRestrictionCollection().stream()
				.noneMatch(e -> BCsObjectUtils.objectsEqual(e.getMarket(), aCustomerPaymentTermEO.getCustomer().getMarket()));
		if (noMarketRestrictionExist) {
			throw new IllegalArgumentException("Not active for current market");
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.RELEASE_CUSTOMER_PAYMENT_TERM, paramName = CUSTOMER_PAYMENT_TERM_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerPaymentTermEO.class, idParamName = CUSTOMER_PAYMENT_TERM_ID_PARAM_NAME)
	public void releaseCustomerPaymentTerm(BCcDataId aCustomerPaymentTermId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(
				aCustomerPaymentTermId,
				LockMode.PESSIMISTIC_WRITE);
		customerPaymentTermEO.setChangeTimestamp(aChangeTimestamp);

		Date validSince = normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);

		if (customerPaymentTermEO.getValidUntil() != null && !validSince.before(customerPaymentTermEO.getValidUntil())) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_INVALIDPAYMENTTERMPERIOD),
					BCnMessageType.WARNING);
		}

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		customerPaymentTermEO.setValidSince(validSince);
		customerPaymentTermEO.setState(BCnCustomerPaymentTermState.RUNNING);
		customerPaymentTermEO.setCustomerNationalIdent(customerPaymentTermEO.getCustomer().getCustomerNationalIdent());
		customerPaymentTermEO.setCustomerVatIdent(customerPaymentTermEO.getCustomer().getCustomerVatIdent());
		customerPaymentTermEO.setChangedAt(modificationContext.getModificationDate());
		customerPaymentTermEO.setChangedBy(modificationContext.getModificationUser());

		customerCoreService.updateCustomerPaymentTerm(sessionUser, customerPaymentTermEO.getCustomer().getCustomerId());
		customerCoreService.createCustomerPaymentTermApproval(
				sessionUser,
				modificationContext,
				customerPaymentTermEO.getCustomerPaymentTermId());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.TERMINATE_CUSTOMER_PAYMENT_TERM, paramName = CUSTOMER_PAYMENT_TERM_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerPaymentTermEO.class, idParamName = CUSTOMER_PAYMENT_TERM_ID_PARAM_NAME)
	public void terminateCustomerPaymentTerm(BCcDataId aCustomerPaymentTermId, Long aChangeTimestamp, Date aTerminationDate) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(
				aCustomerPaymentTermId,
				LockMode.PESSIMISTIC_WRITE);
		customerPaymentTermEO.setChangeTimestamp(aChangeTimestamp);

		Date terminationDate = normalizeValidUntil(aTerminationDate);
		validateDate(terminationDate, resolveMinimalTerminationDate(), customerPaymentTermEO.getValidUntil(), "Termination date");

		customerPaymentTermEO.setValidUntil(terminationDate);
		customerPaymentTermEO.setChangedAt(modificationContext.getModificationDate());
		customerPaymentTermEO.setChangedBy(modificationContext.getModificationUser());

		List<BCcCustomerPaymentTermEO> customerPaymentTermList = customerDAO.getCustomerPaymentTermList(
				customerPaymentTermEO.getCustomer().getCustomerId(),
				BCcDateRange.of(customerPaymentTermEO.getValidSince(), null),
				BCcDateRange.of(terminationDate, null),
				Set.of(BCnCustomerPaymentTermState.RELEASED, BCnCustomerPaymentTermState.ACTIVE, BCnCustomerPaymentTermState.EXPIRED));

		Date nextValidSince = normalizeValidSince(terminationDate, 1);

		BCcCustomerPaymentTermEO nextCustomerPaymentTermEO = customerPaymentTermList.stream()
				.filter(e -> !BCsObjectUtils.objectsEqual(e, customerPaymentTermEO))
				.min(Comparator.comparing(BCcCustomerPaymentTermEO::getValidSince))
				.orElse(null);

		if (nextCustomerPaymentTermEO == null || nextValidSince.compareTo(nextCustomerPaymentTermEO.getValidSince()) < 0) {
			BCcPaymentTermLeadTimeTypeEO defaultPaymentTermLeadTimeTypeEO = systemDAO.getDefaultPaymentTermLeadTimeType();
			Date nextValidUntil = nextCustomerPaymentTermEO == null
					? resolveDefaultValidUntil()
					: normalizeValidUntil(nextCustomerPaymentTermEO.getValidSince(), -1);

			if (nextValidSince.compareTo(nextValidUntil) >= 0) {
				throw new IllegalArgumentException("Inconsistent payment term periods!");
			}

			BCcCustomerPaymentTermEO newCustomerPaymentTermEO = new BCcCustomerPaymentTermEO();
			newCustomerPaymentTermEO.setCustomer(customerPaymentTermEO.getCustomer());
			newCustomerPaymentTermEO.setPaymentTermLeadTimeType(defaultPaymentTermLeadTimeTypeEO);
			newCustomerPaymentTermEO.setPaymentTermLeadTime(null);
			newCustomerPaymentTermEO.setValidSince(nextValidSince);
			newCustomerPaymentTermEO.setValidUntil(resolveDefaultValidUntil());
			newCustomerPaymentTermEO.setState(BCnCustomerPaymentTermState.RELEASED);
			newCustomerPaymentTermEO.setCreatedBy(modificationContext.getModificationUser());
			newCustomerPaymentTermEO.setCreatedAt(modificationContext.getModificationDate());
			newCustomerPaymentTermEO.setChangedBy(modificationContext.getModificationUser());
			newCustomerPaymentTermEO.setChangedAt(modificationContext.getModificationDate());

			customerDAO.insertCustomerPaymentTerm(newCustomerPaymentTermEO);
		}

		customerCoreService.updateCustomerPaymentTerm(sessionUser, customerPaymentTermEO.getCustomer().getCustomerId());
	}

	private Date resolveMinimalTerminationDate() {
		return normalizeValidUntil(BCsDateTimeUtils.createCurrentDate());
	}

	private Date resolveDefaultValidUntil() {
		return BCsCommonUtils.normalizeValidUntil(BCsCommonConsts.DEFAULT_CUSTOMER_PAYMENT_VALID_UNTIL);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CANCEL_CUSTOMER_PAYMENT_TERM, paramName = CUSTOMER_PAYMENT_TERM_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerPaymentTermEO.class, idParamName = CUSTOMER_PAYMENT_TERM_ID_PARAM_NAME)
	public void cancelCustomerPaymentTerm(BCcDataId aCustomerPaymentTermId, Long aChangeTimestamp) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(
				aCustomerPaymentTermId,
				LockMode.PESSIMISTIC_WRITE);
		customerPaymentTermEO.setChangeTimestamp(aChangeTimestamp);

		if (customerPaymentTermEO.getCustomerPaymentTermApprovalItem() == null) {
			customerDAO.deleteCustomerPaymentTerm(customerPaymentTermEO);
			return;
		}

		BCcDataModificationContext modificationContext = createModificationContext(getSessionUser());
		customerPaymentTermEO.setState(BCnCustomerPaymentTermState.CANCELED);
		customerPaymentTermEO.setChangedBy(modificationContext.getModificationUser());
		customerPaymentTermEO.setChangedAt(modificationContext.getModificationDate());

		customerCoreService.invalidateCustomerPaymentTermApproval(customerPaymentTermEO.getCustomerPaymentTermId());

	}

	/* Approval process */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST, paramName = CUSTOMER_PAYMENT_TERM_APPROVAL_ID_PARAM_NAME)
	public BCiCustomerPaymentTermApprovalBrowseViewOTO getCustomerPaymentTermApprovalBrowseView(
			BCcDataId aCustomerPaymentTermApprovalId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> fieldDefinitionList = resolveCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionList(
				sessionUser,
				aCustomerPaymentTermApprovalId);

		BCiGeneralMarketSecurityCondition customerPaymentTermApprovalSecurityCondition = customerSecurityResolver.resolveCustomerPaymentTermApprovalSecurityCondition(
				sessionUser,
				false);

		List<BCiCustomerPaymentTermApprovalFlatItemOTO> flatItemList = customerDAO.getCustomerPaymentTermApprovalFlatItemList(
				customerPaymentTermApprovalSecurityCondition.getMarketCondition(),
				aCustomerPaymentTermApprovalId,
				fieldDefinitionList,
				aDataFilter);
		Long flatItemCount = customerDAO.getCustomerPaymentTermApprovalFlatItemCount(
				customerPaymentTermApprovalSecurityCondition.getMarketCondition(),
				aCustomerPaymentTermApprovalId,
				fieldDefinitionList,
				aDataFilter);

		List<BCiCustomerPaymentTermApprovalItemOTO> itemList = flatItemList.stream()
				.map(e -> convertCustomerPaymentTermApprovalItemOTO(
						sessionUser,
						e,
						fieldDefinitionList))
				.collect(Collectors.toList());

		BCcCustomerPaymentTermApprovalItemEO mainCustomerPaymentTermApprovalItemEO = null;
		if (aCustomerPaymentTermApprovalId != null) {
			mainCustomerPaymentTermApprovalItemEO = customerDAO.getCustomerPaymentTermApprovalMainItem(
					aCustomerPaymentTermApprovalId);
		}

		BCnPermissionLevel customerPaymentTermApprovalListExportPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermApprovalListExportPermissionLevel(
				sessionUser,
				aCustomerPaymentTermApprovalId);

		BCiCustomerPaymentTermApprovalBrowseViewOTO customerPaymentTermApprovalBrowseViewOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermApprovalBrowseViewOTO(
				new BCcgdCustomerPaymentTermApprovalBrowseViewOTO(),
				itemList,
				flatItemCount,
				mainCustomerPaymentTermApprovalItemEO,
				customerPaymentTermApprovalListExportPermissionLevel);
		return customerPaymentTermApprovalBrowseViewOTO;
	}

	private BCiCustomerPaymentTermApprovalItemOTO convertCustomerPaymentTermApprovalItemOTO(
			BCiSessionUser aSessionUser,
			BCiCustomerPaymentTermApprovalFlatItemOTO aCustomerPaymentTermApprovalFlatItemOTO,
			List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> aFieldDefinitionList) {

		Map<String, BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO> authorizationCommentCellMap = new HashMap<>();
		Map<String, BCiCustomerPaymentTermApprovalAuthorizationStateCellValueOTO> authorizationStateCellMap = new HashMap<>();
		Map<String, BCiCustomerPaymentTermApprovalAuthorizationDateCellValueOTO> authorizationChangedAtCellMap = new HashMap<>();
		Map<String, BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO> authorizationChangedByUserNameCellMap = new HashMap<>();

		Map<BCcDataId, BCiCustomerPaymentTermApprovalAuthorizationFlatItemOTO> authorizationMap = aCustomerPaymentTermApprovalFlatItemOTO.getAuthorizationMap();
		for (BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition fieldDefinition : aFieldDefinitionList) {
			BCiCustomerPaymentTermApprovalAuthorizationFlatItemOTO customerPaymentTermApprovalAuthorizationFlatItemOTO = authorizationMap.get(
					fieldDefinition.getPaymentTermApprovalAuthorizationGroupId());

			BCcDataId customerPaymentTermApprovalAuthorizationId;
			BCnPermissionLevel customerPaymentTermApprovalAuthorizationViewingPermissionLevel;
			BCnPermissionLevel customerPaymentTermApprovalAuthorizationModificationPermissionLevel;

			if (customerPaymentTermApprovalAuthorizationFlatItemOTO != null) {
				customerPaymentTermApprovalAuthorizationId = customerPaymentTermApprovalAuthorizationFlatItemOTO.getCustomerPaymentTermApprovalAuthorizationId();
				customerPaymentTermApprovalAuthorizationViewingPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermApprovalAuthorizationViewingPermissionLevel(
						aSessionUser,
						customerPaymentTermApprovalAuthorizationId);
				customerPaymentTermApprovalAuthorizationModificationPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermApprovalAuthorizationModificationPermissionLevel(
						aSessionUser,
						customerPaymentTermApprovalAuthorizationId);
			}
			else {
				customerPaymentTermApprovalAuthorizationId = null;
				customerPaymentTermApprovalAuthorizationViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
				customerPaymentTermApprovalAuthorizationModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
			}

			BCnCustomerPaymentTermApprovalAuthorizationFieldType fieldType = fieldDefinition.getFieldType();
			if (BCnCustomerPaymentTermApprovalAuthorizationFieldType.AUTHORIZATION_STATE.equals(fieldType)) {
				BCiCustomerPaymentTermApprovalAuthorizationStateCellValueOTO authorizationStateCellOTO;
				authorizationStateCellOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermApprovalAuthorizationStateCellValueOTO(
						new BCcgdCustomerPaymentTermApprovalAuthorizationStateCellValueOTO(),
						customerPaymentTermApprovalAuthorizationFlatItemOTO != null
								? customerPaymentTermApprovalAuthorizationFlatItemOTO.getState()
								: null,
						customerPaymentTermApprovalAuthorizationId,
						customerPaymentTermApprovalAuthorizationViewingPermissionLevel,
						customerPaymentTermApprovalAuthorizationModificationPermissionLevel);
				authorizationStateCellMap.put(fieldDefinition.getFieldIdent(), authorizationStateCellOTO);
			}
			else if (BCnCustomerPaymentTermApprovalAuthorizationFieldType.AUTHORIZATION_COMMENT.equals(fieldType)) {
				BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO authorizationCommentCellOTO;
				authorizationCommentCellOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermApprovalAuthorizationStringCellValueOTO(
						new BCcgdCustomerPaymentTermApprovalAuthorizationStringCellValueOTO(),
						customerPaymentTermApprovalAuthorizationFlatItemOTO != null
								? customerPaymentTermApprovalAuthorizationFlatItemOTO.getComment()
								: null,
						customerPaymentTermApprovalAuthorizationId,
						fieldType,
						customerPaymentTermApprovalAuthorizationViewingPermissionLevel,
						customerPaymentTermApprovalAuthorizationModificationPermissionLevel);
				authorizationCommentCellMap.put(fieldDefinition.getFieldIdent(), authorizationCommentCellOTO);
			}
			else if (BCnCustomerPaymentTermApprovalAuthorizationFieldType.AUTHORIZATION_CHANGED_AT.equals(fieldType)) {
				BCiCustomerPaymentTermApprovalAuthorizationDateCellValueOTO authorizationChangedAtCellOTO;
				authorizationChangedAtCellOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermApprovalAuthorizationDateCellValueOTO(
						new BCcgdCustomerPaymentTermApprovalAuthorizationDateCellValueOTO(),
						customerPaymentTermApprovalAuthorizationFlatItemOTO != null
								? customerPaymentTermApprovalAuthorizationFlatItemOTO.getChangedAt()
								: null,
						customerPaymentTermApprovalAuthorizationId,
						fieldType,
						customerPaymentTermApprovalAuthorizationViewingPermissionLevel,
						customerPaymentTermApprovalAuthorizationModificationPermissionLevel);
				authorizationChangedAtCellMap.put(fieldDefinition.getFieldIdent(), authorizationChangedAtCellOTO);

			}
			else if (BCnCustomerPaymentTermApprovalAuthorizationFieldType.AUTHORIZATION_CHANGED_BY_USER_NAME.equals(fieldType)) {
				BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO authorizationChangedByUserNameOTO;
				authorizationChangedByUserNameOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermApprovalAuthorizationStringCellValueOTO(
						new BCcgdCustomerPaymentTermApprovalAuthorizationStringCellValueOTO(),
						customerPaymentTermApprovalAuthorizationFlatItemOTO != null
								? customerPaymentTermApprovalAuthorizationFlatItemOTO.getChangedByUserName()
								: null,
						customerPaymentTermApprovalAuthorizationId,
						fieldType,
						customerPaymentTermApprovalAuthorizationViewingPermissionLevel,
						customerPaymentTermApprovalAuthorizationModificationPermissionLevel);
				authorizationChangedByUserNameCellMap.put(fieldDefinition.getFieldIdent(), authorizationChangedByUserNameOTO);
			}

		}

		/* HPTASK simon.kohout 21.04.2023 11:26 temp add the state to the flat item OTO */
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerDAO.getCustomerPaymentTermApprovalItem(
				aCustomerPaymentTermApprovalFlatItemOTO.getCustomerPaymentTermApprovalItemId(),
				LockMode.NONE);
		BCcCustomerPaymentTermEO customerPaymentTermEO = customerPaymentTermApprovalItemEO.getCustomerPaymentTerm();

		BCigdCustomerPaymentTermApprovalItemOTO customerPaymentTermApprovalItemOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermApprovalItemOTO(
				new BCcgdCustomerPaymentTermApprovalItemOTO(),
				aCustomerPaymentTermApprovalFlatItemOTO,
				BCnCustomerPaymentTermState.HOLD.equals(customerPaymentTermEO.getState()),
				authorizationCommentCellMap,
				authorizationStateCellMap,
				authorizationChangedAtCellMap,
				authorizationChangedByUserNameCellMap);

		return customerPaymentTermApprovalItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST, paramName = CUSTOMER_PAYMENT_TERM_APPROVAL_ID_PARAM_NAME)
	public BCiCustomerPaymentTermApprovalGridConfigurationOTO modifyCustomerPaymentTermApprovalGridConfiguration(
			BCcDataId aCustomerPaymentTermApprovalId,
			BCnCustomerPaymentTermApprovalGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> fieldDefinitionList = resolveCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionList(
				sessionUser,
				aCustomerPaymentTermApprovalId);

		Set<String> hiddenFieldNameSet = new HashSet<>();

		List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO> authorizationGroupFieldDefinitionList = new ArrayList<>();
		Map<BCcDataId, List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition>> fieldDefinitionMap = fieldDefinitionList.stream()
				.collect(Collectors.groupingBy(BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition::getPaymentTermApprovalAuthorizationGroupId,
						LinkedHashMap::new, Collectors.toList()));

		for (Map.Entry<BCcDataId, List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition>> entry : fieldDefinitionMap.entrySet()) {
			BCcPaymentTermApprovalAuthorizationGroupEO paymentTermApprovalAuthorizationGroupEO = systemDAO.getPaymentTermApprovalAuthorizationGroup(
					entry.getKey(),
					LockMode.NONE);

			List<BCiCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO> gridFieldDefinitionList = new ArrayList<>();
			for (BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition fieldDefinition : entry.getValue()) {
				BCiCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO gridFieldDefinitionOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO(
						new BCcgdCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO(),
						fieldDefinition);
				aGridConfiguration.getFields().add(customerPaymentTermTOHelper.fillGridConfigFieldOTO(
						new BCcgdGridConfigFieldOTO(),
						gridFieldDefinitionOTO));

				gridFieldDefinitionList.add(gridFieldDefinitionOTO);
				if (!fieldDefinition.isFieldVisible()) {
					hiddenFieldNameSet.add(fieldDefinition.getFieldIdent());
				}
			}
			authorizationGroupFieldDefinitionList.add(customerPaymentTermTOHelper.fillCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO(
					new BCcgdCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO(),
					paymentTermApprovalAuthorizationGroupEO,
					gridFieldDefinitionList));
		}

		BCiCustomerPaymentTermApprovalGridConfigurationOTO customerPaymentTermApprovalGridConfigurationOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermApprovalGridConfigurationOTO(
				new BCcgdCustomerPaymentTermApprovalGridConfigurationOTO(),
				aGridConfiguration,
				authorizationGroupFieldDefinitionList);

		appendHiddenMarketAndMandantGridFields(
				sessionUser,
				hiddenFieldNameSet,
				BCcgFacadeTOMetadata.CUSTOMER_PAYMENTTERM_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_OTO.MARKET_NAME,
				null);

		Set<String> excludedFieldNameSet = createCustomerPaymentTermApprovalGridExcludedFieldNameSet(
				sessionUser,
				aCustomerPaymentTermApprovalId);

		modifyGridConfiguration(customerPaymentTermApprovalGridConfigurationOTO, null, excludedFieldNameSet, hiddenFieldNameSet);
		return customerPaymentTermApprovalGridConfigurationOTO;
	}

	private Set<String> createCustomerPaymentTermApprovalGridExcludedFieldNameSet(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalId) {

		Set<String> excludedFieldNameSet = new HashSet<>();
		if (aCustomerPaymentTermApprovalId != null) {
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.CUSTOMER_PAYMENTTERM_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_OTO.MASTER_CUSTOMER_NATIONAL_IDENT);
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.CUSTOMER_PAYMENTTERM_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_OTO.MASTER_CUSTOMER_LEGAL_NAME);
		}

		return excludedFieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST, paramName = CUSTOMER_PAYMENT_TERM_APPROVAL_ID_PARAM_NAME)
	public String getCustomerPaymentTermApprovalBrowseExportAsyncProcess(
			BCcDataId aCustomerPaymentTermApprovalId,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerPaymentTermApprovalBrowseExport(
						sessionUser,
						aCustomerPaymentTermApprovalId,
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createCustomerPaymentTermApprovalBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> fieldDefinitionList = resolveCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionList(
				aSessionUser,
				aCustomerPaymentTermApprovalId);
		BCiGeneralMarketSecurityCondition customerPaymentTermApprovalSecurityCondition = customerSecurityResolver.resolveCustomerPaymentTermApprovalSecurityCondition(
				aSessionUser,
				false);

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {

					List<BCiCustomerPaymentTermApprovalFlatItemOTO> customerPaymentTermApprovalFlatItemList = customerDAO.getCustomerPaymentTermApprovalFlatItemList(
							customerPaymentTermApprovalSecurityCondition.getMarketCondition(),
							aCustomerPaymentTermApprovalId,
							fieldDefinitionList,
							filter);
					return customerPaymentTermApprovalFlatItemList.stream().map(e -> convertCustomerPaymentTermApprovalItemOTO(
							aSessionUser,
							e,
							fieldDefinitionList)).collect(Collectors.toList());

				}));

		return exportDocId;
	}

	private List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> resolveCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionList(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Stream<BCcPaymentTermApprovalAuthorizationGroupEO> paymentTermApprovalAuthorizationGroupStream;
		Predicate<BCcDataId> isVisibleResolver;
		if (aCustomerPaymentTermApprovalId != null) {
			BCcCustomerPaymentTermApprovalEO customerPaymentTermApprovalEO = customerDAO.getCustomerPaymentTermApproval(
					aCustomerPaymentTermApprovalId,
					LockMode.NONE);
			paymentTermApprovalAuthorizationGroupStream = customerPaymentTermApprovalEO.getPaymentTermApprovalTypeVersion().getPaymentTermApprovalTypeAuthorizationCollection().stream()
					.map(BCcPaymentTermApprovalTypeAuthorizationEO::getPaymentTermApprovalAuthorizationGroup);

			isVisibleResolver = aDataId -> true;
		}
		else {
			List<BCcPaymentTermApprovalAuthorizationGroupEO> paymentTermApprovalAuthorizationGroupList = systemDAO.getPaymentTermApprovalAuthorizationGroupList(
					null);
			paymentTermApprovalAuthorizationGroupStream = paymentTermApprovalAuthorizationGroupList.stream();

			BCcPaymentTermApprovalTypeEO paymentTermApprovalTypeEO = systemDAO.findPaymentTermApprovalType(aSessionUser.getCurrentMarketId());
			if (paymentTermApprovalTypeEO != null) {
				Map<BCcDataId, Integer> sortOrderMap = paymentTermApprovalTypeEO.getCurrentPaymentTermApprovalTypeVersion().getPaymentTermApprovalTypeAuthorizationCollection().stream().collect(
						Collectors.toMap(
								e -> e.getPaymentTermApprovalAuthorizationGroup().getPaymentTermApprovalAuthorizationGroupId(),
								BCcPaymentTermApprovalTypeAuthorizationEO::getSortOrder));
				paymentTermApprovalAuthorizationGroupStream = paymentTermApprovalAuthorizationGroupStream
						.sorted(Comparator.comparing(e -> sortOrderMap.getOrDefault(
								e.getPaymentTermApprovalAuthorizationGroupId(),
								Integer.MAX_VALUE)));

				isVisibleResolver = sortOrderMap::containsKey;
			}
			else {
				isVisibleResolver = aDataId -> true;
			}
		}

		AtomicInteger counter = new AtomicInteger(0);
		List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> fieldDefinitionList = paymentTermApprovalAuthorizationGroupStream.flatMap(
						e -> Stream.of(BCnCustomerPaymentTermApprovalAuthorizationFieldType.values()).map(
								aFieldType -> new BCcCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition(
										"authorization_" + counter.getAndIncrement(),
										e.getPaymentTermApprovalAuthorizationGroupId(),
										aFieldType,
										isVisibleResolver.test(e.getPaymentTermApprovalAuthorizationGroupId())
												&& (BCnCustomerPaymentTermApprovalAuthorizationFieldType.AUTHORIZATION_STATE.equals(aFieldType)
												|| BCnCustomerPaymentTermApprovalAuthorizationFieldType.AUTHORIZATION_COMMENT.equals(aFieldType)))))
				.collect(Collectors.toList());

		return fieldDefinitionList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION, paramName = "aCustomerPaymentTermApprovalAuthorizationId")
	public BCiCustomerPaymentTermApprovalAuthorizationDetailOTO getCustomerPaymentTermApprovalDetail(BCcDataId aCustomerPaymentTermApprovalAuthorizationId) {
		/* HPTASK simon.kohout 23.04.2023 23:50 unit test */
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerPaymentTermApprovalAuthorizationEO customerPaymentTermApprovalAuthorizationEO = customerDAO.getCustomerPaymentTermApprovalAuthorization(
				aCustomerPaymentTermApprovalAuthorizationId,
				LockMode.NONE);

		BCiCustomerPaymentTermApprovalAuthorizationDetailOTO customerPaymentTermApprovalAuthorizationDetailOTO = customerPaymentTermTOHelper.fillCustomerPaymentTermApprovalAuthorizationDetailOTO(
				new BCcgdCustomerPaymentTermApprovalAuthorizationDetailOTO(),
				customerPaymentTermApprovalAuthorizationEO);
		return customerPaymentTermApprovalAuthorizationDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION, paramName = "aCustomerPaymentTermApprovalAuthorizationDetailITO.customerPaymentTermApprovalAuthorizationId")
	@EntityLock(entityClass = BCcCustomerPaymentTermApprovalAuthorizationEO.class, idParamName = "aCustomerPaymentTermApprovalAuthorizationDetailITO.customerPaymentTermApprovalAuthorizationId")
	public void modifyCustomerPaymentTermApprovalAuthorization(BCiCustomerPaymentTermApprovalAuthorizationITO aCustomerPaymentTermApprovalAuthorizationDetailITO) {
		/* HPTASK simon.kohout 23.04.2023 23:50 unit test */

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPaymentTermApprovalAuthorizationEO customerPaymentTermApprovalAuthorizationEO = customerDAO.getCustomerPaymentTermApprovalAuthorization(
				aCustomerPaymentTermApprovalAuthorizationDetailITO.getCustomerPaymentTermApprovalAuthorizationId(),
				LockMode.PESSIMISTIC_WRITE);
		BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO customerPaymentTermApprovalAuthorizationRankingGroupEO = customerPaymentTermApprovalAuthorizationEO.getCustomerPaymentTermApprovalAuthorizationRankingGroup();
		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerPaymentTermApprovalAuthorizationRankingGroupEO.getCustomerPaymentTermApprovalItem();

		BCnCustomerPaymentTermApprovalAuthorizationState authorizationState = aCustomerPaymentTermApprovalAuthorizationDetailITO.isApproved()
				? BCnCustomerPaymentTermApprovalAuthorizationState.ACCEPTED
				: BCnCustomerPaymentTermApprovalAuthorizationState.REFUSED;

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		customerPaymentTermApprovalAuthorizationEO.setAuthorizationState(authorizationState);
		customerPaymentTermApprovalAuthorizationEO.setChangedAt(modificationContext.getModificationDate());
		customerPaymentTermApprovalAuthorizationEO.setChangedBy(modificationContext.getModificationUser());
		customerPaymentTermApprovalAuthorizationEO.setComment(aCustomerPaymentTermApprovalAuthorizationDetailITO.getComment());

		customerCoreService.updateCustomerPaymentTermApprovalAuthorizations(
				sessionUser,
				customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalItemId());
	}

	/* Support methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, Integer>> getAvailablePaymentTermLeadTimeList(BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		List<BCcPaymentTermLeadTimeEO> paymentTermLeadTimeList = systemDAO.getPaymentTermLeadTimeList(
				true,
				customerEO.getMarketId(),
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, Integer>> list = paymentTermLeadTimeList.stream()
				.sorted(Comparator.comparing(BCcPaymentTermLeadTimeEO::getLeadTimeInDays))
				.map(e -> customerPaymentTermTOHelper.fillPaymentTermLeadTimeKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());
		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePaymentTermLeadTimeTypeList(BCcDataId aCustomerId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		List<BCcPaymentTermLeadTimeTypeEO> paymentTermLeadTimeTypeList = systemDAO.getPaymentTermLeadTimeTypeList(
				null, true,
				false,
				customerEO.getMarketId(),
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> list = paymentTermLeadTimeTypeList.stream()
				.sorted(Comparator.comparing(BCcPaymentTermLeadTimeTypeEO::getPaymentTermLeadTimeTypeName))
				.map(e -> customerPaymentTermTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getPaymentTermLeadTimeTypeId(),
						BCsLocalizator.getText(e.getDatabaseResourceKey())))
				.collect(Collectors.toList());
		return list;
	}

	private static final class BCcCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition implements
			BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition {

		private final String fieldIdent;
		private final BCcDataId paymentTermApprovalAuthorizationGroupId;
		private final BCnCustomerPaymentTermApprovalAuthorizationFieldType fieldType;
		private final boolean isFieldVisible;

		private BCcCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition(
				String aFieldIdent,
				BCcDataId aPaymentTermApprovalAuthorizationGroupId,
				BCnCustomerPaymentTermApprovalAuthorizationFieldType aFieldType,
				boolean aIsFieldVisible) {
			fieldIdent = aFieldIdent;
			paymentTermApprovalAuthorizationGroupId = aPaymentTermApprovalAuthorizationGroupId;
			fieldType = aFieldType;
			isFieldVisible = aIsFieldVisible;
		}

		@Override
		public String getFieldIdent() {
			return fieldIdent;
		}

		@Override
		public BCcDataId getPaymentTermApprovalAuthorizationGroupId() {
			return paymentTermApprovalAuthorizationGroupId;
		}

		@Override
		public BCnCustomerPaymentTermApprovalAuthorizationFieldType getFieldType() {
			return fieldType;
		}

		/**
		 * @return is field visible
		 */
		@Override
		public boolean isFieldVisible() {
			return isFieldVisible;
		}
	}
}