package com.bcpraha.prj.hdsm.common.to.anfrage;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassBrowseViewItemOTO}
 * </p>
 * <p>
 * Description: AnfrageBrowseViewItemOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 18 -05-2023 10:57
 */
@PlTO(idProperty = "idAnfrage")
@BlTO
public interface BCiAnfrageBrowseViewItemOTO extends BCiOutputDataObject {

	/**
	 * Gets id kulanz.
	 *
	 * @return the id kulanz
	 */
	Long getIdAnfrage();

	/**
	 * Gets neu.
	 *
	 * @return the neu
	 */
	Boolean getIstNeuFuerAdmin();

	/**
	 * Gets zu lesen.
	 *
	 * @return the zu lesen
	 */
	Boolean getZuLesen();

	/**
	 * Gets mit kulanz.
	 *
	 * @return the mit kulanz
	 */
	Boolean getIstMitKulanz();

	/**
	 * Gets anfrage nr.
	 *
	 * @return the anfrage nr
	 */
	String getAnfrageNr();

	/**
	 * Gets anfrage typ.
	 *
	 * @return the anfrage typ
	 */
	String getAnfrageTyp();

	/**
	 * Gets anfrage typ.
	 *
	 * @return the anfrage typ
	 */
	Long getIdAnfrageTyp();

	/**
	 * Gets anlass.
	 *
	 * @return the anlass
	 */
	String getAnlass();

	/**
	 * Gets region.
	 *
	 * @return the region
	 */
	String getRegion();

	/**
	 * Gets distrikt.
	 *
	 * @return the distrikt
	 */
	String getDistrikt();

	/**
	 * Gets dlv.
	 *
	 * @return the dlv
	 */
	String getDlv();

	/**
	 * Gets status.
	 *
	 * @return the status
	 */
	BCnAnfrageStatus getStatus();

	/**
	 * Gets haendler name.
	 *
	 * @return the haendler name
	 */
	String getHaendlerName();

	/**
	 * Gets hdl nr.
	 *
	 * @return the hdl nr
	 */
	String getHdlNr();

	/**
	 * Gets hdl ort.
	 *
	 * @return the hdl ort
	 */
	String getHdlOrt();

	/**
	 * Gets zustandig.
	 *
	 * @return the zustandig
	 */
	String getZustandigBenutzerGrpName();

	/**
	 * Gets idzustandig.
	 *
	 * @return the idzustandig
	 */
	String getIdZustandig();

	/**
	 * Gets bearbeiter.
	 *
	 * @return the bearbeiter
	 */
	String getBearbeiter();

	/**
	 * Gets kulanz core.
	 *
	 * @return the kulanz core
	 */
	String getKulanzCore();

	/**
	 * Gets offer freigabe.
	 *
	 * @return the offer freigabe
	 */
	String getOfferFreigabe();

	/**
	 * Gets lesebestaetigung fehlt von.
	 *
	 * @return the lesebestaetigung fehlt von
	 */
	String getLesebestaetigungFehltVon();

	/**
	 * Gets  status final.
	 *
	 * @return the status final
	 */
	Boolean getIstStatusFinal();

	/**
	 * Gets erstellt rolle.
	 *
	 * @return the erstellt rolle
	 */
	String getErstelltRolle();

	/**
	 * Gets erstellt am.
	 *
	 * @return the erstellt am
	 */
	Date getErstelltAm();

	/**
	 * Gets erstellt durch.
	 *
	 * @return the erstellt durch
	 */
	String getErstelltDurch();

	/**
	 * Gets geaendert am.
	 *
	 * @return the geaendert am
	 */
	Date getGeaendertAm();

	/**
	 * Gets geaendert durch.
	 *
	 * @return the geaendert durch
	 */
	String getGeaendertDurch();

}
