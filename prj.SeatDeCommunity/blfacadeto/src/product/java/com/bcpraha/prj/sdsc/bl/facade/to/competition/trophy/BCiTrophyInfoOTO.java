package com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageInfoOTO;

/**
 * <p>
 * Title: {@link BCiTrophyInfoOTO}
 * </p>
 * <p>
 * Description: Salesman trophy info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2019 9:31
 */
@PlTO
public interface BCiTrophyInfoOTO extends BCiOutputDataObject {

	/**
	 * @return identifier of the trophy step
	 */
	BCcDataId getTrophyStepId();

	/**
	 * @return the identifier of the competition
	 */
	BCcDataId getCompetitionId();

	/**
	 * Gets identifier of the trophy
	 *
	 * @return identifier of the trophy
	 */
	BCcDataId getTrophyId();

	/**
	 * @return image info
	 */
	BCiImageInfoOTO getImageInfo();

	/**
	 * @return trophy name
	 */
	String getTrophyName();

	/**
	 * @return trophy title
	 */
	String getTrophyTitle();

	/**
	 * Indicates whether the trophy has been won by the salesman
	 *
	 * @return <code>true</code> if the trophy has been won; otherwise <code>false</code>
	 */
	boolean isWon();

}
