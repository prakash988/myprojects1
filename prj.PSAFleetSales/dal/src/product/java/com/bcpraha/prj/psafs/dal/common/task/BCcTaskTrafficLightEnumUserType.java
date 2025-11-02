package com.bcpraha.prj.psafs.dal.common.task;

import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcTaskTrafficLightEnumUserType}</p>
 * <p>Description: User type for task traffic light enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 20:47:39
 * @version $Rev$
 *
 */
public class BCcTaskTrafficLightEnumUserType extends BCcCommonEnumUserType<BCnTaskTrafficLight> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.task.BCcTaskTrafficLightEnumUserType"; 
	
	/**
	 * Constructs {@link BCcTaskTrafficLightEnumUserType}
	 */
	public BCcTaskTrafficLightEnumUserType() {
		super(BCnTaskTrafficLight.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
