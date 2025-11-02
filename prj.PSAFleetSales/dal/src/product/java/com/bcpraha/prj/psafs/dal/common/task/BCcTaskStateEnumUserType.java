package com.bcpraha.prj.psafs.dal.common.task;

import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcTaskStateEnumUserType}</p>
 * <p>Description: User type for task state enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 20:47:39
 * @version $Rev$
 *
 */
public class BCcTaskStateEnumUserType extends BCcCommonEnumUserType<BCnTaskState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.task.BCcTaskStateEnumUserType"; 
	
	/**
	 * Constructs {@link BCcTaskStateEnumUserType}
	 */
	public BCcTaskStateEnumUserType() {
		super(BCnTaskState.class);
	}
	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
