package com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.core.planer.BCcAbstractPlanerCore;

/**
 * <p>
 * Title: {@link BCcAbstractVfwFillialenPlanerCore}
 * </p>
 * <p>
 * Description: Core Abstract for Vfw Fillialen Planer Core
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 15:22
 */
public abstract class BCcAbstractVfwFillialenPlanerCore extends BCcAbstractPlanerCore implements BCiAbstractVfwFillialenPlanerCore {
	@Override
	protected BCnModellSetGruppe getModellSetGruppeTyp() {
		return BCnModellSetGruppe.VFW_FILLIALEN;
	}
}
