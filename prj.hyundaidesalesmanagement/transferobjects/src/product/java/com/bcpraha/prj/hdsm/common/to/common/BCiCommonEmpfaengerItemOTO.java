package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCommonEmpfaengerItemOTO}
 * </p>
 * <p>
 * Description: Common item of the Empfaenger-Liste for all comments where the EL is supported. We
 *  * use {@link BCiCommonLongAndStringOTO} as field because items of this type will be added via
 *  * combobox which supports {@link BCiCommonLongAndStringOTO} per default.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 06-06-2023 12:13
 */
@PlTO(idProperty = "id")
public interface BCiCommonEmpfaengerItemOTO extends BCiOutputDataObject, BCiCommonEmpfaengerItemTO, BCiCommonLongAndStringOTO{
}
