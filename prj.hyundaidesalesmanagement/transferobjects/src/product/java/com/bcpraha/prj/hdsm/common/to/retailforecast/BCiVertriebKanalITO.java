package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

/**
 * <p>
 * Title: {@link BCiVertriebKanalITO}
 * </p>
 * <p>
 * Description: BCiVertriebKanalITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/19/2020 1:11 PM
 */
@PlTO
public interface BCiVertriebKanalITO extends BCiInputDataObject {

	Integer getJahr();

	BCnMonat getMonat();

	List<BCiVertriebKanalItemITO> getVertriebKanalList();
}