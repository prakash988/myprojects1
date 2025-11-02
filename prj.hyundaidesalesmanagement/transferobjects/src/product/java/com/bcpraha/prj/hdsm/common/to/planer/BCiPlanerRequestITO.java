package com.bcpraha.prj.hdsm.common.to.planer;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanerRequestITO}
 * </p>
 * <p>
 * Description: Common transfer object used in requests for LW planer data.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/7/2019 3:48 PM
 */
@PlTO
public interface BCiPlanerRequestITO extends BCiInputDataObject {

	/**
	 * @return the unique identifier of the Haendler
	 */
	Long getIdHaendler();

	/**
	 * @return requested LW planer year
	 */
	Integer getJahr();

}
