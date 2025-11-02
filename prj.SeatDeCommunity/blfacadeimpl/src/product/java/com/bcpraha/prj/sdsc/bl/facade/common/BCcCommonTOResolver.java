package com.bcpraha.prj.sdsc.bl.facade.common;

import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;

/**
 * <p>
 * Title: {@link BCcCommonTOResolver}
 * </p>
 * <p>
 * Description: Common TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 19.3.2013 22:04:19
 */
public abstract class BCcCommonTOResolver implements BCiCommonTOResolver {

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	public <T extends BCcCommonEO, S extends BCiOutputDataObject> S resolveOTOMap(T aEO, Map<T, S> aEOtoOTOMap, Function<T, S> aGetOTOFunction) {

		S dataOTO = aEOtoOTOMap == null ? null : aEOtoOTOMap.get(aEO);
		if (dataOTO == null) {
			dataOTO = aGetOTOFunction.apply(aEO);

			if (aEOtoOTOMap != null) {
				aEOtoOTOMap.put(aEO, dataOTO);
			}
		}
		return dataOTO;
	}

	/**
	 * @return dao manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

}
