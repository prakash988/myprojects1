package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVbMonitorBrowseItemOTO}
 * </p>
 * <p>
 * Description: OTO object which represent one row in VB-browse
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/15/2019 1:54 PM
 */
@BlTO
@PlTO(idProperty = "idHandler")
public interface BCiVbMonitorBrowseItemOTO extends BCiOutputDataObject {

	/**
	 * Get indentifier of the haendler
	 *
	 * @return identifier of the haendler
	 */
	Long getIdHandler();

	/**
	 * Check if the haendler is active
	 *
	 * @return Boolean field "Aktiv" read from the table "Händlerstamm" in the HMD db view
	 */
	boolean getAktiv();

	/**
	 * Check if the haendler is a neuwagen haendler
	 *
	 * @return <code>true</code> if field "Händlerart" from table Händlerstamm belongs to (Händlerbetrieb V; Händlerbetrieb V+S; Filialbetrieb  V+S; Filialbetrieb V) - else FALSE
	 */
	boolean getIstNeuwagenHaendler();

	/**
	 * Get sales eroffnung
	 *
	 * @return Field "Sales Eröffnung zum" read from the table "Händlerstamm" in the HMD db view
	 */
	Date getSalesEroeffnungDatum();

	/**
	 * Get sales kundigung
	 *
	 * @return Field "Sales Kündigung zum" read from the table "Händlerstamm" in the HMD db view
	 */
	Date getSalesKuendigungDatum();

	/**
	 * Get region
	 *
	 * @return Field "Region" read from the table "Händlerstamm" in the HMD db view
	 */
	String getRegionName();

	/**
	 * Get distrikt
	 *
	 * @return Field "Distrikt" read from the table "Händlerstamm" in the HMD db view
	 */
	String getDistriktCode();

	/**
	 * Get distrikt leiter
	 *
	 * @return First name + Surname of the user with role "DL" that is currently linked to this district in the SMS user management
	 */
	String getDistriktLeiterName();

	/**
	 * Check if the haendler is VB-Messung
	 *
	 * @return <b>true</b> if Hdl aktiv = <b>true</b>, NW=<b>true</b>, dealer has a JVZ-Einstufung or JVZ for the current year and if he is either no member of a dealer group or a "head" of a dealer group - else <b>false</b>
	 */
	boolean isIstVbMessung();

	/**
	 * Get haendler art
	 *
	 * @return Field "Händlerart" read from the table "Händlerstamm" in the HMD db view
	 */
	String getHaendlerArt();

	/**
	 * Get haendler nummer
	 *
	 * @return Field "Haendlernummer" retrieved from the SSO web service
	 */
	@Nullable(value = false)
	String getHaendlerNummer();

	/**
	 * Get haendler name
	 *
	 * @return haendler Field "Name1" read from the table "Händlerstamm" in the HMD db view
	 */
	String getHaendlerName();

	/**
	 * Get haendler ort
	 *
	 * @return haendler Field "Ort" read from the table "Händlerstamm" in the HMD db view
	 */
	String getHaendlerOrt();

	/**
	 * Get haupthaendler nummer
	 *
	 * @return Field "Haupthändler Statistik" read from the table "Händlerstamm" in the HMD db view  - the field should only be filled if the haendler is member of a haendler group
	 */
	String getHauptHaendlerNummer();

	/**
	 * Get haupthaendler name
	 *
	 * @return Name of the "Haupthändler Statistik" in the table "Händlerstamm" of the HMD db view - the field should only be filled if the haendler is member of a haendler group
	 */
	String getHauptHaendlerName();

	/**
	 * Get JVZ
	 *
	 * @return JVZ of the haendler in the current year (might be empty - e.g. for "subdealers as part of haendler groups")
	 */
	Integer getJvz();

	/**
	 * Get JVZ vorjahr
	 *
	 * @return JVZ of the haendler in the previous year
	 */
	Integer getJvzVorjahr();

	/**
	 * Get JVZ einstufung,
	 * may be filled by user to enter a different figure to be used for "Einstufung/classification" of the haendler (instead of "JVZ)
	 *
	 * @return JVZ einstufung
	 */
	Integer getJvzEinstufungVb();

	/**
	 * @return the anzahlZulassungenImAktJahr
	 */
	Integer getAnzahlZulassungenImAktJahr();

	/**
	 * IF "80% Zielerreichtung" : is <b>true</b> = JA / is <b>false</b> = NEIN
	 *
	 * @return the ist80ProzentZielerreich
	 */
	boolean getIst80ProzentZielerreich();

	/**
	 * LW target
	 * @return the LW-Haltung
	 */
	boolean getIstLwHaltung();

	/**
	 * HGSI target
	 *
	 * @return the HGSI Vorjahr haltung
	 */
	boolean getIstHgsiVorjahr();
}
