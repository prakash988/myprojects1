package com.bcpraha.prj.hdsm.common.to.admin;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiChangedBenutzerITO}
 * </p>
 * <p>
 * Description: Input data from PL to change user data.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/24/2019 9:17 AM
 */
@PlTO
public interface BCiChangedBenutzerITO extends BCiInputDataObject, BCiVersionable {
	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	Long getIdBenutzer();

	/**
	 * Gets list of user roles
	 *
	 * @return list of user roles
	 */
	@Valid
	List<BCiBenutzerRolleITO> getBenutzerRolleList();

	/**
	 * Gets list of user districts
	 *
	 * @return list of user roles
	 */
	@Valid
	List<BCiDistriktITO> getBenutzerDistriktList();

	/**
	 * Gets list of user regions
	 *
	 * @return list of user roles
	 */
	@Valid
	List<BCiRegionITO> getBenutzerRegionList();

}
