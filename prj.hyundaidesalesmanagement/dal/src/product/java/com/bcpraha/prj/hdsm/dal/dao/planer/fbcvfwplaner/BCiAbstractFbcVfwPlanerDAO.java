package com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner;

import java.util.List;

import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcModellSetVfwEO;

/**
 * <p>
 * Title: {@link BCiAbstractFbcVfwPlanerDAO}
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
 * @author ladislav.nagy
 * @date 19.10.2021 0:03
 */
public interface BCiAbstractFbcVfwPlanerDAO extends BCiCommonDAO {

	/**
	 * Get FBC-VFW planer list of modell set for given year.
	 *
	 * @param aJahr jahr
	 * @return List of {@link BCcModellSetVfwEO}
	 */
	List<BCcModellSetVfwEO> getPlanerModellSetListForYear(Integer aJahr);
}
