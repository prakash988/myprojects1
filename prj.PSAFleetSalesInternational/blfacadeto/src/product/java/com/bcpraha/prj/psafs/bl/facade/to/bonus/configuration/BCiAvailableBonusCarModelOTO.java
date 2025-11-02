package com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAvailableBonusCarModelOTO}
 * </p>
 * <p>
 * Description: Available bonus car model OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.08.2021 9:48
 */
@PlTO
public interface BCiAvailableBonusCarModelOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return is part of bonus protocols
	 */
	boolean isBonusProtocolCarModel();

}
