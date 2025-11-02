package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastGraphParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletGraphBarItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiStichtagPortletOTO;

/**
 * <p>
 * Title: {@link BCiRFPortletCore}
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
 * @date 25.11.2020 11:07
 */
public interface BCiRFPortletCore {

	//List<Integer> getJahreList();

	//List<BCiCommonLongAndStringOTO> getPortletStichtagForYearList(int aJahr);

	List<BCiStichtagPortletOTO> getAlleStichtageList();

	List<BCnForecastGeoTyp> getGeoTypeList();

	List<BCiCommonLongAndStringOTO> getRegionList();

	//List<BCiCommonLongAndStringOTO> getDistriktList();

	List<BCiPortletGraphBarItemOTO> getGraphBarList(BCiPortletForecastGraphParamsITO aParams);

	BCiPortletForecastBasicInfoOTO getBasicInfo();
}
