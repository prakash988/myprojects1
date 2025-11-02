package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.Collection;
import java.util.function.Function;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbReclidExportScheduler}
 * </p>
 * <p>
 * Description: External common export marker
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.11.2020 12:53
 */
public abstract class BCcExternalIfdbReclidExportScheduler extends BCcExternalCommonExportScheduler
		implements BCiExternalIfdbReclidExportScheduler {

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	private final Function<BCnProtocolState, Boolean> additionalProtocolStateRestriction;

	protected BCcExternalIfdbReclidExportScheduler(
			BCcDataId aExternalSystemId,
			boolean aIsDeltaExport,
			Function<BCnProtocolState, Boolean> aAdditionalProtocolStateRestriction) {
		super(aExternalSystemId, aIsDeltaExport);
		additionalProtocolStateRestriction = aAdditionalProtocolStateRestriction;
	}

	@Override
	public abstract void scheduleCustomerExport(BCcDataId aCustomerId);

	@Override
	public void scheduleCustomerRrdiNumberExport(BCcDataId aCustomerRrdiNumberId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = customerDAO.getCustomerRrdiNumber(aCustomerRrdiNumberId, LockMode.NONE);

		boolean exportSupported = isExportSupported(customerRrdiNumberEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		BCcCustomerEO customerEO = customerRrdiNumberEO.getCustomer();

		markCustomerForExport(customerEO, customerRrdiNumberEO.getMarketMandant());
		resolveProtocolStream(customerEO, customerRrdiNumberEO.getMarketMandant())
				.forEach(protocolEO -> markProtocolForExport(protocolEO, false));
	}

	@Override
	public void scheduleExternalCustomerExport(BCcDataId aExternalCustomerId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcExternalCustomerEO externalCustomerEO = customerDAO.getExternalCustomer(aExternalCustomerId, LockMode.NONE);

		if (BCsObjectUtils.objectsEqual(externalCustomerEO.getExternalSystem().getExternalSystemId(), getExternalSystemId())) {
			return;
		}

		this.scheduleCustomerExport(externalCustomerEO.getCustomer().getCustomerId());
	}

	@Override
	public void scheduleProtocolExport(BCcDataId aProtocolId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		boolean exportSupported = isExportSupported(protocolTypeEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		BCnProtocolState protocolState = protocolEO.getProtocolState();

		markProtocolForExport(protocolEO, !protocolState.isValid());
	}

	@Override
	public void scheduleForcedProtocolExport(BCcDataId aProtocolId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		boolean exportSupported = isExportSupported(protocolEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		markProtocolForExport(protocolEO, true);
	}

	@Override
	public void scheduleProtocolConfidentialFlagExport(BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		boolean exportSupported = isExportSupported(protocolEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		markProtocolForExport(protocolEO, true);
	}

	@Override
	public void scheduleProtocolLeaserExport(BCcDataId aProtocolLeaserId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolLeaserEO protocolLeaserEO = protocolDAO.getProtocolLeaser(aProtocolLeaserId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolLeaserEO.getProtocol().getProtocolBaseCondition().getProtocolType();

		boolean exportSupported = isExportSupported(protocolTypeEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		markProtocolLeaserForExport(protocolLeaserEO);
	}

	protected boolean markCustomerForExport(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {

		BCcExternalCustomerEO externalCustomerEO = findOrCreateExternalCustomer(aCustomerEO, aMarketMandantEO);

		boolean mandatoryFieldsValid = validateCustomer(aCustomerEO, aMarketMandantEO);
		if (!mandatoryFieldsValid) {
			unmarkCustomerForExport(aCustomerEO, aMarketMandantEO, true);
			return false;
		}

		if (externalCustomerEO.isExportRequired()) {
			return true;
		}

		boolean isCustomerRelevant = isCustomerRelevantForExport(externalCustomerEO);
		if (isCustomerRelevant) {
			externalCustomerEO.setExportRequired(true);

			markCustomerHierarchyForExport(externalCustomerEO);
			markCustomerDependentEntitiesForExport(externalCustomerEO);

			return true;
		}

		return false;
	}

	protected boolean validateCustomer(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {
		BCcDataId userEO = getCustomerCoreService().resolveCustomerOwner(aCustomerEO.getCustomerId(), aMarketMandantEO.getMandantId());
		if (userEO == null) {
			return false;
		}

		return true;
	}

	private boolean isCustomerRelevantForExport(BCcExternalCustomerEO aExternalCustomerEO) {
		boolean isFirstExport = resolveIsFirstExport(aExternalCustomerEO);
		if (!isFirstExport) {
			return true;
		}

		BCcCustomerEO customerEO = aExternalCustomerEO.getCustomer();

		boolean customerHierarchyRelevant = isCustomerHierarchyRelevant(aExternalCustomerEO);
		if (customerHierarchyRelevant) {
			return true;
		}

		boolean marketMandantContextRelevantForProtocolExistence = isMarketMandantContextRelevantForProtocolExistence();
		boolean exportRelevantProtocolExist = resolveProtocolStream(
				customerEO,
				marketMandantContextRelevantForProtocolExistence ? aExternalCustomerEO.getMarketMandant() : null)
				.map(this::findOrCreateExternalProtocol)
				.anyMatch(e -> e.isExportRequired() || !resolveIsFirstExport(e));

		if (exportRelevantProtocolExist) {
			return true;
		}

		boolean externalProtocolLeaserExist = resolveProtocolLeaserStream(customerEO, aExternalCustomerEO.getMarketMandant())
				.map(this::findOrCreateExternalProtocolLeaser)
				.anyMatch(e -> {
					if (e.isExportRequired() || !resolveIsFirstExport(e)) {
						return true;
					}
					BCcExternalProtocolEO externalProtocolEO = findOrCreateExternalProtocol(e.getProtocolLeaser().getProtocol());
					if (externalProtocolEO.isExportRequired() || !resolveIsFirstExport(externalProtocolEO)) {
						return true;
					}
					return false;
				});

		return externalProtocolLeaserExist;
	}

	protected boolean isMarketMandantContextRelevantForProtocolExistence() {
		return true;
	}

	/**
	 * Resolve if the customer is relevant for export because of its "hierarchy structure" e.g. its parents is schedule for export
	 *
	 * @param aExternalCustomerEO external customer
	 * @return true if the customer is relevant for export
	 */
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

		Collection<BCcCustomerEO> slaveCustomerCollection = customerEO.getSlaveCustomerCollection();
		boolean exportRelevantSlaveCustomerExist = slaveCustomerCollection.stream().map(e -> findOrCreateExternalCustomer(
				e,
				aExternalCustomerEO.getMarketMandant())).anyMatch(e ->
				e.isExportRequired() || !resolveIsFirstExport(e));
		if (exportRelevantSlaveCustomerExist) {
			return true;
		}
		return false;
	}

	/**
	 * Marks customer hierarchy structure (e.g. parent/child customers) for export
	 *
	 * @param aExternalCustomerEO external customer
	 */
	protected void markCustomerHierarchyForExport(BCcExternalCustomerEO aExternalCustomerEO) {
		BCcCustomerEO customerEO = aExternalCustomerEO.getCustomer();
		BCcMarketMandantEO marketMandantEO = aExternalCustomerEO.getMarketMandant();

		if (customerEO.getMasterCustomer() != null) {
			markCustomerForExport(customerEO.getMasterCustomer(), marketMandantEO);
		}
		for (BCcCustomerEO slaveCustomerEO : customerEO.getSlaveCustomerCollection()) {
			markCustomerForExport(slaveCustomerEO, marketMandantEO);
		}
	}

	/**
	 * Unmark customer hierarchy structure (e.g. parent/child customers) for export
	 *
	 * @param aCustomerEO customer
	 * @param aMarketMandantEO market mandant
	 */
	protected void unMarkCustomerHierarchy(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {
		BCcCustomerEO masterCustomerEO = aCustomerEO.getMasterCustomer();
		if (masterCustomerEO != null) {
			unmarkCustomerForExport(masterCustomerEO, aMarketMandantEO, false);
		}
		for (BCcCustomerEO customerEO : aCustomerEO.getSlaveCustomerCollection()) {
			unmarkCustomerForExport(customerEO, aMarketMandantEO, false);
		}
	}

	/**
	 * Marks customer dependant entities for export - e.g. protocols
	 *
	 * @param aExternalCustomerEO external customer
	 */
	protected void markCustomerDependentEntitiesForExport(BCcExternalCustomerEO aExternalCustomerEO) {
		BCcCustomerEO customerEO = aExternalCustomerEO.getCustomer();
		BCcMarketMandantEO marketMandantEO = aExternalCustomerEO.getMarketMandant();

		/* Try to export protocols */
		resolveProtocolStream(customerEO, marketMandantEO)
				.filter(e -> {
					BCcExternalProtocolEO externalProtocolEO = findOrCreateExternalProtocol(e);
					return !externalProtocolEO.isExportRequired();
				})
				.forEach(protocolEO -> markProtocolForExport(protocolEO, false));

		/* Try to export missing leaser for already exported protocols */
		resolveProtocolLeaserStream(customerEO, marketMandantEO)
				.filter(e -> {
					BCcExternalProtocolLeaserEO externalProtocolLeaser = findOrCreateExternalProtocolLeaser(e);
					return !externalProtocolLeaser.isExportRequired() || resolveIsFirstExport(externalProtocolLeaser);
				})
				.forEach(this::markProtocolLeaserForExport);
	}

	protected void unmarkCustomerForExport(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO, boolean aForce) {

		BCcExternalCustomerEO externalCustomerEO = findOrCreateExternalCustomer(aCustomerEO, aMarketMandantEO);

		if (!externalCustomerEO.isExportRequired()) {
			return;
		}

		if (!aForce) {
			boolean isCustomerRelevant = isCustomerRelevantForExport(externalCustomerEO);
			if (isCustomerRelevant) {
				return;
			}
		}
		externalCustomerEO.setExportRequired(false);

		unMarkCustomerDependentEntitiesForExport(externalCustomerEO);
		unMarkCustomerHierarchy(aCustomerEO, aMarketMandantEO);

	}

	/**
	 * Unmark customer dependant entities for export - e.g. protocols
	 *
	 * @param aExternalCustomerEO external customer
	 */
	protected void unMarkCustomerDependentEntitiesForExport(BCcExternalCustomerEO aExternalCustomerEO) {

		BCcCustomerEO customerEO = aExternalCustomerEO.getCustomer();
		BCcMarketMandantEO marketMandantEO = aExternalCustomerEO.getMarketMandant();

		resolveProtocolStream(customerEO, marketMandantEO).forEach(this::unmarkProtocolForExport);
		resolveProtocolLeaserStream(customerEO, marketMandantEO).forEach(this::unmarkProtocolLeaserForExport);
	}

	/**
	 * Marks protocol for export
	 *
	 * @param aProtocolEO protocol
	 * @param aForcedExport forced export
	 * @return ture if protocol is marked for export
	 */
	protected final boolean markProtocolForExport(BCcProtocolEO aProtocolEO, boolean aForcedExport) {
		BCcExternalProtocolEO externalProtocolEO = findOrCreateExternalProtocol(aProtocolEO);
		boolean isProtocolValid = validateProtocol(externalProtocolEO);
		if (!isProtocolValid) {
			unmarkProtocolForExport(aProtocolEO);
			return false;
		}

		if (!aForcedExport) {
			if (externalProtocolEO.isExportRequired()) {
				return true;
			}

			if (!resolveIsFirstExport(externalProtocolEO)) {
				externalProtocolEO.setExportRequired(true);
				return true;
			}
		}

		externalProtocolEO.setExportRequired(true);

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		boolean isCustomerExported = markCustomerForExport(aProtocolEO.getCustomer(), protocolTypeEO.getMarketMandant());
		if (!isCustomerExported) {
			externalProtocolEO.setExportRequired(false);
			return false;
		}

		markProtocolDependentEntitiesForExport(externalProtocolEO);

		return true;
	}

	/**
	 * Validates protocol for export
	 *
	 * @param aExternalProtocolEO external protocol
	 * @return validation result
	 */
	protected boolean validateProtocol(BCcExternalProtocolEO aExternalProtocolEO) {

		BCcProtocolEO protocolEO = aExternalProtocolEO.getProtocol();

		/* We cannot perform these checks if protocol was sent in the past... */
		if (aExternalProtocolEO.getLastExternalExportLog() == null) {
			/* We can send confidential protocols only if protocol was exported in the past... */
			if (protocolEO.isConfidential()) {
				return false;
			}

			if (!protocolEO.getProtocolState().isReleased()) {
				return false;
			}
		}

		if (!aExternalProtocolEO.isExportRequired() && additionalProtocolStateRestriction != null) {
			Boolean validState = additionalProtocolStateRestriction.apply(protocolEO.getProtocolState());
			if (Boolean.FALSE.equals(validState)) {
				return false;
			}
		}

		BCcDataId userId = getProtocolCoreService().resolveProtocolOwner(protocolEO.getProtocolId());
		if (userId == null) {
			return false;
		}

		/* perform other validations in overrides */
		return true;
	}

	/**
	 * Marks protocol dependent entities (e.g. leasers) for export
	 *
	 * @param aExternalProtocolEO external protocol
	 */
	protected abstract void markProtocolDependentEntitiesForExport(BCcExternalProtocolEO aExternalProtocolEO);

	protected final void unmarkProtocolForExport(BCcProtocolEO aProtocolEO) {

		BCcExternalProtocolEO externalProtocolEO = findOrCreateExternalProtocol(aProtocolEO);
		if (!externalProtocolEO.isExportRequired()) {
			return;
		}

		BCcProtocolEO protocolEO = externalProtocolEO.getProtocol();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		externalProtocolEO.setExportRequired(false);

		unmarkCustomerForExport(aProtocolEO.getCustomer(), protocolTypeEO.getMarketMandant(), false);
		unmarkProtocolDependentEntitiesForExport(externalProtocolEO);
	}

	/**
	 * Unmark protocol dependent entities (e.g. leasers) for export
	 *
	 * @param aExternalProtocolEO external protocol protocol
	 */
	protected abstract void unmarkProtocolDependentEntitiesForExport(BCcExternalProtocolEO aExternalProtocolEO);

	protected void markProtocolLeaserForExport(BCcProtocolLeaserEO aProtocolLeaserEO) {

		BCcExternalProtocolLeaserEO externalProtocolLeaserEO = findOrCreateExternalProtocolLeaser(aProtocolLeaserEO);
		if (externalProtocolLeaserEO.isExportRequired()) {
			return;
		}

		if (!resolveIsFirstExport(externalProtocolLeaserEO)) {
			externalProtocolLeaserEO.setExportRequired(true);
			return;
		}

		BCcProtocolEO protocolEO = aProtocolLeaserEO.getProtocol();
		BCcExternalProtocolEO externalProtocolEO = findOrCreateExternalProtocol(protocolEO);
		if (!externalProtocolEO.isExportRequired() && resolveIsFirstExport(externalProtocolEO)) {
			return;
		}

		externalProtocolLeaserEO.setExportRequired(true);

		BCcCustomerEO customerEO = aProtocolLeaserEO.getCustomerLeaser().getLeaserCustomer();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		boolean isCustomerExported = markCustomerForExport(customerEO, protocolTypeEO.getMarketMandant());
		if (!isCustomerExported) {
			externalProtocolLeaserEO.setExportRequired(false);
		}
		else {
			markProtocolLeaserDependentEntitiesForExport(externalProtocolLeaserEO);
		}
	}

	protected abstract void markProtocolLeaserDependentEntitiesForExport(BCcExternalProtocolLeaserEO aExternalProtocolLeaserEO);

	protected <T extends BCiExternalSystemExportableDataEO<?>> boolean isProtocolDependentEntityRelevantForExport(
			T aData,
			Function<T, BCcProtocolEO> aProtocolResolver) {

		if (aData.isExportRequired()) {
			return true;
		}

		if (!resolveIsFirstExport(aData)) {
			return true;
		}

		BCcProtocolEO protocolEO = aProtocolResolver.apply(aData);
		BCcExternalProtocolEO externalProtocolEO = findOrCreateExternalProtocol(protocolEO);
		if (!externalProtocolEO.isExportRequired() && resolveIsFirstExport(externalProtocolEO)) {
			return false;
		}

		return true;
	}

	protected void unmarkProtocolLeaserForExport(BCcProtocolLeaserEO aProtocolLeaserEO) {
		BCcProtocolTypeEO protocolTypeEO = aProtocolLeaserEO.getProtocol().getProtocolBaseCondition().getProtocolType();

		BCcExternalProtocolLeaserEO externalProtocolLeaserEO = findOrCreateExternalProtocolLeaser(aProtocolLeaserEO);

		if (!externalProtocolLeaserEO.isExportRequired()) {
			return;
		}

		externalProtocolLeaserEO.setExportRequired(false);
		unmarkCustomerForExport(aProtocolLeaserEO.getCustomerLeaser().getLeaserCustomer(), protocolTypeEO.getMarketMandant(), false);
		unmarkProtocolLeaserDependentEntitiesForExport(externalProtocolLeaserEO);
	}

	protected abstract void unmarkProtocolLeaserDependentEntitiesForExport(BCcExternalProtocolLeaserEO aExternalProtocolLeaserEO);

	protected final Stream<BCcProtocolEO> resolveProtocolStream(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {
		return aCustomerEO.getProtocolCollection().stream().filter(e -> {
			BCcProtocolTypeEO protocolTypeEO = e.getProtocolBaseCondition().getProtocolType();
			return aMarketMandantEO == null || BCsObjectUtils.objectsEqual(protocolTypeEO.getMarketMandant(), aMarketMandantEO);

		});
	}

	protected final Stream<BCcProtocolLeaserEO> resolveProtocolLeaserStream(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {
		return aCustomerEO.getLeaserCustomerCollection().stream()
				.filter(e -> aMarketMandantEO == null || BCsObjectUtils.objectsEqual(e.getMarketMandant(), aMarketMandantEO))
				.flatMap(e -> e.getProtocolLeaserCollection().stream());
	}

	protected final BCcExternalProtocolLeaserEO findOrCreateExternalProtocolLeaser(BCcProtocolLeaserEO aProtocolLeaserEO) {

		BCcExternalProtocolLeaserEO externalProtocolLeaserEO = findOrCreateExternalData(
				aProtocolLeaserEO.getExternalProtocolLeaserCollection(),
				aProtocolLeaserEO.getCustomerLeaser().getMarketMandant(),
				BCcExternalProtocolLeaserEO::new,
				null,
				aExternalProtocolLeaserEO -> {
					BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
					aExternalProtocolLeaserEO.setProtocolLeaser(aProtocolLeaserEO);
					return protocolDAO.insertExternalProtocolLeaser(aExternalProtocolLeaserEO);
				});

		return externalProtocolLeaserEO;
	}

	/**
	 * Gets the external system code for the given external system
	 *
	 * @return the external system code
	 */
	protected abstract BCnExternalSystemType getExternalSystemType();

	/**
	 * @return the customerCoreService
	 */
	protected final BCiCustomerCoreService getCustomerCoreService() {
		return customerCoreService;
	}

	/**
	 * @return the protocolCoreService
	 */
	protected final BCiProtocolCoreService getProtocolCoreService() {
		return protocolCoreService;
	}
}
