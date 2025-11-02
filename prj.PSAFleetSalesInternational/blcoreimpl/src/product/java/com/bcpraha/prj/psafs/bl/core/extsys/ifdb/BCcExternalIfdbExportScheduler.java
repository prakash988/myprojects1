package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;

import org.hibernate.LockMode;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.car.BCnExternalCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnExternalProtocolCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalIfdbReclidExportScheduler;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbExportScheduler}
 * </p>
 * <p>
 * Description: External ifdb export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.11.2020 13:07
 */
@Component
@Scope(value = "prototype")
@Primary
public class BCcExternalIfdbExportScheduler extends BCcExternalIfdbReclidExportScheduler implements BCiExternalIfdbExportScheduler {

	/**
	 * @param aExternalSystemId external system id
	 */
	public BCcExternalIfdbExportScheduler(BCcDataId aExternalSystemId) {
		super(aExternalSystemId, true, null);
	}

	/**
	 * @param aExternalSystemId external system id
	 * @param aIsDeltaExport is delta export
	 * @param aAdditionalProtocolStateRestriction additional protocol state restriction
	 */
	protected BCcExternalIfdbExportScheduler(
			BCcDataId aExternalSystemId,
			boolean aIsDeltaExport,
			Function<BCnProtocolState, Boolean> aAdditionalProtocolStateRestriction) {
		super(aExternalSystemId, aIsDeltaExport, aAdditionalProtocolStateRestriction);
	}

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.IFDB;
	}

	@Override
	public void scheduleCustomerExport(BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		markCustomerForExport(customerEO, null);
	}

	@Override
	protected boolean markCustomerForExport(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {

		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();

		if (!resolveMarkCustomerForExportInAllMandants() && aMarketMandantEO != null) {
			return super.markCustomerForExport(aCustomerEO, aMarketMandantEO);
		}

		Set<BCcMarketMandantEO> exportedMarketMandantSet = new HashSet<>();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			BCcMarketEO marketEO = aCustomerEO.getMarket();
			marketEO.getMarketMandantCollection().stream().filter(e -> isExportSupported(e.getMarketMandantId())).forEach(e -> {
				boolean isExported = super.markCustomerForExport(aCustomerEO, e);
				if (isExported) {
					exportedMarketMandantSet.add(e);
				}
			});
		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			aCustomerEO.getCustomerSalesAreaCollection().stream()
					.map(BCcCustomerSalesAreaEO::getMarketMandant)
					.distinct()
					.filter(e -> isExportSupported(e.getMarketMandantId()))
					.forEach(e -> {
						boolean isExported = super.markCustomerForExport(aCustomerEO, e);
						if (isExported) {
							exportedMarketMandantSet.add(e);
						}
					});
		}

		if (aMarketMandantEO != null) {
			return exportedMarketMandantSet.contains(aMarketMandantEO);
		}
		else {
			return !exportedMarketMandantSet.isEmpty();
		}

	}

	protected boolean resolveMarkCustomerForExportInAllMandants() {
		return isDeltaExport();
	}

	@Override
	protected void unmarkCustomerForExport(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO, boolean aForce) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcExternalCustomerEO> externalCustomerList = customerDAO.getExternalCustomerList(
				null,
				getExternalSystemId(),
				aCustomerEO.getCustomerId(),
				true);

		for (BCcExternalCustomerEO externalCustomerEO : externalCustomerList) {
			boolean force;
			if (BCsObjectUtils.objectsEqual(externalCustomerEO.getMarketMandant(), aMarketMandantEO)) {
				force = aForce;
			}
			else {
				force = !validateCustomer(aCustomerEO, externalCustomerEO.getMarketMandant());
			}
			super.unmarkCustomerForExport(aCustomerEO, externalCustomerEO.getMarketMandant(), force);
		}
	}

	@Override
	public void scheduleProtocolCarModelExport(BCcDataId aProtocolCarModelId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolCarModelEO protocolCarModelEO = protocolDAO.getProtocolCarModel(aProtocolCarModelId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolCarModelEO.getProtocol().getProtocolBaseCondition().getProtocolType();

		boolean exportSupported = isExportSupported(protocolTypeEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		markProtocolCarModelForExport(protocolCarModelEO);
	}

	@Override
	public void scheduleProtocolPromoCodeExport(BCcDataId aProtocolPromoCodeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolPromoCodeEO protocolPromoCodeEO = protocolDAO.getProtocolPromoCode(aProtocolPromoCodeId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolPromoCodeEO.getProtocol().getProtocolBaseCondition().getProtocolType();

		boolean exportSupported = isExportSupported(protocolTypeEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		markProtocolPromoCodeForExport(protocolPromoCodeEO);

	}

	@Override
	public void scheduleProtocolDealerAccessExport(BCcDataId aProtocolDealerAccessId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolDealerAccessEO protocolDealerAccessEO = protocolDAO.getProtocolDealerAccess(aProtocolDealerAccessId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolDealerAccessEO.getProtocol().getProtocolBaseCondition().getProtocolType();

		boolean exportSupported = isExportSupported(protocolTypeEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		markProtocolDealerAccessForExport(protocolDealerAccessEO);
	}

	@Override
	public void scheduleProtocolBaseConditionExport(BCcDataId aProtocolBaseConditionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

		boolean exportSupported = isExportSupported(protocolTypeEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		BCcCarModelSetEO carModelSetEO = protocolBaseConditionEO.getCarModelSet();
		if (!protocolBaseConditionEO.getState().isReleased() || carModelSetEO == null
				|| BCnCarModelType.IMPORT.equals(carModelSetEO.getCarModelSetType())) {
			return;
		}

		boolean isValid = validateProtocolType(protocolTypeEO);
		if (!isValid) {
			return;
		}

		for (BCcCarModelSetItemEO carModelSetItemEO : carModelSetEO.getCarModelSetItemCollection()) {
			markCarModelForExport(carModelSetItemEO.getCarModel(), false, false);
		}
	}

	@Override
	public void scheduleCarModelVersionExport(BCcDataId aCarModelVersionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.getExternalCarModelVersion(aCarModelVersionId, LockMode.NONE);
		boolean exportSupported = isExportSupported(externalCarModelVersionEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(
				externalCarModelVersionEO.getExternalCarModelVersionId(),
				getExternalSystemId(),
				true,
				false);

		for (BCcCarModelEO carModelEO : carModelList) {
			markCarModelVersionForExport(carModelEO);
		}
	}

	@Override
	public void scheduleCarModelExport(BCcDataId aCarModelId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);
		boolean exportSupported = isExportSupported(carModelEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		markCarModelForExport(carModelEO, true, false);
	}

	@Override
	public void scheduleBonusExport(BCcDataId aBonusId) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);
		boolean exportSupported = isExportSupported(bonusEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}
		markBonusForExport(bonusEO);
	}

	@Override
	public void scheduleBonusCarModelExport(BCcDataId aBonusCarModelId) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusCarModelEO bonusCarModelEO = bonusDAO.getBonusCarModel(aBonusCarModelId, LockMode.NONE);
		scheduleBonusDependantDataExport(bonusCarModelEO, BCcBonusCarModelEO::getBonus, this::markBonusCarModelForExport);
	}

	@Override
	public void scheduleBonusExcludedCarModelExport(BCcDataId aBonusExcludedCarModelId) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusExcludedCarModelEO bonusExcludedCarModelEO = bonusDAO.getBonusExcludedCarModel(aBonusExcludedCarModelId, LockMode.NONE);
		scheduleBonusDependantDataExport(
				bonusExcludedCarModelEO,
				aBonusExcludedCustomerEO -> bonusExcludedCarModelEO.getBonusExclusion().getBonus(),
				this::markBonusExcludedCarModelForExport);

	}

	@Override
	public void scheduleBonusExcludedCustomerExport(BCcDataId aBonusExcludedCustomerId) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusExcludedCustomerEO bonusExcludedCustomerEO = bonusDAO.getBonusExcludedCustomer(aBonusExcludedCustomerId, LockMode.NONE);
		scheduleBonusDependantDataExport(
				bonusExcludedCustomerEO,
				aBonusExcludedCustomerEO -> aBonusExcludedCustomerEO.getBonusExclusion().getBonus(),
				this::markBonusExcludedCustomerForExport);

	}

	private <T> void scheduleBonusDependantDataExport(T aData, Function<T, BCcBonusEO> aBonusExtractor, Consumer<T> aMarkerFunction) {
		BCcBonusEO bonusEO = aBonusExtractor.apply(aData);
		boolean exportSupported = isExportSupported(bonusEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		BCcExternalBonusEO externalBonusEO = findOrCreateExternalBonus(bonusEO);
		if (externalBonusEO.isExportRequired()) {
			aMarkerFunction.accept(aData);
			return;
		}

		markBonusForExport(bonusEO);
	}

	@Override
	protected boolean isCustomerHierarchyRelevant(BCcExternalCustomerEO aExternalCustomerEO) {
		BCcCustomerEO customerEO = aExternalCustomerEO.getCustomer();
		if (customerEO.getMasterCustomer() != null) {
			BCcExternalCustomerEO masterExternalCustomerEO = findOrCreateExternalCustomer(
					customerEO.getMasterCustomer(),
					aExternalCustomerEO.getMarketMandant());
			if (masterExternalCustomerEO.isExportRequired() || !resolveIsFirstExport(masterExternalCustomerEO)) {
				return true;
			}
		}
		return false;
	}

	@Override
	protected boolean isMarketMandantContextRelevantForProtocolExistence() {
		return false;
	}

	@Override
	protected void markCustomerHierarchyForExport(BCcExternalCustomerEO aExternalCustomerEO) {
		BCcCustomerEO customerEO = aExternalCustomerEO.getCustomer();
		for (BCcCustomerEO slaveCustomerEO : customerEO.getSlaveCustomerCollection()) {
			markCustomerForExport(slaveCustomerEO, aExternalCustomerEO.getMarketMandant());
		}
	}

	@Override
	protected void unMarkCustomerHierarchy(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {
		for (BCcCustomerEO customerEO : aCustomerEO.getSlaveCustomerCollection()) {
			unmarkCustomerForExport(customerEO, aMarketMandantEO, false);
		}
	}

	@Override
	protected void markCustomerDependentEntitiesForExport(BCcExternalCustomerEO aExternalCustomerEO) {
		boolean firstExport = resolveIsFirstExport(aExternalCustomerEO);
		if (!firstExport) {
			return;
		}
		super.markCustomerDependentEntitiesForExport(aExternalCustomerEO);
	}

	protected boolean validateProtocol(BCcExternalProtocolEO aExternalProtocolEO) {

		boolean isProtocolValid = super.validateProtocol(aExternalProtocolEO);
		if (!isProtocolValid) {
			return false;
		}

		BCcProtocolEO protocolEO = aExternalProtocolEO.getProtocol();

		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();
		boolean isValid = validateProtocolType(protocolTypeEO);
		if (!isValid) {
			return false;
		}

		BCnProtocolLevel protocolLevel = protocolTypeEO.getProtocolLevel();
		BCnProtocolSalesType protocolSalesType = protocolTypeEO.getProtocolSalesType();

		if (BCnProtocolLevel.NATIONAL.equals(protocolLevel) && (BCnProtocolSalesType.DIRECT.equals(protocolSalesType)
				|| BCnProtocolSalesType.CENTRALIZED.equals(protocolSalesType))) {

			BCcCustomerEO customerEO = protocolEO.getCustomer();
			boolean rrdiNumberExist = customerEO.getCustomerRrdiNumberCollection().stream()
					.filter(BCcCustomerRrdiNumberEO::isActive)
					.anyMatch(e -> BCsObjectUtils.objectsEqual(protocolTypeEO.getMarketMandant(), e.getMarketMandant()));
			if (!rrdiNumberExist) {
				return false;
			}
		}

		return true;
	}

	private boolean validateProtocolType(BCcProtocolTypeEO aProtocolTypeEO) {
		if (BCnProtocolLevel.NATIONAL.equals(aProtocolTypeEO.getProtocolLevel())) {
			if (!BCnProtocolSalesType.INDIRECT.equals(aProtocolTypeEO.getProtocolSalesType()) && !BCnProtocolSalesType.CENTRALIZED.equals(
					aProtocolTypeEO.getProtocolSalesType())) {
				return false;
			}
		}
		else if (BCnProtocolLevel.LOCAL.equals(aProtocolTypeEO.getProtocolLevel())) {
			if (!BCnProtocolSalesType.INDIRECT.equals(aProtocolTypeEO.getProtocolSalesType())) {
				return false;
			}
		}
		return true;
	}

	@Override
	protected void markProtocolDependentEntitiesForExport(BCcExternalProtocolEO aExternalProtocolEO) {
		BCcProtocolEO protocolEO = aExternalProtocolEO.getProtocol();

		for (BCcProtocolLeaserEO protocolLeaserEO : protocolEO.getProtocolLeaserCollection()) {
			markProtocolLeaserForExport(protocolLeaserEO);
		}

		for (BCcProtocolPromoCodeEO protocolPromoCodeEO : protocolEO.getProtocolPromoCodeCollection()) {
			markProtocolPromoCodeForExport(protocolPromoCodeEO);
		}

		for (BCcProtocolCarModelEO protocolCarModelEO : protocolEO.getProtocolCarModelCollection()) {
			markProtocolCarModelForExport(protocolCarModelEO);
		}

		for (BCcProtocolDealerAccessEO protocolDealerAccessEO : protocolEO.getProtocolDealerAccessCollection()) {
			markProtocolDealerAccessForExport(protocolDealerAccessEO);
		}

		protocolEO.getBonusProtocolCollection().stream()
				.map(BCcBonusProtocolEO::getBonus)
				.filter(e -> {
					BCcExternalBonusEO externalBonusEO = findOrCreateExternalBonus(e);
					return !externalBonusEO.isExportRequired() && resolveIsFirstExport(externalBonusEO);
				})
				.forEach(this::markBonusForExport);

	}

	@Override
	protected void unmarkProtocolDependentEntitiesForExport(BCcExternalProtocolEO aExternalProtocolEO) {
		BCcProtocolEO protocolEO = aExternalProtocolEO.getProtocol();

		for (BCcProtocolLeaserEO protocolLeaserEO : protocolEO.getProtocolLeaserCollection()) {
			unmarkProtocolLeaserForExport(protocolLeaserEO);
		}

		for (BCcProtocolDealerAccessEO protocolDealerAccessEO : protocolEO.getProtocolDealerAccessCollection()) {
			BCcExternalProtocolDealerAccessEO externalProtocolDealerAccessEO = findOrCreateExternalProtocolDealerAccess(
					protocolDealerAccessEO);
			externalProtocolDealerAccessEO.setExportRequired(false);
		}

		for (BCcProtocolCarModelEO protocolCarModelEO : protocolEO.getProtocolCarModelCollection()) {
			BCiExternalSystemExportableDataEO<BCcExternalProtocolCarModelLogEO> externalProtocolCarModelEO = findOrCreateExternalProtocolCarModel(
					protocolCarModelEO);
			externalProtocolCarModelEO.setExportRequired(false);
		}

		for (BCcProtocolPromoCodeEO protocolPromoCodeEO : protocolEO.getProtocolPromoCodeCollection()) {
			BCcExternalProtocolPromoCodeEO externalProtocolPromoCodeEO = findOrCreateExternalProtocolPromoCode(protocolPromoCodeEO);
			externalProtocolPromoCodeEO.setExportRequired(false);
		}

		for (BCcProtocolDealerAccessEO protocolDealerAccessEO : protocolEO.getProtocolDealerAccessCollection()) {
			BCcExternalProtocolDealerAccessEO externalProtocolDealerAccessEO = findOrCreateExternalProtocolDealerAccess(
					protocolDealerAccessEO);
			externalProtocolDealerAccessEO.setExportRequired(false);
		}
	}

	@Override
	protected void markProtocolLeaserDependentEntitiesForExport(BCcExternalProtocolLeaserEO aExternalProtocolLeaserEO) {
		BCcProtocolLeaserEO protocolLeaserEO = aExternalProtocolLeaserEO.getProtocolLeaser();
		BCcCustomerLeaserEO customerLeaserEO = protocolLeaserEO.getCustomerLeaser();

		BCcExternalCustomerLeaserEO externalCustomerLeaserEO = findOrCreateExternalCustomerLeaser(customerLeaserEO);
		boolean isFirstExport = resolveIsFirstExport(aExternalProtocolLeaserEO);
		if (externalCustomerLeaserEO.isExportRequired() || !isFirstExport) {
			return;
		}
		externalCustomerLeaserEO.setExportRequired(true);

	}

	@Override
	protected void unmarkProtocolLeaserDependentEntitiesForExport(BCcExternalProtocolLeaserEO aExternalProtocolLeaserEO) {
		BCcProtocolLeaserEO protocolLeaserEO = aExternalProtocolLeaserEO.getProtocolLeaser();
		BCcCustomerLeaserEO customerLeaserEO = protocolLeaserEO.getCustomerLeaser();

		BCcExternalCustomerLeaserEO externalCustomerLeaserEO = findOrCreateExternalCustomerLeaser(customerLeaserEO);
		if (!externalCustomerLeaserEO.isExportRequired()) {
			return;
		}

		boolean isCustomerLeaserRelevant = customerLeaserEO.getProtocolLeaserCollection().stream()
				.map(this::findOrCreateExternalProtocolLeaser)
				.anyMatch(e -> e.isExportRequired() && !resolveIsFirstExport(e));
		if (!isCustomerLeaserRelevant) {
			externalCustomerLeaserEO.setExportRequired(false);
			unmarkCustomerForExport(customerLeaserEO.getLeaserCustomer(), customerLeaserEO.getMarketMandant(), false);
		}
	}

	private void markProtocolCarModelForExport(BCcProtocolCarModelEO aProtocolCarModelEO) {

		BCiExternalSystemExportableDataEO<BCcExternalProtocolCarModelLogEO> externalProtocolCarModelEO = findOrCreateExternalProtocolCarModel(
				aProtocolCarModelEO);
		boolean isRelevant = isProtocolDependentEntityRelevantForExport(
				externalProtocolCarModelEO,
				aExternalProtocolCarModelEO -> aProtocolCarModelEO.getProtocol());

		if (isRelevant) {
			externalProtocolCarModelEO.setExportRequired(true);

			BCcCarModelEO carModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
			markCarModelForExport(carModelEO, false, true);
		}

	}

	private void markProtocolPromoCodeForExport(BCcProtocolPromoCodeEO aProtocolPromoCodeEO) {

		BCcExternalProtocolPromoCodeEO externalProtocolPromoCodeEO = findOrCreateExternalProtocolPromoCode(aProtocolPromoCodeEO);
		boolean isRelevant = isProtocolDependentEntityRelevantForExport(
				externalProtocolPromoCodeEO,
				aExternalProtocolPromoCodeEO -> aExternalProtocolPromoCodeEO.getProtocolPromoCode().getProtocol());

		if (isRelevant) {
			externalProtocolPromoCodeEO.setExportRequired(true);
		}

	}

	private void markProtocolDealerAccessForExport(BCcProtocolDealerAccessEO aProtocolDealerAccessEO) {
		BCcExternalProtocolDealerAccessEO externalProtocolDealerAccessEO = findOrCreateExternalProtocolDealerAccess(
				aProtocolDealerAccessEO);

		boolean isRelevant = isProtocolDependentEntityRelevantForExport(
				externalProtocolDealerAccessEO,
				aExternalProtocolDealerAccessEO -> aExternalProtocolDealerAccessEO.getProtocolDealerAccess().getProtocol());

		if (isRelevant) {
			externalProtocolDealerAccessEO.setExportRequired(true);
		}
	}

	private void markCarModelForExport(BCcCarModelEO aCarModelEO, boolean aUpdate, boolean aForceExport) {

		BCcExternalCarModelEO externalCarModelEO = findOrCreateExternalCarModel(aCarModelEO, BCnExternalCarModelType.CAR_MODEL);
		if (externalCarModelEO.isExportRequired()) {
			return;
		}

		boolean isFirstExport = resolveIsFirstExport(externalCarModelEO);
		if (!isFirstExport) {
			if (aUpdate || aForceExport) {
				externalCarModelEO.setExportRequired(true);
				markCarModelVersionForExport(aCarModelEO);
			}
		}
		else if (!aUpdate || aForceExport) {
			externalCarModelEO.setExportRequired(true);
			markCarModelVersionForExport(aCarModelEO);
		}
	}

	private void markCarModelVersionForExport(BCcCarModelEO aCarModelEO) {

		BCcExternalCarModelEO externalCarModelEO = findOrCreateExternalCarModel(aCarModelEO, BCnExternalCarModelType.CAR_MODEL);
		if (!externalCarModelEO.isExportRequired() && resolveIsFirstExport(externalCarModelEO)) {
			return;
		}

		BCcExternalCarModelEO externalCarModelVersionEO = findOrCreateExternalCarModel(aCarModelEO, BCnExternalCarModelType.CAR_MODEL_VERSION);
		externalCarModelVersionEO.setExportRequired(true);
	}

	private void markBonusForExport(BCcBonusEO aBonusEO) {

		BCcExternalBonusEO externalBonusEO = findOrCreateExternalBonus(aBonusEO);
		BCcExternalBonusProtocolEO externalBonusProtocolEO = resolveReferentBonusProtocol(aBonusEO);
		boolean validBonus = validateBonus(aBonusEO, externalBonusProtocolEO);
		if (!validBonus) {
			unmarkBonusForExport(externalBonusEO);
			return;
		}

		if (!externalBonusProtocolEO.isExportRequired()) {
			aBonusEO.getBonusProtocolCollection().stream()
					.map(this::findOrCreateExternalBonusProtocol)
					.forEach(e -> e.setExportRequired(false));
			externalBonusProtocolEO.setExportRequired(true);
		}

		if (externalBonusEO.isExportRequired()) {
			return;
		}

		externalBonusEO.setExportRequired(true);

		aBonusEO.getBonusCarModelCollection().forEach(this::markBonusCarModelForExport);
		aBonusEO.getBonusExclusionCollection().forEach(aBonusExclusionEO -> {
			aBonusExclusionEO.getBonusExcludedCarModelCollection().forEach(this::markBonusExcludedCarModelForExport);
			aBonusExclusionEO.getBonusExcludedCustomerCollection().forEach(this::markBonusExcludedCustomerForExport);
		});

	}

	private boolean validateBonus(BCcBonusEO aBonusEO, BCcExternalBonusProtocolEO aExternalBonusProtocolEO) {
		if (aExternalBonusProtocolEO == null) {
			return false;
		}
		BCnBonusRecipientType bonusRecipientType = aBonusEO.getBonusRecipientType();
		if (BCnBonusRecipientType.BROKER.equals(bonusRecipientType)) {
			return false;
		}
		if (BCnBonusRecipientType.LEASER.equals(bonusRecipientType) && aBonusEO.getTripartiteSalesInclusionType() != null) {
			return false;
		}

		BCnBonusState bonusState = aBonusEO.getBonusState();
		if (BCnBonusState.RELEASED.equals(bonusState)
				|| BCnBonusState.ACTIVE.equals(bonusState)
				|| BCnBonusState.EXPIRED.equals(bonusState)) {
			return true;
		}
		return false;
	}

	private void markBonusCarModelForExport(BCcBonusCarModelEO aBonusCarModelEO) {
		BCcExternalBonusCarModelEO externalBonusCarModelEO = findOrCreateExternalBonusCarModel(aBonusCarModelEO);
		externalBonusCarModelEO.setExportRequired(true);

		markCarModelForExport(aBonusCarModelEO.getCarModel(), false, false);
	}

	private void markBonusExcludedCarModelForExport(BCcBonusExcludedCarModelEO aBonusExcludedCarModelEO) {
		BCcExternalBonusCarModelEO externalBonusCarModelEO = findOrCreateExternalBonusCarModel(aBonusExcludedCarModelEO);

		if (externalBonusCarModelEO.isExportRequired()) {
			return;
		}

		BCcBonusExclusionEO bonusExclusionEO = aBonusExcludedCarModelEO.getBonusExclusion();
		if (BCnBonusExclusionConditionType.CAR_MODEL.equals(bonusExclusionEO.getBonusExclusionConditionType())) {
			externalBonusCarModelEO.setExportRequired(true);

			markCarModelForExport(aBonusExcludedCarModelEO.getCarModel(), false, false);
		}

	}

	private void markBonusExcludedCustomerForExport(BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO) {

		BCcExternalBonusExcludedCustomerEO externalBonusExcludedCustomerEO = findOrCreateExternalBonusExcludedCustomer(
				aBonusExcludedCustomerEO);

		if (externalBonusExcludedCustomerEO.isExportRequired()) {
			return;
		}

		BCcBonusExclusionEO bonusExclusionEO = aBonusExcludedCustomerEO.getBonusExclusion();
		if (BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY.equals(bonusExclusionEO.getBonusExclusionConditionType())) {
			externalBonusExcludedCustomerEO.setExportRequired(true);
		}

	}

	private void unmarkBonusForExport(BCcExternalBonusEO aExternalBonusEO) {

		aExternalBonusEO.setExportRequired(false);

		BCcBonusEO bonusEO = aExternalBonusEO.getBonus();

		bonusEO.getBonusProtocolCollection().stream()
				.map(this::findOrCreateExternalBonusProtocol)
				.forEach(e -> e.setExportRequired(false));

		bonusEO.getBonusCarModelCollection().stream()
				.map(this::findOrCreateExternalBonusCarModel)
				.forEach(e -> e.setExportRequired(false));
		bonusEO.getBonusExclusionCollection().forEach(aBonusExclusionEO -> {

			aBonusExclusionEO.getBonusExcludedCarModelCollection().stream()
					.map(this::findOrCreateExternalBonusCarModel)
					.forEach(e -> e.setExportRequired(false));
			aBonusExclusionEO.getBonusExcludedCustomerCollection().stream()
					.map(this::findOrCreateExternalBonusExcludedCustomer)
					.forEach(e -> e.setExportRequired(false));
		});

	}

	private BCcExternalBonusProtocolEO resolveReferentBonusProtocol(BCcBonusEO aBonusEO) {
		BCcExternalBonusProtocolEO externalBonusProtocolEO = aBonusEO.getBonusProtocolCollection().stream().map(this::findOrCreateExternalBonusProtocol).filter(
						aExternalBonusProtocolEO -> {

							BCcProtocolEO protocolEO = aExternalBonusProtocolEO.getBonusProtocol().getProtocol();
							BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();
							if (!BCnProtocolSalesType.INDIRECT.equals(protocolTypeEO.getProtocolSalesType())) {
								return false;
							}

							if (aExternalBonusProtocolEO.getLastExternalExportLog() != null) {
								return true;
							}

							BCcExternalProtocolEO externalProtocolEO = findOrCreateExternalProtocol(protocolEO);
							if (externalProtocolEO.isExportRequired() || externalProtocolEO.getLastExternalExportLog() != null) {
								return true;
							}

							return false;
						}).min(Comparator
						.comparing((Function<BCcExternalBonusProtocolEO, Boolean>) aExternalBonusProtocolEO ->
								BCnProtocolState.ACTIVE.equals(aExternalBonusProtocolEO.getBonusProtocol().getProtocol().getProtocolState())).reversed()
						.thenComparing(aExternalBonusProtocolEO -> aExternalBonusProtocolEO.getLastExternalExportLog() != null).reversed()
						.thenComparing(aBonusProtocolEO -> aBonusProtocolEO.getBonusProtocol().getProtocol().getValidUntil()).reversed()
						.thenComparing(aBonusProtocolEO -> aBonusProtocolEO.getBonusProtocol().getProtocol().getCreatedAt()))
				.orElse(null);

		return externalBonusProtocolEO;
	}

	private BCcExternalCustomerLeaserEO findOrCreateExternalCustomerLeaser(BCcCustomerLeaserEO aCustomerLeaserEO) {

		BCcExternalCustomerLeaserEO externalCustomerLeaserEO = findOrCreateExternalData(
				aCustomerLeaserEO.getExternalCustomerLeaserCollection(),
				aCustomerLeaserEO.getMarketMandant(),
				BCcExternalCustomerLeaserEO::new,
				null,
				aExternalCustomerLeaserEO -> {
					BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
					aExternalCustomerLeaserEO.setCustomerLeaser(aCustomerLeaserEO);
					return customerDAO.insertExternalCustomerLeaser(aExternalCustomerLeaserEO);
				});

		return externalCustomerLeaserEO;
	}

	private BCiExternalSystemExportableDataEO<BCcExternalProtocolCarModelLogEO> findOrCreateExternalProtocolCarModel(
			BCcProtocolCarModelEO aProtocolCarModelEO) {

		BCcExternalProtocolCarModelEO externalProtocolCarModelEO = findOrCreateExternalData(
				aProtocolCarModelEO.getExternalProtocolCarModelCollection(),
				aProtocolCarModelEO.getProtocol().getProtocolBaseCondition().getProtocolType().getMarketMandant(),
				BCcExternalProtocolCarModelEO::new,
				aExternalProtocolCarModelEO -> BCnExternalProtocolCarModelType.PROTOCOL_CAR_MODEL.equals(aExternalProtocolCarModelEO.getExternalProtocolCarModelType()),
				aExternalProtocolCarModelEO -> {
					BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
					aExternalProtocolCarModelEO.setProtocolCarModel(aProtocolCarModelEO);
					aExternalProtocolCarModelEO.setExternalProtocolCarModelType(BCnExternalProtocolCarModelType.PROTOCOL_CAR_MODEL);
					return protocolDAO.insertExternalProtocolCarModel(aExternalProtocolCarModelEO);
				});

		BCcExternalProtocolCarModelEO externalProtocolCarModelOptionEO = findOrCreateExternalData(
				aProtocolCarModelEO.getExternalProtocolCarModelCollection(),
				aProtocolCarModelEO.getProtocol().getProtocolBaseCondition().getProtocolType().getMarketMandant(),
				BCcExternalProtocolCarModelEO::new,
				aExternalProtocolCarModelEO -> BCnExternalProtocolCarModelType.PROTOCOL_CAR_MODEL_OPTION.equals(aExternalProtocolCarModelEO.getExternalProtocolCarModelType()),
				aExternalProtocolCarModelEO -> {
					BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
					aExternalProtocolCarModelEO.setProtocolCarModel(aProtocolCarModelEO);
					aExternalProtocolCarModelEO.setExternalProtocolCarModelType(BCnExternalProtocolCarModelType.PROTOCOL_CAR_MODEL_OPTION);
					return protocolDAO.insertExternalProtocolCarModel(aExternalProtocolCarModelEO);
				});

		return new BCcExternalEntityWrapper<>(List.of(
				externalProtocolCarModelEO,
				externalProtocolCarModelOptionEO));
	}

	private BCcExternalProtocolPromoCodeEO findOrCreateExternalProtocolPromoCode(BCcProtocolPromoCodeEO aProtocolPromoCodeEO) {

		BCcExternalProtocolPromoCodeEO externalProtocolPromoCodeEO = findOrCreateExternalData(
				aProtocolPromoCodeEO.getExternalProtocolPromoCodeCollection(),
				aProtocolPromoCodeEO.getProtocol().getProtocolBaseCondition().getProtocolType().getMarketMandant(),
				BCcExternalProtocolPromoCodeEO::new,
				null,
				aExternalProtocolPromoCodeEO -> {
					BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
					aExternalProtocolPromoCodeEO.setProtocolPromoCode(aProtocolPromoCodeEO);
					return protocolDAO.insertExternalProtocolPromoCode(aExternalProtocolPromoCodeEO);
				});

		return externalProtocolPromoCodeEO;
	}

	private BCcExternalProtocolDealerAccessEO findOrCreateExternalProtocolDealerAccess(BCcProtocolDealerAccessEO aProtocolDealerAccessEO) {

		BCcExternalProtocolDealerAccessEO externalProtocolDealerAccessEO = findOrCreateExternalData(
				aProtocolDealerAccessEO.getExternalProtocolDealerAccessCollection(),
				aProtocolDealerAccessEO.getProtocol().getProtocolBaseCondition().getProtocolType().getMarketMandant(),
				BCcExternalProtocolDealerAccessEO::new,
				null,
				aExternalProtocolDealerAccessEO -> {
					BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
					aExternalProtocolDealerAccessEO.setProtocolDealerAccess(aProtocolDealerAccessEO);
					return protocolDAO.insertExternalProtocolDealerAccess(aExternalProtocolDealerAccessEO);
				});

		return externalProtocolDealerAccessEO;
	}

	private BCcExternalCarModelEO findOrCreateExternalCarModel(
			BCcCarModelEO aCarModelEO,
			BCnExternalCarModelType aExternalCarModelType) {

		BCcExternalCarModelEO externalCarModelEO = findOrCreateExternalData(
				aCarModelEO.getExternalCarModelCollection(),
				aCarModelEO.getMarketMandant(),
				BCcExternalCarModelEO::new,
				aExternalCarModelEO -> BCsObjectUtils.objectsEqual(aExternalCarModelEO.getExternalCarModelType(), aExternalCarModelType),
				aExternalCarModelEO -> {
					BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
					aExternalCarModelEO.setExternalCarModelType(aExternalCarModelType);
					aExternalCarModelEO.setCarModel(aCarModelEO);
					return carModelDAO.insertExternalCarModel(aExternalCarModelEO);
				});
		return externalCarModelEO;
	}

	private BCcExternalBonusEO findOrCreateExternalBonus(BCcBonusEO aBonusEO) {

		BCcExternalBonusEO externalBonusEO = findOrCreateExternalData(
				aBonusEO.getExternalBonusCollection(),
				aBonusEO.getMarketMandant(),
				BCcExternalBonusEO::new,
				null,
				aExternalBonusEO -> {
					BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
					aExternalBonusEO.setBonus(aBonusEO);

					return bonusDAO.insertExternalBonus(aExternalBonusEO);
				});
		return externalBonusEO;
	}

	private BCcExternalBonusProtocolEO findOrCreateExternalBonusProtocol(BCcBonusProtocolEO aBonusProtocolEO) {

		BCcExternalBonusProtocolEO externalBonusProtocolEO = findOrCreateExternalData(
				aBonusProtocolEO.getExternalBonusProtocolCollection(),
				aBonusProtocolEO.getBonus().getMarketMandant(),
				BCcExternalBonusProtocolEO::new,
				null,
				aExternalBonusProtocol -> {
					BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
					aExternalBonusProtocol.setBonusProtocol(aBonusProtocolEO);

					return bonusDAO.insertExternalBonusProtocol(aExternalBonusProtocol);
				});

		return externalBonusProtocolEO;
	}

	private BCcExternalBonusCarModelEO findOrCreateExternalBonusCarModel(BCcBonusCarModelEO aBonusCarModelEO) {

		BCcExternalBonusCarModelEO externalBonusCarModelEO = findOrCreateExternalData(
				aBonusCarModelEO.getExternalBonusCarModelCollection(),
				aBonusCarModelEO.getBonus().getMarketMandant(),
				BCcExternalBonusCarModelEO::new,
				null,
				aExternalBonusCarModelEO -> {
					BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
					aExternalBonusCarModelEO.setBonusCarModel(aBonusCarModelEO);
					aExternalBonusCarModelEO.setExcludedBonusCarModel(null);

					return bonusDAO.insertExternalBonusCarModel(aExternalBonusCarModelEO);
				});

		return externalBonusCarModelEO;
	}

	private BCcExternalBonusCarModelEO findOrCreateExternalBonusCarModel(BCcBonusExcludedCarModelEO aBonusExcludedCarModelEO) {

		BCcExternalBonusCarModelEO externalBonusCarModelEO = findOrCreateExternalData(
				aBonusExcludedCarModelEO.getExternalBonusCarModelCollection(),
				aBonusExcludedCarModelEO.getBonusExclusion().getBonus().getMarketMandant(),
				BCcExternalBonusCarModelEO::new,
				null,
				aExternalBonusCarModelEO -> {
					BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
					aExternalBonusCarModelEO.setBonusCarModel(null);
					aExternalBonusCarModelEO.setExcludedBonusCarModel(aBonusExcludedCarModelEO);

					return bonusDAO.insertExternalBonusCarModel(aExternalBonusCarModelEO);
				});

		return externalBonusCarModelEO;
	}

	private BCcExternalBonusExcludedCustomerEO findOrCreateExternalBonusExcludedCustomer(BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO) {

		BCcExternalBonusExcludedCustomerEO externalBonusExcludedCustomerEO = findOrCreateExternalData(
				aBonusExcludedCustomerEO.getExternalBonusExcludedCustomerCollection(),
				aBonusExcludedCustomerEO.getBonusExclusion().getBonus().getMarketMandant(),
				BCcExternalBonusExcludedCustomerEO::new,
				null,
				aBonusExcludedCarModelEO -> {
					BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
					aBonusExcludedCarModelEO.setBonusExcludedCustomer(aBonusExcludedCustomerEO);

					return bonusDAO.insertExternalBonusExcludedCustomer(aBonusExcludedCarModelEO);
				});

		return externalBonusExcludedCustomerEO;
	}

}
