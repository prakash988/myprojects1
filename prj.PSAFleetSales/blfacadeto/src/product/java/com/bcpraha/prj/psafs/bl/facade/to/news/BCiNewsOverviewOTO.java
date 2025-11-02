package com.bcpraha.prj.psafs.bl.facade.to.news;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewsOverviewOTO}
 * </p>
 * <p>
 * Description: News overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 7.2.2013 13:50:25
 * @version $Rev$
 */
@PlTO
public interface BCiNewsOverviewOTO extends BCiOutputDataObject {

	/**
	 * Gets news overview items
	 * 
	 * @return news overview items
	 */
	List<BCiNewsOverviewItemOTO> getNewsItemList();

}
