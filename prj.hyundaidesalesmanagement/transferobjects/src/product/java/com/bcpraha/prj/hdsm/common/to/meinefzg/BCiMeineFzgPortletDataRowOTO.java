package com.bcpraha.prj.hdsm.common.to.meinefzg;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnMeineFzgGridViewType;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;

/**
 * <p>
 * Title: {@link BCiMeineFzgPortletDataRowOTO}
 * </p>
 * <p>
 * Description: Meine Fahrzeuge portlet consist from lines/rows - this OTO define one line.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 30.10.2019 12:52:55
 */
@PlTO
@BlTO
public interface BCiMeineFzgPortletDataRowOTO extends BCiOutputDataObject {

	/**
	 * @return if row is not main then presentation layer can display it somehow different. (indent it).
	 */
	boolean isMainRow();

	/**
	 * @return localized text to be displayed
	 */
	String getLabel();

	/**
	 * @return value for link
	 */
	String getValue();

	/**
	 * @return grid view type which was used to calculate {@link #getValue()}
	 */
	BCnMeineFzgGridViewType getViewType();

	/**
	 * @return filtering entity set in portlet when calculation for the portlet row was executed
	 */
	BCnMeineFzgPortletFilteringEntity getFilteringEntity();

	/**
	 * @return portlet second component value set when calculation for the portlet row was executed
	 */
	String getSecondComponentValue();

}
