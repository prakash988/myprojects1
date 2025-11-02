package com.bcpraha.prj.hdsm.common.to.anfrage;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiKulanzquoteBrowseViewItemOTO}
 * </p>
 * <p>
 * Description: Kulanzquote Browse View Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 29-05-2023 08:36
 */
@PlTO(idProperty = "idHaendler")
@BlTO
public interface BCiKulanzquoteBrowseViewItemOTO extends BCiOutputDataObject {
	/**
	 * @return the idHaendler
	 */
	Long getIdHaendler();

	/**
	 * @return the active
	 */
	Boolean getActive();

	/**
	 * @return the neuwagenHaendler
	 */
	Boolean getNeuwagenHaendler();

	/**
	 * @return the region
	 */
	String getRegion();

	/**
	 * @return the distrikt
	 */
	String getDistrikt();

	/**
	 * @return the distriktLeiter
	 */
	String getDistriktLeiter();

	/**
	 * @return the haendlerArt
	 */
	String getHaendlerArt();

	/**
	 * @return the haendlerNummer
	 */
	String getHaendlerNummer();

	/**
	 * @return the haendlerName
	 */
	String getHaendlerName();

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
	 * @return the Anzahl Kulanz
	 */
	Long getAnzahlKulanz();

	/**
	 * @return the Anzahl Kulanz
	 */
	BigDecimal getQuote();

	/**
	 * @return the jvz Jahr
	 */
	Integer getJvzJahr();

	/**
	 * @return the jvzVorjahr Jahr
	 */
	Integer getJvzVorjahrJahr();

	/**
	 * @return the hdl grp Jahr
	 */
	Integer getHdlGrpJahr();


}
