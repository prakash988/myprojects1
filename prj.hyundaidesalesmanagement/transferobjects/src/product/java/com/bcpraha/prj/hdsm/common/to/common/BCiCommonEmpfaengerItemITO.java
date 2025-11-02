package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCommonEmpfaengerItemITO}
 * </p>
 * <p>
 * Description: Common item of the Empfaenger-Liste for all comments where the EL is supported. We
 *  * use {@link BCiCommonLongAndStringITO} as field because items of this type will be added via
 *  * combobox which supports {@link BCiCommonLongAndStringITO} per default.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nshanth.valappil
 * @date 05-07-2023 10:34
 */
@PlTO(idProperty = "id")
public interface BCiCommonEmpfaengerItemITO  extends BCiInputDataObject, BCiCommonEmpfaengerItemTO, BCiCommonLongAndStringITO {
}
