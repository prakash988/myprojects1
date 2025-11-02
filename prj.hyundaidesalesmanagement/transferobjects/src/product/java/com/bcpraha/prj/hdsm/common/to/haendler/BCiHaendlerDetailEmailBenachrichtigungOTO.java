package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiHaendlerDetailEmailBenachrichtigungOTO}
 * </p>
 * <p>
 * Description: BCiHaendlerDetailOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 07.08.2020 10:01
 */
@PlTO
@BlTO
public interface BCiHaendlerDetailEmailBenachrichtigungOTO extends BCiOutputDataObject {

	/**
	 * @return the idHaendler
	 */
	Long getIdHaendler();

	/**
	 * @return the email registration list
	 */
	List<BCiHaendlerEmailRegistrationItemOTO> getHaendlerEmailRegistrationList();

	/**
	 * @return the permission for modification of email addresses for Email Benachrichtigung (= for email notification).
	 */
	BCnPermissionLevel getEmailBenachrichtigungModificationPermissionLevel();
}
