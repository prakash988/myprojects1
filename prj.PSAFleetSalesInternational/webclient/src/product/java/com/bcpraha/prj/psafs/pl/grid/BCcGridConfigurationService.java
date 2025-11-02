package com.bcpraha.prj.psafs.pl.grid;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

import org.apache.commons.lang3.NotImplementedException;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.grid.BCiGridConfigurationITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.util.grid.BCiGridLocation;
import com.bcpraha.common.util.grid.BCiGridViewType;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationService;

/**
 * <p>
 * Title: {@link BCcGridConfigurationService}
 * </p>
 * <p>
 * Description: Default implementation of a simple storage for grid configurations.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev:$
 * @date 7.2.2013 9:43:18
 */
public class BCcGridConfigurationService implements BCiGridConfigurationService<BCcDataId> {

	@Override
	public BCiAbstractFilterNode loadGridFilter(BCcDataId aFilterId, BCiGridLocation aGridLocation, BCiGridViewType aGridViewType) {
		return loadGridConfig(null, null, aGridViewType).getSimpleCriteria();
	}

	@Override
	public BCcDataId saveGridFilter(BCiAbstractFilterNode aGridFilter, BCiGridLocation aGridLocation, BCiGridViewType aGridViewType) {
		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	public BCiGridConfigurationOTO loadGridConfig(BCcDataId aConfigurationId, BCiGridLocation aGridLocation, BCiGridViewType aGridViewType) {
		Map<BCiGridViewType, Supplier<BCiGridConfigurationOTO>> storage = BCsSimpleConfigurationStorage.getStorage();
		return Optional.ofNullable(storage.get(aGridViewType))
				.map(Supplier::get)
				.orElse(Optional.ofNullable(storage.get(aGridViewType.getRootViewType()))
						.map(Supplier::get)
						.orElse(null));
	}

	@Override
	public BCcDataId saveGridConfig(
			BCiGridConfigurationITO aGridConfiguration,
			BCiGridLocation aGridLocation,
			BCiGridViewType aGridViewType) {
		throw new NotImplementedException("Not yet implemented!");
	}

}
