package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAvailableVolumeBasisVersionOTO}
 * </p>
 * <p>
 * Description: available volume basis version OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/13/2021 5:13 AM
 */
@PlTO
public interface BCiAvailableVolumeBasisVersionOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return total count
	 */
	Integer getTotalCount();

	/**
	 * @return trade count
	 */
	Integer getTradeCount();
}
