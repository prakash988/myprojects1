package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerRrdiNumberKeyValueOTO}
 * </p>
 * <p>
 * Description: The customer RRDI number key/value OTO
 *
 * BCiKeyValueOTO.getId() - the RRDI number
 * BCiKeyValueOTO.getValue() - a display text
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.10.2020 11:39
 */
@PlTO(idProperty = "id")
public interface BCiCustomerRrdiNumberKeyValueOTO extends BCiKeyValueOTO<String, String> {

	/**
	 * @return TRUE if the RRDI number
	 */
	boolean isRrdiNumberUsed();
}
