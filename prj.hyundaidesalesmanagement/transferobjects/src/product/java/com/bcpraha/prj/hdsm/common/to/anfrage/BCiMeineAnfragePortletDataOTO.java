package com.bcpraha.prj.hdsm.common.to.anfrage;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiMeineAnfragePortletDataOTO}
 * </p>
 * <p>
 * Description: Anfrage Portlet Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 24-05-2023 09:15
 */
@PlTO
public interface BCiMeineAnfragePortletDataOTO extends BCiOutputDataObject {
	/**
	 * @return order list of row OTOs. Row represents line in portlet with label, value, etc.
	 */
	List<BCiMeineAnfragePortletDataRowOTO> getRows();

	/**
	 * @return return second combo title
	 */
	String getComboTitle();
}
