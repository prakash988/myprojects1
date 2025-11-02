package com.bcpraha.prj.sdsc.bl.common.to.competition.trophy;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiTrophyFieldItemOTO}
 * </p>
 * <p>
 * Description: Salesman trophy field item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2019 9:19
 */
@PlTO
public interface BCiTrophyFieldItemOTO extends BCiOutputDataObject {

	/**
	 * Gets label of the field
	 *
	 * @return label of the field
	 */
	String getLabel();

	/**
	 * Gets value of the field
	 *
	 * @return value of the field
	 */
	String getValue();

}
