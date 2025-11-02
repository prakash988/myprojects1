package com.bcpraha.prj.hdsm.common.to.planer.detail;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBasicInfoOTO;

/**
 * <p>
 * Title: {@link BCiPlanerBasicInfoOTO}
 * </p>
 * <p>
 * Description: Header info for lager wagen planer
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
@BlTO
@PlTO
public interface BCiPlanerBasicInfoOTO extends BCiOutputDataObject {

	/**
	 * @return Haendler basic info
	 */
	BCiHaendlerBasicInfoOTO getHaendlerBasicInfo();

	/**
	 * @return {@code true} only if Stichtagmessung is for the given year supported, otherwise return {@code false}
	 */
	boolean isStichtagmessungSupported();

	boolean isStichtagmessungInAusnahmebedingungSupported();

}
