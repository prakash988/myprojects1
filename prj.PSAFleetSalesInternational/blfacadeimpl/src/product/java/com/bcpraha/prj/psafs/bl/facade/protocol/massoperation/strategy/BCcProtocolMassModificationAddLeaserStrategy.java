package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import java.util.Date;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDescriptorMessageCodeType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCcProtocolMassOperationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationAddLeasersDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationAddLeasersDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationAddLeasersDataOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAddLeaserMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationAddLeaserStrategy}
 * </p>
 * <p>
 * Description: Protocol mass modification add leaser strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.06.2024 13:23
 */
@Component
public class BCcProtocolMassModificationAddLeaserStrategy extends BCcAbstractProtocolMassModificationStrategy
		implements BCiProtocolMassModificationStrategy {

	/**
	 * Resolves the protocol mass modification add leasers data OTO
	 *
	 * @param aSessionUser session user
	 * @param aProtocolAddLeaserMassModificationEO protocol add leaser mass modification EO
	 * @return protocol mass modification add leasers data OTO
	 */
	public BCiProtocolMassModificationAddLeasersDataOTO resolveProtocolMassModificationAddLeaserData(
			BCiSessionUser aSessionUser,
			BCcProtocolAddLeaserMassModificationEO aProtocolAddLeaserMassModificationEO) {

		BCcDataId protocolMassOperationId = aProtocolAddLeaserMassModificationEO.getProtocolMassOperationId();

		BCiProtocolSecurityResolver protocolSecurityResolver = getProtocolSecurityResolver();

		BCnPermissionLevel validSinceFieldPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationAddLeasersValidSinceFieldPermissionLevel(
						aSessionUser,
						protocolMassOperationId);
		BCnPermissionLevel validUntilFieldPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationAddLeasersValidUntilFieldPermissionLevel(
						aSessionUser,
						protocolMassOperationId);
		BCnPermissionLevel leaserListFieldPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationAddLeasersLeaserListFieldPermissionLevel(
						aSessionUser,
						protocolMassOperationId);

		BCcProtocolMassOperationTOHelper protocolMassOperationTOHelper = getProtocolMassOperationTOHelper();

		BCiProtocolMassModificationAddLeasersDataOTO protocolMassModificationAddLeasersDataOTO =
				protocolMassOperationTOHelper.fillProtocolMassModificationAddLeasersDataOTO(
						new BCcgdProtocolMassModificationAddLeasersDataOTO(),
						aProtocolAddLeaserMassModificationEO,
						resolveMinimalProtocolMassModificationAddLeasersValidSince(),
						resolveMaximalProtocolMassModificationAddLeasersValidSince(),
						resolveMinimalProtocolMassModificationAddLeasersValidUntil(),
						resolveMaximalProtocolMassModificationAddLeasersValidUntil(),
						validSinceFieldPermissionLevel,
						validUntilFieldPermissionLevel,
						leaserListFieldPermissionLevel);

		return protocolMassModificationAddLeasersDataOTO;
	}

	/**
	 * Modifies protocol add leaser mass modification
	 *
	 * @param aSessionUser session user
	 * @param aProtocolAddLeaserMassModificationEO protocol add leaser mass modification EO
	 * @param aAddLeasersDataITO add leasers data ITO
	 * @return is changed flag
	 */
	public boolean modifyProtocolAddLeaserMassModification(
			BCiSessionUser aSessionUser,
			BCcProtocolAddLeaserMassModificationEO aProtocolAddLeaserMassModificationEO,
			BCiProtocolMassModificationAddLeasersDataITO aAddLeasersDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId protocolMassOperationId = aProtocolAddLeaserMassModificationEO.getProtocolMassOperationId();

		BCiProtocolSecurityResolver protocolSecurityResolver = getProtocolSecurityResolver();

		Date validSince = aAddLeasersDataITO.getValidSince() != null ? normalizeValidSince(aAddLeasersDataITO.getValidSince()) : null;
		Date validUntil = aAddLeasersDataITO.getValidUntil() != null ? normalizeValidUntil(aAddLeasersDataITO.getValidUntil()) : null;

		validateDate(
				validSince,
				resolveMinimalProtocolMassModificationAddLeasersValidSince(),
				resolveMaximalProtocolMassModificationAddLeasersValidSince(),
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_ADD_LEASERS_DATA_OTO.VALID_SINCE);

		validateDate(
				validUntil,
				resolveMinimalProtocolMassModificationAddLeasersValidUntil(),
				resolveMaximalProtocolMassModificationAddLeasersValidUntil(),
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_ADD_LEASERS_DATA_OTO.VALID_UNTIL);


		if (validSince != null && validUntil != null && validSince.after(validUntil)) {
			throw new BCxInvalidDataException("The \"valid since\" date has to be before \"valid until\" date!");
		}

		boolean isChanged = validateAndUpdateValue(
				validSince,
				aProtocolAddLeaserMassModificationEO.getValidSince(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.VALID_SINCE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolMassModificationAddLeasersValidSinceFieldPermissionLevel(
						aSessionUser,
						protocolMassOperationId),
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_ADD_LEASERS_DATA_OTO.VALID_SINCE,
				aProtocolAddLeaserMassModificationEO::setValidSince,
				false);

		isChanged = validateAndUpdateValue(
				validUntil,
				aProtocolAddLeaserMassModificationEO.getValidUntil(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.VALID_UNTIL_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolMassModificationAddLeasersLeaserListFieldPermissionLevel(
						aSessionUser,
						protocolMassOperationId),
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_ADD_LEASERS_DATA_OTO.VALID_UNTIL,
				aProtocolAddLeaserMassModificationEO::setValidUntil,
				isChanged);

		// leasers update
		BCnPermissionLevel leaserListFieldPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationAddLeasersLeaserListFieldPermissionLevel(
						aSessionUser,
						protocolMassOperationId);

		Map<BCcDataId, BCcProtocolMassModificationLeaserEO> leaserMap =
				aProtocolAddLeaserMassModificationEO.getProtocolMassModificationLeaserCollection().stream()
						.collect(Collectors.toMap(
								protocolMassModificationLeaserEO -> protocolMassModificationLeaserEO.getLeaserCustomer().getCustomerId(),
								protocolMassModificationLeaserEO -> protocolMassModificationLeaserEO));

		for (BCcDataId leaserId : aAddLeasersDataITO.getLeaserIdList()) {
			BCcProtocolMassModificationLeaserEO protocolMassModificationLeaserEO = leaserMap.remove(leaserId);
			if (protocolMassModificationLeaserEO == null) {
				if (!BCnPermissionLevel.ENABLED.equals(leaserListFieldPermissionLevel)) {
					throw new BCxInvalidDataException(
							"The \"" + BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_ADD_LEASERS_DATA_OTO.LEASER_LIST
									+ "\" can't be modified!");
				}

				BCcCustomerEO leaserCustomerEO = customerDAO.getCustomer(leaserId, LockMode.NONE);

				validateLeaser(aProtocolAddLeaserMassModificationEO.getMarket(), leaserCustomerEO);

				BCcProtocolMassModificationLeaserEO newProtocolMassModificationLeaserEO = new BCcProtocolMassModificationLeaserEO();
				newProtocolMassModificationLeaserEO.setLeaserCustomer(leaserCustomerEO);
				newProtocolMassModificationLeaserEO.setProtocolMassOperation(aProtocolAddLeaserMassModificationEO);
				protocolDAO.insertProtocolMassModificationLeaser(newProtocolMassModificationLeaserEO);
				isChanged = true;
			}
		}

		if (!leaserMap.isEmpty() && !BCnPermissionLevel.ENABLED.equals(leaserListFieldPermissionLevel)) {
			throw new BCxInvalidDataException(
					"The \"" + BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_ADD_LEASERS_DATA_OTO.LEASER_LIST
							+ "\" can't be modified!");
		}

		for (BCcProtocolMassModificationLeaserEO protocolMassModificationLeaserEO : leaserMap.values()) {
			protocolDAO.deleteProtocolMassModificationLeaser(protocolMassModificationLeaserEO);
			isChanged = true;
		}

		return isChanged;
	}

	@Override
	public BCiMessageOTO validateProtocolMassOperationForExecution(BCcProtocolMassOperationEO aProtocolMassOperation) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcProtocolAddLeaserMassModificationEO protocolAddLeaserMassModificationEO =
				protocolDAO.getProtocolAddLeaserMassModification(aProtocolMassOperation.getProtocolMassOperationId(), LockMode.NONE);

		BCiMessageOTO messageOTO = validateFieldValueWithoutThrowing(
				protocolAddLeaserMassModificationEO.getValidSince(),
				aValidSince -> validateDate(
						aValidSince,
						resolveMinimalProtocolMassModificationAddLeasersValidSince(),
						resolveMaximalProtocolMassModificationAddLeasersValidSince(),
						BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_ADD_LEASERS_DATA_OTO.VALID_SINCE),
				BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLMASSOPERATION_FACADE_PROTOCOLADDLEASERMASSMODIFICAT));

		if (messageOTO != null) {
			return messageOTO;
		}

		messageOTO = validateFieldValueWithoutThrowing(
				protocolAddLeaserMassModificationEO.getValidUntil(),
				aValidUntil -> validateDate(
						aValidUntil,
						resolveMinimalProtocolMassModificationAddLeasersValidUntil(),
						resolveMaximalProtocolMassModificationAddLeasersValidUntil(),
						BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_ADD_LEASERS_DATA_OTO.VALID_UNTIL),
				BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLMASSOPERATION_FACADE_PROTOCOLADDLEASERMASSMODIFICAT1));

		if (messageOTO != null) {
			return messageOTO;
		}

		for (BCcProtocolMassModificationLeaserEO protocolMassModificationLeaserEO
				: protocolAddLeaserMassModificationEO.getProtocolMassModificationLeaserCollection()) {

			BCcCustomerEO leaserCustomerEO = customerDAO.getCustomer(
					protocolMassModificationLeaserEO.getLeaserCustomer().getCustomerId(),
					LockMode.NONE);

			messageOTO = validateDataWithoutThrowing(
					leaserCustomerEO,
					aLeaserCustomer -> validateLeaser(protocolAddLeaserMassModificationEO.getMarket(), aLeaserCustomer),
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLMASSOPERATION_FACADE_PROTOCOLMASSMODIFICATIONLEASER,
							leaserCustomerEO.getCustomerLegalName()));

			if (messageOTO != null) {
				return messageOTO;
			}
		}

		return messageOTO;
	}

	private Date resolveMinimalProtocolMassModificationAddLeasersValidSince() {
		return null;
	}

	private Date resolveMaximalProtocolMassModificationAddLeasersValidSince() {
		return null;
	}

	private Date resolveMinimalProtocolMassModificationAddLeasersValidUntil() {
		return null;
	}

	private Date resolveMaximalProtocolMassModificationAddLeasersValidUntil() {
		return null;
	}

	private void validateLeaser(BCcMarketEO aMarketEO, BCcCustomerEO aCustomerEO) {

		BCsFacadeValidationUtils.validateMarketContext(aMarketEO, aCustomerEO);
		if (!aCustomerEO.isLeaser()) {
			throw new IllegalArgumentException("Invalid customer [" + aCustomerEO.getCustomerId() + "]. Customer is not a leaser!!");
		}
	}

	@Override
	public void executeProtocolModification(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolCoreService protocolCoreService = getProtocolCoreService();
		BCiCustomerCoreService customerCoreService = getCustomerCoreService();

		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();
		BCcProtocolAddLeaserMassModificationEO protocolAddLeaserMassModificationEO = protocolDAO.getProtocolAddLeaserMassModification(
				aProtocolModificationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId(),
				LockMode.NONE);

		BCcMarketMandantEO marketMandantEO = protocolEO.getMarketMandant();

		Map<BCcDataId, BCcProtocolLeaserEO> protocolLeaserMap = protocolEO.getProtocolLeaserCollection().stream()
				.collect(Collectors.toMap(e -> e.getCustomerLeaser().getLeaserCustomer().getCustomerId(), e -> e));

		for (BCcProtocolMassModificationLeaserEO protocolMassModificationLeaserEO
				: protocolAddLeaserMassModificationEO.getProtocolMassModificationLeaserCollection()) {

			BCcDataId leaserId = protocolMassModificationLeaserEO.getLeaserCustomer().getCustomerId();
			BCcProtocolLeaserEO protocolLeaserEO = protocolLeaserMap.remove(leaserId);

			if (protocolLeaserEO != null && !protocolLeaserEO.isDeleted()) {
				continue;
			}

			/* HPTASK martin.hruska 6/24/2024 3:13 PM determine what will happen if the customer is not a leaser (exception/skip) */
			if (!protocolMassModificationLeaserEO.getLeaserCustomer().isLeaser()) {
				throw new IllegalStateException("The customer [" + leaserId + "] is not a leaser!");
			}

			Date effectiveValidSince = resolveProtocolLeaserEffectiveValidSince(
					protocolEO.getValidSince(),
					protocolAddLeaserMassModificationEO.getValidSince());
			Date effectiveValidUntil = resolveProtocolLeaserEffectiveValidUntil(
					protocolEO.getValidUntil(),
					protocolAddLeaserMassModificationEO.getValidUntil());

			if (effectiveValidSince.compareTo(effectiveValidUntil) > 0) {
				throw new IllegalStateException("Valid since can't be greater than Valid until!");
			}

			Date newValidSince;
			Date newValidUntil;
			if (BCsObjectUtils.objectsEqual(protocolEO.getValidSince(), effectiveValidSince)
					&& BCsObjectUtils.objectsEqual(protocolEO.getValidUntil(), effectiveValidUntil)) {
				newValidSince = null;
				newValidUntil = null;
			}
			else {
				newValidSince = effectiveValidSince;
				newValidUntil = effectiveValidUntil;
			}

			BCcCustomerEO customerEO = customerDAO.getCustomer(leaserId, LockMode.NONE);
			BCcDataId customerLeaserId = customerCoreService.findOrCreateCustomerLeaser(
					protocolEO.getCustomer().getCustomerId(),
					customerEO.getCustomerId(),
					marketMandantEO.getMarketMandantId(),
					effectiveValidSince,
					effectiveValidUntil);

			BCcCustomerLeaserEO customerLeaserEO = customerDAO.getCustomerLeaser(customerLeaserId, LockMode.NONE);
			if (customerLeaserEO.isDeleted() || effectiveValidSince.before(customerLeaserEO.getValidSince())) {
				customerLeaserEO.setValidSince(effectiveValidSince);
			}
			if (customerLeaserEO.isDeleted() || effectiveValidUntil.after(customerLeaserEO.getValidUntil())) {
				customerLeaserEO.setValidUntil(effectiveValidUntil);
			}
			customerLeaserEO.setDeleted(false);

			if (protocolLeaserEO == null) {
				protocolLeaserEO = new BCcProtocolLeaserEO();
				protocolLeaserEO.setProtocol(protocolEO);
			}

			protocolLeaserEO.setCustomerLeaser(customerLeaserEO);
			protocolLeaserEO.setValidSince(newValidSince);
			protocolLeaserEO.setValidUntil(newValidUntil);
			protocolLeaserEO.setDeleted(false);

			if (protocolLeaserEO.getProtocolLeaserId() == null) {
				protocolDAO.insertProtocolLeaser(protocolLeaserEO);
			}

			protocolCoreService.generateProtocolLeaserHistory(aModificationContext, protocolLeaserEO.getProtocolLeaserId());
			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_LEASER_UPDATE,
					protocolLeaserEO.getProtocolLeaserId());
		}
	}

	@Override
	protected BCnProtocolMassOperationType getProtocolMassOperationType() {
		return BCnProtocolMassOperationType.ADD_LEASERS;
	}

	@Override
	protected void appendProtocolModificationDescriptorValidationMessages(
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO,
			Map<BCnProtocolOperationDescriptorMessageCodeType, String> aMessageMap) {

		super.appendProtocolModificationDescriptorValidationMessages(aProtocolModificationDescriptorEO, aMessageMap);

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();
		BCcProtocolMassOperationEO protocolMassOperationEO = aProtocolModificationDescriptorEO.getProtocolMassOperation();
		BCcProtocolAddLeaserMassModificationEO protocolAddLeaserMassModificationEO = protocolDAO.getProtocolAddLeaserMassModification(
				protocolMassOperationEO.getProtocolMassOperationId(),
				LockMode.NONE);

		if (protocolEO.getCustomer().isLeaser()) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.LEASER_OWNED_PROTOCOL, null);
		}

		Date validSince = resolveProtocolLeaserEffectiveValidSince(
				protocolEO.getValidSince(),
				protocolAddLeaserMassModificationEO.getValidSince());
		Date validUntil = resolveProtocolLeaserEffectiveValidUntil(
				protocolEO.getValidUntil(),
				protocolAddLeaserMassModificationEO.getValidUntil());
		if (validSince.compareTo(validUntil) > 0) {
			if (protocolAddLeaserMassModificationEO.getValidSince() != null && protocolAddLeaserMassModificationEO.getValidUntil() != null) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.INVALID_LEASER_REQUEST_VALIDITY, null);
			}
			else {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.INCONSISTENT_LEASER_REQUEST_VALIDITY, null);
			}
		}

		Set<BCcDataId> leaserSet = protocolEO.getProtocolLeaserCollection().stream()
				.map(e -> e.getCustomerLeaser().getLeaserCustomer().getCustomerId())
				.collect(Collectors.toSet());
		if (protocolAddLeaserMassModificationEO.getProtocolMassModificationLeaserCollection().stream()
				.map(e -> e.getLeaserCustomer().getCustomerId())
				.anyMatch(leaserSet::contains)) {

			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.LEASER_ALREADY_ASSIGNED, null);
		}
	}

	private Date resolveProtocolLeaserEffectiveValidSince(Date aProtocolValidSince, Date aNewValidSince) {
		return (aNewValidSince == null || aNewValidSince.before(aProtocolValidSince)) ? aProtocolValidSince : aNewValidSince;
	}

	private Date resolveProtocolLeaserEffectiveValidUntil(Date aProtocolValidUntil, Date aNewValidUntil) {
		return (aNewValidUntil == null || aNewValidUntil.after(aProtocolValidUntil)) ? aProtocolValidUntil : aNewValidUntil;
	}

}