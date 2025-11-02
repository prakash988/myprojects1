package com.bcpraha.prj.sdsc.bl.facade.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiUserLoginPossibilityOTO}
 * </p>
 * <p>
 * Description: User login possibility OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 19 $
 * @date 16.2.2016 16:22:40
 */
@PlTO
public interface BCiUserLoginPossibilityOTO extends BCiOutputDataObject {

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * @return department
	 */
	BCnDepartment getDepartment();

	/**
	 * @return text
	 */
	String getText();

}
