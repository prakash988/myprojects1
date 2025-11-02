package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;

/**
 * <p>
 * Title: {@link BCiVertriebKanalItemOTO}
 * </p>
 * <p>
 * Description: BCiVertriebKanalItemOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 12:53
 */
@PlTO(idProperty = "idVertriebKanal")
public interface BCiVertriebKanalItemOTO extends BCiVertriebKanalItemTO, BCiOutputDataObject {

	//List<BCiCommonLongAndStringOTO> getModellSetList();
}
