package com.bcpraha.prj.psafs.dal.common.contact;

import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcContactTrafficLightEnumUserType}</p>
 * <p>Description: User type for contact traffic light enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 20:47:39
 * @version $Rev$
 *
 */
public class BCcContactTrafficLightEnumUserType extends BCcCommonEnumUserType<BCnContactTrafficLight> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.contact.BCcContactTrafficLightEnumUserType"; 
	
	/**
	 * Constructs {@link BCcContactTrafficLightEnumUserType}
	 */
	public BCcContactTrafficLightEnumUserType() {
		super(BCnContactTrafficLight.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
