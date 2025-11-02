package com.bcpraha.prj.hdsm.common.to.meinefzg;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiMeineFzgPortletDataOTO}
 * </p>
 * <p>
 * Description: Meine Fahrzeuge portlet data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 30.10.2019 12:50:23
 */
@PlTO
public interface BCiMeineFzgPortletDataOTO extends BCiOutputDataObject {

	/**
	 * @return order list of row OTOs. Row represents line in portlet with label, value, etc.
	 */
	List<BCiMeineFzgPortletDataRowOTO> getRows();


}
