package com.bcpraha.prj.psafs.bl.core.extsys.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiExternalSystemConfiguration}
 * </p>
 * <p>
 * Description: External system configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.10.2020 22:58
 */
public interface BCiExternalSystemConfiguration {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * @return market mandant id
	 */
	BCcDataId getMarketMandantId();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return language code
	 */
	String getLanguageCode();

	/**
	 * @return is valid configuration
	 */
	boolean isValidConfiguration();

	/**
	 * @return is import supported
	 */
	boolean isImportSupported();

}
