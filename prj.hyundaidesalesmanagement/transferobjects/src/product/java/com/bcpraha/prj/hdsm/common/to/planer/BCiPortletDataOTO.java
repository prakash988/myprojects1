package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPortletDataOTO}
 * </p>
 * <p>
 * Description: Transfer object for portlet data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 3:17 PM
 */
@PlTO
@BlTO
public interface BCiPortletDataOTO extends BCiOutputDataObject {

	/* LPTASK ladislav.nagy 02.05.2020 19:27  Jde u následujících 3 metod o STichtage? Asi ano, dopsal jsem do komentare, ale jeste ověřit. */

	/**
	 * @return number of positive Stichtag results
	 */
	int getPositiveResultsCount();

	/**
	 * @return number of negative Stichtag results
	 */
	int getNegativeResultsCount();

	/**
	 * @return number of ausnahmegenehmigung
	 */
	int getExceptionResultsCount();

	/**
	 * @return resources data
	 */
	List<BCiPlanerPortletModellSetDetailOTO> getResources();

	/**
	 * @return text that has to be shown instead of the ModellSets.
	 */
	String getInsteadOfResourcesMessage();
}
