package com.bcpraha.prj.sdsc.dal.eo.system;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiDepartmentDependentEO}
 * </p>
 * <p>
 * Description: Department dependent EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.09.2020 8:55
 */
public interface BCiDepartmentDependentEO {

	/**
	 * @return department
	 */
	BCcDepartmentEO getDepartment();

	/**
	 * @return department id
	 */
	default BCcDataId getDepartmentId() {

		BCcDepartmentEO departmentEO = getDepartment();
		if (departmentEO == null) {
			return null;
		}

		return departmentEO.getDepartmentId();
	}

}
