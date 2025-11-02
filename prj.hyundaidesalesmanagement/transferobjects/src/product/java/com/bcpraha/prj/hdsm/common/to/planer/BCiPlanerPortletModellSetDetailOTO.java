package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanerPortletModellSetDetailOTO}
 * </p>
 * <p>
 * Description: OTO object for planer portlets. Contains information about modell set.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.03.2020 06:24:17
 */
@PlTO
@BlTO
public interface BCiPlanerPortletModellSetDetailOTO extends BCiOutputDataObject {

	/**
	 * @return modell set ID
	 */
	Long getModellSetId();

	/**
	 * @return modell set name
	 */
	String getModellSetName();

	/**
	 * @return haupt modell set ID
	 */
	Long getIdModellSetAlsHaupt();

	/**
	 * @return count of bestellungen used in portlet
	 */
	Integer getCount();

	/**
	 * @return Information about cars that have to be replaced.
	 * Either because the car has been missing already now or because it will be missing in a short future (e.g. the Karenzzeit or Ausnahmegenehmigung will run out).
	 */
	List<BCiPlanerPortletModellSetDetailCarsToBeReplacedItemOTO> getCarsToBeReplacedList();

	/**
	 * @return A short message describing the first upcoming problem (e.g. "2 Fzg. in 1 Tag!!").
	 * 		If the value is null, then it means do not show any warning message in the portlet.
	 */
	String getShortWarningMessageAboutCarsToBeReplaced();

}
