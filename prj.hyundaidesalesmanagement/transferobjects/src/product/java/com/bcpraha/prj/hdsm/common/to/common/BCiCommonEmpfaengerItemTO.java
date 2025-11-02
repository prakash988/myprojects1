package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;

/**
 * <p>
 * Title: {@link BCiCommonEmpfaengerItemTO}
 * </p>
 * <p>
 * Description: Common item of the Empfaenger-Liste for all comments where the EL is supported. We
 *  * use {@link BCiCommonLongAndStringTO} as parent because items of this type will be added via
 *  * combobox which supports {@link BCiCommonLongAndStringTO} per default.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 06-06-2023 12:14
 */
public interface BCiCommonEmpfaengerItemTO extends BCiSmartDataObject {

	/**
	 * @return <code>true</code> if the comment has already been read
	 */
	Boolean getIsRead();
}