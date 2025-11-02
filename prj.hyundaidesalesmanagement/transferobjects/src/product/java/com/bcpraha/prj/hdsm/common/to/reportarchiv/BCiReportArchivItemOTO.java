package com.bcpraha.prj.hdsm.common.to.reportarchiv;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiReportArchivItemOTO}
 * </p>
 * <p>
 * Description: Report Archiv Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/22/2019 5:37 PM
 */
@BlTO
@PlTO(idProperty = "id")
public interface BCiReportArchivItemOTO extends BCiOutputDataObject {

	/**
	 * @return id
	 */
	Long getId();

	/**
	 * @return Report Typ
	 */
	String getReportTyp();

	/**
	 * @return Datenstand
	 */
	Date getDatenstand();

	/**
	 * @return Ausgeführt am
	 */
	Date getAusgefuhrtAm();

	/**
	 * @return Ausgeführt durch
	 */
	String getAusgefuhrtDurch();

	/**
	 * @return Rolle-SMS
	 */
	String getRolleBezeichnung();

	/**
	 * @return parameter
	 */
	String getParameter();

	/**
	 * @return parameter beschreibung
	 */
	String getParameterBeschreibung();
}
