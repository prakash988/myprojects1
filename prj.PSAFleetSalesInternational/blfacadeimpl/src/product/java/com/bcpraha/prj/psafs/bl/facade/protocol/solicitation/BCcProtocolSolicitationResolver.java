package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaRelationEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationResolver}
 * </p>
 * <p>
 * Description: Protocol solicitation resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.03.2023 12:42
 */
@Component
public class BCcProtocolSolicitationResolver extends BCcCommonTOResolver {

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	/**
	 * @param aDealerEO dealer EO
	 * @return sales area
	 */
	public BCcSalesAreaEO resolveProtocolSolicitationSalesArea(BCcDealerEO aDealerEO) {

		BCcSalesAreaEO salesAreaEO;
		if (aDealerEO.getFinalSalesArea() == null) {
			return null;
		}
		else {
			salesAreaEO = resolveSalesArea(aDealerEO.getFinalSalesArea(), BCnSalesAreaType.ZONE_MANAGER);
			if (salesAreaEO == null) {
				salesAreaEO = resolveSalesArea(aDealerEO.getFinalSalesArea(), BCnSalesAreaType.F2M);
			}

		}
		return salesAreaEO;

	}

	/**
	 * @param aCustomerEO customer EO
	 * @param aMarketMandantEO market mandant EO
	 * @param aDealerEO dealer EO
	 * @return resolve sales area
	 */
	public BCcSalesAreaEO resolveSalesArea(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcDealerEO aDealerEO) {

		if (aDealerEO != null && BCsObjectUtils.objectsEqual(aMarketMandantEO, aDealerEO.getMarketMandant())) {
			return this.resolveProtocolSolicitationSalesArea(aDealerEO);
		}

		BCcSalesAreaEO salesAreaEO = aCustomerEO.getCustomerSalesAreaCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), aMarketMandantEO))
				.map(BCcCustomerSalesAreaEO::getFinalSalesArea)
				.findAny().orElse(null);
		return salesAreaEO;
	}

	private BCcSalesAreaEO resolveSalesArea(BCcSalesAreaEO aSalesAreaEO, BCnSalesAreaType aSalesAreaType) {
		if (BCsObjectUtils.objectsEqual(aSalesAreaEO.getSalesAreaType(), aSalesAreaType)) {
			return aSalesAreaEO;
		}

		BCcSalesAreaEO salesAreaEO = aSalesAreaEO.getMasterSalesAreaRelationCollection().stream()
				.map(BCcSalesAreaRelationEO::getMasterSalesArea)
				.filter(e -> BCsObjectUtils.objectsEqual(e.getSalesAreaType(), aSalesAreaType))
				.findFirst()
				.orElse(null);
		return salesAreaEO;
	}

	/**
	 * Ensures that the required sales area is appended to customer
	 *
	 * @param aCustomerEO customer EO
	 * @param aSalesAreaEO sales area
	 */
	public void appendProtocolSolicitationSalesAreaToCustomer(BCcCustomerEO aCustomerEO, BCcSalesAreaEO aSalesAreaEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerSalesAreaEO customerSalesAreaEO = aCustomerEO.getCustomerSalesAreaCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), aSalesAreaEO.getMarketMandant()))
				.findAny()
				.orElse(null);

		if (customerSalesAreaEO == null) {
			customerSalesAreaEO = new BCcCustomerSalesAreaEO();
			customerSalesAreaEO.setCustomer(aCustomerEO);
			customerSalesAreaEO.setMarketMandant(aSalesAreaEO.getMarketMandant());
			customerSalesAreaEO.setSalesArea(aSalesAreaEO);

			customerDAO.insertCustomerSalesArea(customerSalesAreaEO);
		}
		else if (customerSalesAreaEO.getSalesArea() == null) {
			customerSalesAreaEO.setSalesArea(aSalesAreaEO);
		}

	}

	/**
	 * Creates new protocol for solicitation
	 *
	 * @param aSessionUser session user
	 * @param aModificationContext the data modification context
	 * @param aCustomerEO customer EO
	 * @param aMarketMandantEO dealer EO
	 * @param aDealerEO dealer EO
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @param aPromoCodeIdList promo code EO
	 * @param aSalesAreaEO sales area EO
	 * @param aProtocolFinancingType protocol financing type
	 * @param aProtocolValidSince protocol valid since
	 * @param aProtocolValidUntil protocol valid until
	 * @return protocol
	 */
	public BCcProtocolEO createProtocolForSolicitation(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcDealerEO aDealerEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			List<BCcDataId> aPromoCodeIdList,
			BCcSalesAreaEO aSalesAreaEO,
			BCnProtocolFinancingType aProtocolFinancingType,
			Date aProtocolValidSince,
			Date aProtocolValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCnSalesAreaType salesAreaType;
		if (BCnProtocolFinancingType.F2M_PROTOCOL.equals(aProtocolFinancingType)) {
			salesAreaType = BCnSalesAreaType.F2M;
		}
		else {
			salesAreaType = BCnSalesAreaType.ZONE_MANAGER;
		}

		BCcSalesAreaEO salesAreaEO;
		if (BCsObjectUtils.objectsEqual(aSalesAreaEO.getSalesAreaType(), salesAreaType)) {
			salesAreaEO = aSalesAreaEO;
		}
		else {
			if (aDealerEO != null) {
				salesAreaEO = resolveSalesArea(aDealerEO.getFinalSalesArea(), salesAreaType);
			}
			else {
				salesAreaEO = resolveSalesArea(aSalesAreaEO, salesAreaType);
			}

			if (salesAreaEO == null) {
				salesAreaEO = aSalesAreaEO;
			}
		}

		BCcProtocolEO protocolEO = new BCcProtocolEO();
		protocolEO.setOriginType(BCnDataOriginType.APPLICATION);
		protocolEO.setConfidential(false);
		protocolEO.setCustomer(aCustomerEO);
		protocolEO.setCurrentProfitabilityStudy(null);
		protocolEO.setKamDistrict(null);
		protocolEO.setSalesArea(salesAreaEO);
		protocolEO.setValidSince(aProtocolValidSince);
		protocolEO.setValidUntil(aProtocolValidUntil);
		protocolEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		protocolEO.setProtocolState(BCnProtocolState.IN_PROCESS);
		protocolEO.setResponsibleUserGroup(BCnProtocolResponsibleUserGroup.OWNER);
		/* The default financing type for new protocol must always be cash protocol */
		protocolEO.setProtocolFinancingType(BCnProtocolFinancingType.CASH_PROTOCOL);

		String tcoCode = protocolTOResolver.resolveDefaultTcoCode(aProtocolBaseConditionEO, null);
		String cashCcbCode = protocolTOResolver.resolveDefaultCashCcbCode(aCustomerEO, aProtocolBaseConditionEO, null);
		String leaserCcbCode = protocolTOResolver.resolveDefaultLeaserCcbCode(aCustomerEO, aProtocolBaseConditionEO, null, cashCcbCode);
		protocolEO.setTcoCode(tcoCode);
		protocolEO.setCashCcbCode(cashCcbCode);
		protocolEO.setLeaserCcbCode(leaserCcbCode);

		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aProtocolValidSince,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		String protocolCode = getBusinessCodeGeneratorProvider().generateProtocolCode(
				aMarketMandantEO.getMarketMandantId(),
				monthYear.getYear(),
				monthYear.getMonth());

		protocolEO.setProtocolCode(protocolCode);
		protocolEO.setProtocolDealerAccessType(
				aDealerEO != null ? BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS : BCnProtocolDealerAccessType.NOT_ACCESSIBLE);
		protocolEO.setLeaserMandatory(false);

		protocolEO.setCreatedBy(aModificationContext.getModificationUser());
		protocolEO.setCreatedAt(aModificationContext.getModificationDate());
		protocolEO.setChangedBy(aModificationContext.getModificationUser());
		protocolEO.setChangedAt(aModificationContext.getModificationDate());
		protocolEO.setProtocolStateChangedBy(aModificationContext.getModificationUser());
		protocolEO.setProtocolStateChangedAt(aModificationContext.getModificationDate());

		protocolEO = protocolDAO.insertProtocol(protocolEO);
		protocolCoreService.generateProtocolHistory(protocolEO.getProtocolId());

		for (BCcDataId promoCodeId : aPromoCodeIdList) {
			BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(promoCodeId, LockMode.NONE);
			BCcProtocolPromoCodeEO protocolPromoCodeEO = new BCcProtocolPromoCodeEO();
			protocolPromoCodeEO.setProtocol(protocolEO);
			protocolPromoCodeEO.setPromoCode(promoCodeEO);
			protocolDAO.insertProtocolPromoCode(protocolPromoCodeEO);
		}

		updateProtocolDealerAccess(aModificationContext, protocolEO, aDealerEO, true);

		protocolCoreService.generateProtocolLeasers(aModificationContext, protocolEO.getProtocolId());
		protocolCoreService.updateCustomerProtocols(aModificationContext, aCustomerEO.getCustomerId(), false);
		customerCoreService.updateCustomerType(aCustomerEO.getCustomerId(), true, true);

		getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.PROTOCOL_UPDATE, protocolEO.getProtocolId());

		return protocolEO;

	}

	/**
	 * Resets the refused protocol for a new solicitation
	 *
	 * @param aSessionUser session user
	 * @param aModificationContext the data modification context
	 * @param aProtocolEO the protocol
	 * @param aDealerEO the dealer
	 * @param aProtocolBaseConditionEO the protocol base condition EO
	 * @param aPromoCodeIdList promo code ids
	 * @param aProtocolValidSince protocol valid since
	 * @param aProtocolValidUntil protocol valid until
	 */
	public void resetRefusedProtocolForNewSolicitation(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			BCcDealerEO aDealerEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			List<BCcDataId> aPromoCodeIdList, Date aProtocolValidSince,
			Date aProtocolValidUntil) {

		if (!BCnProtocolState.REFUSED.equals(aProtocolEO.getProtocolState())) {
			throw new IllegalArgumentException("Only refused protocols can be reseted!");
		}

		aProtocolEO.setProtocolState(BCnProtocolState.IN_PROCESS);
		aProtocolEO.setValidSince(aProtocolValidSince);
		aProtocolEO.setValidUntil(aProtocolValidUntil);
		aProtocolEO.setProtocolBaseCondition(aProtocolBaseConditionEO);

		aProtocolEO.setChangedBy(aModificationContext.getModificationUser());
		aProtocolEO.setChangedAt(aModificationContext.getModificationDate());
		aProtocolEO.setProtocolStateChangedBy(aModificationContext.getModificationUser());
		aProtocolEO.setProtocolStateChangedAt(aModificationContext.getModificationDate());

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();
		String tcoCode = protocolTOResolver.resolveDefaultTcoCode(aProtocolBaseConditionEO, null);
		String cashCcbCode = protocolTOResolver.resolveDefaultCashCcbCode(customerEO, aProtocolBaseConditionEO, null);
		String leaserCcbCode = protocolTOResolver.resolveDefaultLeaserCcbCode(customerEO, aProtocolBaseConditionEO, null, cashCcbCode);
		aProtocolEO.setTcoCode(tcoCode);
		aProtocolEO.setCashCcbCode(cashCcbCode);
		aProtocolEO.setLeaserCcbCode(leaserCcbCode);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		aProtocolEO.setProtocolDealerAccessType(
				aDealerEO == null ? BCnProtocolDealerAccessType.NOT_ACCESSIBLE : BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS);

		List<BCcProtocolDealerAccessEO> protocolDealerAccessList = new ArrayList<>(aProtocolEO.getProtocolDealerAccessCollection());
		for (BCcProtocolDealerAccessEO protocolDealerAccessEO : protocolDealerAccessList) {
			if (BCsObjectUtils.objectsEqual(protocolDealerAccessEO.getDealer(), aDealerEO)) {
				protocolDealerAccessEO.setParticularDealer(true);
				continue;
			}
			if (protocolDealerAccessEO.isExported()) {
				protocolDealerAccessEO.setDeleted(true);
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
						protocolDealerAccessEO.getDataId());
			}
			else {
				protocolDAO.deleteProtocolDealerAccess(protocolDealerAccessEO);
			}
		}

		Map<BCcDataId, BCcProtocolPromoCodeEO> promoCodeMap = aProtocolEO.getProtocolPromoCodeCollection().stream()
				.collect(Collectors.toMap(e -> e.getPromoCode().getPromoCodeId(), e -> e));

		for (BCcDataId promoCodeId : aPromoCodeIdList) {
			if (promoCodeMap.remove(promoCodeId) != null) {
				continue;
			}

			BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(promoCodeId, LockMode.NONE);
			BCcProtocolPromoCodeEO protocolPromoCodeEO = new BCcProtocolPromoCodeEO();
			protocolPromoCodeEO.setProtocol(aProtocolEO);
			protocolPromoCodeEO.setPromoCode(promoCodeEO);
			protocolDAO.insertProtocolPromoCode(protocolPromoCodeEO);
		}
		promoCodeMap.values().forEach(protocolDAO::deleteProtocolPromoCode);

		protocolCoreService.generateProtocolHistory(aProtocolEO.getProtocolId());
		protocolCoreService.updateCustomerProtocols(aModificationContext, customerEO.getCustomerId(), false);
		customerCoreService.updateCustomerType(customerEO.getCustomerId(), true, true);

		getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.PROTOCOL_UPDATE, aProtocolEO.getProtocolId());
	}

	/**
	 * Updates protocol dealer access for solicitation of given user
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolEO protocol
	 * @param aDealerEO dealer
	 * @param aNewProtocol is new protocol
	 */
	public void updateProtocolDealerAccess(
			BCcDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			BCcDealerEO aDealerEO,
			boolean aNewProtocol) {

		BCnProtocolDealerAccessType protocolDealerAccessType = aProtocolEO.getProtocolDealerAccessType();
		if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS.equals(protocolDealerAccessType)) {
			return;
		}

		/* Multibrand protocol */
		if (aDealerEO == null || !BCsObjectUtils.objectsEqual(aDealerEO.getMarketMandant(), aProtocolEO.getMarketMandant())) {
			return;
		}

		if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(protocolDealerAccessType)) {
			BCcProtocolDealerAccessEO protocolDealerAccessEO = aProtocolEO.getProtocolDealerAccessCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getDealer().getDealerId(), aDealerEO.getDealerId())).findFirst().orElse(null);
			if (protocolDealerAccessEO != null) {

				boolean changed = updateValue(null, protocolDealerAccessEO.getValidSince(), protocolDealerAccessEO::setValidSince, false);
				changed = updateValue(null, protocolDealerAccessEO.getValidSince(), protocolDealerAccessEO::setValidSince, changed);
				changed = updateValue(null, protocolDealerAccessEO.getValidUntil(), protocolDealerAccessEO::setValidUntil, changed);
				changed = updateValue(false, protocolDealerAccessEO.isDeleted(), protocolDealerAccessEO::setDeleted, changed);
				changed = updateValue(true, protocolDealerAccessEO.isParticularDealer(), protocolDealerAccessEO::setParticularDealer, changed);

				if (changed) {
					protocolCoreService.generateProtocolDealerAccessHistory(aModificationContext, protocolDealerAccessEO.getProtocolDealerAccessId());
					getExternalSystemNotifier().notifyExternalSystem(
							BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
							protocolDealerAccessEO.getProtocolDealerAccessId());

				}
				return;
			}
		}
		else if (BCnProtocolDealerAccessType.NOT_ACCESSIBLE.equals(protocolDealerAccessType)) {
			aProtocolEO.setProtocolDealerAccessType(BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS);
		}
		else {
			throw new IllegalStateException("Unsupported access type!");
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolDealerAccessEO protocolDealerAccessEO = new BCcProtocolDealerAccessEO();
		protocolDealerAccessEO.setProtocol(aProtocolEO);
		protocolDealerAccessEO.setDealer(aDealerEO);
		protocolDealerAccessEO.setValidSince(null);
		protocolDealerAccessEO.setValidUntil(null);
		protocolDealerAccessEO.setParticularDealer(true);
		protocolDealerAccessEO.setDeleted(false);

		protocolDealerAccessEO = protocolDAO.insertProtocolDealerAccess(protocolDealerAccessEO);

		protocolCoreService.generateProtocolDealerAccessHistory(aModificationContext, protocolDealerAccessEO.getProtocolDealerAccessId());
		if (!aNewProtocol) {
			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
					protocolDealerAccessEO.getProtocolDealerAccessId());
		}
	}

}
