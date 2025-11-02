package com.bcpraha.prj.hdsm.bl.core.system;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.BCiAbstractFbcVfwPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.BCiAbstractLwPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.BCiAbstractVfwPlanerCore;

/**
 * <p>
 * Title: {@link BCiYearSpecificCoreManager}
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
 * @author ladislav.nagy
 * @date 29.05.2020 8:59
 */
public interface BCiYearSpecificCoreManager {

	BCiAbstractLwPlanerCore getLwPlanerCore(Integer aJahr);

	BCiAbstractVfwPlanerCore getVfwPlanerCore(Integer aJahr);

	BCiAbstractFbcVfwPlanerCore getFbcVfwPlanerCore(Integer aJahr);
}
