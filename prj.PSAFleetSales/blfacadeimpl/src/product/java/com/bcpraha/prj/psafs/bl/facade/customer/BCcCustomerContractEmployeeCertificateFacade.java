package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractEmployeeCertificateGridViewType;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractEmployeeCertificateItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCigdCustomerContractEmployeeCertificateItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.report.BCiCustomerContractEmployeeCertificateReportService;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractEmployeeCertificateBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractEmployeeCertificateDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdNewCustomerContractEmployeeCertificateForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiChangedCustomerContractEmployeeCertificateITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractEmployeeCertificateBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractEmployeeCertificateDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractEmployeeCertificateITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractEmployeeCertificateForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractEmployeeCertificateITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCcgdCustomerContractEmployeeCertificateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractEmployeeCertificateReportDataOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEmployeeCertificateEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractEmployeeCertificateFacade}
 * </p>
 * <p>
 * Description: The customer contract employee certificate facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 4. 12. 2015 9:56:26
 */
@Service
public class BCcCustomerContractEmployeeCertificateFacade extends BCcCommonFacade implements BCiCustomerContractEmployeeCertificateFacade {

	private static final String CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID_PARAM_NAME = "aCustomerContractEmployeeCertificateId";

	@Autowired
	private BCcCustomerContractEmployeeCertificateTOHelper customerContractEmployeeCertificateTOHelper;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiCustomerContractEmployeeCertificateReportService customerContractEmployeeCertificateReportService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_LIST)
	public BCiCustomerContractEmployeeCertificateBrowseViewOTO getCustomerContractEmployeeCertificateBrowseView(
			BCiDataFilterITO<?> aDataFilter) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiSessionUser sessionUser = getSessionUser();

		List<BCiCustomerContractEmployeeCertificateItemOTO> customerContractEmployeeCertificateItemList = customerDAO.getCustomerContractEmployeeCertificateItemList(
				sessionUser.getCurrentCustomerId(),
				aDataFilter);
		Long customerContractEmployeeCertificateItemCount = customerDAO.getCustomerContractEmployeeCertificateItemCount(
				sessionUser.getCurrentCustomerId(),
				aDataFilter);

		for (BCiCustomerContractEmployeeCertificateItemOTO customerContractEmployeeCertificateItemOTO : customerContractEmployeeCertificateItemList) {
			BCcDataId customerContractEmployeeCertificateId = customerContractEmployeeCertificateItemOTO.getCustomerContractEmployeeCertificateId();

			BCnPermissionLevel customerContractEmployeeCertificateModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractEmployeeCertificateModificationPermissionLevel(
					sessionUser,
					customerContractEmployeeCertificateId);
			BCigdCustomerContractEmployeeCertificateItemOTO itemOTO = (BCigdCustomerContractEmployeeCertificateItemOTO) customerContractEmployeeCertificateItemOTO;
			itemOTO.setCustomerContractEmployeeCertificateIsUsedFlagModificationPermissionLevel(
					customerContractEmployeeCertificateModificationPermissionLevel);

		}

		BCnPermissionLevel customerContractEmployeeCertificateCreationPermissionLevel = customerSecurityResolver.resolveCustomerContractEmployeeCertificateCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel customerContractEmployeeCertificateListExportPermissionLevel = customerSecurityResolver.resolveCustomerContractEmployeeCertificateListExportPermissionLevel(
				sessionUser);

		BCiCustomerContractEmployeeCertificateBrowseViewOTO browseViewOTO = customerContractEmployeeCertificateTOHelper.fillCustomerContractEmployeeCertificateBrowseViewOTO(
				new BCcgdCustomerContractEmployeeCertificateBrowseViewOTO(),
				customerContractEmployeeCertificateItemList,
				customerContractEmployeeCertificateItemCount,
				customerContractEmployeeCertificateCreationPermissionLevel,
				customerContractEmployeeCertificateListExportPermissionLevel);

		return browseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_LIST)
	public BCiGridConfigurationOTO modifyCustomerContractEmployeeCertificateGridConfiguration(
			BCnCustomerContractEmployeeCertificateGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_LIST)
	public String getCustomerContractEmployeeCertificateBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractEmployeeCertificateExport(
				aFilter,
				aProcessTask));

		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_LIST)
	public BCcDataId getCustomerContractEmployeeCertificateBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCustomerContractEmployeeCertificateExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerContractEmployeeCertificateExport(
			final BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiSessionUser sessionUser = getSessionUser();
		final BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) aFilter1 -> customerDAO.getCustomerContractEmployeeCertificateItemList(
						sessionUser.getCurrentCustomerId(),
						aFilter1));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE, paramName = CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID_PARAM_NAME)
	public BCiCustomerContractEmployeeCertificateDetailOTO getCustomerContractEmployeeCertificateDetail(
			BCcDataId aCustomerContractEmployeeCertificateId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = customerDAO.getCustomerContractEmployeeCertificate(
				aCustomerContractEmployeeCertificateId,
				LockMode.NONE);

		BCnPermissionLevel customerContractEmployeeCertificateModificationPermissionLevel = customerSecurityResolver.resolveCustomerContractEmployeeCertificateModificationPermissionLevel(
				sessionUser,
				aCustomerContractEmployeeCertificateId);
		BCnPermissionLevel customerContractEmployeeCertificateDeletionPermissionLevel = customerSecurityResolver.resolveCustomerContractEmployeeCertificateDeletionPermissionLevel(
				sessionUser,
				aCustomerContractEmployeeCertificateId);

		BCiCustomerContractEmployeeCertificateDetailOTO customerContractEmployeeCertificateDetailOTO = customerContractEmployeeCertificateTOHelper.fillCustomerContractEmployeeCertificateDetailOTO(
				new BCcgdCustomerContractEmployeeCertificateDetailOTO(),
				customerContractEmployeeCertificateEO,
				customerContractEmployeeCertificateModificationPermissionLevel,
				customerContractEmployeeCertificateDeletionPermissionLevel);

		return customerContractEmployeeCertificateDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE)
	public BCiNewCustomerContractEmployeeCertificateForModificationOTO getNewCustomerContractEmployeeCertificateForModification() {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiSessionUser sessionUser = getSessionUser();

		BCcCustomerEO customerEO = customerDAO.getCustomer(sessionUser.getCurrentCustomerId(), LockMode.NONE);
		BCcCustomerContractEO customerContractEO = customerEO.getLastCustomerContract();

		BCiNewCustomerContractEmployeeCertificateForModificationOTO newCustomerContractEmployeeCertificateForModificationOTO = customerContractEmployeeCertificateTOHelper.fillNewCustomerContractEmployeeCertificateForModification(
				new BCcgdNewCustomerContractEmployeeCertificateForModificationOTO(),
				customerContractEO);

		return newCustomerContractEmployeeCertificateForModificationOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE)
	public BCcDataId createCustomerContractEmployeeCertificate(
			BCiNewCustomerContractEmployeeCertificateITO aNewCustomerContractEmployeeCertificateITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		// Data loading
		BCcCustomerEO customerEO = customerDAO.getCustomer(sessionUser.getCurrentCustomerId(), LockMode.PESSIMISTIC_WRITE);
		BCcCustomerContractEO customerContractEO = customerEO.getLastCustomerContract();
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCcDataId lastNewCustomerContractEmployeeCertificateId = null;
		for (int i = 0; i < aNewCustomerContractEmployeeCertificateITO.getEmployeeCertificateCount(); i++) {
			lastNewCustomerContractEmployeeCertificateId = createCustomerContractEmployeeCertificate(
					sessionUser,
					customerContractEO,
					userEO,
					aNewCustomerContractEmployeeCertificateITO);
		}

		return lastNewCustomerContractEmployeeCertificateId;
	}

	private BCcDataId createCustomerContractEmployeeCertificate(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCcUserEO aUserEO,
			BCiNewCustomerContractEmployeeCertificateITO aNewCustomerContractEmployeeCertificateITO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCnPermissionLevel permissionLevel = customerSecurityResolver.resolveCustomerContractEmployeeCertificateCreationPermissionLevel(
				getSessionUser());

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new BCxInvalidDataException("Customer contract employee certificate can not be created!");
		}

		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();

		String certificateNumber = resolveCustomerContractEmployeeCertificateNumber(customerEO);
		Date validUntil = resolveCustomerContractEmployeeCertificateValidUntil(aSessionUser);

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = new BCcCustomerContractEmployeeCertificateEO();
		customerContractEmployeeCertificateEO.setCustomerContract(aCustomerContractEO);
		customerContractEmployeeCertificateEO.setGeneratedBy(aUserEO);
		customerContractEmployeeCertificateEO.setCertificateNumber(certificateNumber);
		customerContractEmployeeCertificateEO.setGeneratedAt(BCsDateTimeUtils.createCurrentDate());
		customerContractEmployeeCertificateEO.setUsed(false);
		customerContractEmployeeCertificateEO.setValidUntil(validUntil);

		updateCustomerContractEmployeeCertificate(customerContractEmployeeCertificateEO, aNewCustomerContractEmployeeCertificateITO);

		customerContractEmployeeCertificateEO = customerDAO.insertCustomerContractEmployeeCertificate(customerContractEmployeeCertificateEO);

		return customerContractEmployeeCertificateEO.getCustomerContractEmployeeCertificateId();
	}

	private String resolveCustomerContractEmployeeCertificateNumber(BCcCustomerEO aCustomerEO) {
		Integer certificateNumber = aCustomerEO.getNextEmployeeCertificateNumber();
		if (certificateNumber == null) {
			certificateNumber = 1;
		}
		String customerContractEmployeeCertificateNumber = aCustomerEO.getBusinessCustomerNumber() + "-"
				+ String.format("%04d", certificateNumber);

		aCustomerEO.setNextEmployeeCertificateNumber(++certificateNumber);

		return customerContractEmployeeCertificateNumber;
	}

	private Date resolveCustomerContractEmployeeCertificateValidUntil(BCiSessionUser aSessionUser) {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Calendar calendar = Calendar.getInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.setTime(currentDate);

		calendar.add(Calendar.MONTH, 3);
		Date validUntil = BCsDateTimeUtils.getEndOfDay(calendar);

		return validUntil;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE, paramName = "aChangedCustomerContractEmployeeCertificateITO.customerContractEmployeeCertificateId")
	public void modifyCustomerContractEmployeeCertificate(
			BCiChangedCustomerContractEmployeeCertificateITO aChangedCustomerContractEmployeeCertificateITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = customerDAO.getCustomerContractEmployeeCertificate(
				aChangedCustomerContractEmployeeCertificateITO.getCustomerContractEmployeeCertificateId(),
				LockMode.PESSIMISTIC_WRITE);

		customerContractEmployeeCertificateEO.setUsed(aChangedCustomerContractEmployeeCertificateITO.getIsUsed());
		customerContractEmployeeCertificateEO.setChangeTimestamp(aChangedCustomerContractEmployeeCertificateITO.getChangeTimestamp());

		updateCustomerContractEmployeeCertificate(customerContractEmployeeCertificateEO, aChangedCustomerContractEmployeeCertificateITO);
	}

	private void updateCustomerContractEmployeeCertificate(
			BCcCustomerContractEmployeeCertificateEO aCustomerContractEmployeeCertificateEO,
			BCiCustomerContractEmployeeCertificateITO aCustomerContractEmployeeCertificateITO) {

		aCustomerContractEmployeeCertificateEO.setFirstName(aCustomerContractEmployeeCertificateITO.getFirstName());
		aCustomerContractEmployeeCertificateEO.setLastName(aCustomerContractEmployeeCertificateITO.getLastName());
		aCustomerContractEmployeeCertificateEO.setStreet(aCustomerContractEmployeeCertificateITO.getStreet());
		aCustomerContractEmployeeCertificateEO.setStreetNumber(aCustomerContractEmployeeCertificateITO.getStreetNumber());
		aCustomerContractEmployeeCertificateEO.setCity(aCustomerContractEmployeeCertificateITO.getCity());
		aCustomerContractEmployeeCertificateEO.setZip(aCustomerContractEmployeeCertificateITO.getZip());

	}

	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE, paramName = CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID_PARAM_NAME)
	@Override
	public void modifyCustomerContractEmployeeCertificateIsUsedFlag(BCcDataId aCustomerContractEmployeeCertificateId, Boolean aUsed) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = customerDAO.getCustomerContractEmployeeCertificate(
				aCustomerContractEmployeeCertificateId,
				LockMode.PESSIMISTIC_WRITE);

		customerContractEmployeeCertificateEO.setUsed(aUsed);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DELETE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE, paramName = CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID_PARAM_NAME)
	public void deleteCustomerContractEmployeeCertificate(BCcDataId aCustomerContractEmployeeCertificateId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = customerDAO.getCustomerContractEmployeeCertificate(
				aCustomerContractEmployeeCertificateId,
				LockMode.PESSIMISTIC_WRITE);

		customerDAO.deleteCustomerContractEmployeeCertificate(customerContractEmployeeCertificateEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_REPORT, paramName = CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID_PARAM_NAME)
	public BCcDataId getCustomerContractEmployeeCertificateReport(BCcDataId aCustomerContractEmployeeCertificateId) {
		return createCustomerContractEmployeeCertificateReport(aCustomerContractEmployeeCertificateId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_REPORT, paramName = CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID_PARAM_NAME)
	public String getCustomerContractEmployeeCertificateReportAsyncProcess(final BCcDataId aCustomerContractEmployeeCertificateId) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractEmployeeCertificateReport(
				aCustomerContractEmployeeCertificateId,
				aProcessTask));
		return pId;
	}

	/**
	 * Create customer contract employee certificate reports
	 *
	 * @param aCustomerContractEmployeeCertificateId Identifier of the customer contract
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createCustomerContractEmployeeCertificateReport(
			final BCcDataId aCustomerContractEmployeeCertificateId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				customerContractEmployeeCertificateReportService,
				aProcessTask,
				() -> resolveCustomerContractEmployeeCertificateReportData(aCustomerContractEmployeeCertificateId));

		return docId;
	}

	/**
	 * Resolves the data for the customer contract employee certificate report
	 *
	 * @param aCustomerContractEmployeeCertificateId the identifier of the customer contract employee certificate
	 * @return the data for the customer contract employee certificate report
	 */
	private BCiCustomerContractEmployeeCertificateReportDataOTO resolveCustomerContractEmployeeCertificateReportData(
			BCcDataId aCustomerContractEmployeeCertificateId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = customerDAO.getCustomerContractEmployeeCertificate(
				aCustomerContractEmployeeCertificateId,
				LockMode.NONE);
		BCcCustomerContractEO customerContractEO = customerContractEmployeeCertificateEO.getCustomerContract();
		BCcCustomerEO customerEO = customerContractEO.getCustomer();
		BCcUserEO userEO = customerContractEmployeeCertificateEO.getGeneratedBy();
		BCcCustomerUserEO customerUserEO = customerDAO.findCustomerUser(customerEO.getCustomerId(), userEO.getUserId());

		BCiCustomerContractEmployeeCertificateReportDataOTO customerContractEmployeeCertificateReportDataOTO = customerContractEmployeeCertificateTOHelper.fillCustomerContractEmployeeCertificateReportDataOTO(
				new BCcgdCustomerContractEmployeeCertificateReportDataOTO(),
				customerUserEO,
				customerContractEmployeeCertificateEO);
		return customerContractEmployeeCertificateReportDataOTO;
	}
}