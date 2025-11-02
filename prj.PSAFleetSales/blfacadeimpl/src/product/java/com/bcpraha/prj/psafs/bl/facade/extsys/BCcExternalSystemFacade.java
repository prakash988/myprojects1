package com.bcpraha.prj.psafs.bl.facade.extsys;

import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiOpvRequestValidationResultOTO;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.BCiExternalAOProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.BCiExternalDialogProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.opv.BCiExternalOpvProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.BCiExternalProfleetsProvider;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdOpvWorkflowDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiOpvWorkflowDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnOpvWorkflowType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalSystemFacade}
 * </p>
 * <p>
 * Description: External system facade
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
 * @date 17. 3. 2014 13:43:47
 */
@Service
public class BCcExternalSystemFacade extends BCcCommonFacade implements BCiExternalSystemFacade {

	private static final String OPV_PEUGEOT = "OPVAP";
	private static final String OPV_CITROEN = "OPVAC";
	private static final String OPV_DS = "OPVAD";

	@Autowired
	private BCcExternalSystemTOHelper externalSystemTOHelper;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiCarSecurityResolver carSecurityResolver;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiOpvWorkflowDataOTO getOpvWorkflowData(
			String aOpvCustomerIdent,
			String aBusinessCustomerNumber,
			String aCustomerName,
			String aStreetAndNumber,
			String aCity,
			String aZip,
			String aPreferredBusinessCustomerNumber,
			String aOrderNumber,
			String aCarLcdvCode,
			String aCustomerContractUsageType,
			Date aSalesContractDate) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcExternalSystemEO opvExternalSystemEO = getOpvExternalSystem(sessionUser);

		String opvBusinessCustomerNumber = aPreferredBusinessCustomerNumber != null ? aPreferredBusinessCustomerNumber
				: aBusinessCustomerNumber;

		String[] normalizedStreet = BCsCommonUtils.normalizeStreetString(aStreetAndNumber);
		String opvStreet = normalizedStreet[0];
		String opvStreetNumber = normalizedStreet.length == 2 ? normalizedStreet[1] : null;
		String opvLcdvCode = StringUtils.isEmpty(aCarLcdvCode) ? aCarLcdvCode : aCarLcdvCode.substring(0, 16);
		String normalizedOrderNumber = StringUtils.leftPad(aOrderNumber, 6, '0');

		BCnOpvWorkflowType workflowType;
		BCcCustomerEO customerEO;
		BCcDataId carBonusApplicationId;
		BCcDataId customerContractId;

		BCcDataId externalSystemId = opvExternalSystemEO.getExternalSystemId();
		BCcExternalCustomerEO externalCustomerEO = customerDAO.findExternalCustomer(externalSystemId, aOpvCustomerIdent);

		if (opvBusinessCustomerNumber == null) {
			if (externalCustomerEO == null) {
				workflowType = BCnOpvWorkflowType.UNKNOWN_OPV_CUSTOMER_IDENT;
				customerEO = null;
			}
			else {
				customerEO = externalCustomerEO.getCustomer();

				BCnPermissionLevel permissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
						sessionUser,
						customerEO.getCustomerId());
				if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					throw new AccessDeniedException("The OPV customer [" + aOpvCustomerIdent + "] is not accessible for the user!");
				}

