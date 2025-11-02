package com.bcpraha.prj.hdsm.common.to.planer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiPlanerAktuelleAnzahlOTO}
 * </p>
 * <p>
 * Description: Used to transfer results from calculation in planer about actual counts of cars and modell names.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 06.11.2019 16:15:54
 */
@BlTO
public interface BCiPlanerAktuelleAnzahlOTO extends BCiOutputDataObject {

	/**
	 * @return ID of modell set
	 */
	Long getIdModellSet();

	/**
	 * @return name of modell set
	 */
	String getModellSetName();

	/**
	 * @return actual count of cars in the modell set for the time the planer data where computed
	 */
	Integer getAktuelleAnzahl();

	/**
	 * @return actual count of different modell names in the modell set for the time the planer data where computed
	 */
	Integer getAktuelleAnzahlUnterschiedlicherModelle();

}
