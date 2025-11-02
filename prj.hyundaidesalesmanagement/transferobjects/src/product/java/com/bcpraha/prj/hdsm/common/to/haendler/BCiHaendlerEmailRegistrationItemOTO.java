package com.bcpraha.prj.hdsm.common.to.haendler;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiModificableItemTO;

/**
 * <p>
 * Title: {@link BCiHaendlerEmailRegistrationItemOTO}
 * </p>
 * <p>
 * Description: BCiHaendlerEmailRegistrationOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 07.08.2020 12:18
 */
@PlTO
@BlTO
public interface BCiHaendlerEmailRegistrationItemOTO extends BCiOutputDataObject, BCiModificableItemTO {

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
	String getEmail();



}
