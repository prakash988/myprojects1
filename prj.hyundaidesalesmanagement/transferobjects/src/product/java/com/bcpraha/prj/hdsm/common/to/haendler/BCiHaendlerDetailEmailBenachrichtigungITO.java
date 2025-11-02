package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiHaendlerDetailEmailBenachrichtigungITO}
 * </p>
 * <p>
 * Description: BCiHaendlerDetailITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 07.08.2020 13:00
 */
@PlTO
public interface BCiHaendlerDetailEmailBenachrichtigungITO extends BCiInputDataObject {
	/**
	 * Gets id haendler
	 *
	 * @return id haendler
	 */
	Long getIdHaendler();

	/**
	 * @return the email registration list
	 */
	@Valid
	List<BCiHaendlerEmailRegistrationItemITO> getHaendlerEmailRegistrationList();

}
