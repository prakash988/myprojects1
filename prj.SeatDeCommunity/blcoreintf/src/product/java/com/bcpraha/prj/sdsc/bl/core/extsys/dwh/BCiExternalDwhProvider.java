package com.bcpraha.prj.sdsc.bl.core.extsys.dwh;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalDwhProvider}
 * </p>
 * <p>
 * Description: External Dwh provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.12.2018 14:35
 */
public interface BCiExternalDwhProvider {

	/**
	 * Imports dealer data
	 */
	void importDealerData();

	/**
	 * Imports dealer data
	 *
	 * @param aDealerId the identifier of the dealer
	 * @param aDealerNumber the dealer number
	 */
	void importDealerData(BCcDataId aDealerId, String aDealerNumber);

}
