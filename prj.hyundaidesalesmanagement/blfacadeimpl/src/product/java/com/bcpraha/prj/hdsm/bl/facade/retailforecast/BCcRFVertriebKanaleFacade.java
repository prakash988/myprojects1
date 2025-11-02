package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.retailforecast.BCiRFVertriebKanaleCore;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalCopyParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalListParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalOTO;

/**
 * <p>
 * Title: {@link BCcRFVertriebKanaleFacade}
 * </p>
 * <p>
 * Description: BCcRetailForecastFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 05.05.2020 0:29
 */
@Service
public class BCcRFVertriebKanaleFacade extends BCcCommonFacade implements BCiRFVertriebKanaleFacade {

	@Autowired
	private BCiRFVertriebKanaleCore rfVertriebKanaleCore;

	/*
	* VERTRIEB_KANAL
	*/
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_VERTRIEBKANAL_LIST)
	public BCiVertriebKanalOTO getVertriebKanalList(BCiVertriebKanalListParamsITO aParams)
	{
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();

		return rfVertriebKanaleCore.getVertriebKanalList(aParams, sessionBenutzer);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_VERTRIEBKANAL_LIST)
	public List<BCiCommonLongAndStringOTO> getModelSetList4Combo(int aJahr)
	{
		return rfVertriebKanaleCore.getModelSetList(aJahr);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.MODIFY_VERTRIEBKANAL_LIST)
	public void modifyVertriebKanalList(BCiVertriebKanalITO aData)
	{
		rfVertriebKanaleCore.modifyVertriebKanalList(aData);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.MODIFY_VERTRIEBKANAL_LIST)
	public void copyVertriebKanalList(BCiVertriebKanalCopyParamsITO aParams) {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();

		rfVertriebKanaleCore.copyVertriebKanalList(aParams, sessionBenutzer);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_VERTRIEBKANAL_LIST)
	public BCiVertriebKanalFilterDataOTO getDefaultVertriebKanalFilterData()
	{
		return rfVertriebKanaleCore.getVertriebKanalFilterData(true);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_VERTRIEBKANAL_LIST)
	public List<Integer> getFilterDataYearList4Combo()
	{
		return rfVertriebKanaleCore.getFilterDataYearList4Combo(true);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_VERTRIEBKANAL_LIST)
	public List<BCnMonat> getFilterDataMonthList4Combo(int aJahr)
	{
		return  rfVertriebKanaleCore.getFilterDataMonthList4Combo(true, aJahr);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_VERTRIEBKANAL_LIST)
	public List<BCnMonat> getVertriebKanalCopyMonthList4Combo(BCnMonat aMonth)
	{
		return  rfVertriebKanaleCore.getVertriebKanalCopyMonthList4Combo(aMonth);
	}


	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_VERTRIEBKANAL_LIST)
	public BCiVertriebKanalFilterDataOTO getVertriebKanalCopyFilterData()
	{
		return rfVertriebKanaleCore.getVertriebKanalFilterData(false);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.RETAIL_FORECAST_SECURITY_ACTION.VIEW_VERTRIEBKANAL_LIST)
	public List<Integer> getCopyFilterDataYearList4Combo()
	{
		return rfVertriebKanaleCore.getFilterDataYearList4Combo(false);
	}
}
