package com.bcpraha.prj.hdsm.common.to.planer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiPlanerMinAnzahlOTO}
 * </p>
 * <p>
 * Description: Used to transfer results from calculation in planer. Holds information about required minimal count of cars.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 07.11.2019 00:54:09
 */
@BlTO
public interface BCiPlanerMinAnzahlOTO extends BCiOutputDataObject {

	/**
	 * @return modell set required minimal anzahl
	 */
	Integer getMinAnzahl();

	/**
	 * @return modell set required minimal count of unterschiedlicher modelle
	 */
	Integer getMinAnzahlUnterschiedlicherModelle();

}
