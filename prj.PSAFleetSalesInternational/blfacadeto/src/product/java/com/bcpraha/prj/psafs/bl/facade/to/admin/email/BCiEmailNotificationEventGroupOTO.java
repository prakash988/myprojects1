package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiEmailNotificationEventGroupOTO}
 * </p>
 * <p>
 * Description: Email notification event gor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.06.2023 15:46
 */
@PlTO
public interface BCiEmailNotificationEventGroupOTO extends BCiOutputDataObject {

	/**
	 * @return email notification event group name
	 */
	@Nullable(false)
	String getEmailNotificationEventGroupName();

	/**
	 * @return email n
	 */
	@Valid
	List<BCiEmailNotificationEventItemOTO> getEmailNotificationEventItemList();

}
