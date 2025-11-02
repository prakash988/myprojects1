package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;

/**
 * <p>
 * Title: {@link BCiPromoteActionParameterResolver}
 * </p>
 * <p>
 * Description: promote action parameter resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/13/2020 8:36 AM
 */
public interface BCiPromoteActionParameterResolver {

	/**
	 * Resolves promote action parameter id
	 *
	 * @param aPromoteActionSectionType promote action section type
	 * @param aPromoteActionTypeGroupId promote action type group ID
	 * @param aPromoteActionTypeId promote action type ID
	 * @return promote action parameter id
	 */
	BCcDataId resolvePromoteActionParameterId(
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCcDataId aPromoteActionTypeGroupId,
			BCcDataId aPromoteActionTypeId);
}
