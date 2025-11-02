package com.bcpraha.prj.hdsm.common.to.planer.detail;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.scheduler.BCiSchedulerDataOTO;

/**
 * <p>
 * Title: {@link BCiPlanerStichtagsmessungOTO}
 * </p>
 * <p>
 * Description: Shows for each „Stichtag“ (= d-day) of the past a bar for the whole month of the Stichtag that shows.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/12/2019 12:47 PM
 */
@PlTO
public interface BCiPlanerStichtagsmessungOTO extends BCiSchedulerDataOTO, BCiOutputDataObject {

}
