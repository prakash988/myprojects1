package com.bcpraha.prj.hdsm.common.to.session;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnPortletType}
 * </p>
 * <p>
 * Description: Portlet type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky, Stefan Felber
 * @version $Rev: 3409 $
 * @date 12.6.2013 18:26:47
 */
@PlEnum(generateConstants = true)
public enum BCnPortletType {
	LW_PLANER,
	VFW_PLANER,
	REPORT_ARCHIVE,
	MEINE_FAHRZEUGE,
	RETAIL_FORECASTING,
	FBC_VFW_PLANER,
	VFW_FILIALEN_PLANER,
	KUNDENAUFTRAGS_BANK,
	MEINE_ANFRAGEN,
	BLUELINKAKTIVIERUNGSRATE,
	PENETRATIONSRATE
}
