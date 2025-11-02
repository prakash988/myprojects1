package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankPortletFilteringEntity;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankPortletDataRowOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 29.11.2022 9:56
 */
@PlTO
@BlTO
public interface BCiKundenauftragsbankPortletDataRowOTO extends BCiOutputDataObject {

	/**
	 * @return if row is bold or not.
	 */
	boolean isBold();

	/**
	 * @return localized text to be displayed
	 */
	String getLabel();

	/**
	 * @return value for link
	 */
	String getValue();

	/**
	 * add line after element if true
	 * @return
	 */
	boolean getAddLineAfter();
}
