package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiModificableItemTO;

/**
 * <p>
 * Title: {@link BCiAnfrageFreigabeItemITO}
 * </p>
 * <p>
 * Description: Anfrage Freigabe Item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 03-07-2023 11:32
 */
@PlTO(idProperty = "idAnfrageEinzelfreigabe")
public interface BCiAnfrageFreigabeItemITO extends BCiInputDataObject, BCiAnfrageFreigabeItemTO<BCiCommonLongAndStringITO>,
		BCiModificableItemTO {
}
