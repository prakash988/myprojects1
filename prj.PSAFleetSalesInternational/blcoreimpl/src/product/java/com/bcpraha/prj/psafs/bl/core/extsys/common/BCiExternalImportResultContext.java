package com.bcpraha.prj.psafs.bl.core.extsys.common;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalImportResultContext}
 * </p>
 * <p>
 * Description: External import result context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2020 12:17
 */
public interface BCiExternalImportResultContext {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return market mandant id
	 */
	BCcDataId getMarketMandantId();

	/**
	 * @return context code
	 */
	String getDataContextCode();

}
