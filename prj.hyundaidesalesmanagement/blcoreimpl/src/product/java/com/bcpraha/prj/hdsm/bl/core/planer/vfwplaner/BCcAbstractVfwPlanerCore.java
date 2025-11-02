package com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.core.planer.BCcAbstractPlanerCore;

/**
 * <p>
 * Title: {@link BCcAbstractVfwPlanerCore}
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
 * @date 04.06.2020 2:02
 */
public abstract class BCcAbstractVfwPlanerCore extends BCcAbstractPlanerCore implements BCiAbstractVfwPlanerCore {

	@Override
	protected BCnModellSetGruppe getModellSetGruppeTyp() {
		return BCnModellSetGruppe.VFW;
	}

}
