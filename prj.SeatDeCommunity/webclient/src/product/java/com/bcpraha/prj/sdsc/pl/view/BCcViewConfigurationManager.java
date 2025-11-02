package com.bcpraha.prj.sdsc.pl.view;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;

/**
 * <p>
 * Title: {@link BCcViewConfigurationManager}
 * </p>
 * <p>
 * Description: View configuration manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.11.2018 13:47
 */
@Service
public class BCcViewConfigurationManager implements BCiViewConfigurationManager {

	@Override
	public BCiViewConfigurationOTO loadViewConfiguration(BCnViewType aViewType) {
		Map<BCnViewType, Supplier<BCiViewConfigurationOTO>> storage = BCsViewConfigurationStorage.getStorage();
		return Optional.ofNullable(storage.get(aViewType))
				.map(Supplier::get)
				.orElseThrow(() -> new IllegalArgumentException("There is no configuration for [" + aViewType + "]!"));

	}
}
