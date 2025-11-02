package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;

/**
 * <p>
 * Title: {@link BCcExternalSystemConfigurationResolver}
 * </p>
 * <p>
 * Description: External system configuration resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.10.2020 16:07
 */
@Component
@Scope(value = "prototype")
public class BCcExternalSystemConfigurationResolver implements BCiExternalSystemConfigurationResolver {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	private Map<BCcExternalSystemConfigurationKey, BCiExternalSystemConfiguration> cache;

	private Map<BCcExternalSystemConfigurationKey, Set<String>> mandantSubsidiaryCodeCache;

	private Map<String, Set<BCcDataId>> marketCodeMap;

	private Map<String, Set<String>> languageCodeMap;

	private final BCcDataId externalSystemId;

	/**
	 * @param aExternalSystemId external sytem id
	 */
	public BCcExternalSystemConfigurationResolver(BCcDataId aExternalSystemId) {
		externalSystemId = aExternalSystemId;
	}

	@PostConstruct
	protected void initialize() {

		transactionalConcurrencyMediator.execute(
				() -> {
					BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
					BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(externalSystemId);

					cache = new HashMap<>();
					mandantSubsidiaryCodeCache = new HashMap<>();
					marketCodeMap = new HashMap<>();
					languageCodeMap = new HashMap<>();
					for (BCcExternalSystemConfigurationEO externalSystemConfigurationEO : externalSystemEO.getExternalSystemConfigurationCollection()) {

						BCcExternalSystemConfigurationKey key = new BCcExternalSystemConfigurationKey(
								externalSystemConfigurationEO.getExternalMarketCode(),
								externalSystemConfigurationEO.getExternalMandantCode(),
								externalSystemConfigurationEO.getExternalMandantSubsidiaryCode());
						BCcExternalSystemConfigurationKey mandantSubsidiaryKey = new BCcExternalSystemConfigurationKey(
								externalSystemConfigurationEO.getExternalMarketCode(),
								externalSystemConfigurationEO.getExternalMandantCode(),
								null);

						BCiExternalSystemConfiguration configuration = new BCcExternalSystemConfiguration(
								externalSystemConfigurationEO.getMarketId(),
								externalSystemConfigurationEO.getMandant().getMandantId(),
								externalSystemConfigurationEO.getMarketMandantId(),
								externalSystemConfigurationEO.getMandant().getMandant(),
								externalSystemConfigurationEO.getExternalLanguageCode(),
								true,
								externalSystemConfigurationEO.isImportSupported());

						cache.put(key, configuration);
						if (externalSystemConfigurationEO.getExternalMandantSubsidiaryCode() != null) {
							Set<String> configurationSet = mandantSubsidiaryCodeCache.computeIfAbsent(
									mandantSubsidiaryKey,
									aKey -> new HashSet<>());
							configurationSet.add(externalSystemConfigurationEO.getExternalMandantSubsidiaryCode());
						}

						if (externalSystemConfigurationEO.isImportSupported()) {
							Set<BCcDataId> marketIdSet = marketCodeMap.computeIfAbsent(
									externalSystemConfigurationEO.getExternalMarketCode(),
									aS -> new HashSet<>());
							marketIdSet.add(externalSystemConfigurationEO.getMarketId());

							if (externalSystemConfigurationEO.getExternalLanguageCode() != null) {
								Set<String> languageCodeSet = languageCodeMap.computeIfAbsent(
										externalSystemConfigurationEO.getExternalMarketCode(),
										aS -> new HashSet<>());
								languageCodeSet.add(externalSystemConfigurationEO.getExternalLanguageCode());
							}
						}
					}
				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"External system configuration loading");

	}

	@Override
	public BCiExternalSystemConfiguration resolveExternalSystemConfiguration(
			String aMarketCode,
			String aMandantCode,
			String aMandantSubsidiaryCode) {

		BCcExternalSystemConfigurationKey externalSystemConfigurationKey = new BCcExternalSystemConfigurationKey(
				aMarketCode,
				aMandantCode,
				aMandantSubsidiaryCode);
		BCiExternalSystemConfiguration externalSystemConfiguration = cache.computeIfAbsent(
				externalSystemConfigurationKey,
				e -> new BCcExternalSystemConfiguration(null, null, null, null, null, true, false));

		return externalSystemConfiguration;
	}

	@Override
	public Set<String> resolveMandantSubsidiaryCodeSet(String aMarketCode, String aMandantCode) {
		BCcExternalSystemConfigurationKey externalSystemConfigurationKey = new BCcExternalSystemConfigurationKey(
				aMarketCode,
				aMandantCode,
				null);

		Set<String> mandantSubsidiaryCodeSet = mandantSubsidiaryCodeCache.computeIfAbsent(
				externalSystemConfigurationKey,
				aKey -> Collections.emptySet());

		return mandantSubsidiaryCodeSet;
	}

	@Override
	public Set<BCcDataId> resolveMarketIdSet(String aMarketCode) {
		Set<BCcDataId> marketIdSet = marketCodeMap.computeIfAbsent(
				aMarketCode,
				aKey -> Collections.emptySet());
		return marketIdSet;
	}

	@Override
	public Set<String> resolveLanguageCodeSet(String aMarketCode) {
		Set<String> languageCodeSet = languageCodeMap.computeIfAbsent(aMarketCode, aKey -> Collections.emptySet());
		return languageCodeSet;
	}

	private static final class BCcExternalSystemConfiguration implements BCiExternalSystemConfiguration {

		private final BCcDataId marketId;
		private final BCcDataId mandantId;
		private final BCcDataId marketMandantId;
		private final BCnMandant mandant;
		private final String languageCode;
		private final boolean isValidConfiguration;
		private final boolean isImportSupported;

		private BCcExternalSystemConfiguration(
				BCcDataId aMarketId,
				BCcDataId aMandantId,
				BCcDataId aMarketMandantId,
				BCnMandant aMandant,
				String aLanguageCode,
				boolean aIsValidConfiguration,
				boolean aIsImportSupported) {
			marketId = aMarketId;
			mandantId = aMandantId;
			marketMandantId = aMarketMandantId;
			mandant = aMandant;
			languageCode = aLanguageCode;
			isValidConfiguration = aIsValidConfiguration;
			isImportSupported = aIsImportSupported;
		}

		/**
		 * @return the marketId
		 */
		@Override
		public BCcDataId getMarketId() {
			return marketId;
		}

		/**
		 * @return the mandantId
		 */
		@Override
		public BCcDataId getMandantId() {
			return mandantId;
		}

		/**
		 * @return the marketMandantId
		 */
		@Override
		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		/**
		 * @return the mandant
		 */
		@Override
		public BCnMandant getMandant() {
			return mandant;
		}

		@Override
		public String getLanguageCode() {
			return languageCode;
		}

		/**
		 * @return the validConfiguration
		 */
		@Override
		public boolean isValidConfiguration() {
			return isValidConfiguration;
		}

		/**
		 * @return the importSupported
		 */
		@Override
		public boolean isImportSupported() {
			return isImportSupported;
		}
	}

	private static final class BCcExternalSystemConfigurationKey {

		private final String externalMarketCode;
		private final String externalMandantCode;
		private final String externalMandantSubsidiaryCode;

		private BCcExternalSystemConfigurationKey(
				String aExternalMarketCode,
				String aExternalMandantCode,
				String aExternalMandantSubsidiaryCode) {
			externalMarketCode = aExternalMarketCode;
			externalMandantCode = aExternalMandantCode;
			externalMandantSubsidiaryCode = aExternalMandantSubsidiaryCode;
		}

		@Override
		public boolean equals(Object aOther) {
			if (this == aOther) {
				return true;
			}
			if (aOther == null || getClass() != aOther.getClass()) {
				return false;
			}
			BCcExternalSystemConfigurationKey that = (BCcExternalSystemConfigurationKey) aOther;
			return Objects.equals(externalMarketCode, that.externalMarketCode)
					&& Objects.equals(externalMandantCode, that.externalMandantCode)
					&& Objects.equals(externalMandantSubsidiaryCode, that.externalMandantSubsidiaryCode);
		}

		@Override
		public int hashCode() {
			return Objects.hash(externalMarketCode, externalMandantCode, externalMandantSubsidiaryCode);
		}
	}

}
