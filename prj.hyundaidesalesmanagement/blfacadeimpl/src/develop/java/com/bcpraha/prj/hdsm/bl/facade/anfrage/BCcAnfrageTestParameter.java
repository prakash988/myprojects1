package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcAnfrageTestParameter}
 * </p>
 * <p>
 * Description: AnfrageTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 22-05-2023 10:31
 */
public class BCcAnfrageTestParameter extends BCcCommonTestParameter implements BCiAnfrageTestParameter{

	private final Long idAnfrage;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aIdAnfrage AnfrageId
	 */
	public BCcAnfrageTestParameter(BCiBenutzerTestParameter aUserTestParameter,Long aIdAnfrage) {
		super(aUserTestParameter);
		idAnfrage = aIdAnfrage;
	}

	/**
	 * @return the idAnfrage
	 */
	public Long getIdAnfrage() {
		return idAnfrage;
	}
}
