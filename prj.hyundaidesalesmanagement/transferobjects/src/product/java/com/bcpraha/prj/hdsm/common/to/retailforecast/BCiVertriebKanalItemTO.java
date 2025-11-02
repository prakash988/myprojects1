package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiDataObject;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnVertriebKanalTyp;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiModificableItemTO;

/**
 * <p>
 * Title: {@link BCiVertriebKanalItemTO}
 * </p>
 * <p>
 * Description: BCiVertriebKanalItemTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 12:51
 */
public interface BCiVertriebKanalItemTO extends BCiDataObject, BCiModificableItemTO {

	Long getIdVertriebKanal();

	String getName();

	//Integer getJahr();

	//Integer getMonat();

	BCnVertriebKanalTyp getTyp();

	String getBeschreibung();

	Integer getSortierungIndex();

	List<Long> getModellSetIdList();
}