package com.bcpraha.prj.hdsm.common.to.planer.detail;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;

/**
 * <p>
 * Title: {@link BCiPlanerAusnahmegenehmigungTO}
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
 * @author Richard Lipka
 * @date 2/14/2019 3:40 PM
 */
public interface BCiPlanerAusnahmegenehmigungTO extends BCiSmartDataObject {

	/**
	 * @return ID of the Ausnahmegenehmigung
	 */
	Long getIdAusnahmegenehmigung();

	/**
	 * @return Type of Ausnahmegenehmigung
	 */
	BCnAusnahmegenehmigungType getType();

	/**
	 * @return Modell set ID
	 */
	Long getIdModellSet();

	/**
	 * @return Kulanz ID
	 */
	Long getIdAnfrage();

	/**
	 * @return Aktuelle Messung start date
	 */
	Date getModellSetVon();

	/**
	 * @return Aktuelle Messung end date
	 */
	Date getModellSetBis();

	/**
	 * @return how many Ausnahmegenehmigung of type Modell Set to generate
	 */
	Integer getModellSetAnzahlFzg();

	/**
	 * @return mandatory Begründung of the Ausnahmegenehmigung
	 */
	String getBegruendung();

}
