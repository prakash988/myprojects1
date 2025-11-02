package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassInfoITO}
 * </p>
 * <p>
 * Description: Anfrage anlass ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 03.05.2023 12:11
 */
@PlTO(idProperty = "idAnfrageAnlass")
public interface BCiAnfrageAnlassInfoITO extends BCiInputDataObject, BCiAnfrageAnlassInfoTO<BCiCommonLongAndStringITO, BCiAnfrageAnlassLoesungItemITO> {
}
