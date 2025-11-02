package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletDataRowOTO;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankPortletDataOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 29.11.2022 9:55
 */

@PlTO
public interface BCiKundenauftragsbankPortletDataOTO extends BCiOutputDataObject {

	/**
	 * @return order list of row OTOs. Row represents line in portlet with label, value, etc.
	 */
	List<BCiKundenauftragsbankPortletDataRowOTO> getRows();


}
