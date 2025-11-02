package com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;

/**
 * <p>
 * Title: {@link BCiTrophyBrowseViewOTO}
 * </p>
 * <p>
 * Description: Salesman trophy browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2019 9:14
 */
@PlTO
public interface BCiTrophyBrowseViewOTO extends BCiBaseDataListOTO<BCiTrophyItemOTO> {

	/**
	 * @return record position
	 */
	BCiRecordPositionInResultSetOTO getRecordPosition();

}
