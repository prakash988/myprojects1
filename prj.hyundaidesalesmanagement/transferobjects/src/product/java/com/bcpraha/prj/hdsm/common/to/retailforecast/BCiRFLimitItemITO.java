package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastWertNodeTyp;
import com.bcpraha.prj.hdsm.common.to.common.BCiModificableItemTO;

/**
 * <p>
 * Title: {@link BCiRFLimitItemITO}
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
 * @date 12/1/2020 3:14 PM
 */
@PlTO
public interface BCiRFLimitItemITO extends BCiInputDataObject {

	BCnForecastWertNodeTyp getNodeTyp();
	Long getIdRegion();
	Long getIdDistrikt();
	Long getIdVertriebKanal();

	List<BCiLimitModelSetITO> getLimitModelSet();
}
