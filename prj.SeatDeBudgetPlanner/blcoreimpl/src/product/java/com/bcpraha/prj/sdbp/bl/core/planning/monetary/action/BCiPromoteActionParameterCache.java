package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;

/**
 * <p>
 * Title: {@link BCiPromoteActionParameterCache}
 * </p>
 * <p>
 * Description: promote action parameter cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/12/2020 2:00 PM
 */
public interface BCiPromoteActionParameterCache {

	/**
	 * Gets promote action parameter
	 *
	 * @param aPromoteActionSectionType promote action section type
	 * @param aPromoteActionTypeGroupId promote action type group ID
	 * @param aPromoteActionTypeId promote action type ID
	 * @return found planning parameter
	 */
	BCcDataId getPromoteActionParameterId(
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCcDataId aPromoteActionTypeGroupId,
			BCcDataId aPromoteActionTypeId);

	interface BCiPromoteActionParameterCacheKey {

		/**
		 * @return the promote action section type
		 */
		BCnPromoteActionSectionType getPromoteActionSectionType();

		/**
		 * @return the promote action group ID
		 */
		BCcDataId getPromoteActionTypeGroupId();

		/**
		 * @return the promote action type ID
		 */
		BCcDataId getPromoteActionTypeId();
	}

	interface BCiPromoteActionParameterCacheValue {

		/**
		 * @return the promote action parameter ID
		 */
		BCcDataId getPromoteActionParameterId();
	}
}
