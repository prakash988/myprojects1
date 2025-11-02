package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiModificableItemTO;

/**
 * <p>
 * Title: {@link BCiDistrictMVZItemITO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 12/1/2020 3:17 PM
 */
@PlTO
public interface BCiDistrictMVZItemITO extends BCiInputDataObject {

	Long getIdDistrikt();

	Integer getMvz();
}
