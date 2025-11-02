package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiUserKamDistrictKeyValueOTO}
 * </p>
 * <p>
 * Description: User kam district key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.11.2020 13:31
 */
@PlTO
public interface BCiUserKamDistrictKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return is assigned to other user
	 */
	boolean isAssignedToOtherUser();

}
