package com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVfwFillialenPlanerBrowseViewItemOTO}
 * </p>
 * <p>
 * Description: Items for Vfw Fillialen Planer Browse
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 10:51
 */
@PlTO(idProperty = "haendlerId")
@BlTO
public interface BCiVfwFillialenPlanerBrowseViewItemOTO extends BCiOutputDataObject {

	/**
	 * Get identifier of the haendler
	 *
	 * @return identifier of the haendler
	 */
	Long getHaendlerId();

	/**
	 * Gets haendler name
	 *
	 * @return haendler name
	 */
	String getHaendlerName();

	/**
	 * @return the aktiv
	 */
	Boolean getAktiv();

	/**
	 * @return the istNeuwagenHaendlerArt
	 */
	Boolean getIstNeuwagenHaendler();

	/**
	 * @return the salesEroeffnungDatum
	 */
	Date getSalesEroeffnungDatum();

	/**
	 * @return the salesKuendigungDatum
	 */
	Date getSalesKuendigungDatum();

	/**
	 * @return the regionName
	 */
	String getRegionName();

	/**
	 * @return the distriktCode
	 */
	String getDistriktCode();

	/**
	 * @return the distriktLeiterName
	 */
	String getDistriktLeiterName();

	/**
	 * @return the istVfwFillialenMessung
	 */
	Boolean getIstVfwMessung();

	/**
	 * @return the haendlerArtBezeichnung
	 */
	String getHaendlerArtBezeichnung();

	/**
	 * @return the haendlerNummer
	 */
	String getHaendlerNummer();

	/**
	 * @return the haendlerOrt
	 */
	String getHaendlerOrt();

	/**
	 * @return the hauptHaendlerNummer
	 */
	String getHauptHaendlerNummer();

	/**
	 * @return the hauptHaendlerName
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
	 * @return the jvz
	 */
	Integer getJvz();

	/**
	 * @return the jvzVorjahr
	 */
	Integer getJvzVorjahr();

	/**
	 * @return the jvzEinstufung VFW-Filialen
	 */
	Integer getJvzEinstufungVfw();

	/**
	 * @return JVZ Pooling;
	 */
	Integer getJvzPooling();

	/**
	 * @return the vfwFillialenMindestens
	 */
	Integer getVfwMindestens();

	/**
	 * @return the vfwFillialenMindestensVorjahr
	 */
	Integer getVfwMindestensVorjahr();

	/**
	 * @return the gewertet
	 */
	Integer getGewertet();

	/**
	 * @return the gewertetOhneKarenz
	 */
	Integer getGewertetOhneKarenz();

	/**
	 * @return the anzahlRot
	 */
	Integer getAnzahlRot();

	/**
	 * @return the anzahlGrau
	 */
	Integer getAnzahlGrau();

	/**
	 * @return the istVfwFillialenOk
	 */
	Boolean getIstVfwOk();

}
