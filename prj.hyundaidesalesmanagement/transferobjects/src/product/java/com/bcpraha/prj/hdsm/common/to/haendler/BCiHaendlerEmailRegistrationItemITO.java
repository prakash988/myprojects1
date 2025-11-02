package com.bcpraha.prj.hdsm.common.to.haendler;

import javax.validation.constraints.Email;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiModificableItemTO;
/**
 * <p>
 * Title: {@link BCiHaendlerEmailRegistrationItemITO}
 * </p>
 * <p>
 * Description: BCiHaendlerEmailRegistrationItemITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 07.08.2020 13:02
 */
@PlTO
public interface BCiHaendlerEmailRegistrationItemITO extends BCiInputDataObject, BCiModificableItemTO {
	/**
	 * @return the idEmailRegistration
	 */
	Long getIdEmailRegistration();

	/**
	 * @return the idHaendler
	 */
	Long getIdHaendler();

	/**
	 * @return the email
	 */
	//@Email
	String getEmail();
}