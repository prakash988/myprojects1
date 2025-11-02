package com.bcpraha.prj.hdsm.bl.core.planer.lwplaner;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.core.planer.BCcAbstractPlanerCore;

/**
 * <p>
 * Title: {@link BCcAbstractLwPlanerCore}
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
 * @date 04.06.2020 2:01
 */
public abstract class BCcAbstractLwPlanerCore extends BCcAbstractPlanerCore implements BCiAbstractLwPlanerCore {

	@Override
	protected BCnModellSetGruppe getModellSetGruppeTyp() {
		return BCnModellSetGruppe.LW;
	};

}
