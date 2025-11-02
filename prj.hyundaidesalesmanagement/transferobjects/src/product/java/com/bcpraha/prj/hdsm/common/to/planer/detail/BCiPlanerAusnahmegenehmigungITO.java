package com.bcpraha.prj.hdsm.common.to.planer.detail;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanerAusnahmegenehmigungITO}
 * </p>
 * <p>
 * Description: ITO object for creation of Exception in LW-Planer for dealer or specific group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/14/2019 1:39 PM
 */
@PlTO
public interface BCiPlanerAusnahmegenehmigungITO extends BCiPlanerAusnahmegenehmigungTO, BCiInputDataObject {

	/**
	 * @return the unique identifier of the Haendler
	 */
	Long getIdHaendler();

	/**
	 * @return Stichtagsmessung von
	 */
	Long getIdStichtagmessungVon();

	/**
	 * @return Stichtagsmessung bis
	 */
	Long getIdStichtagmessungBis();

}
