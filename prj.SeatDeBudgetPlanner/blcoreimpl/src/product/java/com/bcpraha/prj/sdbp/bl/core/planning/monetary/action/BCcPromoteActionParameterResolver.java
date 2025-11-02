package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;

/**
 * <p>
 * Title: {@link BCcPromoteActionParameterResolver}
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
 * @date 3/12/2020 2:01 PM
 */
@Component
@Scope(value = "prototype")
public class BCcPromoteActionParameterResolver implements BCiPromoteActionParameterResolver {

	@Autowired
	private BCiDaoManager daoManager;

	private BCiPromoteActionParameterCache cache = null;

	/**
	 * Constructs {@link BCcPromoteActionParameterResolver}
	 */
	public BCcPromoteActionParameterResolver() {
	}

	@Override
	public BCcDataId resolvePromoteActionParameterId(
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCcDataId aPromoteActionTypeGroupId,
			BCcDataId aPromoteActionTypeId) {

		if (cache == null) {
			initCache();
		}
		BCcDataId promoteActionParameterId = cache.getPromoteActionParameterId(aPromoteActionSectionType,
				aPromoteActionTypeGroupId, aPromoteActionTypeId);

		if (promoteActionParameterId == null) {
			throw new BCxDataNotFoundException(
					"A promote action parameter could not have been neither found nor resolved! promote action section type: ["
							+ aPromoteActionSectionType + "], promote action type group: [" + aPromoteActionTypeGroupId + "], promote action type: ["
							+ aPromoteActionTypeId
							+ "]");
		}

		return promoteActionParameterId;
	}

	private void initCache() {
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		cache = new BCcPromoteActionParameterCache(
				aKey -> promoteActionDAO.findPromoteActionParameter(
						aKey.getPromoteActionSectionType(),
						aKey.getPromoteActionTypeGroupId(),
						aKey.getPromoteActionTypeId()),
				aKey -> promoteActionDAO.findPromoteActionParameter(aKey.getPromoteActionSectionType(), aKey.getPromoteActionTypeGroupId(), null),
				aKey -> promoteActionDAO.findPromoteActionParameter(aKey.getPromoteActionSectionType(), null, null),
				aKey -> promoteActionDAO.findPromoteActionParameter(null, null, null));
	}
}
