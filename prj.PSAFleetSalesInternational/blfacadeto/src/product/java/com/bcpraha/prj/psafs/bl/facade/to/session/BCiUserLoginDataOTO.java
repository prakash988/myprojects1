package com.bcpraha.prj.psafs.bl.facade.to.session;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiUserLoginDataOTO}
 * </p>
 * <p>
 * Description: Login Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.10.2020 8:14
 */
@PlTO
public interface BCiUserLoginDataOTO extends BCiOutputDataObject {

	/**
	 * @return user login possibility list
	 */
	@Valid
	List<BCiUserLoginPossibilityOTO> getUserLoginPossibilityList();

	/**
	 * @return invalid user login possibility list
	 */
	List<String> getInvalidUserLoginPossibilityList();

	/**
	 * @return corruptedUserLoginPossibilityList
	 */
	List<String> getCorruptedUserLoginPossibilityList();

}
