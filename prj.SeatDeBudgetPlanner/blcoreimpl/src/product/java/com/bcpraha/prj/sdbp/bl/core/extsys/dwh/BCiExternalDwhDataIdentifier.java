package com.bcpraha.prj.sdbp.bl.core.extsys.dwh;

import com.bcpraha.prj.sdbp.bl.core.extsys.common.BCiExternalDataIdentifier;

/**
 * <p>
 * Title: {@link BCiExternalDwhDataIdentifier}
 * </p>
 * <p>
 * Description: The external DWH data identifier
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/24/2021 1:01 PM
 */
public interface BCiExternalDwhDataIdentifier extends BCiExternalDataIdentifier {

	/**
	 * @return the commission number
	 */
	String getCommissionNumber();

	/**
	 * @return the commission year
	 */
	Integer getCommissionYear();
}
