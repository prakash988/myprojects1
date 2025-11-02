package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiEmailNotificationUserOTO}
 * </p>
 * <p>
 * Description: Email notification user OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.06.2023 11:34
 */
@PlTO
public interface BCiEmailNotificationUserOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return email
	 */
	String getEmail();

}
