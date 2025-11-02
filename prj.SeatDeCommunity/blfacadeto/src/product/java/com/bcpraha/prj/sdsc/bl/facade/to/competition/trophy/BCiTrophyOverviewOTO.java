package com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiTrophyOverviewOTO}
 * </p>
 * <p>
 * Description: Trophy overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.05.2019 14:18
 */
@PlTO
public interface BCiTrophyOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return year
	 */
	Integer getYear();

	/**
	 * @return trophy shelf list
	 */
	List<List<BCiTrophyOverviewItemOTO>> getTrophyShelfList();

}
