package com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVfwAnfrageComboRequestITO}
 * </p>
 * <p>
 * Description: Request for data for Anfrage combo
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 27-10-2023 08:54
 */
@PlTO
public interface BCiVfwAnfrageComboRequestITO extends BCiInputDataObject {

	/**
	 * @return id of the dealer
	 */
	Long getIdHaendler();

	/**
	 * @return year of the VFW plan
	 */
	Integer getJahr();

}
