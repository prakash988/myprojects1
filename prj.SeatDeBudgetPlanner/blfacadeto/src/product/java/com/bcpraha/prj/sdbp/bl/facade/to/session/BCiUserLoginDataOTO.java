package com.bcpraha.prj.sdbp.bl.facade.to.session;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.system.BCnLanguage;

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
	 * @return language
	 */
	BCnLanguage getLanguage();

	/**
	 * @return language list
	 */
	List<BCnLanguage> getAvailableLanguageList();

	/**
	 * @return disclaimer
	 */
	String getDisclaimer();

}
