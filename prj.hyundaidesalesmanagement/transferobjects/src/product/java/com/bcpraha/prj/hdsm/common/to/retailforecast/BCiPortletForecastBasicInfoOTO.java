package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;

/**
 * <p>
 * Title: {@link BCiPortletForecastBasicInfoOTO}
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
 * @author vaclav.pustejovsky
 * @date 25.11.2020 9:08
 */


@PlTO
public interface BCiPortletForecastBasicInfoOTO extends BCiOutputDataObject {

	//List<Integer> getJahreList();

	BCiStichtagPortletOTO getStichtag();

	BCnForecastGeoTyp getGeoType();

	BCiCommonLongAndStringOTO getDistrikt();

	BCiCommonLongAndStringOTO getRegion();

}
