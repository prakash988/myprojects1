package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;

/**
 * <p>
 * Title: {@link BCiVertriebKanalItemITO}
 * </p>
 * <p>
 * Description: BCiVertriebKanalItemITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 12:54
 */
@PlTO(idProperty = "idVertriebKanal")
public interface BCiVertriebKanalItemITO extends BCiVertriebKanalItemTO, BCiInputDataObject {

	//List<BCiCommonLongAndStringITO> getModellSetList();
}
