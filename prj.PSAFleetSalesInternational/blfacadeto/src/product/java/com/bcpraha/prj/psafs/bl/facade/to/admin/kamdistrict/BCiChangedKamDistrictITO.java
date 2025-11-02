package com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiChangedKamDistrictITO}
 * </p>
 * <p>
 * Description: Changed kam district ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2020 17:12
 */
@PlTO
public interface BCiChangedKamDistrictITO extends BCiKamDistrictITO, BCiVersionable {

	/**
	 * @return kam district id
	 */
	@NotNull
	BCcDataId getKamDistrictId();

}
