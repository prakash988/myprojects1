package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantExportContextHolder;

/**
 * <p>
 * Title: {@link BCiExternalIfdbExportContextHolder}
 * </p>
 * <p>
 * Description: External ifdb export context holder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2020 9:47
 */
public interface BCiExternalIfdbExportContextHolder extends BCiExternalMarketMandantExportContextHolder {

	/**
	 * @param aMarketMandantId the identifier of the market mandant
	 * @return available for dealer car model map
	 */
	Map<BCcDataId, Integer> getAvailableForDealersCarModelMap(BCcDataId aMarketMandantId);
}
