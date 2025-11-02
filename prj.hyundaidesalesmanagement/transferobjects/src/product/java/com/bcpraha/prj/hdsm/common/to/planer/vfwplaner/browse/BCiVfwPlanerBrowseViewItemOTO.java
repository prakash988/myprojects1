package com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVfwPlanerBrowseViewItemOTO}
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
 * @author Richard Lipka
 * @date 6/3/19 11:21 AM
 */
@PlTO(idProperty = "haendlerId")
@BlTO
public interface BCiVfwPlanerBrowseViewItemOTO extends BCiOutputDataObject {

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
	 * @return the istVfwMessung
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
	 * @return the jvzEinstufung VFW
	 */
	Integer getJvzEinstufungVfw();

	/**
	 * @return JVZ Pooling;
	 */
	Integer getJvzPooling();

	/**
	 * @return the vfwMindestens
	 */
	Integer getVfwMindestens();

	/**
	 * @return the vfwMindestensVorjahr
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
	 * @return the istVfwOk
	 */
	Boolean getIstVfwOk();

}
