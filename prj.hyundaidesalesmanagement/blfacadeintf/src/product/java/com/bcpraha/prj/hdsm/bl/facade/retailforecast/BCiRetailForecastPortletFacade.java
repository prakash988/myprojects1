package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastGraphParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletGraphBarItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiStichtagPortletOTO;

/**
 * <p>
 * Title: {@link BCiRetailForecastPortletFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.01.2021 13:40
 */

@Validated
public interface BCiRetailForecastPortletFacade {

	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiStichtagPortletOTO> getAlleStichtageList();

	/**
	 * @param aIdStichtag id stichtag
	 * @return list of distrikt for stichtag
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiCommonLongAndStringOTO> getDistriktForStichtagList(@NotNull Long aIdStichtag);

	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiCommonLongAndStringOTO> getRegionList();

	/*
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiCommonLongAndStringOTO> getDistriktList();
*/

	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCnForecastGeoTyp> getGeoTypeList();

	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiPortletForecastBasicInfoOTO getBasicInfo();

	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiPortletGraphBarItemOTO> getGraphBarList(@NotNull @Valid	@ValidTO BCiPortletForecastGraphParamsITO aParams);
}
