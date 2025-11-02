package com.bcpraha.prj.sdsc.bl.facade.to.admin.forum;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForumTopicArticleReportDataTO}
 * </p>
 * <p>
 * Description: The forum topic article report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 31. 07. 2017 22:29:01
 */
@PlTO
public interface BCiForumTopicArticleReportDataTO extends BCiOutputDataObject {

	/**
	 * @return start date
	 */
	Date getStartDate();

	/**
	 * @return end date
	 */
	Date getEndDate();

	/**
	 * @return the list of the forum topic groups
	 */
	@Valid
	List<BCiForumTopicReportGroupItemOTO> getItemList();

}
