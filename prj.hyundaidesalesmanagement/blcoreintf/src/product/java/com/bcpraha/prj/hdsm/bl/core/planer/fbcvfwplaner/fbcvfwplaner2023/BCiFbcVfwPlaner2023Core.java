package com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2023;

import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.BCiAbstractFbcVfwPlanerCore;
import com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner.BCcVBdFbcVfwPlanerEO;

/**
 * <p>
 * Title: {@link BCiFbcVfwPlaner2023Core}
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
 * @date 06.01.2022 9:07
 */
public interface BCiFbcVfwPlaner2023Core extends BCiAbstractFbcVfwPlanerCore {

	BCcVBdFbcVfwPlanerEO getVBdFbcVfwPlanerEO(Long aIdHaendler);
}
