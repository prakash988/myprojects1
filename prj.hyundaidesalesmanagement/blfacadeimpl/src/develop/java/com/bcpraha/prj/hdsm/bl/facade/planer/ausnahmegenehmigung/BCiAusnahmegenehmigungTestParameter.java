package com.bcpraha.prj.hdsm.bl.facade.planer.ausnahmegenehmigung;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;

/**
 * <p>
 * Title: {@link BCiAusnahmegenehmigungTestParameter}
 * </p>
 * <p>
 * Description: Ausnahmegenehmigung test parameter interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 05/03/2019 15:36
 */
public interface BCiAusnahmegenehmigungTestParameter {

	/**
	 * Get an ID of an ausnahmegenehmigung
	 *
	 * @return ausnahmegenehmigung ID
	 */
	Long getIdAusnahmegenehmigung();

	/**
	 * Get an ID of a haendler
	 *
	 * @return haendeler ID
	 */
	Long getIdHaendler();

	/**
	 * Get an ID of a stichtag periode
	 *
	 * @return stichtag periode ID
	 */
	Long getIdPlanerStichtagPeriode();

	/**
	 * Get a type of an Ausnahmegenehmigung
	 *
	 * @return Ausnahmegenehmigung type
	 */
	BCnAusnahmegenehmigungType getAusnahmegenehmigungType();

	/**
	 * Get an ID of a modell set
	 *
	 * @return modell set ID
	 */
	Long getIdModellSet();

	/**
	 * Get modell set datum von
	 *
	 * @return modell set datum von
	 */
	Date getModellSetDatumVon();

	/**
	 * Get modell set datum bis
	 *
	 * @return modell set datum bis
	 */
	Date getModellSetDatumBis();

	/**
	 * Get modell set anzahl fahrzeuge
	 *
	 * @return modell set anzahl fahrzeuge
	 */
	Integer getModellSetAnzahlFahrzeuge();

	/**
	 * Get begruendung
	 *
	 * @return begruendung
	 */
	String getBegruendung();

	/**
	 * Get stichtagmessung von ID
	 * @return stichtagmessung von ID
	 */
	Long getIdStichtagmessungVon();

	/**
	 * Get stichtagmessung bis ID
	 * @return stichtagmessung bis ID
	 */
	Long getIdStichtagmessungBis();

	/**
	 * Get stichtagmessung to be included ID
	 * @return stichtagmessung to be included ID
	 */
	Long getIdStichtagmessungToInclude();

	/**
	 * Get year
	 * @return year
	 */
	Date getYear();
}
