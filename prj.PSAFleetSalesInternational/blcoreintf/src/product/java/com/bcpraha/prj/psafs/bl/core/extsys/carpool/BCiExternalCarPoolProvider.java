package com.bcpraha.prj.psafs.bl.core.extsys.carpool;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;

/**
 * <p>
 * Title: {@link BCiExternalCarPoolProvider}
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
 * @date 07.09.2023 15:46
 */
public interface BCiExternalCarPoolProvider extends BCiExternalCommonProvider {

	/**
	 * Resolves whether the external system is supported for the market
	 *
	 * @param aMarketId the identifier of the market
	 * @return true if the external system is supported
	 */
	boolean resolveIsExternalSystemSupportedForMarket(BCcDataId aMarketId);

	/**
	 * Resolve external service code
	 *
	 * @param aMarketId market id
	 * @return external car pool provider service code
	 */
	String resolveExternalCarPoolProviderServiceName(BCcDataId aMarketId);

	/**
	 * Gets external car pool data
	 *
	 * @param aCustomerId customer id
	 * @return car pool data
	 */
	List<BCiExternalCarPoolData> resolveExternalCarPoolData(BCcDataId aCustomerId);

}
