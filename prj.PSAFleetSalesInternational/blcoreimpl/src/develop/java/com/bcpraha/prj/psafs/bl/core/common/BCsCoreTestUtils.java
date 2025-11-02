package com.bcpraha.prj.psafs.bl.core.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCsCoreTestUtils}
 * </p>
 * <p>
 * Description: Core test utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 3.1.2019 21:44:26
 */
public final class BCsCoreTestUtils {

	/**
	 * Constructs {@link BCsCoreTestUtils}
	 */
	private BCsCoreTestUtils() {
		super();
	}

	/**
	 * Creates car model identifier
	 *
	 * @param aCarModelIdValue Value of the identifier
	 * @return car model identifier
	 */
	public static BCcDataId createCarModelId(Long aCarModelIdValue) {
		BCcDataId carModelId = new BCcEntityDependentDataId(
				aCarModelIdValue,
				BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY);
		return carModelId;
	}

	/**
	 * Creates car model set identifier
	 *
	 * @param aCarModelSetIdValue Value of the identifier
	 * @return car model set identifier
	 */
	public static BCcDataId createCarModelSetId(Long aCarModelSetIdValue) {
		BCcDataId carModelSetId = new BCcEntityDependentDataId(
				aCarModelSetIdValue,
				BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY);
		return carModelSetId;
	}

	/**
	 * Creates task executor identifier
	 *
	 * @param aValue value of the identifier
	 * @return task executor identifier
	 */
	public static BCcDataId createTaskExecutorId(Long aValue) {
		BCcDataId taskExecutorId = new BCcEntityDependentDataId(
				aValue,
				BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.TASK_EXECUTOR_ID_ROOT_PRIMARY_KEY);
		return taskExecutorId;
	}

	/**
	 * Creates user session identifier
	 *
	 * @param aValue value
	 * @return user session identifier
	 */
	public static BCcDataId createUserSessionId(Long aValue) {
		BCcDataId userSessionId = new BCcEntityDependentDataId(
				aValue,
				BCcgMetadata.DSY_USER_SESSION_ENTITY.USER_SESSION_ID_ROOT_PRIMARY_KEY);
		return userSessionId;
	}

}
