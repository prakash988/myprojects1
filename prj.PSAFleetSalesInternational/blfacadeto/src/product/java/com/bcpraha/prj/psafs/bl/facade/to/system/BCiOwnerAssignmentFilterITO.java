package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiOwnerAssignmentFilterITO}
 * </p>
 * <p>
 * Description: Owner assignment filter OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.01.2022 11:41
 */
@PlTO
public interface BCiOwnerAssignmentFilterITO extends BCiInputDataObject {

	/**
	 * @return owner user field permission level
	 */
	BCnOwnerAssignmentFilterType getFilterType();

	/**
	 * @return owner user id
	 */
	BCcDataId getOwnerUserId();

	/**
	 * @return owner area
	 */
	BCcDataId getOwnerAreaId();

}
