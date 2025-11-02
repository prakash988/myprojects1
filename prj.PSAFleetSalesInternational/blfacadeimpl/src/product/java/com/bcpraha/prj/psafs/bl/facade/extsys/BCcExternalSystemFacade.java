package com.bcpraha.prj.psafs.bl.facade.extsys;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.extsys.c1st.BCnC1stCustomerType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemLogGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.BCiExternalC1stProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.BCiExternalC1stProvider.BCnCustomerRequestErrorType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.BCiExternalCronosProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.BCiExternalDialogProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.fad.BCiExternalFadProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.BCiExternalFpcProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ft.BCiExternalFtProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.BCiExternalGeosProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.BCiExternalIfdbProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.BCiExternalIsisProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.BCiExternalReclidProvider;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdC1stLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdC1stRequestDataTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdC1stWorkflowDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdExternalSystemExportSchedulerOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdExternalSystemLogBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stRequestDataTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stWorkflowDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemExportSchedulerITO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemExportSchedulerOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemLogBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnC1stRequestType;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnC1stWorkflowType;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnExternalSystemExportType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogItemEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;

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

	@Autowired
	private BCiExternalSystemSecurityResolver externalSystemSecurityResolver;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCcExternalSystemTOHelper externalSystemTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiDealerCoreService dealerCoreService;

	@Override
	@Transactional(readOnly = true)
	public BCiC1stRequestDataTO validateC1stRequest(
			String aRequestTypeCode,
			String aCountryCode,
			String aBrandCode,
			String aLocaleCode,
			String aExternalCustomerIdent,
			String aCustomerTypeCode,
			String aExternalCustomerIdentForProtocolSolicitation,
			String aProtocolCode,
			String aOpportunityCode,
			String aOpportunityName,
			String aDealerNumber,
			String aWebdacOic) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnC1stRequestType requestType = BCnC1stRequestType.findItem(aRequestTypeCode);

		BCiExternalC1stProvider c1stProvider = getExternalProviderManager().getC1stProvider();
		BCnMandant mandant = c1stProvider.resolveMandant(aCountryCode, aBrandCode);

		if (requestType == null) {
			String message = BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STINVALIDPARAMS);
			throw localizableException(message, BCnMessageType.ERROR);
		}

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcMarketEO marketEO = aCountryCode == null ? null : systemDAO.getMarketByCountryIso2Code(aCountryCode);
		BCcMandantEO mandantEO = mandant != null ? systemDAO.getMandant(mandant) : null;

		if (!BCnC1stRequestType.HOME.equals(requestType) && !BCnC1stRequestType.CUSTOMER.equals(requestType)) {
			if (mandant == null) {
				String message = BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STINVALIDPARAMS);
				throw localizableException(message, BCnMessageType.ERROR);
			}

			boolean validMandantContext = validateMandantContext(userEO, mandantEO);
			if (!validMandantContext) {
				String message = BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STINVALIDCONTEXT);
				throw localizableException(message, BCnMessageType.ERROR);
			}
		}

		String externalCustomerIdent;
		String customerTypeCode;
		if (BCnC1stRequestType.PROTOCOL_SOLICITATION.equals(requestType)) {
			externalCustomerIdent = aExternalCustomerIdentForProtocolSolicitation;
			customerTypeCode = BCnC1stCustomerType.B2B.getItemCode();

			if (!StringUtils.isEmpty(aExternalCustomerIdent) || !StringUtils.isEmpty(aCustomerTypeCode)) {
				String message = BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STINVALIDPARAMS);
				throw localizableException(message, BCnMessageType.ERROR);
			}
		}
		else {
			if (!StringUtils.isEmpty(aExternalCustomerIdentForProtocolSolicitation)) {
				String message = BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STINVALIDPARAMS);
				throw localizableException(message, BCnMessageType.ERROR);
			}

			externalCustomerIdent = aExternalCustomerIdent;
			customerTypeCode = aCustomerTypeCode;
		}

		if (!BCnC1stRequestType.HOME.equals(requestType)) {
			if ((StringUtils.isEmpty(externalCustomerIdent) || StringUtils.isEmpty(customerTypeCode))) {
				String message = BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STINVALIDPARAMS);
				throw localizableException(message, BCnMessageType.ERROR);
			}
			if ((BCnC1stRequestType.PROTOCOL_RENEWAL.equals(requestType) || BCnC1stRequestType.PROTOCOL_EXTENSION.equals(requestType)
					|| BCnC1stRequestType.PROTOCOL_CHANGE_REQUEST.equals(requestType)) && StringUtils.isEmpty(aProtocolCode)) {
				String message = BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STINVALIDPARAMS);
				throw localizableException(message, BCnMessageType.ERROR);
			}
			if (BCnC1stRequestType.PROTOCOL_SOLICITATION.equals(requestType) && StringUtils.isEmpty(aDealerNumber)) {
				String message = BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STINVALIDPARAMS);
				throw localizableException(message, BCnMessageType.ERROR);
			}
		}
		if (requestType.getOpportunityType() != null && StringUtils.isEmpty(aOpportunityCode)) {
			String message = BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STINVALIDPARAMS);
			throw localizableException(message, BCnMessageType.ERROR);
		}

		BCnUserRole userRole = sessionUser.getCurrentUserRole();
		boolean isLogoutNeeded;
		if (BCnUserRole.AUTHORIZED_USER.equals(userRole)) {
			isLogoutNeeded = false;
		}
		else {
			isLogoutNeeded = (marketEO != null && !marketEO.getMarketId().equals(sessionUser.getCurrentMarketId()))
					|| (mandantEO != null && sessionUser.getCurrentMandantId() != null
					&& !mandantEO.getMandantId().equals(sessionUser.getCurrentMandantId()));
		}

		BCiC1stRequestDataTO c1stRequestDataTO = externalSystemTOHelper.fillC1stRequestDataTO(
				new BCcgdC1stRequestDataTO(),
				requestType,
				marketEO,
				mandantEO,
				externalCustomerIdent,
				customerTypeCode,
				aProtocolCode,
				aOpportunityCode,
				aOpportunityName,
				aDealerNumber,
				aWebdacOic,
				isLogoutNeeded);

		return c1stRequestDataTO;
	}

	private boolean validateMandantContext(BCcUserEO aUserEO, BCcMandantEO aMandantEO) {

		Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();

		boolean isMandantSupported = userRoleCollection.stream().anyMatch(aUserRoleEO -> {
			if (aUserRoleEO.getMandant() != null) {
				return BCsObjectUtils.objectsEqual(aUserRoleEO.getMandant(), aMandantEO);
			}

			BCcMarketEO marketEO = aUserRoleEO.getMarket();
			boolean validMarket = marketEO.getMarketMandantCollection().stream()
					.anyMatch(aMarketMandantEO -> BCsObjectUtils.objectsEqual(aMarketMandantEO.getMandant(), aMandantEO));
			if (!validMarket) {
				return false;
			}

			Collection<BCcUserRoleMarketRestrictionEO> userRoleMarketRestrictionCollection = aUserRoleEO.getUserRoleMarketRestrictionCollection();
			if (userRoleMarketRestrictionCollection.isEmpty()) {
				return true;
			}

			boolean isSupported = userRoleMarketRestrictionCollection.stream().anyMatch(aUserRoleMarketRestrictionEO -> {
				boolean mandantNotSupported = aUserRoleMarketRestrictionEO.getMarket().getMarketMandantCollection().stream()
						.noneMatch(aMarketMandantEO -> BCsObjectUtils.objectsEqual(aMarketMandantEO.getMandant(), aMandantEO));

				if (mandantNotSupported) {
					return false;
				}

				Collection<BCcUserRoleMarketMandantRestrictionEO> userRoleMarketMandantRestrictionCollection = aUserRoleMarketRestrictionEO.getUserRoleMarketMandantRestrictionCollection();
				if (userRoleMarketMandantRestrictionCollection.isEmpty()) {
					return true;
				}

				boolean mandantSupported = userRoleMarketMandantRestrictionCollection.stream().anyMatch(aUserRoleMarketMandantRestrictionEO -> BCsObjectUtils.objectsEqual(
						aUserRoleMarketMandantRestrictionEO.getMandant(),
						aMandantEO));
				return mandantSupported;

			});
			return isSupported;
		});

		return isMandantSupported;
	}

	@Override
	@Transactional(readOnly = true)
	public BCiC1stLoginDataOTO getC1stLoginData(String aCountryCode, String aBrandCode, String aDealerNumber, String aWebdacOic) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO;
		if (StringUtils.isNotEmpty(aBrandCode)) {
			BCiExternalC1stProvider c1stProvider = getExternalProviderManager().getC1stProvider();
			BCnMandant mandant = c1stProvider.resolveMandant(aCountryCode, aBrandCode);
			mandantEO = mandant != null ? systemDAO.getMandant(mandant) : null;
		}
		else {
			mandantEO = null;
		}

		BCcMarketEO marketEO;
		if (StringUtils.isNotEmpty(aCountryCode)) {
			marketEO = systemDAO.getMarketByCountryIso2Code(aCountryCode);
		}
		else {
			marketEO = null;
		}

		BCcDataId dealerId = null;
		if ((StringUtils.isNotEmpty(aDealerNumber) || StringUtils.isNotEmpty(aWebdacOic)) && marketEO != null && mandantEO != null) {

			BCcMarketMandantEO marketMandantEO = marketEO.getMarketMandantCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getMandant(), mandantEO))
					.findFirst()
					.orElse(null);
			if (marketMandantEO != null) {
				dealerId = dealerCoreService.findDealer(
						marketMandantEO.getMarketMandantId(),
						aDealerNumber,
						aWebdacOic,
						true);
			}
		}

		return externalSystemTOHelper.fillC1stLoginDataOTO(
				new BCcgdC1stLoginDataOTO(),
				marketEO,
				mandantEO,
				dealerId);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiC1stWorkflowDataOTO getC1stWorkflowData(BCiC1stRequestDataTO aC1stRequestDataTO) {

		BCnC1stRequestType requestType = aC1stRequestDataTO.getRequestType();
		if (BCnC1stRequestType.HOME.equals(requestType)) {
			BCiC1stWorkflowDataOTO c1stWorkflowDataOTO = externalSystemTOHelper.fillC1stWorkflowDataOTO(
					new BCcgdC1stWorkflowDataOTO(),
					BCnC1stWorkflowType.HOME,
					null,
					null,
					null,
					null);

			return c1stWorkflowDataOTO;
		}

		String externalCustomerIdent = aC1stRequestDataTO.getExternalCustomerIdent();
		String customerTypeCode = aC1stRequestDataTO.getCustomerTypeCode();
		BCcDataId mandantId = aC1stRequestDataTO.getMandantId();

		if (StringUtils.isEmpty(externalCustomerIdent) || StringUtils.isEmpty(customerTypeCode)) {
			throw new IllegalArgumentException("Mandantory field is missing!");
		}

		BCnC1stCustomerType customerType = BCnC1stCustomerType.findItem(customerTypeCode);
		if (customerType == null) {
			return resolveC1stErrorHome(
					BCnMessageType.WARNING,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STNATIOANALIDENTNOTFOUND, customerTypeCode));

		}
		if (!BCnC1stCustomerType.B2B.equals(customerType)) {
			return resolveC1stErrorHome(
					BCnMessageType.WARNING,
					BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1SUNSUPPORTEDCUSTOMERTYPE, customerTypeCode));
		}

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiExternalC1stProvider c1stProvider = getExternalProviderManager().getC1stProvider();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(sessionUser.getCurrentMarketId());
		BCiExternalC1stProvider.BCiCustomerRequestResult customerRequestResult = c1stProvider.resolveCustomer(
				sessionUser,
				marketEO.getMarketId(),
				externalCustomerIdent,
				BCnC1stRequestType.PROTOCOL_SOLICITATION.equals(requestType));
		BCcDataId customerId = customerRequestResult.getCustomerId();
		BCnCustomerRequestErrorType errorType = customerRequestResult.getErrorType();
		if (customerId == null || errorType != null) {
			String errorMessage = customerRequestResult.getErrorMessage();
			if (errorMessage != null) {
				return resolveC1stErrorHome(BCnMessageType.ERROR, errorMessage);
			}
			if (BCnCustomerRequestErrorType.GENERAL.equals(errorType)) {
				return resolveC1stErrorHome(
						BCnMessageType.ERROR,
						BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STTECHNICALERROR));
			}
			return resolveC1stErrorHome(
					BCnMessageType.ERROR,
					BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STNATIOANALIDENTNOTFOUND1));

		}

		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);

		if (BCnC1stRequestType.CUSTOMER.equals(requestType)) {
			BCnPermissionLevel protocolListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolListViewingPermissionLevel(
					sessionUser,
					customerEO.getCustomerId());
			if (BCnPermissionLevel.ENABLED.equals(protocolListViewingPermissionLevel)) {
				BCiC1stWorkflowDataOTO workflowDataOTO = externalSystemTOHelper.fillC1stWorkflowDataOTO(
						new BCcgdC1stWorkflowDataOTO(),
						BCnC1stWorkflowType.CUSTOMER_PROTOCOLS,
						customerEO,
						null,
						null,
						null);
				return workflowDataOTO;
			}
		}
		else {
			BCcMarketMandantEO marketMandantEO = mandantId != null ? marketEO.getMarketMandantCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getMandant().getMandantId(), mandantId))
					.findFirst()
					.orElse(null)
					: null;

			if (marketMandantEO == null) {
				BCiMessageOTO messageOTO = externalSystemTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.WARNING,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STMANDANTISNOTSUPPORTEDINMARKET,
								customerTypeCode));

				BCiC1stWorkflowDataOTO workflowDataOTO = externalSystemTOHelper.fillC1stWorkflowDataOTO(
						new BCcgdC1stWorkflowDataOTO(),
						BCnC1stWorkflowType.LOGOUT,
						null,
						null,
						null,
						messageOTO);
				return workflowDataOTO;
			}

			BCcDealerEO dealerEO = null;
			if (aC1stRequestDataTO.getDealerNumber() != null) {
				BCcDataId dealerId = dealerCoreService.findDealer(
						marketMandantEO.getMarketMandantId(),
						aC1stRequestDataTO.getDealerNumber(),
						aC1stRequestDataTO.getWebdacOic(),
						true);
				if (dealerId == null) {
					return resolveC1stErrorHome(
							BCnMessageType.ERROR,
							BCsLocalizator.getText(
									BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STDEALERNOTFOUND,
									aC1stRequestDataTO.getDealerNumber()));
				}

				dealerEO = dealerDAO.getDealer(dealerId, LockMode.NONE);
			}
			BCcProtocolEO protocolEO = null;
			if (aC1stRequestDataTO.getProtocolCode() != null) {
				protocolEO = protocolDAO.findProtocol(marketMandantEO.getMarketMandantId(), aC1stRequestDataTO.getProtocolCode());

				if (protocolEO == null) {
					BCcExternalProtocolEO externalProtocolEO = protocolDAO.findExternalProtocol(
							marketMandantEO.getMarketMandantId(),
							BCnExternalSystemType.C1ST.getItemCode(),
							aC1stRequestDataTO.getProtocolCode());
					if (externalProtocolEO != null) {
						protocolEO = externalProtocolEO.getProtocol();
						getLog().info("C1st protocol has been found for external ident [" + aC1stRequestDataTO.getProtocolCode() + "]!");
					}
					else {
						return resolveC1stErrorHome(
								BCnMessageType.ERROR,
								BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STPROTOCOLNOTFOUN));
					}
				}
			}

			if (requestType.getOpportunityType() != null) {
				c1stProvider.createOrUpdateOpportunity(
						sessionUser,
						requestType.getOpportunityType(),
						marketMandantEO.getMarketMandantId(),
						customerEO.getCustomerId(),
						dealerEO != null ? dealerEO.getDealerId() : null,
						protocolEO != null ? protocolEO.getProtocolId() : null,
						aC1stRequestDataTO.getOpportunityCode(),
						aC1stRequestDataTO.getOpportunityName());
			}

			if (BCnC1stRequestType.PROTOCOL_SOLICITATION.equals(requestType)) {
				if (customerEO.getMasterCustomer() != null) {
					return resolveC1stErrorHome(
							BCnMessageType.WARNING,
							BCsLocalizator.getText(BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STSOLICITATIONCUSTOMERISSUBSIDIARY,
									customerEO.getCustomerLegalName(), customerEO.getMasterCustomer().getCustomerLegalName()));
				}

				BCnPermissionLevel protocolSolicitationCreationPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationCreationPermissionLevel(
						sessionUser,
						customerId,
						dealerEO != null ? dealerEO.getDealerId() : null,
						null);
				if (BCnPermissionLevel.ENABLED.equals(protocolSolicitationCreationPermissionLevel)) {
					BCiC1stWorkflowDataOTO workflowDataOTO = externalSystemTOHelper.fillC1stWorkflowDataOTO(
							new BCcgdC1stWorkflowDataOTO(),
							BCnC1stWorkflowType.PROTOCOL_SOLICITATION,
							customerEO,
							null,
							dealerEO,
							null);
					return workflowDataOTO;
				}
			}
			else if (BCnC1stRequestType.NEW_PROTOCOL.equals(requestType)) {
				BCnPermissionLevel protocolListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolListViewingPermissionLevel(
						sessionUser,
						customerEO.getCustomerId());
				if (BCnPermissionLevel.ENABLED.equals(protocolListViewingPermissionLevel)) {
					BCiC1stWorkflowDataOTO workflowDataOTO = externalSystemTOHelper.fillC1stWorkflowDataOTO(
							new BCcgdC1stWorkflowDataOTO(),
							BCnC1stWorkflowType.CUSTOMER_PROTOCOLS,
							customerEO,
							null,
							null,
							null);
					return workflowDataOTO;
				}
			}
			else if (BCnC1stRequestType.PROTOCOL_EXTENSION.equals(requestType) || BCnC1stRequestType.PROTOCOL_RENEWAL.equals(requestType)
					|| BCnC1stRequestType.PROTOCOL_CHANGE_REQUEST.equals(requestType)) {
				if (protocolEO == null) {
					return resolveC1stErrorHome(
							BCnMessageType.ERROR,
							BCsLocalizator.getText(BCrgPSAFSBundle.XTERNALSYSTEM_FACADE_C1STPROTOCOLNOTFOUND));
				}

				BCnPermissionLevel protocolViewingPermissionLevel = protocolSecurityResolver.resolveProtocolViewingPermissionLevel(
						sessionUser,
						protocolEO.getProtocolId());

				if (BCnPermissionLevel.ENABLED.equals(protocolViewingPermissionLevel)) {
					BCiC1stWorkflowDataOTO workflowDataOTO = externalSystemTOHelper.fillC1stWorkflowDataOTO(
							new BCcgdC1stWorkflowDataOTO(),
							BCnC1stWorkflowType.PROTOCOL,
							customerEO,
							protocolEO,
							null,
							null);
					return workflowDataOTO;
				}
			}
			else {
				throw new IllegalArgumentException("Unsupported request [" + requestType + "]");
			}
		}

		String message;
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerEO.getCustomerCareType())) {
			message = BCsLocalizator.getText(
					BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STNOTACCESSIBLELOCALCUSTOMER,
					customerEO.getCustomerNationalIdent());
		}
		else if (BCnCustomerCareType.DEALER.equals(customerEO.getCustomerCareType())) {
			message = BCsLocalizator.getText(
					BCrgPSAFSBundle.EXTERNALSYSTEM_FACADE_C1STNOTACCESSIBLENATIONALCUSTOMER,
					customerEO.getCustomerNationalIdent());
		}
		else {
			throw new IllegalArgumentException("Unsupported customer care type [" + customerEO.getCustomerCareType() + "]!");
		}

		BCiMessageOTO messageOTO = externalSystemTOHelper.fillMessageOTO(
				new BCcgdMessageOTO(),
				BCnMessageType.WARNING,
				message);

		BCiC1stWorkflowDataOTO c1stWorkflowDataOTO = externalSystemTOHelper.fillC1stWorkflowDataOTO(
				new BCcgdC1stWorkflowDataOTO(),
				BCnC1stWorkflowType.HOME,
				null,
				null,
				null,
				messageOTO);

		return c1stWorkflowDataOTO;
	}

	private BCiC1stWorkflowDataOTO resolveC1stErrorHome(BCnMessageType aMessageType, String aMessage) {

		BCiMessageOTO messageOTO = externalSystemTOHelper.fillMessageOTO(
				new BCcgdMessageOTO(),
				aMessageType,
				aMessage);

		BCiC1stWorkflowDataOTO c1stWorkflowDataOTO = externalSystemTOHelper.fillC1stWorkflowDataOTO(
				new BCcgdC1stWorkflowDataOTO(),
				BCnC1stWorkflowType.HOME,
				null,
				null,
				null,
				messageOTO);
		return c1stWorkflowDataOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.SCHEDULE_EXTERNAL_SYSTEM_DATA_EXPORT)
	public BCiExternalSystemExportSchedulerOTO getExternalSystemExportScheduler() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = externalSystemSecurityResolver.resolveExternalSystemDataExportSecurityCondition(
				sessionUser,
				null);

		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition());
		BCcMandantEO mandantEO = resolveDefaultMandant(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition(), marketEO);

		BCnPermissionLevel marketFieldPermissionLevel = externalSystemSecurityResolver.resolveExternalSystemDataExportMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = externalSystemSecurityResolver.resolveExternalSystemDataExportMandantFieldPermissionLevel(
				sessionUser,
				null);

		BCiExternalSystemExportSchedulerOTO externalSystemExportSchedulerOTO = externalSystemTOHelper.fillExternalSystemExportSchedulerOTO(
				new BCcgdExternalSystemExportSchedulerOTO(),
				marketEO,
				mandantEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel);
		return externalSystemExportSchedulerOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.SCHEDULE_EXTERNAL_SYSTEM_DATA_EXPORT)
	public String getScheduleExternalSystemDataExportAsyncProcess(BCiExternalSystemExportSchedulerITO aExternalSystemExportSchedulerITO) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCcDataId> marketMandantList = resolveMarketMandantListForExport(sessionUser, aExternalSystemExportSchedulerITO);
		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				scheduleInternalDataExport(
						sessionUser,
						aExternalSystemExportSchedulerITO.getExportType().getExternalSystemType(),
						marketMandantList,
						aExternalSystemExportSchedulerITO.isOnlyActiveOrApprovedProtocolsIncluded(),
						aExternalSystemExportSchedulerITO.isExportFullCustomerHierarchy(),
						aExternalSystemExportSchedulerITO.isIncludeHistoricCustomerRelations(),
						aProcessTask));

		return pId;
	}

	private void scheduleInternalDataExport(
			BCiSessionUser aSessionUser,
			BCnExternalSystemType aExternalSystemType,
			List<BCcDataId> aMarketMandantIdList,
			boolean aOnlyActiveOrApprovedProtocolsIncluded,
			boolean aExportFullCustomerHierarchy,
			boolean aIncludeHistoricCustomerRelations,
			BCcProcessTask<BCcDataId> aProcessTask) {

		if (BCnExternalSystemType.IFDB.equals(aExternalSystemType)) {
			BCiExternalIfdbProvider ifdbProvider = getExternalProviderManager().getIfdbProvider();
			ifdbProvider.scheduleInternalDataExport(
					aSessionUser,
					aMarketMandantIdList,
					aOnlyActiveOrApprovedProtocolsIncluded,
					aExportFullCustomerHierarchy,
					aIncludeHistoricCustomerRelations,
					aProcessTask);
		}
		else if (BCnExternalSystemType.RECLID.equals(aExternalSystemType)) {
			BCiExternalReclidProvider reclidProvider = getExternalProviderManager().getReclidProvider();
			reclidProvider.scheduleInternalDataExport(aSessionUser, aMarketMandantIdList, aOnlyActiveOrApprovedProtocolsIncluded, aProcessTask);
		}
		else {
			throw new IllegalArgumentException("Unsupported external system [" + aExternalSystemType + "]");
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.SCHEDULE_EXTERNAL_IFDB_INIT_DATA_EXPORT)
	public void scheduleExternalIfdbInitDataExport(boolean aOnlyActiveOrApprovedProtocolsIncluded) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
				null, null, true, null, null, null);

		if (systemConfigurationList.isEmpty()) {
			return;
		}

		List<BCcDataId> marketMandantIdList = systemConfigurationList.stream()
				.map(BCiMarketMandantDependentEO::getMarketMandantId)
				.collect(Collectors.toList());

		BCiExternalIfdbProvider ifdbProvider = getExternalProviderManager().getIfdbProvider();
		ifdbProvider.scheduleInternalDataExport(
				getSessionUser(),
				marketMandantIdList,
				aOnlyActiveOrApprovedProtocolsIncluded,
				false,
				false,
				null);
	}

	private List<BCcDataId> resolveMarketMandantListForExport(
			BCiSessionUser aSessionUser,
			BCiExternalSystemExportSchedulerITO aExternalSystemExportSchedulerITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnExternalSystemExportType exportType = aExternalSystemExportSchedulerITO.getExportType();

		BCcExternalSystemEO externalSystemEO = resolveExternalSystem(exportType);
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = externalSystemSecurityResolver.resolveExternalSystemDataExportSecurityCondition(
				aSessionUser,
				externalSystemEO.getExternalSystemId());

		BCcDataId marketId = aExternalSystemExportSchedulerITO.getMarketId();
		List<BCcDataId> marketMandantIdList = new ArrayList<>();

		if (BCnExternalSystemExportType.IFDB.equals(exportType)) {
			if (aExternalSystemExportSchedulerITO.isExportFullCustomerHierarchy()) {
				List<BCcMarketMandantEO> marketMandantList = systemDAO.getMarketMandantList(
						marketMandantSecurityCondition.getMarketMandantCondition(),
						null);
				marketMandantIdList = marketMandantList.stream().map(BCcMarketMandantEO::getMarketMandantId).collect(Collectors.toList());

				return marketMandantIdList;
			}
		}

		if (aExternalSystemExportSchedulerITO.isExportFullCustomerHierarchy()
				|| aExternalSystemExportSchedulerITO.isIncludeHistoricCustomerRelations()) {
			throw new IllegalArgumentException("Historic relations are not supported");
		}

		for (BCcDataId mandantId : aExternalSystemExportSchedulerITO.getMandantList()) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketId, mandantId);
			validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

			marketMandantIdList.add(marketMandantEO.getMarketMandantId());
		}

		return marketMandantIdList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.SCHEDULE_EXTERNAL_SYSTEM_DATA_EXPORT)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketListForExport(BCnExternalSystemExportType aExportType) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcExternalSystemEO externalSystemEO = resolveExternalSystem(aExportType);
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = externalSystemSecurityResolver.resolveExternalSystemDataExportSecurityCondition(
				sessionUser,
				externalSystemEO.getExternalSystemId());

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.SCHEDULE_EXTERNAL_SYSTEM_DATA_EXPORT)
	public List<BCiMandantKeyValueOTO> getAvailableMandantListForExport(BCcDataId aMarketId, BCnExternalSystemExportType aExportType) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcExternalSystemEO externalSystemEO = resolveExternalSystem(aExportType);
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = externalSystemSecurityResolver.resolveExternalSystemDataExportSecurityCondition(
				sessionUser,
				externalSystemEO.getExternalSystemId());

		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;
	}

	private BCcExternalSystemEO resolveExternalSystem(BCnExternalSystemExportType aExportType) {

		BCnExternalSystemType externalSystemType = aExportType.getExternalSystemType();
		if (externalSystemType == null) {
			throw new IllegalArgumentException("Unsupported expor type [" + aExportType + "]");
		}

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(externalSystemType.getItemCode());
		return externalSystemEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.SCHEDULE_EXTERNAL_FAD_INIT_DATA_EXPORT)
	public String getScheduleExternalFadInitDataExportAsyncProcess() {

		BCiSessionUser sessionUser = getSessionUser();
		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				getExternalProviderManager().getFadProvider().scheduleInternalDataExport(sessionUser));

		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.VIEW_EXTERNAL_SYSTEM_LOG_LIST)
	public BCiExternalSystemLogBrowseViewOTO getExternalSystemLogBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		BCiGeneralMarketMandantSecurityCondition externalSystemLogSecurityCondition = externalSystemSecurityResolver.resolveExternalSystemLogSecurityCondition(
				sessionUser);

		List<BCiExternalSystemLogItemOTO> externalSystemLogItemList = externalSystemDAO.getExternalSystemLogItemList(
				aDataFilter, externalSystemLogSecurityCondition.getMarketMandantCondition());
		Long externalSystemLogItemCount = externalSystemDAO.getExternalSystemLogItemCount(
				aDataFilter,
				externalSystemLogSecurityCondition.getMarketMandantCondition());

		BCnPermissionLevel externalSystemLogListExportPermissionLevel =
				externalSystemSecurityResolver.resolveExternalSystemLogListExportPermissionLevel(sessionUser);

		BCiExternalSystemLogBrowseViewOTO userBrowseViewOTO = externalSystemTOHelper.fillExternalSystemLogBrowseViewOTO(
				new BCcgdExternalSystemLogBrowseViewOTO(),
				externalSystemLogItemList,
				externalSystemLogItemCount,
				externalSystemLogListExportPermissionLevel);
		return userBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.VIEW_EXTERNAL_SYSTEM_LOG_LIST)
	public BCiGridConfigurationOTO modifyExternalSystemLogGridConfiguration(
			BCnExternalSystemLogGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_SYSTEM_LOG_LIST)
	public String getExternalSystemLogBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createExportLogBrowseExport(aFilter, aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createExportLogBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		BCiGeneralMarketMandantSecurityCondition externalSystemLogSecurityCondition = externalSystemSecurityResolver.resolveExternalSystemLogSecurityCondition(
				sessionUser);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return externalSystemDAO.getExternalSystemLogItemList(aFilter, externalSystemLogSecurityCondition.getMarketMandantCondition());
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return externalSystemDAO.getExternalSystemLogItemCount(aFilter, externalSystemLogSecurityCondition.getMarketMandantCondition());
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.VIEW_EXTERNAL_SYSTEM_LOG_LIST)
	public String getExternalSystemLogItemOperationResult(BCcDataId aExternalSystemLogItemId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcExternalSystemLogItemEO externalSystemLogItemEO = getDaoManager().getExternalSystemDAO().getExternalSystemLogItem(
				aExternalSystemLogItemId,
				LockMode.NONE);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = externalSystemSecurityResolver.resolveExternalSystemLogSecurityCondition(
				sessionUser);
		if (externalSystemLogItemEO.getMarketMandant() != null) {
			validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), externalSystemLogItemEO.getMarketMandant());
		}
		else if (externalSystemLogItemEO.getMarket() != null) {
			validateMarket(marketMandantSecurityCondition.getMarketMandantCondition(), externalSystemLogItemEO.getMarket());
		}

		String operationResult = StringUtils.isNotEmpty(externalSystemLogItemEO.getOperationResult())
				? externalSystemLogItemEO.getOperationResult()
				: StringUtils.EMPTY;

		return operationResult;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.UPDATE_EXTERNAL_ARCAD_DATA)
	public void updateExternalArcadData() {
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		getExternalProviderManager().getArcadProvider().updateExternalArcadData(getSessionUser(), processTask);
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_GEOS_DATA)
	public void importExternalGeosData() {
		BCiSessionUser sessionUser = getSessionUser();
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();

		BCiExternalGeosProvider geosProvider = getExternalProviderManager().getGeosProvider();
		geosProvider.importExternalData(sessionUser, processTask);

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_FPC_DATA)
	public void importExternalFpcData() {
		BCiSessionUser sessionUser = getSessionUser();
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();

		BCiExternalFpcProvider fpcProvider = getExternalProviderManager().getFpcProvider();
		fpcProvider.importExternalData(sessionUser, processTask);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_CRONOS_DATA)
	public void importExternalCronosData() {
		BCiSessionUser sessionUser = getSessionUser();
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();

		BCiExternalCronosProvider cronosProvider = getExternalProviderManager().getCronosProvider();

		cronosProvider.importExternalData(sessionUser, processTask);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_CRONOS_DATA)
	public void executeExternalCronosAfterImportOperation() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiExternalCronosProvider cronosProvider = getExternalProviderManager().getCronosProvider();

		cronosProvider.executeAfterImportOperation(sessionUser);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_ISIS_DATA)
	public void importExternalIsisData() {
		BCiSessionUser sessionUser = getSessionUser();
		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();

		BCiExternalIsisProvider isisProvider = getExternalProviderManager().getIsisProvider();

		isisProvider.importExternalData(sessionUser, processTask);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_RECLID_DATA)
	public void exportExternalReclidData() {

		BCiExternalReclidProvider reclidProvider = getExternalProviderManager().getReclidProvider();

		exportInternalData(getSessionUser(), reclidProvider);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_RECLID_DATA)
	public void exportExternalOptimizedReclidData() {

		BCiExternalReclidProvider reclidProvider = getExternalProviderManager().getReclidProvider();

		executeExportDataProcess(getSessionUser(), reclidProvider, reclidProvider::exportInternalOptimizedData);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_IFDB_DATA)
	public void exportExternalIfdbData() {

		BCiExternalIfdbProvider ifdbProvider = getExternalProviderManager().getIfdbProvider();

		exportInternalData(getSessionUser(), ifdbProvider);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_FT_DATA)
	public void exportExternalFtData() {

		BCiExternalFtProvider ftProvider = getExternalProviderManager().getFtProvider();

		exportInternalData(getSessionUser(), ftProvider);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_FAD_DATA)
	public void exportExternalFadData() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiExternalFadProvider fadProvider = getExternalProviderManager().getFadProvider();

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		BCcExternalSystemLogEO lastExternalSystemLogEO = externalSystemDAO.findLastExternalSystemLog(
				fadProvider.getExternalSystemId(),
				BCnExternalSystemOperationType.DATA_EXPORT,
				null,
				null);
		if (lastExternalSystemLogEO == null) {
			fadProvider.scheduleInternalDataExport(sessionUser);
		}

		fadProvider.exportInternalData(sessionUser);
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_EXTERNAL_FAD_DATA)
	public String getImportExternalFadDataAsyncProcess() {
		BCiSessionUser sessionUser = getSessionUser();
		BCiExternalFadProvider fadProvider = getExternalProviderManager().getFadProvider();

		String pId = getAsyncProcessExecutor().createAsyncProcessTask(
				(BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> fadProvider.importExternalData(sessionUser, aProcessTask));
		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_DIALOG_DATA)
	public void exportExternalDialogData() {

		BCiExternalDialogProvider dialogProvider = getExternalProviderManager().getDialogProvider();

		exportInternalData(getSessionUser(), dialogProvider);
	}

	private void exportInternalData(BCiSessionUser aSessionUser, BCiExternalCommonProvider aExternalCommonProvider) {

		executeExportDataProcess(aSessionUser, aExternalCommonProvider, aExternalCommonProvider::exportInternalData);
	}

	private void executeExportDataProcess(
			BCiSessionUser aSessionUser, BCiExternalCommonProvider aExternalCommonProvider,
			BiConsumer<BCiSessionUser, BCcDataId> aExportProcess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(aExternalCommonProvider.getExternalSystemId());
		String externalSystemCode = externalSystemEO.getExternalSystemCode();
		List<BCcDataId> marketMandantIdList = externalSystemEO.getExternalSystemConfigurationCollection().stream()
				.filter(BCcExternalSystemConfigurationEO::isExportProcessingSupported)
				.map(BCiMarketMandantDependentEO::getMarketMandantId)
				.collect(Collectors.toList());

		getParallelStreamProvider().executeParallelOperations(marketMandantIdList, aMarketMandantId -> {
			try {
				aExportProcess.accept(aSessionUser, aMarketMandantId);
			}
			catch (Throwable aException) {
				getLog().error("The data export has failed [" + aMarketMandantId + "]!", aException);
			}

		}, aMarketMandantId -> externalSystemCode + " export " + aMarketMandantId);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_C1ST_DATA)
	public void exportExternalC1stData() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCiExternalC1stProvider c1stProvider = getExternalProviderManager().getC1stProvider();

		BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(c1stProvider.getExternalSystemId());

		getParallelStreamProvider().executeParallelOperations(
				externalSystemEO.getExternalSystemConfigurationCollection().stream()
						.filter(BCcExternalSystemConfigurationEO::isExportProcessingSupported)
						.map(BCiMarketMandantDependentEO::getMarketMandant)
						.map(BCiMarketDependentEO::getMarketId).collect(Collectors.toSet()),
				e -> {
					try {
						c1stProvider.exportData(sessionUser, e);
					}
					catch (Throwable aException) {
						getLog().error("The data export has failed [" + e + "]!", aException);
					}
				},
				aDataId -> "C1st export");

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.EXPORT_EXTERNAL_C1ST_INIT_DATA)
	public String getExportC1stInitDataAsyncProcess(BCnCustomerCareType aCustomerCareType, boolean aIsOnlyActiveOrApprovedProtocols) {
		BCiSessionUser sessionUser = getSessionUser();
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				exportC1stInitData(
						sessionUser,
						sessionUser.getCurrentMarketId(),
						aCustomerCareType,
						aIsOnlyActiveOrApprovedProtocols,
						aProcessTask));
		return pId;
	}

	private BCcDataId exportC1stInitData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCnCustomerCareType aCustomerCareType,
			boolean aIsOnlyActiveOrApprovedProtocol,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiExternalC1stProvider c1stProvider = getExternalProviderManager().getC1stProvider();
		BCcDataId documentId = c1stProvider.exportInitData(
				aSessionUser,
				aMarketId,
				aCustomerCareType,
				aIsOnlyActiveOrApprovedProtocol,
				aProcessTask);
		if (aProcessTask != null) {
			aProcessTask.setData(documentId);
		}
		return documentId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForExternalSystemLog() {

		BCiGeneralMarketMandantSecurityCondition externalSystemLogSecurityCondition =
				externalSystemSecurityResolver.resolveExternalSystemLogSecurityCondition(getSessionUser());

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				externalSystemLogSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantListExternalSystemLog() {

		BCiGeneralMarketMandantSecurityCondition externalSystemLogSecurityCondition =
				externalSystemSecurityResolver.resolveExternalSystemLogSecurityCondition(getSessionUser());

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				externalSystemLogSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}

}