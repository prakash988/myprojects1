package com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiLwPlanerBrowseViewItemOTO}
 * </p>
 * <p>
 * Description: Haendler item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 2/1/19 10:41 AM
 */
@PlTO(idProperty = "haendlerId")
@BlTO
public interface BCiLwPlanerBrowseViewItemOTO extends BCiOutputDataObject {

	/**
	 * Get indentifier of the haendler
	 *
	 * @return identifier of the haendler
	 */
	Long getHaendlerId();

	/**
	 * Check if the haendler is active
	 *
	 * @return Boolean field "Aktiv" read from the table "Händlerstamm" in the HMD db view
	 */
	Boolean getAktiv();

	/**
	 * Check if the haendler is a neuwagen haendler
	 *
	 * @return <code>true</code> if field "Händlerart" from table Händlerstamm belongs to (Händlerbetrieb V; Händlerbetrieb V+S; Filialbetrieb  V+S; Filialbetrieb V) - else FALSE
	 */
	Boolean getIsNeuwagenHaendler();

	/**
	 * Get sales eroffnung
	 *
	 * @return Field "Sales Eröffnung zum" read from the table "Händlerstamm" in the HMD db view
	 */
	Date getSalesEroffnung();

	/**
	 * Get sales kundigung
	 *
	 * @return Field "Sales Kündigung zum" read from the table "Händlerstamm" in the HMD db view
	 */
	Date getSalesKuendigung();

	/**
	 * Get region
	 *
	 * @return Field "Region" read from the table "Händlerstamm" in the HMD db view
	 */
	String getRegion();

	/**
	 * Get distrikt
	 *
	 * @return Field "Distrikt" read from the table "Händlerstamm" in the HMD db view
	 */
	String getDistrikt();

	/**
	 * Get distrikt leiter
	 *
	 * @return First name + Surname of the user with role "DL" that is currently linked to this district in the SMS user management
	 */
	String getDistriktLeiter();

	/**
	 * Check if the haendler is LW-Messung
	 *
	 * @return <code>true</code> if Hdl aktiv = true, NW=true, haendler has a JVZ for the current year and if he is either no member of a haendler group or a "head" of a haendler group - else FALSE
	 */
	Boolean getIsLwMessung();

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
	 * @return the hauptPoolingHaendlerNummer
	 */
	String getHauptPoolingHaendlerNummer();

	/**
	 * @return the hauptPoolingHaendlerName
	 */
	String getHauptPoolingHaendlerName();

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
	 * Get JVZ einstufung LW,
	 * may be filled by user to enter a different figure to be used for "Einstufung/classification" of the haendler (instead of "JVZ)
	 *
	 * @return JVZ einstufung
	 */
	Integer getJvzEinstufungLw();

	/**
	 * @return JVZ Pooling;
	 */
	Integer getJvzPooling();

	/**
	 * Get LW mindestens
	 *
	 * @return Target value (minimum) of Lagerwagen for the haendler in the current year
	 */
	Integer getLwMindestens();

	/**
	 * Get LW mindestens vorjahr
	 *
	 * @return Target value (minimum) of Lagerwagen for the haendler in the previous year
	 */
	Integer getLwMindestensVorjahr();

	/**
	 * Get gewertet
	 *
	 * @return Count of bars in tab "Vorgabe gesamt" that touch "today"
	 */
	Integer getGewertet();

	/**
	 * Get gewerteter ohne Berücksichtigung von Karrenzzeiten
	 *
	 * @return Count of bars "<> grey" in tab "Vorgabe gesamt" that touch "today"
	 */
	Integer getGewertetOhneKarenz();

	/**
	 * Get anzahl rot
	 *
	 * @return Count of "groups" that currently (for today) show a red bar (guideline not fulfilled)
	 */
	Integer getAnzahlRot();

	/**
	 * Get anzahl grau
	 *
	 * @return Count of "groups" that currently (for today) show a grey bar (guideline only fulfilled because of "Karenz")
	 */
	Integer getAnzahlGrau();

	/**
	 * Check if LW is OK
	 *
	 * @return <code>true</code> if column "Anzahl rot" is "0" (zero) - else FALSE
	 */
	Boolean getIsLwOk();
}
