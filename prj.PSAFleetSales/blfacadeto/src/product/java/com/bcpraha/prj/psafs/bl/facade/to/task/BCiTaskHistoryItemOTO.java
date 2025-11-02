package com.bcpraha.prj.psafs.bl.facade.to.task;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;


/**
 * <p>Title: {@link BCiTaskHistoryItemOTO}</p>
 * <p>Description: Task info OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 8.2.2013 9:11:31
 * @version $Rev$
 *
 */
@PlTO
public interface BCiTaskHistoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return deadline date
	 */
	Date getDeadline();

	/**
	 * @return last saved task state
	 */
	BCnTaskState getState();

	/**
	 * @return date the last task state was saved on
	 */
	Date getStateChangedAt();

	/**
	 * @return name of user the last task state was saved by
	 */
	String getStateChangedByUserName();

	/**
	 * @return name of responsible user
	 */
	String getResponsibleUserName();
	
	/**
	 * @return comment text
	 */
	String getComment();

	/**
	 * @return document descriptor
	 */
	BCiKeyValueOTO<BCcDataId, String> getDocument();
	
}
