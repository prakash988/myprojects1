package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCurrencyKeyValueOTO}
 * </p>
 * <p>
 * Description: The currency key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.10.2020 23:32
 */
@PlTO
public interface BCiCurrencyKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the currency symbol
	 */
	String getCurrencySymbol();

}
