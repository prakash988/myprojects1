package com.bcpraha.prj.psafs.bl.facade.to.system;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiLanguageKeyValueOTO}
 * </p>
 * <p>
 * Description: Language key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.09.2020 13:03
 */
@PlTO
public interface BCiLanguageKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return code
	 */
	@NotNull
	String getCode();

}
