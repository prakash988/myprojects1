package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.retailforecast.BCiRFPortletCore;
import com.bcpraha.prj.hdsm.bl.core.retailforecast.BCiRetailForecastCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastGraphParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletGraphBarItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiStichtagPortletOTO;

/**
 * <p>
 * Title: {@link BCcRetailForecastPortletFacade}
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
 * @date 25.01.2021 14:00
 */

@Service
public class BCcRetailForecastPortletFacade extends BCcCommonFacade implements BCiRetailForecastPortletFacade{

	@Autowired
	private BCiRetailForecastCore retailForecastCore;

	@Autowired
	private BCiRFPortletCore rfPortletCore;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiStichtagPortletOTO> getAlleStichtageList() {
		return rfPortletCore.getAlleStichtageList();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCommonLongAndStringOTO> getDistriktForStichtagList(Long aIdStichtag)
	{
		return retailForecastCore.getDistriktForStichtagList4Combo(aIdStichtag);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCommonLongAndStringOTO> getRegionList() {
		return rfPortletCore.getRegionList();
	}

	/*
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCommonLongAndStringOTO> getDistriktList() {
		return rfPortletCore.getDistriktList();
	}*/

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnForecastGeoTyp> getGeoTypeList() {
		return rfPortletCore.getGeoTypeList();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiPortletForecastBasicInfoOTO getBasicInfo() {
		return rfPortletCore.getBasicInfo();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiPortletGraphBarItemOTO> getGraphBarList(BCiPortletForecastGraphParamsITO aParams) {
		return rfPortletCore.getGraphBarList(aParams);
	}

}
