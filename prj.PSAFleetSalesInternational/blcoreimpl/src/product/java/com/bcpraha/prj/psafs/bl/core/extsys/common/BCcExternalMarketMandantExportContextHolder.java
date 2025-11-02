package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCcExternalMarketMandantExportContextHolder}
 * </p>
 * <p>
 * Description: External market mandant export context holder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.11.2020 18:04
 */
public abstract class BCcExternalMarketMandantExportContextHolder implements BCiExternalMarketMandantExportContextHolder {

	private final BCcDataId externalSystemLogId;
	private final BCcDataId primaryMarketMandantId;
	private final Set<BCcDataId> marketMandantIdSet;
	private final BCcDataId marketId;
	private final String marketCode;
	private final String countryCode;
	private final BCnMandant primaryMandant;
	private final Map<BCcExternalSystemMandantDataConfigurationKey, String> mandantCodeMap;
	private Integer exportedDataCount = 0;

	/**
	 * External reclid export context holder
	 *
	 * @param aExternalSystemLogId external system log id
	 * @param aPrimaryMarketMandantId market mandant id
	 * @param aMarketMandantIdSet market mandant id set
	 * @param aMarketId market id
	 * @param aMarketCode market code
	 * @param aCountryCode market country name
	 * @param aPrimaryMandant primary mandant
	 * @param aMandantCodeMap mandant code map
	 */
	public BCcExternalMarketMandantExportContextHolder(
			BCcDataId aExternalSystemLogId,
			BCcDataId aPrimaryMarketMandantId,
			Set<BCcDataId> aMarketMandantIdSet,
			BCcDataId aMarketId,
			String aMarketCode,
			String aCountryCode,
			BCnMandant aPrimaryMandant,
			Map<BCcExternalSystemMandantDataConfigurationKey, String> aMandantCodeMap) {
		externalSystemLogId = aExternalSystemLogId;
		primaryMarketMandantId = aPrimaryMarketMandantId;
		marketMandantIdSet = Collections.unmodifiableSet(aMarketMandantIdSet);
		marketId = aMarketId;
		marketCode = aMarketCode;
		countryCode = aCountryCode;
		primaryMandant = aPrimaryMandant;
		mandantCodeMap = Collections.unmodifiableMap(aMandantCodeMap);
	}

	/**
	 * @return the externalSystemLogId
	 */
	@Override
	public BCcDataId getExternalSystemLogId() {
		return externalSystemLogId;
	}

	/**
	 * @return the marketMandantId
	 */
	@Override
	public BCcDataId getPrimaryMarketMandantId() {
		return primaryMarketMandantId;
	}

	@Override
	public Set<BCcDataId> getMarketMandantIdSet() {
		return marketMandantIdSet;
	}

	/**
	 * @return the marketId
	 */
	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public String resolveMarketCode(BCcDataId aMarketId) {
		if (aMarketId == null || BCsObjectUtils.objectsEqual(marketId, aMarketId)) {
			return marketCode;
		}
		throw new IllegalArgumentException("Unsupported market [" + aMarketId + "]!");
	}

	@Override
	public String resolveCountryCode(BCcDataId aMarketId) {
		if (aMarketId == null || BCsObjectUtils.objectsEqual(marketId, aMarketId)) {
			return countryCode;
		}
		throw new IllegalArgumentException("Unsupported market [" + aMarketId + "]!");
	}

	@Override
	public String resolveMandantCode(BCnMandant aMandant, String aDataContextCode) {
		BCnMandant mandant = aMandant != null ? aMandant : primaryMandant;
		String mandantCode = mandantCodeMap.get(new BCcExternalSystemMandantDataConfigurationKey(mandant, aDataContextCode));

		if (mandantCode == null && aDataContextCode != null) {
			mandantCode = mandantCodeMap.get(new BCcExternalSystemMandantDataConfigurationKey(mandant, null));
		}

		if (mandantCode == null) {
			throw new IllegalArgumentException("Unsupported mandant [" + aMandant + "]!");
		}

		return mandantCode;
	}

	/**
	 * @return the exportedDataCount
	 */
	@Override
	public Integer getExportedDataCount() {
		return exportedDataCount;
	}

	@Override
	public void incrementExportedDataCount(Integer aExportedDataCountIncrement) {
		exportedDataCount += aExportedDataCountIncrement;
	}

}
