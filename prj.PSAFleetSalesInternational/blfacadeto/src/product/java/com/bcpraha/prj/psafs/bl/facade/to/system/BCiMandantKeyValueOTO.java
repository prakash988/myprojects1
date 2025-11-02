package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiMandantKeyValueOTO}
 * </p>
 * <p>
 * Description: The mandant key/value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.12.2020 18:27
 */
@PlTO
public interface BCiMandantKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return mandant code
	 */
	String getMandantCode();

}
