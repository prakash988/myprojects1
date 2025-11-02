package com.bcpraha.prj.hdsm.dal.dao.retailforecasting;

import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerEO;

/**
 * <p>
 * Title: {@link BCiRetailForecastingDAO}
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
 * @date 05.10.2020 11:46
 */
public interface BCiRetailForecastingDAO extends BCiCommonDAO {

	/**
	 * @param aSsoBenutzerUniqueId
	 * @return
	 */
	BCcSsoBenutzerEO findSsoBenutzer(String aSsoBenutzerUniqueId);

}
