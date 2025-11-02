package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdC1stCustomerRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stCustomerRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiExternalC1stCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCnExternalC1stError;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.cml.c1st.BCiC1stCommunicationProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stProvider}
 * </p>
 * <p>
 * Description: External C1st provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.01.2021 16:25
 */
@Service
public class BCcExternalC1stProvider extends BCcExternalCommonProvider implements BCiExternalC1stProvider {

	@Autowired
	private BCiC1stCommunicationProvider communicationProvider;

	@Autowired
	private BCiExternalC1stImportProvider importProvider;

	@Autowired
	private BCiExternalC1stInitExportProvider externalInitExportProvider;

	private BCiExternalC1stExportScheduler exportScheduler;

	@Autowired
	private BCcExternalC1stExportProvider exportProvider;

	@Override
	protected void initializeProvider() {
		super.initializeProvider();

		BCcDataId externalSystemId = getExternalSystemId();
		exportScheduler = getApplicationContext().getBean(
				BCiExternalC1stExportScheduler.class,
				externalSystemId);
	}

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.C1ST;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[0];
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Import operation is not supported");
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("Import operation is not supported");
	}

	@Override
	public void exportData(BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		try {
			exportProvider.exportData(
					aSessionUser,
					aMarketId,
					null,
					this::createExternalSystemLog);
		}
		catch (Throwable aThrowable) {
			sendExceptionNotification(aSessionUser, "C1st export!", aThrowable);
		}
	}

	@Override
	public BCcDataId exportInitData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCnCustomerCareType aCustomerCareType,
			boolean aOnlyActiveOrApprovedProtocols,
			BCcProcessTask<?> aProcessTask) {

		BCcDataId documentId = externalInitExportProvider.exportInternalInitData(
				aSessionUser,
				aMarketId,
				aCustomerCareType,
				aOnlyActiveOrApprovedProtocols,
				aProcessTask);
		return documentId;
	}

	@Override
	public BCnMandant resolveMandant(String aCountryCode, String aBrandCode) {

		if (aBrandCode == null) {
			return null;
		}

		BCnStellantisBrand stellantisBrand = BCnStellantisBrand.findByCode(aBrandCode);
		if (BCnStellantisBrand.PEUGEOT.equals(stellantisBrand)) {
			return BCnMandant.PEUGEOT;
		}
		if (BCnStellantisBrand.CITROEN.equals(stellantisBrand)) {
			return BCnMandant.CITROEN;
		}
		if (BCnStellantisBrand.OPEL.equals(stellantisBrand)) {
			return BCnMandant.OPEL;
		}
		if (BCnStellantisBrand.VAUXHALL.equals(stellantisBrand)) {
			return BCnMandant.VAUXHALL;
		}
		if (BCnStellantisBrand.DS.equals(stellantisBrand)) {
			return BCnMandant.DS;
		}
		if (BCnStellantisBrand.FIAT.equals(stellantisBrand)) {
			return BCnMandant.FIAT;
		}
		if (BCnStellantisBrand.ABARTH.equals(stellantisBrand)) {
			return BCnMandant.ABARTH;
		}
		if (BCnStellantisBrand.JEEP.equals(stellantisBrand)) {
			return BCnMandant.JEEP;
		}
		if (BCnStellantisBrand.ALFA_ROMEO.equals(stellantisBrand)) {
			return BCnMandant.ALFA_ROMEO;
		}
		if (BCnStellantisBrand.LANCIA.equals(stellantisBrand)) {
			return BCnMandant.LANCIA;
		}
		if (BCnStellantisBrand.FIAT_PROFESSIONAL.equals(stellantisBrand)) {
			return BCnMandant.FIAT_PRO;
		}
		if (BCnStellantisBrand.OPEL_VAUXHALL.equals(stellantisBrand)) {
			if (aCountryCode == null) {
				throw new IllegalArgumentException("Country must be defined for [" + aBrandCode + "]!");
			}
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcMarketEO marketEO = systemDAO.getMarketByCountryIso2Code(aCountryCode);

			BCcMarketMandantEO marketMandantEO = systemDAO.findMarketMandant(marketEO.getMarketId(), BCnMandant.OPEL);
			if (marketMandantEO != null) {
				return BCnMandant.OPEL;
			}
			marketMandantEO = systemDAO.findMarketMandant(marketEO.getMarketId(), BCnMandant.VAUXHALL);
			if (marketMandantEO != null) {
				return BCnMandant.VAUXHALL;
			}
		}
		throw new IllegalArgumentException("Unuspported mandant [" + aBrandCode + "]!");
	}

	private BCiC1stCustomerRequestITO createC1stCustomerRequestITO(
			BCcMarketEO aMarketEO,
			String aExternalCustomerIdent,
			BCcUserEO aUserEO) {

		String countryCode = aMarketEO.getMarketCountryCollection().stream()
				.map(e -> e.getCountry().getIso2Code())
				.findFirst()
				.orElse(aMarketEO.getMarketCode());

		BCcgdC1stCustomerRequestITO customerRequestITO = new BCcgdC1stCustomerRequestITO();

		customerRequestITO.setBrandCode(null);
		customerRequestITO.setExternalCustomerIdent(aExternalCustomerIdent);
		customerRequestITO.setUserIdent(aUserEO.getUserIdent());
		customerRequestITO.setCountryIso2Code(countryCode);

		return customerRequestITO;
	}

	@Override
	public BCiCustomerRequestResult resolveCustomer(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			String aExternalCustomerIdent,
			boolean aForceCustomerCreation) {

		BCiDaoManager daoManager = getDaoManager();

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		BCcDataId marketId = marketEO.getMarketId();

		BCiC1stCustomerRequestITO c1stCustomerRequestITO = createC1stCustomerRequestITO(marketEO, aExternalCustomerIdent, userEO);
		BCiC1stRequestResultOTO<BCiExternalC1stCustomerDataOTO> requestResultOTO = communicationProvider.getCustomerData(c1stCustomerRequestITO);

		BCnExternalC1stError error = requestResultOTO.getError();
		if (error != null) {
			BCnCustomerRequestErrorType errorType = BCnExternalC1stError.RECORD_NOT_FOUND.equals(error)
					? BCnCustomerRequestErrorType.CUSTOMER_NOT_FOUND
					: BCnCustomerRequestErrorType.GENERAL;
			return new BCcCustomerRequestResult(null, errorType, null);
		}

		BCiExternalC1stCustomerDataOTO customerDataOTO = requestResultOTO.getData();

		if (!BCsObjectUtils.objectsEqual(customerDataOTO.getMarketCode(), marketEO.getMarketCode())) {
			return new BCcCustomerRequestResult(
					null,
					BCnCustomerRequestErrorType.GENERAL,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.CORE_C1STPROVIDER_INVALIDEXTERNALCUSTOMERMARKETCONTEXT,
							customerDataOTO.getMarketCode(),
							marketEO.getMarketCode()));
		}

		BCcExternalCustomerEO externalCustomerEO = customerDAO.findExternalCustomer(getExternalSystemId(), null, null, aExternalCustomerIdent);
		BCcCustomerEO customerEO;
		if (externalCustomerEO == null) {
			String customerNationalIdent = importProvider.normalizeCustomerNationalIdent(marketEO, customerDataOTO.getCustomerNationalIdent());
			if (StringUtils.isNotEmpty(customerNationalIdent)) {
				customerEO = customerDAO.findCustomerByNationalIdent(marketId, customerNationalIdent);
			}
			else {
				customerEO = null;
			}
		}
		else {
			customerEO = externalCustomerEO.getCustomer();

			if (!BCsObjectUtils.objectsEqual(customerEO.getMarket(), marketEO)) {
				return new BCcCustomerRequestResult(
						null,
						BCnCustomerRequestErrorType.GENERAL,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.CORE_C1STPROVIDER_INVALIDCUSTOMERMARKETCONTEXT,
								aExternalCustomerIdent,
								customerEO.getMarket().getMarketCode()));
			}
		}

		if (!marketEO.isC1stCustomerManagementSupported()) {
			if (customerEO != null || !aForceCustomerCreation) {
				return new BCcCustomerRequestResult(
						customerEO != null ? customerEO.getCustomerId() : null,
						customerEO == null ? BCnCustomerRequestErrorType.CUSTOMER_NOT_FOUND : null,
						null);
			}
		}

		try {
			if (customerEO != null) {
				customerEO = importProvider.importCustomerData(aSessionUser, customerEO, customerDataOTO);
			}
			else {
				customerEO = importProvider.importNewCustomer(aSessionUser, marketEO, customerDataOTO);
			}
		}
		catch (BCxLocalizableException ex) {
			return new BCcCustomerRequestResult(
					null,
					BCnCustomerRequestErrorType.GENERAL,
					ex.getLocalizedMessage());

		}

		return new BCcCustomerRequestResult(customerEO.getCustomerId(), null, null);
	}

	@Override
	public BCcDataId createOrUpdateOpportunity(
			BCiSessionUser aSessionUser,
			BCnOpportunityType aExternalOpportunityType,
			BCcDataId aMarketMandantId,
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			BCcDataId aProtocolId,
			String aOpportunityCode,
			String aOpportunityName) {

		BCiDaoManager daoManager = getDaoManager();

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcOpportunityEO opportunityEO = protocolDAO.findOpportunity(
				aOpportunityCode);
		if (opportunityEO != null) {
			if (!BCsObjectUtils.objectsEqual(opportunityEO.getMarketMandant().getMarketMandantId(), aMarketMandantId)) {
				throw new IllegalArgumentException(
						"Invalid opportunity. Opportunity" + aOpportunityCode + " is connected to different market mandant ["
								+ opportunityEO.getMarketMandant().getMarketMandantId() + "]!");
			}
			if (aProtocolId != null) {
				boolean protocolExist = opportunityEO.getOpportunityProtocolCollection().stream()
						.anyMatch(e -> BCsObjectUtils.objectsEqual(e.getProtocol().getProtocolId(), aProtocolId));
				if (!protocolExist) {
					throw new IllegalArgumentException(
							"Invalid opportunity. Opportunity" + aOpportunityCode + " is not connected to the protocol [" + aProtocolId + "]!");
				}
			}

			opportunityEO.setOpportunityName(aOpportunityName);

			return opportunityEO.getOpportunityId();
		}

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcDealerEO dealerEO = aDealerId != null ? dealerDAO.getDealer(aDealerId, LockMode.NONE) : null;
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		opportunityEO = new BCcOpportunityEO();
		opportunityEO.setOpportunityCode(aOpportunityCode);
		opportunityEO.setOpportunityName(aOpportunityName);
		opportunityEO.setOpportunityType(aExternalOpportunityType);
		opportunityEO.setOpportunityState(BCnOpportunityState.INIT);
		opportunityEO.setCustomer(customerEO);
		opportunityEO.setDealer(dealerEO);
		opportunityEO.setMarketMandant(marketMandantEO);

		protocolDAO.insertOpportunity(opportunityEO);

		if (aProtocolId != null) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
			BCcOpportunityProtocolEO opportunityProtocolEO = new BCcOpportunityProtocolEO();
			opportunityProtocolEO.setOpportunity(opportunityEO);
			opportunityProtocolEO.setProtocol(protocolEO);
			opportunityProtocolEO.setProtocolRequest(null);
			opportunityProtocolEO.setConfirmedAt(BCsDateTimeUtils.createCurrentDate());
			opportunityProtocolEO.setConfirmedBy(userEO);

			protocolDAO.insertOpportunityProtocol(opportunityProtocolEO);
		}

		return opportunityEO.getOpportunityId();
	}

	@Override
	public Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet() {
		return Set.of(
				BCnExternalSystemNotificationType.CUSTOMER_UPDATE,
				BCnExternalSystemNotificationType.CUSTOMER_RRDI_NUMBER_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_PROMO_CODE_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE);
	}

	@Override
	public void notifyExternalSystem(BCnExternalSystemNotificationType aNotificationType, BCcDataId aDataId) {
		if (BCnExternalSystemNotificationType.CUSTOMER_UPDATE.equals(aNotificationType)) {
			exportScheduler.scheduleCustomerExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.CUSTOMER_RRDI_NUMBER_UPDATE.equals(aNotificationType)) {
			exportScheduler.scheduleCustomerRrdiNumberExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_UPDATE.equals(aNotificationType)) {
			exportScheduler.scheduleProtocolExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE.equals(aNotificationType)) {
			exportScheduler.scheduleProtocolCarModelExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_PROMO_CODE_UPDATE.equals(aNotificationType)) {
			exportScheduler.scheduleProtocolPromoCodeExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE.equals(aNotificationType)) {
			exportScheduler.scheduleProtocolDealerAccessExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE.equals(aNotificationType)) {
			exportScheduler.scheduleProtocolRequestExport(aDataId);
		}
		else {
			throw new IllegalArgumentException("Unsupported notification type [" + aNotificationType + "]");
		}
	}

	private static final class BCcCustomerRequestResult implements BCiCustomerRequestResult {

		private final BCcDataId customerId;
		private final String errorMessage;
		private final BCnCustomerRequestErrorType errorType;

		private BCcCustomerRequestResult(
				BCcDataId aCustomerId,
				BCnCustomerRequestErrorType aErrorType,
				String aErrorMessage) {
			customerId = aCustomerId;
			errorMessage = aErrorMessage;
			errorType = aErrorType;
		}

		@Override
		public BCcDataId getCustomerId() {
			return customerId;
		}

		@Override
		public String getErrorMessage() {
			return errorMessage;
		}

		@Override
		public BCnCustomerRequestErrorType getErrorType() {
			return errorType;
		}
	}
}