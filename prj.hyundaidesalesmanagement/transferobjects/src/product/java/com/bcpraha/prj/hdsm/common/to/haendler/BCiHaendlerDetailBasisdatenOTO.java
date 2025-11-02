package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiHaendlerDetailBasisdatenOTO}
 * </p>
 * <p>
 * Description: BCiHaendlerDetailBasisdatenOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10.08.2020 12:44
 */
@PlTO
@BlTO
public interface BCiHaendlerDetailBasisdatenOTO extends BCiOutputDataObject {
	/**
	 * @return the idHaendler
	 */
	Long getIdHaendler();

	/**
	 * @return the haendlerArt
	 */
	String getHaendlerArt();

	/**
	 * @return the haendlerName
	 */
	String getHaendlerName();

	/**
	 * @return the haendlerName2
	 */
	String getHaendlerName2();

	/**
	 * @return the haendlerName3
	 */
	String getHaendlerName3();

	/**
	 * @return the haendlerOrt
	 */
	String getHaendlerOrt();

	/**
	 * @return the salesEroffnung
	 */
	Date getSalesEroffnung();

	/**
	 * @return the salesKuendigung
	 */
	Date getSalesKuendigung();

	/**
	 * @return the sapNummer
	 */
	String getSapNummer();

}
