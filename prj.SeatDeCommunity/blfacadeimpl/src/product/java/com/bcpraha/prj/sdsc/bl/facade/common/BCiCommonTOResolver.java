package com.bcpraha.prj.sdsc.bl.facade.common;

import java.util.Map;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;

/**
 * <p>
 * Title: {@link BCiCommonTOResolver}
 * </p>
 * <p>
 * Description: Common TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 11:08
 */
public interface BCiCommonTOResolver {

	/**
	 * Resolves EO to OTO map
	 *
	 * @param aEO the entity object
	 * @param aEOtoOTOMap EO to OTO map
	 * @param aGetOTOFunction OTO factory function
	 * @param <T> entity object type
	 * @param <S> OTO object type
	 * @return return OTO
	 */
	<T extends BCcCommonEO, S extends BCiOutputDataObject> S resolveOTOMap(T aEO, Map<T, S> aEOtoOTOMap, Function<T, S> aGetOTOFunction);
}
