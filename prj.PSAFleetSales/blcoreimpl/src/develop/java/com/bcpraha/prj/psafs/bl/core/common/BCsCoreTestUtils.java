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

}
