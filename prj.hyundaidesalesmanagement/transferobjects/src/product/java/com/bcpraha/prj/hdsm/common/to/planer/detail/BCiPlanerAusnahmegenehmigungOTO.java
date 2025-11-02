package com.bcpraha.prj.hdsm.common.to.planer.detail;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanerAusnahmegenehmigungOTO}
 * </p>
 * <p>
 * Description: Transfer object for Ausnahmegenehmigung
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 2/14/19 2:30 PM
 */
@PlTO
public interface BCiPlanerAusnahmegenehmigungOTO extends BCiPlanerAusnahmegenehmigungTO, BCiOutputDataObject {

	/**
	 * @return name of the last person who changed the Ausnahmegenehmigung
	 */
	String getErstelltDurch();

	/**
	 * @return timestamp of the last change of the Ausnahmegenehmigung
	 */
	Date getErstelltAm();

	/**
	 * @return Stichtagsmessung von
	 */
	BCiPlanerStichtagmessungOTO getStichtagmessungVon();

	/**
	 * @return Stichtagsmessung bis
	 */
	BCiPlanerStichtagmessungOTO getStichtagmessungBis();

}
