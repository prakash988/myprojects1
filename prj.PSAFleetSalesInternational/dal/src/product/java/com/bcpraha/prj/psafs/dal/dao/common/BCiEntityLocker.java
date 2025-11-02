package com.bcpraha.prj.psafs.dal.dao.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;

/**
 * <p>
 * Title: {@link BCiEntityLocker}
 * </p>
 * <p>
 * Description: Locks entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.09.2023 10:50
 */
public interface BCiEntityLocker {

	/**
	 * Locks entity
	 *
	 * @param aEntityClass entity class
	 * @param aDataId data id
	 * @param <T> entity type
	 */
	<T extends BCcCommonPersistentEO> void lockEntity(Class<T> aEntityClass, BCcDataId aDataId);


}
