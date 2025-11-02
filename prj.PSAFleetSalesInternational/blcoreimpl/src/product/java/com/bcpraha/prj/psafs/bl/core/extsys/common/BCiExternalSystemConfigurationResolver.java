package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalSystemConfigurationResolver}
 * </p>
 * <p>
 * Description: Market mandant context cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.10.2020 16:00
 */
public interface BCiExternalSystemConfigurationResolver {

	/**
	 * Resolves external system configuration
	 *
	 * @param aMarketCode market code
	 * @param aMandantCode mandant code
	 * @param aMandantSubsidiaryCode brand code (subsidiary mandant code)
	 * @return external system configuration
	 */
	BCiExternalSystemConfiguration resolveExternalSystemConfiguration(String aMarketCode, String aMandantCode, String aMandantSubsidiaryCode);

	/**
	 * Resolves mandant subsidiary code set
	 *
	 * @param aMarketCode market code
	 * @param aMandantCode mandant code
	 * @return external system configuration
	 */
	Set<String> resolveMandantSubsidiaryCodeSet(String aMarketCode, String aMandantCode);

	/**
	 * Resolves valid market id set for given code
	 *
	 * @param aMarketCode market code
	 * @return market ids
	 */
	Set<BCcDataId> resolveMarketIdSet(String aMarketCode);

	/**
	 * Resolves language codes for given market
	 *
	 * @param aMarketCode market code
	 * @return language code set
	 */
	Set<String> resolveLanguageCodeSet(String aMarketCode);

}
