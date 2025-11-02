package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCiHaendlerBrowseViewItemOTO}
 * </p>
 * <p>
 * Description: BCiHaendlerBrowseViewItemOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/16/2020 1:12 PM
 */
@PlTO(idProperty = "idHaendler")
@BlTO
public interface BCiHaendlerBrowseViewItemOTO extends BCiOutputDataObject {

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
	 * @return the salesEroffnung
	 */
	Date getSalesEroffnung();

	/**
	 * @return the salesKuendigung
	 */
	Date getSalesKuendigung();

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
}
