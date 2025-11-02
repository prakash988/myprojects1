package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdGroupedKeyValueOTO;
import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdGroupedKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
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
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSelectionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSelectionMemberGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSelectionMemberItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSelectionSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdCustomerSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdCustomerSelectionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdCustomerSelectionFilterStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdCustomerSelectionMemberBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiChangedCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerInterestModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionMemberBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiNewCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCnCustomerSelectionType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCnDealerSelectionType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerSelectionDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionMemberEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionFacade}
 * </p>
 * <p>
 * Description: The customer selection facade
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
 * @date 14. 8. 2014 9:19:52
 */
@Service
public class BCcCustomerSelectionFacade extends BCcCommonFacade implements BCiCustomerSelectionFacade {

	private static final String CUSTOMER_SELECTION_ID_PARAM_NAME = "aCustomerSelectionId";
	private static final String CUSTOMER_SELECTION_MEMBER_ID_PARAM_NAME = "aCustomerSelectionMemberId";

	@Autowired
	private BCcCustomerSelectionTOHelper customerSelectionTOHelper;

	@Autowired
	private BCiCustomerSelectionSecurityResolver customerSelectionSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	/* Customer selection */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.VIEW_CUSTOMER_SELECTION_LIST)
	public BCiCustomerSelectionBrowseViewOTO getCustomerSelectionBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		List<BCiCustomerSelectionItemOTO> customerSelectionItemList = customerSelectionDAO.getCustomerSelectionItemList(
				sessionUser.getCurrentMandantId(),
				aDataFilter);
		Long customerSelectionItemCount = customerSelectionDAO.getCustomerSelectionItemCount(sessionUser.getCurrentMandantId(), aDataFilter);

		BCnPermissionLevel customerSelectionCreationPermissionLevel = customerSelectionSecurityResolver.resolveCustomerSelectionCreationPermissionLevel(
				sessionUser);

		BCnPermissionLevel customerSelectionListExportPermissionLevel = customerSelectionSecurityResolver.resolveCustomerSelectionListExportPermissionLevel(
				sessionUser);

		BCiCustomerSelectionBrowseViewOTO customerSelectionBrowseViewOTO = customerSelectionTOHelper.fillCustomerSelectionBrowseViewOTO(
				new BCcgdCustomerSelectionBrowseViewOTO(),
				customerSelectionItemList,
				customerSelectionItemCount,
				customerSelectionCreationPermissionLevel,
				customerSelectionListExportPermissionLevel);

		return customerSelectionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.VIEW_CUSTOMER_SELECTION_LIST)
	public BCiGridConfigurationOTO modifyCustomerSelectionGridConfiguration(
			BCnCustomerSelectionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.EXPORT_CUSTOMER_SELECTION_LIST)
	public String getCustomerSelectionBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerSelectionBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.EXPORT_CUSTOMER_SELECTION_LIST)
	public BCcDataId getCustomerSelectionBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCustomerSelectionBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerSelectionBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiSessionUser sessionUser = getSessionUser();
		final BCiCustomerSelectionDAO customerSelectionDAO = getDaoManager().getCustomerSelectionDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) aFilter1 -> customerSelectionDAO.getCustomerSelectionItemList(
						sessionUser.getCurrentMandantId(),
						aFilter1));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.VIEW_CUSTOMER_SELECTION, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public BCiCustomerSelectionDetailOTO getCustomerSelectionDetail(BCcDataId aCustomerSelectionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(aCustomerSelectionId, LockMode.NONE);

		Integer customerCount = customerSelectionDAO.countCustomerSelectionMembers(aCustomerSelectionId, null);
		Integer customerPersonCount = customerSelectionDAO.countCustomerSelectionMembers(aCustomerSelectionId, true);

		BCnPermissionLevel customerSelectionModificationPermissionLevel = customerSelectionSecurityResolver.resolveCustomerSelectionModificationPermissionLevel(
				sessionUser,
				aCustomerSelectionId);
		BCnPermissionLevel customerSelectionDeletionPermissionLevel = customerSelectionSecurityResolver.resolveCustomerSelectionDeletionPermissionLevel(
				sessionUser,
				aCustomerSelectionId);

		BCiCustomerSelectionDetailOTO customerSelectionDetailOTO = customerSelectionTOHelper.fillCustomerSelectionDetailOTO(
				new BCcgdCustomerSelectionDetailOTO(),
				customerSelectionEO,
				systemDAO.getCreateEntityUser(customerSelectionEO),
				systemDAO.getChangeEntityUser(customerSelectionEO),
				customerCount,
				customerPersonCount,
				customerSelectionModificationPermissionLevel,
				customerSelectionDeletionPermissionLevel);
		return customerSelectionDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.CREATE_CUSTOMER_SELECTION)
	public BCcDataId createCustomerSelection(BCiNewCustomerSelectionITO aNewCustomerSelectionITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(sessionUser.getCurrentMandantId());

		BCcCustomerSelectionEO newCustomerSelectionEO = new BCcCustomerSelectionEO();
		newCustomerSelectionEO.setMandant(mandantEO);

		updateCustomerSelection(newCustomerSelectionEO, aNewCustomerSelectionITO);

		newCustomerSelectionEO = customerSelectionDAO.insertCustomerSelection(newCustomerSelectionEO);
		return newCustomerSelectionEO.getCustomerSelectionId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.MODIFY_CUSTOMER_SELECTION, paramName = "aChangedCustomerSelectionITO.customerSelectionId")
	public void modifyCustomerSelection(BCiChangedCustomerSelectionITO aChangedCustomerSelectionITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(
				aChangedCustomerSelectionITO.getCustomerSelectionId(),
				LockMode.PESSIMISTIC_WRITE);

		updateCustomerSelection(customerSelectionEO, aChangedCustomerSelectionITO);

		customerSelectionEO.setChangeTimestamp(aChangedCustomerSelectionITO.getChangeTimestamp());
	}

	/**
	 * Updates customer selection
	 *
	 * @param aCustomerSelectionEO Customer selection EO
	 * @param aCustomerSelectionITO Input data
	 */
	private void updateCustomerSelection(BCcCustomerSelectionEO aCustomerSelectionEO, BCiCustomerSelectionITO aCustomerSelectionITO) {

		validateCustomerSelectionName(
				aCustomerSelectionEO.getMandantId(),
				aCustomerSelectionEO,
				aCustomerSelectionITO.getCustomerSelectionName());

		aCustomerSelectionEO.setCustomerSelectionName(aCustomerSelectionITO.getCustomerSelectionName());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.DELETE_CUSTOMER_SELECTION, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public void deleteCustomerSelection(BCcDataId aCustomerSelectionId) {

		BCiCustomerSelectionDAO customerSelectionDAO = getDaoManager().getCustomerSelectionDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(
				aCustomerSelectionId,
				LockMode.PESSIMISTIC_WRITE);

		customerSelectionDAO.deleteCustomerSelection(customerSelectionEO);
	}

	/**
	 * Validate customer selection name
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerSelectionEO Customer selection EO
	 * @param aCustomerSelectionName Tested customer selection name
	 */
	private void validateCustomerSelectionName(
			BCcDataId aMandantId,
			BCcCustomerSelectionEO aCustomerSelectionEO,
			String aCustomerSelectionName) {

		if (aMandantId == null) {
			throw new IllegalArgumentException("The mandant has to be specified");
		}

		if (aCustomerSelectionName == null) {
			throw new IllegalArgumentException("The customer selection name has to be specified");
		}

		BCiCustomerSelectionDAO customerSelectionDAO = getDaoManager().getCustomerSelectionDAO();

		BCcCustomerSelectionEO foundCustomerSelectionEO = customerSelectionDAO.findCustomerSelection(aMandantId, aCustomerSelectionName);
		if (foundCustomerSelectionEO == null) {
			return;
		}

		if (BCsObjectUtils.objectsEqual(aCustomerSelectionEO, foundCustomerSelectionEO)) {
			return;
		}

		String message = BCsLocalizator.getText(
				BCrgPSAFSBundle.CUSTOMERSELECTION_FACADE_CUSTOMERSELECTIONNAMEALREADYEXIST,
				aCustomerSelectionName);
		throw new BCxLocalizableException(message, null);
	}

	/* Customer selection member */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.VIEW_CUSTOMER_SELECTION_MEMBER_LIST, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public BCiCustomerSelectionMemberBrowseViewOTO getCustomerSelectionMemberBrowseView(
			BCcDataId aCustomerSelectionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		List<BCiCustomerSelectionMemberItemOTO> customerSelectionMemberItemList = customerSelectionDAO.getCustomerSelectionMemberItemList(
				aCustomerSelectionId,
				aDataFilter);
		Long customerSelectionMemberItemCount = customerSelectionDAO.getCustomerSelectionMemberItemCount(aCustomerSelectionId, aDataFilter);

		BCnPermissionLevel customerSelectionMemberAddingPermissionLevel = customerSelectionSecurityResolver.resolveCustomerSelectionMemberAddingPermissionLevel(
				sessionUser,
				aCustomerSelectionId);
		BCnPermissionLevel customerSelectionMembersAddingPermissionLevel = customerSelectionSecurityResolver.resolveCustomerSelectionMembersAddingPermissionLevel(
				sessionUser,
				aCustomerSelectionId);
		BCnPermissionLevel customerSelectionMemberRemovingPermissionLevel = customerSelectionSecurityResolver.resolveCustomerSelectionMemberRemovingPermissionLevel(
				sessionUser,
				aCustomerSelectionId,
				null);
		BCnPermissionLevel customerSelectionMembersRemovingPermissionLevel = customerSelectionSecurityResolver.resolveCustomerSelectionMembersRemovingPermissionLevel(
				sessionUser,
				aCustomerSelectionId);
		BCnPermissionLevel allCustomerSelectionMembersRemovingPermissionLevel = customerSelectionSecurityResolver.resolveAllCustomerSelectionMembersRemovingPermissionLevel(
				sessionUser,
				aCustomerSelectionId);

		BCnPermissionLevel customerSelectionMemberListExportPermissionLevel = customerSelectionSecurityResolver.resolveCustomerSelectionMemberListExportPermissionLevel(
				sessionUser,
				aCustomerSelectionId);

		BCiCustomerSelectionMemberBrowseViewOTO customerSelectionMemberBrowseViewOTO = customerSelectionTOHelper.fillCustomerSelectionMemberBrowseViewOTO(
				new BCcgdCustomerSelectionMemberBrowseViewOTO(),
				customerSelectionMemberItemList,
				customerSelectionMemberItemCount,
				customerSelectionMemberAddingPermissionLevel,
				customerSelectionMembersAddingPermissionLevel,
				customerSelectionMemberRemovingPermissionLevel,
				customerSelectionMembersRemovingPermissionLevel,
				allCustomerSelectionMembersRemovingPermissionLevel,
				customerSelectionMemberListExportPermissionLevel);

		return customerSelectionMemberBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.VIEW_CUSTOMER_SELECTION_MEMBER_LIST, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyCustomerSelectionMemberGridConfiguration(
			BCcDataId aCustomerSelectionId,
			BCnCustomerSelectionMemberGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.EXPORT_CUSTOMER_SELECTION_MEMBER_LIST, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public String getCustomerSelectionMemberBrowseExportAsyncProcess(
			final BCcDataId aCustomerSelectionId,
			final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerSelectionMemberBrowseExport(
				aCustomerSelectionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.EXPORT_CUSTOMER_SELECTION_MEMBER_LIST, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public BCcDataId getCustomerSelectionMemberBrowseExport(BCcDataId aCustomerSelectionId, BCiExportDataFilterITO<?> aFilter) {
		return createCustomerSelectionMemberBrowseExport(aCustomerSelectionId, aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerSelectionMemberBrowseExport(
			final BCcDataId aCustomerSelectionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		final BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(
				aCustomerSelectionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) aFilter1 -> customerSelectionDAO.getCustomerSelectionMemberItemList(aCustomerSelectionId, aFilter1));

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		customerSelectionEO.setExportedBy(userEO);
		customerSelectionEO.setExportedAt(BCsDateTimeUtils.createCurrentDate());

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findCustomerPersons(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> customerPersonList = customerTOResolver.findCustomerPersons(
				sessionUser,
				sessionUser.getCurrentMandant(),
				aSearchPattern,
				false);
		return customerPersonList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.ADD_CUSTOMER_SELECTION_MEMBER, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public void addCustomerSelectionMember(BCcDataId aCustomerSelectionId, BCcDataId aCustomerPersonId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(
				aCustomerSelectionId,
				LockMode.PESSIMISTIC_WRITE);

		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(aCustomerPersonId, LockMode.NONE);
		BCcCustomerEO customerEO = customerPersonEO.getCustomer();

		validateCustomerSelectionMember(customerSelectionEO, customerEO, customerPersonEO, true);

		/* New customer selection member */
		BCcCustomerSelectionMemberEO customerSelectionMemberEO = new BCcCustomerSelectionMemberEO();
		customerSelectionMemberEO.setCustomerSelection(customerSelectionEO);
		customerSelectionMemberEO.setCustomer(customerEO);
		customerSelectionMemberEO.setCustomerPerson(customerPersonEO);
		customerSelectionMemberEO.setPreferredCustomerPersonAddress(true);
		customerSelectionMemberEO.setPreferredCustomerPersonInterest(true);

		customerSelectionDAO.insertCustomerSelectionMember(customerSelectionMemberEO);

		customerSelectionEO.setForceDirty(true);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.ADD_CUSTOMER_SELECTION_MEMBERS, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public void addCustomerSelectionMembers(BCcDataId aCustomerSelectionId, BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerSelectionDAO customerSelectionDAO = getDaoManager().getCustomerSelectionDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(
				aCustomerSelectionId,
				LockMode.PESSIMISTIC_WRITE);

		applyCustomerSelectionMemberFilter(sessionUser, customerSelectionEO, aCustomerSelectionFilterITO, true);

		customerSelectionEO.setForceDirty(true);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.REMOVE_CUSTOMER_SELECTION_MEMBER, paramName = CUSTOMER_SELECTION_MEMBER_ID_PARAM_NAME)
	public void removeCustomerSelectionMember(BCcDataId aCustomerSelectionMemberId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		BCcCustomerSelectionMemberEO customerSelectionMemberEO = customerSelectionDAO.getCustomerSelectionMember(
				aCustomerSelectionMemberId,
				LockMode.PESSIMISTIC_WRITE);
		BCcCustomerSelectionEO customerSelectionEO = customerSelectionMemberEO.getCustomerSelection();

		customerSelectionDAO.deleteCustomerSelectionMember(customerSelectionMemberEO);

		customerSelectionEO.setForceDirty(true);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.REMOVE_CUSTOMER_SELECTION_MEMBERS, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public void removeCustomerSelectionMembers(
			BCcDataId aCustomerSelectionId,
			BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerSelectionDAO customerSelectionDAO = getDaoManager().getCustomerSelectionDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(
				aCustomerSelectionId,
				LockMode.PESSIMISTIC_WRITE);

		applyCustomerSelectionMemberFilter(sessionUser, customerSelectionEO, aCustomerSelectionFilterITO, false);

		customerSelectionEO.setForceDirty(true);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.REMOVE_ALL_CUSTOMER_SELECTION_MEMBERS, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public void removeAllCustomerSelectionMembers(BCcDataId aCustomerSelectionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(
				aCustomerSelectionId,
				LockMode.PESSIMISTIC_WRITE);

		List<BCcCustomerSelectionMemberEO> customerSelectionMemberList = customerSelectionDAO.getCustomerSelectionMemberList(
				aCustomerSelectionId);
		for (BCcCustomerSelectionMemberEO customerSelectionMemberEO : customerSelectionMemberList) {
			customerSelectionDAO.deleteCustomerSelectionMember(customerSelectionMemberEO);
		}

		customerSelectionEO.setForceDirty(true);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.ADD_CUSTOMER_SELECTION_MEMBERS, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public BCiCustomerSelectionFilterStatisticOTO testAddingCustomerSelectionMembers(
			BCcDataId aCustomerSelectionId,
			BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerSelectionDAO customerSelectionDAO = getDaoManager().getCustomerSelectionDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(aCustomerSelectionId, LockMode.NONE);

		BCiCustomerSelectionFilterStatisticOTO customerSelectionFilterStatisticOTO = testCustomerSelectionMemberFilter(
				sessionUser,
				customerSelectionEO,
				aCustomerSelectionFilterITO,
				true);
		return customerSelectionFilterStatisticOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.REMOVE_CUSTOMER_SELECTION_MEMBERS, paramName = CUSTOMER_SELECTION_ID_PARAM_NAME)
	public BCiCustomerSelectionFilterStatisticOTO testRemovingCustomerSelectionMembers(
			BCcDataId aCustomerSelectionId,
			BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerSelectionDAO customerSelectionDAO = getDaoManager().getCustomerSelectionDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(aCustomerSelectionId, LockMode.NONE);

		BCiCustomerSelectionFilterStatisticOTO customerSelectionFilterStatisticOTO = testCustomerSelectionMemberFilter(
				sessionUser,
				customerSelectionEO,
				aCustomerSelectionFilterITO,
				false);
		return customerSelectionFilterStatisticOTO;
	}

	/**
	 * Applies the customer selection filter
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionEO The customer selection EO
	 * @param aCustomerSelectionFilterITO The customer selection filter
	 * @param aAddMembers Indicates whether the members are added or removed
	 */
	private void applyCustomerSelectionMemberFilter(
			BCiSessionUser aSessionUser,
			BCcCustomerSelectionEO aCustomerSelectionEO,
			BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO,
			boolean aAddMembers) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		List<? extends BCcCommonEO> customerOrCustomerPersonList = resolveCustomerOrCustomerPersonList(
				aSessionUser,
				aCustomerSelectionFilterITO);

		BCnCustomerSelectionType customerSelectionType = aCustomerSelectionFilterITO.getCustomerSelectionType();

		for (BCcCommonEO customerOrCustomerPersonEO : customerOrCustomerPersonList) {
			BCcCustomerEO customerEO;
			BCcCustomerPersonEO customerPersonEO;
			if (BCnCustomerSelectionType.CUSTOMER.equals(customerSelectionType)) {
				customerEO = (BCcCustomerEO) customerOrCustomerPersonEO;
				customerPersonEO = null;
			}
			else {
				customerPersonEO = (BCcCustomerPersonEO) customerOrCustomerPersonEO;
				customerEO = customerPersonEO.getCustomer();
			}

			BCcCustomerSelectionMemberEO customerSelectionMemberEO = customerSelectionDAO.findCustomerSelectionMember(
					aCustomerSelectionEO.getCustomerSelectionId(),
					customerEO.getCustomerId(),
					customerPersonEO == null ? null : customerPersonEO.getCustomerPersonId(),
					customerSelectionType.isPreferredCustomerPersonInterest());
			if (aAddMembers) {
				if (customerSelectionMemberEO == null) {

					BCcCustomerSelectionMemberEO newCustomerSelectionMemberEO = new BCcCustomerSelectionMemberEO();
					newCustomerSelectionMemberEO.setCustomerSelection(aCustomerSelectionEO);
					newCustomerSelectionMemberEO.setCustomer(customerEO);
					newCustomerSelectionMemberEO.setCustomerPerson(customerPersonEO);
					newCustomerSelectionMemberEO.setPreferredCustomerPersonAddress(customerSelectionType.isPreferredCustomerPersonAddress());
					newCustomerSelectionMemberEO.setPreferredCustomerPersonInterest(customerSelectionType.isPreferredCustomerPersonInterest());

					customerSelectionDAO.insertCustomerSelectionMember(newCustomerSelectionMemberEO);
				}
			}
			else {
				if (customerSelectionMemberEO != null) {
					customerSelectionDAO.deleteCustomerSelectionMember(customerSelectionMemberEO);
				}
			}
		}
	}

	private BCiCustomerSelectionFilterStatisticOTO testCustomerSelectionMemberFilter(
			BCiSessionUser aSessionUser,
			BCcCustomerSelectionEO aCustomerSelectionEO,
			BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO,
			boolean aAddMembers) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		Integer totalCount = resolveCustomerOrCustomerPersonCount(aSessionUser, aCustomerSelectionFilterITO);

		BCnCustomerSelectionType customerSelectionType = aCustomerSelectionFilterITO.getCustomerSelectionType();

		Set<BCcCommonEO> selectedCustomerOrCustomerPersonSet = new HashSet<>();

		List<BCcCustomerSelectionMemberEO> customerSelectionMemberList = customerSelectionDAO.getCustomerSelectionMemberList(
				aCustomerSelectionEO.getCustomerSelectionId());
		for (BCcCustomerSelectionMemberEO customerSelectionMemberEO : customerSelectionMemberList) {
			BCcCustomerEO customerEO = customerSelectionMemberEO.getCustomer();
			BCcCustomerPersonEO customerPersonEO = customerSelectionMemberEO.getCustomerPerson();

			if (BCnCustomerSelectionType.CUSTOMER.equals(customerSelectionType)) {
				if (customerPersonEO == null) {
					selectedCustomerOrCustomerPersonSet.add(customerEO);
				}
			}
			else if (BCnCustomerSelectionType.CUSTOMER_WITH_MAIN_CUSTOMER_PERSON.equals(customerSelectionType)) {
				if ((customerPersonEO != null) && (customerPersonEO.isMain() && (!customerSelectionMemberEO.isPreferredCustomerPersonInterest()))) {
					selectedCustomerOrCustomerPersonSet.add(customerPersonEO);
				}
			}
			else if (BCnCustomerSelectionType.CUSTOMER_WITH_ALL_CUSTOMER_PERSONS.equals(customerSelectionType)) {
				if ((customerPersonEO != null) && (!customerSelectionMemberEO.isPreferredCustomerPersonInterest())) {
					selectedCustomerOrCustomerPersonSet.add(customerPersonEO);
				}
			}
			else if (BCnCustomerSelectionType.CUSTOMER_PERSON.equals(customerSelectionType)) {
				if ((customerPersonEO != null) && (customerSelectionMemberEO.isPreferredCustomerPersonInterest())) {
					selectedCustomerOrCustomerPersonSet.add(customerPersonEO);
				}
			}
			else {
				throw new IllegalArgumentException("Unknown customer selection type [" + customerSelectionType + "]!");
			}
		}

		Integer alreadySelectedCount = selectedCustomerOrCustomerPersonSet.size();

		List<? extends BCcCommonEO> filteredCustomerOrCustomerPersonList = resolveCustomerOrCustomerPersonList(
				aSessionUser,
				aCustomerSelectionFilterITO);

		Integer filteredCount = filteredCustomerOrCustomerPersonList.size();

		if (aAddMembers) {
			selectedCustomerOrCustomerPersonSet.addAll(filteredCustomerOrCustomerPersonList);
		}
		else {
			selectedCustomerOrCustomerPersonSet.removeAll(filteredCustomerOrCustomerPersonList);
		}

		Integer newSelectedCount = selectedCustomerOrCustomerPersonSet.size();

		BCiCustomerSelectionFilterStatisticOTO customerSelectionFilterStatisticOTO = customerSelectionTOHelper.fillCustomerSelectionFilterStatisticOTO(
				new BCcgdCustomerSelectionFilterStatisticOTO(),
				totalCount,
				alreadySelectedCount,
				filteredCount,
				newSelectedCount);

		return customerSelectionFilterStatisticOTO;
	}

	/**
	 * Resolves the list of customers or customer persons according to the filter criteria
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionFilterITO the customer selection filter
	 * @return the list of customers or customer persons
	 */
	private List<? extends BCcCommonEO> resolveCustomerOrCustomerPersonList(
			BCiSessionUser aSessionUser,
			BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO) {

		BCnCustomerSelectionType customerSelectionType = aCustomerSelectionFilterITO.getCustomerSelectionType();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(aSessionUser, false);

		BCcDataId[] dealerIds;
		BCnDealerSelectionType dealerSelectionType = aCustomerSelectionFilterITO.getDealerSelectionType();
		if (dealerSelectionType != null) {
			List<BCcDataId> dealerIdList;
			if (BCnDealerSelectionType.MANDANT_DEALERS.equals(dealerSelectionType)) {
				dealerIdList = dealerDAO.resolveDealerIdList(aSessionUser.getCurrentDealerId(), null, null, null, true, null, null, null, null);
			}
			else if (BCnDealerSelectionType.ALL_DEALERS.equals(dealerSelectionType)) {
				dealerIdList = null;
			}
			else if (BCnDealerSelectionType.SELECTED_DEALERS.equals(dealerSelectionType)) {
				List<BCcDataId> dealerList = aCustomerSelectionFilterITO.getDealerList();
				if ((dealerList == null) || (dealerList.isEmpty())) {
					throw new IllegalArgumentException("The dealer selection type is [" + dealerSelectionType + "] but the dealer list is empty!");
				}

				dealerIdList = dealerList;
			}
			else {
				throw new IllegalArgumentException("Unknown dealer selection type [" + dealerSelectionType + "]!");
			}
			dealerIds = dealerIdList == null ? null : dealerIdList.toArray(new BCcDataId[0]);
		}
		else {
			dealerIds = null;
		}
		if (customerSecurityCondition.getDealerIds() != null) {
			if (dealerIds == null) {
				dealerIds = customerSecurityCondition.getDealerIds();
			}
			else {
				List<BCcDataId> dealerIdList = new ArrayList<>(Arrays.asList(customerSecurityCondition.getDealerIds()));
				dealerIdList.retainAll(Arrays.asList(dealerIds));
				dealerIds = dealerIdList.toArray(new BCcDataId[0]);
			}
		}

		BCnCustomerType[] customerTypes;
		if (aCustomerSelectionFilterITO.getCustomerTypeList() != null) {
			customerTypes = aCustomerSelectionFilterITO.getCustomerTypeList().toArray(
					new BCnCustomerType[0]);
		}
		else {
			customerTypes = null;
		}

		BCcDataId[] customerInterestIds;
		if (aCustomerSelectionFilterITO.getCustomerInterestList() != null) {
			customerInterestIds = aCustomerSelectionFilterITO.getCustomerInterestList().toArray(
					new BCcDataId[0]);
		}
		else {
			customerInterestIds = null;
		}

		BCcDataId[] customerBranchIds;
		if (aCustomerSelectionFilterITO.getCustomerBranchList() != null) {
			customerBranchIds = aCustomerSelectionFilterITO.getCustomerBranchList().toArray(
					new BCcDataId[0]);
		}
		else {
			customerBranchIds = null;
		}

		BCcDataId[] responsibleSalesAreaUserIds;
		if (aCustomerSelectionFilterITO.getResponsibleSalesAreaUserList() != null) {
			responsibleSalesAreaUserIds = aCustomerSelectionFilterITO.getResponsibleSalesAreaUserList().toArray(
					new BCcDataId[0]);
		}
		else {
			responsibleSalesAreaUserIds = null;
		}

		BCcDataId[] customerPersonResponsibleUserIds;
		if (aCustomerSelectionFilterITO.getCustomerPersonResponsibleUserList() != null) {
			customerPersonResponsibleUserIds = aCustomerSelectionFilterITO.getCustomerPersonResponsibleUserList().toArray(
					new BCcDataId[0]);
		}
		else {
			customerPersonResponsibleUserIds = null;
		}

		String[] zipCodes;
		if (aCustomerSelectionFilterITO.getZipList() != null) {
			zipCodes = aCustomerSelectionFilterITO.getZipList().toArray(new String[0]);
		}
		else {
			zipCodes = null;
		}

		if (BCnCustomerSelectionType.CUSTOMER.equals(customerSelectionType)) {
			List<BCcCustomerEO> customerList = customerDAO.resolveCustomerList(
					aSessionUser.getCurrentMandantId(),
					dealerIds,
					customerSecurityCondition.getIsDealerBroker(),
					customerSecurityCondition.getExcludedCustomerIds(),
					null,
					customerSecurityCondition.getCustomerDealerConditions(),
					customerTypes,
					null,
					responsibleSalesAreaUserIds,
					null,
					null,
					customerBranchIds,
					customerInterestIds,
					null,
					zipCodes,
					null);
			return customerList;
		}
		else if (BCnCustomerSelectionType.CUSTOMER_WITH_MAIN_CUSTOMER_PERSON.equals(customerSelectionType)
				|| BCnCustomerSelectionType.CUSTOMER_WITH_ALL_CUSTOMER_PERSONS.equals(customerSelectionType)
				|| BCnCustomerSelectionType.CUSTOMER_PERSON.equals(customerSelectionType)) {

			Boolean isMainCustomerPerson = BCnCustomerSelectionType.CUSTOMER_WITH_MAIN_CUSTOMER_PERSON.equals(customerSelectionType) ? true
					: null;

			List<BCcCustomerPersonEO> customerPersonList = customerDAO.resolveCustomerPersonList(
					aSessionUser.getCurrentMandantId(),
					dealerIds,
					customerSecurityCondition.getIsDealerBroker(),
					customerSecurityCondition.getExcludedCustomerIds(),
					customerSecurityCondition.getCustomerDealerConditions(),
					customerTypes,
					responsibleSalesAreaUserIds,
					customerBranchIds,
					BCnCustomerSelectionType.CUSTOMER_PERSON.equals(customerSelectionType) ? null : customerInterestIds,
					BCnCustomerSelectionType.CUSTOMER_PERSON.equals(customerSelectionType) ? customerInterestIds : null,
					customerPersonResponsibleUserIds,
					isMainCustomerPerson,
					aCustomerSelectionFilterITO.getIsPhoneNotAllowed(),
					aCustomerSelectionFilterITO.getIsMobileNotAllowed(),
					aCustomerSelectionFilterITO.getIsPostNotAllowed(),
					aCustomerSelectionFilterITO.getIsEmailNotAllowed(),
					zipCodes,
					null);
			return customerPersonList;
		}
		else {
			throw new IllegalArgumentException("Unknown customer selection type [" + customerSelectionType + "]!");
		}
	}

	/**
	 * Resolves the number of customers or customer persons according to the filter criteria
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionFilterITO the customer selection filter
	 * @return the number of customers or customer persons
	 */
	private Integer resolveCustomerOrCustomerPersonCount(
			BCiSessionUser aSessionUser,
			BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO) {

		BCnCustomerSelectionType customerSelectionType = aCustomerSelectionFilterITO.getCustomerSelectionType();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(aSessionUser, false);

		Long count;
		if (BCnCustomerSelectionType.CUSTOMER.equals(customerSelectionType)) {
			count = customerDAO.countCustomers(
					aSessionUser.getCurrentMandantId(),
					customerSecurityCondition.getDealerIds(),
					customerSecurityCondition.getIsDealerBroker(),
					customerSecurityCondition.getExcludedCustomerIds(),
					customerSecurityCondition.getCustomerDealerConditions(),
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null);
		}
		else if (BCnCustomerSelectionType.CUSTOMER_WITH_MAIN_CUSTOMER_PERSON.equals(customerSelectionType)
				|| BCnCustomerSelectionType.CUSTOMER_WITH_ALL_CUSTOMER_PERSONS.equals(customerSelectionType)
				|| BCnCustomerSelectionType.CUSTOMER_PERSON.equals(customerSelectionType)) {

			Boolean isMainCustomerPerson = BCnCustomerSelectionType.CUSTOMER_WITH_MAIN_CUSTOMER_PERSON.equals(customerSelectionType) ? true
					: null;

			count = customerDAO.countCustomerPersons(
					aSessionUser.getCurrentMandantId(),
					customerSecurityCondition.getDealerIds(),
					customerSecurityCondition.getIsDealerBroker(),
					customerSecurityCondition.getExcludedCustomerIds(),
					customerSecurityCondition.getCustomerDealerConditions(),
					null,
					null,
					null,
					null,
					null,
					null,
					isMainCustomerPerson,
					null,
					null,
					null,
					null,
					null,
					null);
		}
		else {
			throw new IllegalArgumentException("Unknown customer selection type [" + customerSelectionType + "]!");
		}

		return count == null ? 0 : count.intValue();
	}

	/**
	 * Validates new customer selection member
	 *
	 * @param aCustomerSelectionEO The customer selection EO
	 * @param aCustomerEO The customer EO
	 * @param aCustomerPersonEO The customer person EO
	 * @param aIsPrefferedCustomerPersonInterest Indicates whether the customer person interest is
	 * 		preferred or not
	 */
	private void validateCustomerSelectionMember(
			BCcCustomerSelectionEO aCustomerSelectionEO,
			BCcCustomerEO aCustomerEO,
			BCcCustomerPersonEO aCustomerPersonEO,
			boolean aIsPrefferedCustomerPersonInterest) {

		if (!BCsObjectUtils.objectsEqual(aCustomerSelectionEO.getMandant(), aCustomerEO.getMandant())) {
			throw new IllegalArgumentException("The customer selection [" + aCustomerSelectionEO.getCustomerSelectionId()
					+ "] and the customer [" + aCustomerEO.getCustomerId() + "] don't belong to the same mandant!");
		}

		if (aCustomerPersonEO != null) {
			if (!BCsObjectUtils.objectsEqual(aCustomerEO, aCustomerPersonEO.getCustomer())) {
				throw new IllegalArgumentException("The customer person [" + aCustomerPersonEO.getCustomerPersonId()
						+ "] doesn't belong to the customer [" + aCustomerEO.getCustomerId() + "]!");
			}
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		BCcCustomerSelectionMemberEO customerSelectionMemberEO = customerSelectionDAO.findCustomerSelectionMember(
				aCustomerSelectionEO.getCustomerSelectionId(),
				aCustomerEO.getCustomerId(),
				aCustomerPersonEO == null ? null : aCustomerPersonEO.getCustomerPersonId(),
				aIsPrefferedCustomerPersonInterest);
		if (customerSelectionMemberEO != null) {

			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.CUSTOMERSELECTION_FACADE_CUSTOMERSELECTIONMEMBERALREADYEXIST,
					aCustomerEO.getCustomerName(),
					aCustomerPersonEO == null ? "" : BCsCommonUtils.resolveDisplayName(
							aCustomerPersonEO.getFirstName(),
							aCustomerPersonEO.getLastName()), aCustomerSelectionEO.getCustomerSelectionName());
			throw new BCxLocalizableException(message, null);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiGroupedKeyValueOTO<BCcDataId, String>> getAvailableCustomerBranchList() {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerTOResolver.getCustomerBranchList(sessionUser, true);

		return customerBranchList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiGroupedKeyValueOTO<BCcDataId, String>> getAvailableCustomerInterestList(BCnCustomerInterestType aCustomerInterestType) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> result = new LinkedList<>();

		List<BCcCustomerInterestEO> customerInterestList = customerDAO.getCustomerInterestList(
				sessionUser.getCurrentMandantId(),
				aCustomerInterestType,
				true);

		for (BCcCustomerInterestEO customerInterestEO : customerInterestList) {

			BCcCustomerInterestGroupEO customerInterestGroup = customerInterestEO.getCustomerInterestGroup();

			BCigdGroupedKeyValueOTO<BCcDataId, String> groupedKeyValueOTO = customerSelectionTOHelper.fillGroupedKeyValueOTO(
					new BCcgdGroupedKeyValueOTO<>(),
					customerInterestGroup.getCustomerInterestGroupName(),
					customerInterestEO.getCustomerInterestId(),
					customerInterestEO.getCustomerInterestName());
			result.add(groupedKeyValueOTO);
		}

		return result;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableResponsibleSalesAreaUserList() {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				sessionUser.getCurrentMandantId(),
				null,
				new BCnUserRole[] {
						BCnUserRole.KEY_ACCOUNT_MANAGER
				},
				true,
				new BCnSalesAreaResponsibilityType[] {
						BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER
				},
				null);

		return userList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailableZipCodeList(
			String aZipCodeEquals,
			String aZipCodeBeginsWith,
			String aStartZipCode,
			String aEndZipCode) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<String> zipCodeList = customerDAO.getCustomerOrCustomerPersonZipCodeList(
				sessionUser.getCurrentMandantId(),
				aZipCodeEquals,
				aZipCodeBeginsWith,
				aStartZipCode,
				aEndZipCode);
		return zipCodeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnCustomerSelectionType> getCustomerSelectionTypeList() {

		List<BCnCustomerSelectionType> result = new ArrayList<>();
		result.add(BCnCustomerSelectionType.CUSTOMER);
		result.add(BCnCustomerSelectionType.CUSTOMER_WITH_MAIN_CUSTOMER_PERSON);
		result.add(BCnCustomerSelectionType.CUSTOMER_WITH_ALL_CUSTOMER_PERSONS);
		result.add(BCnCustomerSelectionType.CUSTOMER_PERSON);

		return result;
	}

	/* Serial actions */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findCustomerSelections(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerSelectionDAO customerSelectionDAO = getDaoManager().getCustomerSelectionDAO();

		List<BCcCustomerSelectionEO> recordList = customerSelectionDAO.resolveCustomerSelectionList(
				sessionUser.getCurrentMandantId(),
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> customerSelectionList = new ArrayList<>();
		for (BCcCustomerSelectionEO customerSelectionEO : recordList) {

			BCiKeyValueOTO<BCcDataId, String> keyValueOTO = customerSelectionTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					customerSelectionEO.getCustomerSelectionId(),
					customerSelectionEO.getCustomerSelectionName());

			customerSelectionList.add(keyValueOTO);
		}

		return customerSelectionList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SELECTION_SECURITY_ACTION.MODIFY_CUSTOMER_INTERESTS)
	public void modifyCustomerInterests(BCiCustomerInterestModificationDataITO aCustomerInterestModificationDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(
				aCustomerInterestModificationDataITO.getCustomerSelectionId(),
				LockMode.NONE);

		if (!BCsObjectUtils.objectsEqual(customerSelectionEO.getMandantId(), sessionUser.getCurrentMandantId())) {
			throw new IllegalArgumentException("Invalid customer selection [" + customerSelectionEO.getCustomerSelectionId()
					+ "]. Invalid mandant context!");
		}

		updateCustomerInterests(customerSelectionEO, aCustomerInterestModificationDataITO.getCustomerInterestListForAdding(), true);
		updateCustomerInterests(customerSelectionEO, aCustomerInterestModificationDataITO.getCustomerInterestListForRemoving(), false);
	}

	/**
	 * Update customer interests
	 *
	 * @param aCustomerSelectionEO The customer selection
	 * @param aCustomerInterestList The list of customer interests
	 * @param aAdding Indicates whether the customer interests have to be added or removed
	 */
	private void updateCustomerInterests(
			BCcCustomerSelectionEO aCustomerSelectionEO,
			List<BCcDataId> aCustomerInterestList,
			boolean aAdding) {

		if (aCustomerInterestList == null) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		for (BCcDataId customerInterestId : aCustomerInterestList) {
			BCcCustomerInterestEO customerInterestEO = customerDAO.getCustomerInterest(customerInterestId, LockMode.NONE);
			BCcCustomerInterestGroupEO customerInterestGroupEO = customerInterestEO.getCustomerInterestGroup();
			BCnCustomerInterestType customerInterestType = customerInterestGroupEO.getCustomerInterestType();

			if (!BCsObjectUtils.objectsEqual(aCustomerSelectionEO.getMandant(), customerInterestGroupEO.getMandant())) {
				throw new IllegalArgumentException("Invalid customer interest [" + customerInterestId + "]. Invalid mandant context!");
			}
			if (!customerInterestEO.isActive()) {
				throw new IllegalArgumentException("The customer interest [" + customerInterestId + "] is not active!");
			}

			if (BCnCustomerInterestType.CUSTOMER.equals(customerInterestType)) {
				List<BCcCustomerEO> customerList = customerSelectionDAO.resolveCustomerList(
						aCustomerSelectionEO.getCustomerSelectionId(),
						customerInterestId,
						!aAdding);

				for (BCcCustomerEO customerEO : customerList) {
					if (aAdding) {
						BCcCustomerCustomerInterestEO customerCustomerInterestEO = new BCcCustomerCustomerInterestEO();
						customerCustomerInterestEO.setCustomer(customerEO);
						customerCustomerInterestEO.setCustomerInterest(customerInterestEO);

						customerDAO.insertCustomerCustomerInterest(customerCustomerInterestEO);
					}
					else {
						BCcCustomerCustomerInterestEO foundCustomerCustomerInterestEO = null;

						Collection<BCcCustomerCustomerInterestEO> customerCustomerInterestCollection = customerEO.getCustomerCustomerInterestCollection();
						for (BCcCustomerCustomerInterestEO customerCustomerInterestEO : customerCustomerInterestCollection) {
							if (BCsObjectUtils.objectsEqual(customerCustomerInterestEO.getCustomerInterest(), customerInterestEO)) {
								foundCustomerCustomerInterestEO = customerCustomerInterestEO;
								break;
							}
						}

						if (foundCustomerCustomerInterestEO == null) {
							throw new IllegalStateException("The customer interest [" + customerInterestId + "] was not found for the customer ["
									+ customerEO.getCustomerId() + "]!");
						}

						customerDAO.deleteCustomerCustomerInterest(foundCustomerCustomerInterestEO);
					}
				}
			}
			else if (BCnCustomerInterestType.CUSTOMER_PERSON.equals(customerInterestType)) {
				List<BCcCustomerPersonEO> customerPersonList = customerSelectionDAO.resolveCustomerPersonList(
						aCustomerSelectionEO.getCustomerSelectionId(),
						customerInterestId,
						!aAdding);

				for (BCcCustomerPersonEO customerPersonEO : customerPersonList) {
					if (aAdding) {
						BCcCustomerPersonInterestEO customerPersonInterestEO = new BCcCustomerPersonInterestEO();
						customerPersonInterestEO.setCustomerPerson(customerPersonEO);
						customerPersonInterestEO.setCustomerInterest(customerInterestEO);

						customerDAO.insertCustomerPersonInterest(customerPersonInterestEO);
					}
					else {
						BCcCustomerPersonInterestEO foundCustomerPersonInterestEO = null;

						Collection<BCcCustomerPersonInterestEO> customerPersonInterestCollection = customerPersonEO.getCustomerPersonInterestCollection();
						for (BCcCustomerPersonInterestEO customerPersonInterestEO : customerPersonInterestCollection) {
							if (BCsObjectUtils.objectsEqual(customerPersonInterestEO.getCustomerInterest(), customerInterestEO)) {
								foundCustomerPersonInterestEO = customerPersonInterestEO;
								break;
							}
						}

						if (foundCustomerPersonInterestEO == null) {
							throw new IllegalStateException("The customer interest [" + customerInterestId + "] was not found for the customer person ["
									+ customerPersonEO.getCustomerPersonId() + "]!");
						}

						customerDAO.deleteCustomerPersonInterest(foundCustomerPersonInterestEO);
					}
				}

			}
			else {
				throw new IllegalArgumentException("Unknown customer interest type [" + customerInterestType + "]!");
			}
		}
		customerDAO.flush();
	}
}
