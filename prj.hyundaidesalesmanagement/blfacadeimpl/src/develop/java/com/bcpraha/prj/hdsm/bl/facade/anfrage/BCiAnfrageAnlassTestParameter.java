package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassTestParameter}
 * </p>
 * <p>
 * Description: Anfrage Anlass Test Parameter interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author d.priyanka
 * @date 04-05-2023 18:17
 */
public interface BCiAnfrageAnlassTestParameter extends BCiCommonTestParameter {
	/**
	 * @return get expected Identifier of AnfrageAnlass
	 */
	Long getIdAnfrageAnlass();

}
