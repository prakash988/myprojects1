package com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.core.planer.BCcAbstractPlanerCore;

/**
 * <p>
 * Title: {@link BCcAbstractFbcVfwPlanerCore}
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
 * @date 19.10.2021 0:55
 */
public abstract class BCcAbstractFbcVfwPlanerCore extends BCcAbstractPlanerCore implements BCiAbstractFbcVfwPlanerCore {

	@Override
	protected BCnModellSetGruppe getModellSetGruppeTyp() {
		return BCnModellSetGruppe.FBC_VFW;
	}

}
