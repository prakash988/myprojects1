package com.bcpraha.prj.hdsm.bl.facade.meinefzg;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcMeineFzgTestParameter}
 * </p>
 * <p>
 * Description: Meine FZG Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 11/18/2019 3:51 PM
 */
public class BCcMeineFzgTestParameter extends BCcCommonTestParameter implements BCiMeineFzgTestParameter {

	private final int numberOfHaendler;

	private final int numberOfHaendlerGruppe;
	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aNumberOfHaendler expected haendler count
	 * @param aNumberOfHaendlerGruppe expected haendler gruppe count
	 */
	public BCcMeineFzgTestParameter(BCiBenutzerTestParameter aUserTestParameter, int aNumberOfHaendler, int aNumberOfHaendlerGruppe) {
		super(aUserTestParameter);
		numberOfHaendler = aNumberOfHaendler;
		numberOfHaendlerGruppe = aNumberOfHaendlerGruppe;
	}

	@Override
	public int getNumberOfHaendler() {
		return numberOfHaendler;
	}

	@Override
	public int getNumberOfHaendlerGruppe() {
		return numberOfHaendlerGruppe;
	}
}
