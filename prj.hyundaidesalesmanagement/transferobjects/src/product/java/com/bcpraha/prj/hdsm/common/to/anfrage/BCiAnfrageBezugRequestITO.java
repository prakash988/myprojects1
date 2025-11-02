package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAnfrageBezugRequestITO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author d.priyanka
 * @date 03-10-2023 21:18
 */
@PlTO(idProperty = "idAnfrageBezug")
public interface BCiAnfrageBezugRequestITO extends BCiAnfrageBasicInfoRequestITO, BCiAnfrageBezugItemITO, BCiInputDataObject {
}
