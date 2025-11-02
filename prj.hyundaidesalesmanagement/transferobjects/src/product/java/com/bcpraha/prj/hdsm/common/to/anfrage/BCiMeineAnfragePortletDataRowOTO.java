package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnMeineAnfragePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageGridViewType;

/**
 * <p>
 * Title: {@link BCiMeineAnfragePortletDataRowOTO}
 * </p>
 * <p>
 * Description: Anfrage Portlet Data Row OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 24-05-2023 09:01
 */
@PlTO
@BlTO
public interface BCiMeineAnfragePortletDataRowOTO  extends BCiOutputDataObject {
	/**
	 * @return if row is not main then presentation layer can display it somehow different. (indent it).
	 */
	boolean isMainRow();

	/**
	 * @return if row has value
	 */
	boolean isWithValue();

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
	BCnAnfrageGridViewType getViewType();

	/**
	 * @return filtering entity set in portlet when calculation for the portlet row was executed
	 */
	BCnMeineAnfragePortletFilteringEntity getFilteringEntity();

	/**
	 * @return portlet second component value set when calculation for the portlet row was executed
	 */
	String getSecondComponentValue();
}
