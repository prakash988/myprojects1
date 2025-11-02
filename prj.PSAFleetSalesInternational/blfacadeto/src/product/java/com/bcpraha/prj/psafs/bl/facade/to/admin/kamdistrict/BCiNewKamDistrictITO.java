package com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewKamDistrictITO}
 * </p>
 * <p>
 * Description: New KAM district ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2020 17:13
 */
@PlTO
public interface BCiNewKamDistrictITO extends BCiKamDistrictITO {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

}
