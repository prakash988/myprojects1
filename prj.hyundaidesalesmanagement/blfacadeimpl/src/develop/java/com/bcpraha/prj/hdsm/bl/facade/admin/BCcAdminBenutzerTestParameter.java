package com.bcpraha.prj.hdsm.bl.facade.admin;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCigdDistriktITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCigdRegionITO;

/**
 * <p>
 * Title: {@link BCcAdminBenutzerTestParameter}
 * </p>
 * <p>
 * Description: Admin user test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/18/2019 9:14 AM
 */
public class BCcAdminBenutzerTestParameter implements BCiAdminBenutzerTestParameter {

	private final Long userId;
	private final Integer expectedUserCount;
	private final List<BCnBenutzerRolle> userRoles;
	private final List<BCigdDistriktITO> distriktList;
	private final List<BCigdRegionITO> regionList;

	public BCcAdminBenutzerTestParameter(
			Long aUserId,
			Integer aExpectedUserCount,
			List<BCnBenutzerRolle> aBenutzerRollen,
			List<BCigdDistriktITO> aDistriktList,
			List<BCigdRegionITO> aRegionITOList) {
		userId = aUserId;
		userRoles = aBenutzerRollen;
		expectedUserCount = aExpectedUserCount;
		distriktList = aDistriktList;
		regionList = aRegionITOList;
	}


	@Override
	public Long getIdBenutzer() {
		return userId;
	}

	@Override
	public List<BCnBenutzerRolle> getBenutzerRollen() {
		return userRoles;
	}

	@Override
	public List<BCiDistriktITO> getDistriktList() {
		return null;
	}

	@Override
	public List<BCiRegionITO> getRegionList() {
		return null;
	}

	@Override
	public int getExpectedUserCount() {
		return expectedUserCount;
	}

	/**
	 * @return the userId
	 */
	public Long getUserId() {
		return userId;
	}

}
