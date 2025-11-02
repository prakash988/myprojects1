package com.bcpraha.prj.psafs.bl.core.task;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;


/**
 * <p>Title: {@link BCnTaskSecurityAction}</p>
 * <p>Description: Task security action</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 9.2.2013 19:12:18
 * @version $Rev$
 *
 */
public enum BCnTaskSecurityAction implements BCiSecurityAction {

	VIEW_TASK_OVERVIEW,
	VIEW_TASK_LIST,
	EXPORT_TASK_LIST,
	VIEW_TASK,
	CREATE_TASK,
	MODIFY_TASK,
	DELETE_TASK,
	OVERVIEW_TASKS_OF_OTHER_USERS
}
