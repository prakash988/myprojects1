package com.bcpraha.prj.hdsm.bl.facade.meinefzg;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiMeineFzgTestParameter}
 * </p>
 * <p>
 * Description: Meine FZG Test Parameter interface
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
public interface BCiMeineFzgTestParameter extends BCiCommonTestParameter {

	/**
	 * @return get expected count of haendler
	 */
	int getNumberOfHaendler();

	/**
	 * @return get expected count of  haendler gruppe
	 */
	int getNumberOfHaendlerGruppe();
}
