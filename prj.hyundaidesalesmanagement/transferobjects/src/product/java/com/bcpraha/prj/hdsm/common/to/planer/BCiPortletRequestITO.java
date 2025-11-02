package com.bcpraha.prj.hdsm.common.to.planer;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPortletRequestITO}
 * </p>
 * <p>
 * Description: Common transfer object for portlet request.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 2:46 PM
 */
@PlTO
public interface BCiPortletRequestITO extends BCiInputDataObject {

	/**
	 * @return the unique identifier of the Haendler
	 */
	Long getIdHaendler();

}
