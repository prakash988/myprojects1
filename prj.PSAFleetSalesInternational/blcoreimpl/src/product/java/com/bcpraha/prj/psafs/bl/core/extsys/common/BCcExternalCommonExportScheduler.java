package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.Collection;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonExportScheduler}
 * </p>
 * <p>
 * Description: External common export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.09.2022 10:51
 */
public class BCcExternalCommonExportScheduler {

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCcExternalSystemConfigurationHelper externalSystemConfigurationHelper;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	private final BCcDataId externalSystemId;
	private final boolean isDeltaExport;

	/**
	 * @param aExternalSystemId external system id
	 * @param aIsDeltaExport is delta export
	 */
	public BCcExternalCommonExportScheduler(BCcDataId aExternalSystemId, boolean aIsDeltaExport) {
		externalSystemId = aExternalSystemId;
		isDeltaExport = aIsDeltaExport;
	}

	protected final boolean resolveIsFirstExport(BCiExternalSystemExportableDataEO<?> aExportableDataEO) {
		return aExportableDataEO.getLastExternalExportLog() == null || !isDeltaExport;
	}

	protected final boolean isDeltaExport() {
		return isDeltaExport;
	}

	protected final BCcDataId getExternalSystemId() {
		if (externalSystemId == null) {
			throw new IllegalStateException("The external system identifier was not defined for the provider!");
		}

		return externalSystemId;
	}

	protected boolean isExportSupported(BCcDataId aMarketMandantId) {

		boolean isExportSupported = getExternalSystemConfigurationHelper().isExportSupported(getExternalSystemId(), aMarketMandantId);
		return isExportSupported;

	}

	protected final BCcExternalCustomerEO findOrCreateExternalCustomer(BCcCustomerEO aCustomerEO, BCcMarketMandantEO aMarketMandantEO) {

		BCcExternalCustomerEO externalCustomerEO = findOrCreateExternalData(
				aCustomerEO.getExternalCustomerCollection(),
				aMarketMandantEO,
				BCcExternalCustomerEO::new,
				null,
				aExternalCustomerEO -> {
					BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
					aExternalCustomerEO.setCustomer(aCustomerEO);
					return customerDAO.insertExternalCustomer(aExternalCustomerEO);
				});

		return externalCustomerEO;
	}

	protected final BCcExternalProtocolEO findOrCreateExternalProtocol(BCcProtocolEO aProtocolEO) {

		BCcExternalProtocolEO externalProtocolEO = findOrCreateExternalData(
				aProtocolEO.getExternalProtocolCollection(),
				aProtocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant(),
				BCcExternalProtocolEO::new,
				null,
				aExternalProtocolEO -> {
					BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
					aExternalProtocolEO.setProtocol(aProtocolEO);
					return protocolDAO.insertExternalProtocol(aExternalProtocolEO);
				});

		return externalProtocolEO;
	}

	protected <T extends BCiExternalSystemDataEO<?>> T findOrCreateExternalData(
			Collection<T> aExternalDataCollection,
			BCcMarketMandantEO aMarketMandantEO,
			Supplier<T> aExternalDataCreator,
			Predicate<T> aFilter,
			Function<T, T> aInsertFunction) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		BCcDataId externalSystemId = getExternalSystemId();

		T externalData = findExternalData(aExternalDataCollection, aMarketMandantEO, aFilter);
		if (externalData == null) {
			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(externalSystemId);
			externalData = aExternalDataCreator.get();
			externalData.setExternalSystem(externalSystemEO);
			externalData.setMarketMandant(aMarketMandantEO);
			return aInsertFunction.apply(externalData);
		}

		return externalData;
	}

	protected <T extends BCiExternalSystemDataEO<?>> T findExternalData(
			Collection<T> aExternalDataCollection,
			BCcMarketMandantEO aMarketMandantEO,
			Predicate<T> aFilter) {

		BCcDataId externalSystemId = getExternalSystemId();

		Predicate<T> filter = aFilter != null ? aFilter : e -> true;

		T externalData = aExternalDataCollection.stream()
				.filter(e -> BCsObjectUtils.objectsEqual(externalSystemId, e.getExternalSystem().getExternalSystemId()))
				.filter(e -> BCsObjectUtils.objectsEqual(aMarketMandantEO, e.getMarketMandant()))
				.filter(filter)
				.findFirst()
				.orElse(null);

		return externalData;
	}

	/**
	 * @return session core service
	 */
	protected final BCiSessionCoreService getSessionCoreService() {
		return sessionCoreService;
	}

	/**
	 * @return dao manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return external system configuration helper
	 */
	protected final BCcExternalSystemConfigurationHelper getExternalSystemConfigurationHelper() {
		return externalSystemConfigurationHelper;
	}

	/**
	 * @return transactional concurrency mediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}
}
