package com.bcpraha.prj.psafs.bl.core.extsys.carpool;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalCarPoolProvider}
 * </p>
 * <p>
 * Description: External car pool provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.09.2023 12:03
 */
@Service
public class BCcExternalCarPoolProvider extends BCcExternalCommonProvider implements BCiExternalCarPoolProvider {

	private final Map<BCcDataId, BCiExternalSpecificCarPoolProvider> providerMap = new HashMap<>();

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.GENERIC_CAR_POOL;
	}

	/**
	 * Initializes the external system provider
	 */
	protected void initializeProvider() {
		super.initializeProvider();

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		Collection<BCiExternalSpecificCarPoolProvider> externalSpecificCarPoolProviderCollection = getApplicationContext().getBeansOfType(
				BCiExternalSpecificCarPoolProvider.class).values();

		Map<String, BCiExternalSpecificCarPoolProvider> serviceCodeProviderMap = new HashMap<>();
		for (BCiExternalSpecificCarPoolProvider externalSpecificCarPoolProvider : externalSpecificCarPoolProviderCollection) {
			String externalServiceCode = externalSpecificCarPoolProvider.getExternalServiceCode();
			if (serviceCodeProviderMap.put(externalServiceCode, externalSpecificCarPoolProvider) != null) {
				throw new IllegalStateException("Multiple car pool providers defined for the code [" + externalServiceCode + "]!");
			}
		}

		getTransactionalConcurrencyMediator().execute(() -> {

			List<BCcExternalSystemConfigurationEO> externalSystemConfigurationList = externalSystemDAO.getExternalSystemConfigurationList(
					this.getExternalSystemId(),
					null,
					null,
					null,
					true);

			for (BCcExternalSystemConfigurationEO externalSystemConfigurationEO : externalSystemConfigurationList) {
				BCcMarketMandantEO marketMandantEO = externalSystemConfigurationEO.getMarketMandant();
				String externalServiceCode = externalSystemConfigurationEO.getExternalServiceCode();

				if (StringUtils.isEmpty(externalServiceCode)) {
					getLogger().warn("No external service code for market mandant  [" + marketMandantEO.getMarketMandantId() + "]");
					continue;
				}

				BCiExternalSpecificCarPoolProvider externalSpecificCarPoolProvider = serviceCodeProviderMap.get(externalServiceCode);
				if (externalSpecificCarPoolProvider == null) {
					getLogger().warn(
							"No car pool provider for the code [" + externalServiceCode + "] for market mandant  [" + marketMandantEO.getMarketMandantId()
									+ "]");
					continue;
				}

				BCiExternalSpecificCarPoolProvider previousProvider = providerMap.put(
						marketMandantEO.getMarketId(),
						externalSpecificCarPoolProvider);
				if (previousProvider != null && !BCsObjectUtils.objectsEqual(
						previousProvider.getExternalServiceCode(),
						externalSpecificCarPoolProvider.getExternalServiceCode())) {
					throw new IllegalStateException("Multiple car pool providers defined for the market [" + marketMandantEO.getMarketId() + "]!");
				}
			}
		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "External Provider init");

	}

	@Override
	public boolean resolveIsExternalSystemSupportedForMarket(BCcDataId aMarketId) {
		BCiExternalSpecificCarPoolProvider externalMarketSpecificCarPoolProvider = resolveSpecificCarPoolProvider(aMarketId);
		return externalMarketSpecificCarPoolProvider != null;
	}

	@Override
	public String resolveExternalCarPoolProviderServiceName(BCcDataId aMarketId) {
		BCiExternalSpecificCarPoolProvider externalSpecificCarPoolProvider = resolveSpecificCarPoolProvider(aMarketId);
		if (externalSpecificCarPoolProvider == null) {
			return null;
		}
		return externalSpecificCarPoolProvider.getExternalServiceName();
	}

	@Override
	public List<BCiExternalCarPoolData> resolveExternalCarPoolData(
			BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiExternalSpecificCarPoolProvider externalMarketSpecificCarPoolProvider = resolveSpecificCarPoolProvider(customerEO.getMarketId());
		if (externalMarketSpecificCarPoolProvider == null) {
			throw new IllegalStateException("No car pool provider for the market [" + customerEO.getMarketId() + "]!");
		}

		BCiExternalSpecificCarPoolProvider.BCiExternalCarPoolResult externalCarPoolResult = externalMarketSpecificCarPoolProvider.resolveCarPoolData(
				getExternalSystemId(),
				customerEO);

		if (externalCarPoolResult.isSuccess()) {
			return externalCarPoolResult.getCarPoolDataList();
		}

		getLogger().error("External car pool provider failed", externalCarPoolResult.getException());

		return null;
	}

	@Override
	public boolean resolveIsExternalSystemSupported(BCcDataId aMarketMandantId) {
		boolean isExternalSystemSupported = super.resolveIsExternalSystemSupported(aMarketMandantId);
		if (!isExternalSystemSupported) {
			return false;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCiExternalSpecificCarPoolProvider externalSpecificCarPoolProvider = resolveSpecificCarPoolProvider(marketMandantEO.getMarketId());
		if (externalSpecificCarPoolProvider == null) {
			return false;
		}

		return true;
	}

	private BCiExternalSpecificCarPoolProvider resolveSpecificCarPoolProvider(BCcDataId aMarketId) {
		BCiExternalSpecificCarPoolProvider externalMarketSpecificCarPoolProvider = providerMap.get(aMarketId);
		return externalMarketSpecificCarPoolProvider;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[0];
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method importExternalData not supported.");
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}

	@Override
	public Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet() {
		return Collections.emptySet();
	}
}
