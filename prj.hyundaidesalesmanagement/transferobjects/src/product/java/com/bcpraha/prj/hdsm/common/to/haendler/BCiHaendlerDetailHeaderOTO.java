package com.bcpraha.prj.hdsm.common.to.haendler;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiHaendlerDetailHeaderOTO}
 * </p>
 * <p>
 * Description: BCiHaendlerDetailHeaderOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10.08.2020 12:41
 */
@PlTO
@BlTO
public interface BCiHaendlerDetailHeaderOTO extends BCiOutputDataObject {
	/**
	 * @return the idHaendler
	 */
	Long getIdHaendler();

	/**
	 * @return the region
	 */
	String getRegion();

	/**
	 * @return the distrikt
	 */
	String getDistrikt();

	/**
	 * @return the haendlerNummer
	 */
	String getHaendlerNummer();

	/**
	 * @return the haendlerName
	 */
	String getHaendlerName();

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
}