				if (customerEO.getBusinessCustomerNumber() == null) {
					workflowType = BCnOpvWorkflowType.OPV_CUSTOMER_IDENT_FOUND_AND_BUSINESS_CUSTOMER_NUMBER_EMPTY;
				}
				else {
					if (externalCustomerEO.getBusinessCustomerNumber() == null) {
						workflowType = BCnOpvWorkflowType.OPV_CUSTOMER_IDENT_FOUND_AND_BUSINESS_CUSTOMER_NUMBER_ALREADY_FILLED;
					}
					else {
						workflowType = BCnOpvWorkflowType.OPV_CUSTOMER_IDENT_FOUND_AND_BUSINESS_CUSTOMER_NUMBER_HAS_BEEN_DELETED;
					}
				}
			}

			carBonusApplicationId = null;
			customerContractId = null;
		}
		else {
			customerEO = customerDAO.findCustomer(sessionUser.getCurrentMandantId(), opvBusinessCustomerNumber);
			if (customerEO == null) {
				workflowType = BCnOpvWorkflowType.UNKNOWN_OPV_BUSINESS_CUSTOMER_NUMBER;
				carBonusApplicationId = null;
				customerContractId = null;
			}
			else {
				BCnPermissionLevel customerViewingPermissionLevel;
				try {
					customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
							sessionUser,
							customerEO.getCustomerId());
				}
				catch (AccessDeniedException ex) {
					customerViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
				}

				if (!BCnPermissionLevel.ENABLED.equals(customerViewingPermissionLevel)) {
					workflowType = BCnOpvWorkflowType.OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_INVALID_DEALER;
					carBonusApplicationId = null;
					customerContractId = null;
				}
				else {
					if ((normalizedOrderNumber == null) && (aCarLcdvCode == null) && (aSalesContractDate == null)) {
						workflowType = BCnOpvWorkflowType.OPV_BUSINESS_CUSTOMER_NUMBER_FOUND;
						carBonusApplicationId = null;
						customerContractId = null;
					}
					else {
						List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
								sessionUser.getCurrentMandantId(),
								null,
								null,
								null,
								normalizedOrderNumber,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								false,
								null,
								null);

						if (carBonusApplicationList.isEmpty()) {
							BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.findCustomerContractPeriod(
									customerEO.getCustomerId(),
									null,
									aSalesContractDate,
									new BCnCustomerContractState[] {
											BCnCustomerContractState.ACTIVE, BCnCustomerContractState.EXPIRED
									});
							if (customerContractPeriodEO == null) {
								workflowType = BCnOpvWorkflowType.OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_NO_VALID_CUSTOMER_CONTRACT;
								customerContractId = null;
							}
							else {
								workflowType = BCnOpvWorkflowType.OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_AND_CAR_BONUS_APPLICATION_CAN_BE_CREATED;
								BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();
								customerContractId = customerContractEO.getCustomerContractId();
							}
							carBonusApplicationId = null;
						}
						else if (carBonusApplicationList.size() > 1) {
							workflowType = BCnOpvWorkflowType.OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_MORE_CAR_BONUS_APPLICATIONS;
							carBonusApplicationId = null;
							customerContractId = null;
						}
						else {
							BCcCarBonusApplicationEO carBonusApplicationEO = carBonusApplicationList.get(0);

							BCnPermissionLevel carBonusApplicationViewingPermissionLevel;
							try {
								carBonusApplicationViewingPermissionLevel = carSecurityResolver.resolveCarBonusApplicationViewingPermissionLevel(
										sessionUser,
										carBonusApplicationEO.getCarBonusApplicationId());
							}
							catch (AccessDeniedException ex) {
								carBonusApplicationViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
							}
							if (BCnPermissionLevel.ENABLED.equals(carBonusApplicationViewingPermissionLevel)) {
								if (!BCsObjectUtils.objectsEqual(customerEO, carBonusApplicationEO.getCustomer())) {
									workflowType = BCnOpvWorkflowType.OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_CAR_BONUS_APPLICATION_ALREADY_EXISTS_FOR_ANOTHER_CUSTOMER;
									customerEO = carBonusApplicationEO.getCustomer();
								}
								else {
									workflowType = BCnOpvWorkflowType.OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_AND_CAR_BONUS_APPLICATION_ALREADY_EXISTS;
								}
								carBonusApplicationId = carBonusApplicationEO.getCarBonusApplicationId();
							}
							else {
								workflowType = BCnOpvWorkflowType.OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_BUT_CAR_BONUS_APPLICATION_ALREADY_EXISTS_FOR_ANOTHER_DEALER;
								carBonusApplicationId = null;
							}
							customerContractId = null;
						}
					}
				}
			}
		}

		/* Update of the external customer relation */
		if (externalCustomerEO != null) {
			/* store the last OPV business customer number */
			externalCustomerEO.setBusinessCustomerNumber(opvBusinessCustomerNumber);
		}
		else {
			if (customerEO != null) {
				/* Try to find relation to the existing customer */
				externalCustomerEO = customerDAO.findExternalCustomer(externalSystemId, customerEO.getCustomerId());
				if (externalCustomerEO == null) {
					/* No relation exists ... */
					BCcExternalCustomerEO newExternalCustomerEO = new BCcExternalCustomerEO();
					newExternalCustomerEO.setExternalSystem(opvExternalSystemEO);
					newExternalCustomerEO.setCustomer(customerEO);
					newExternalCustomerEO.setExternalCustomerIdent(aOpvCustomerIdent);
					newExternalCustomerEO.setBusinessCustomerNumber(opvBusinessCustomerNumber);

					customerDAO.insertExternalCustomer(newExternalCustomerEO);
				}
				else {
					/* The relation exists, but to another external customer. The relation has to be updated. */
					externalCustomerEO.setExternalCustomerIdent(aOpvCustomerIdent);
					externalCustomerEO.setBusinessCustomerNumber(opvBusinessCustomerNumber);
				}
			}
		}

		BCnPermissionLevel customerCreationPermissionLevel = customerSecurityResolver.resolveCustomerCreationPermissionLevel(
				sessionUser,
				null,
				false);

		BCiOpvWorkflowDataOTO opvWorkflowDataOTO = externalSystemTOHelper.fillOpvWorkflowDataOTO(
				new BCcgdOpvWorkflowDataOTO(),
				workflowType,
				externalSystemId,
				aOpvCustomerIdent,
				opvBusinessCustomerNumber,
				aCustomerName,
				opvStreet,
				opvStreetNumber,
				aCity,
				aZip,
				aSalesContractDate,
				normalizedOrderNumber,
				opvLcdvCode,
				aCustomerContractUsageType,
				customerEO,
				customerContractId,
				carBonusApplicationId,
				customerCreationPermissionLevel);

		return opvWorkflowDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void linkOpvCustomer(BCcDataId aCustomerId, String aOpvCustomerIdent) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcExternalSystemEO opvExternalSystemEO = getOpvExternalSystem(sessionUser);

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		if (!BCsObjectUtils.objectsEqual(customerEO.getMandant(), opvExternalSystemEO.getMandant())) {
			throw new BCxInvalidDataException("Invalid mandant context!");
		}

		BCcExternalCustomerEO originalExternalCustomerEO = customerDAO.findExternalCustomer(
				opvExternalSystemEO.getExternalSystemId(),
				aCustomerId);

		BCcExternalCustomerEO externalCustomerEO = customerDAO.findExternalCustomer(
				opvExternalSystemEO.getExternalSystemId(),
				aOpvCustomerIdent);

		if ((externalCustomerEO != null) && (originalExternalCustomerEO != null)) {
			if (!BCsObjectUtils.objectsEqual(originalExternalCustomerEO, externalCustomerEO)) {
				customerDAO.deleteExternalCustomer(originalExternalCustomerEO);
			}
		}
		else if ((externalCustomerEO == null) && (originalExternalCustomerEO != null)) {
			externalCustomerEO = originalExternalCustomerEO;
		}

		if (externalCustomerEO == null) {
			/* The relation doesn't exist */
			BCcExternalCustomerEO newExternalCustomerEO = new BCcExternalCustomerEO();
			newExternalCustomerEO.setExternalSystem(opvExternalSystemEO);
			newExternalCustomerEO.setCustomer(customerEO);
			newExternalCustomerEO.setExternalCustomerIdent(aOpvCustomerIdent);

			customerDAO.insertExternalCustomer(newExternalCustomerEO);
		}
		else {
			externalCustomerEO.setCustomer(customerEO);
			externalCustomerEO.setExternalCustomerIdent(aOpvCustomerIdent);
			externalCustomerEO.setBusinessCustomerNumber(null);
		}
	}

	@Override
	public BCiOpvRequestValidationResultOTO validateOpvRequest(BCnMandant aMandant, String aDealerNumber, String aExternalUserIdent) {

		BCiExternalOpvProvider opvProvider = getExternalProviderManager().getOpvProvider();

		BCiOpvRequestValidationResultOTO validationResultOTO = opvProvider.validateOpvRequest(aMandant, aDealerNumber);
		return validationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	public BCnMandant getOpvMandant(
			String aDealerNumber,
			BCnMandant aDefaultMandant,
			BCnMandant... aAvailableMandants) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		List<BCcDealerEO> dealerList = Stream.of(aAvailableMandants.length == 0 ? BCnMandant.values() : aAvailableMandants)
				.map(e -> {
					BCcMandantEO mandantEO = systemDAO.getMandant(e);
					BCcDealerEO dealerEO = dealerDAO.findDealer(mandantEO.getMandantId(), aDealerNumber);
					return dealerEO;
				})
				.filter(Objects::nonNull)
				.collect(Collectors.toList());

		if (dealerList.isEmpty()) {
			return aDefaultMandant;
		}

		if (dealerList.size() > 1) {
			throw new IllegalStateException("There exist multiple dealers for [" + aDealerNumber + "]");
		}

		BCcDealerEO dealerEO = dealerList.get(0);
		BCcMandantEO mandantEO = dealerEO.getMandant();

		return mandantEO.getMandant();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_ARCAD_DATA)
	public void importExternalArcadData() {
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		getExternalProviderManager().getArcadProvider().importExternalData(getSessionUser(), processTask);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_DIALOG_DATA)
	public void importExternalDialogData() {
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		getExternalProviderManager().getDialogProvider().importExternalData(getSessionUser(), processTask);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_ESSOR_DATA)
	public void importExternalEssorData() {
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		getExternalProviderManager().getEssorProvider().importExternalData(getSessionUser(), processTask);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_PSA_SSO_DATA)
	public void importExternalPsaSsoData() {
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		getExternalProviderManager().getPsaSsoProvider().importExternalData(getSessionUser(), processTask);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_PSA_BANK_DATA)
	public void importExternalPsaBankData() {
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		getExternalProviderManager().getPsaBankProvider().importExternalData(getSessionUser(), processTask);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_PROFLEETS_DATA)
	public void exportExternalProfleetsData() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiExternalProfleetsProvider profleetsProvider = getExternalProviderManager().getProfleetsProvider();

		try {
			profleetsProvider.exportInternalData(sessionUser);
		}
		catch (Throwable aException) {
			getLog().debug("The data export has failed! " + ExceptionUtils.getStackTrace(aException));
		}

		profleetsProvider.uploadExportedDataToExternalSystem(sessionUser);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_AO_DATA)
	public void importExternalAOData() {
		BCiSessionUser sessionUser = getSessionUser();
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();

		BCiExternalAOProvider aoProvider = getExternalProviderManager().getAOProvider();

		aoProvider.downloadExternalData(sessionUser);
		aoProvider.importExternalData(sessionUser, processTask);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.CHECK_EXTERNAL_IMPORT_DATA_RECEPTION)
	public void checkExternalImportDataReception() {

		BCiExternalDialogProvider dialogProvider = getExternalProviderManager().getDialogProvider();

		dialogProvider.checkImportDataReception();
	}

	/**
	 * Import external Pv data
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_PV_DATA)
	public void importExternalPvData() {
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		getExternalProviderManager().getPvProvider().importExternalData(getSessionUser(), processTask);
	}

	/**
	 * Gets external system for the OPV
	 *
	 * @param aSessionUser Session user
	 * @return external system for the OPV
	 */
	private BCcExternalSystemEO getOpvExternalSystem(BCiSessionUser aSessionUser) {
		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCnMandant mandant = aSessionUser.getCurrentMandant();
		String externalSystemCode;
		if (BCnMandant.PEUGEOT.equals(mandant)) {
			externalSystemCode = OPV_PEUGEOT;
		}
		else if (BCnMandant.CITROEN.equals(mandant)) {
			externalSystemCode = OPV_CITROEN;
		}
		else if (BCnMandant.DS.equals(mandant)) {
			externalSystemCode = OPV_DS;
		}
		else {
			throw new IllegalArgumentException("Unknown mandant!");
		}

		BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(aSessionUser.getCurrentMandantId(), externalSystemCode);
		return externalSystemEO;
	}

}
