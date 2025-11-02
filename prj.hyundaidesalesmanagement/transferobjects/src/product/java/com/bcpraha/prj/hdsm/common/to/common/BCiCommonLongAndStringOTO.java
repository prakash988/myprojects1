package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCommonLongAndStringOTO}
 * </p>
 * <p>
 * Description: Output transfer object is used for transfer of basic Long number and string to
 *  * combobox.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 13:48
 */
@BlTO
@PlTO(idProperty = "id")
public interface BCiCommonLongAndStringOTO extends BCiCommonLongAndStringTO, BCiOutputDataObject {}