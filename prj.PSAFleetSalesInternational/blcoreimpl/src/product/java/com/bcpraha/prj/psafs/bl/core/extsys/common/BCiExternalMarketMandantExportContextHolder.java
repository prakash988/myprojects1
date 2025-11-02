package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiExternalMarketMandantExportContextHolder}
 * </p>
 * <p>
 * Description: External common export context holder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.11.2020 18:03
 */
public interface BCiExternalMarketMandantExportContextHolder {

	/**
	 * Gets external system log id.
	 *
	 * @return the externalSystemLogId
	 */
	BCcDataId getExternalSystemLogId();

	/**
	 * @return market mandant id
	 */
	BCcDataId getPrimaryMarketMandantId();

	/**
	 * @return market mandant id set
	 */
	Set<BCcDataId> getMarketMandantIdSet();

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * Resolves mandant code
	 *
	 * @param aMarketId market id
	 * @return mandant code
	 */
	String resolveMarketCode(BCcDataId aMarketId);

	/**
	 * Resolves market country
	 *
	 * @param aMarketId market id
	 * @return market country
	 */
	String resolveCountryCode(BCcDataId aMarketId);

	/**
	 * Resolves mandant code
	 *
	 * @param aMandant mandant
	 * @param aDataContextCode data context (optional)
	 * @return mandant code
	 */
	String resolveMandantCode(BCnMandant aMandant, String aDataContextCode);

	/**
	 * @return exported data count
	 */
	Integer getExportedDataCount();

	/**
	 * @param aExportedDataCountIncrement increment
	 */
	void incrementExportedDataCount(Integer aExportedDataCountIncrement);

}
