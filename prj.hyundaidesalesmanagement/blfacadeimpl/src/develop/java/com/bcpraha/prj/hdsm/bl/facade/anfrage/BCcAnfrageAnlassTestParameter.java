package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcAnfrageAnlassTestParameter}
 * </p>
 * <p>
 * Description: TODO: Anfrage Anlass Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author d.priyanka
 * @date 05-05-2023 11:49
 */
public class BCcAnfrageAnlassTestParameter extends BCcCommonTestParameter implements BCiAnfrageAnlassTestParameter {

	private final Long idAnfrageAnlass;

	public BCcAnfrageAnlassTestParameter(BCiBenutzerTestParameter aTestParameter, Long aIdAnfrageAnlass) {
		super(aTestParameter);
		idAnfrageAnlass = aIdAnfrageAnlass;
	}

	@Override
	public Long getIdAnfrageAnlass() {
		return idAnfrageAnlass;
	}
}
