package com.bcpraha.prj.sdsc.bl.common.to.community.common;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCiForumTopicMailDataOTO;

/**
 * <p>
 * Title: {@link BCiCommunityNotificationMailDataOTO}
 * </p>
 * <p>
 * Description: Community notification mail data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 19. 12. 2016 9:20:21
 */
public interface BCiCommunityNotificationMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return department
	 */
	BCnDepartment getDepartment();

	/**
	 * @return email blind carbon copy list
	 */
	String getBcc();

	/**
	 * @return date of data generation
	 */
	Date getGeneratedAt();

	/**
	 * @return start date
	 */
	Date getStartDate();

	/**
	 * @return start date
	 */
	Date getEndDate();

	/**
	 * @return the report
	 */
	BCiDocumentOTO getReport();

	/**
	 * @return forum topic list
	 */
	List<BCiForumTopicMailDataOTO> getForumTopicList();
}
