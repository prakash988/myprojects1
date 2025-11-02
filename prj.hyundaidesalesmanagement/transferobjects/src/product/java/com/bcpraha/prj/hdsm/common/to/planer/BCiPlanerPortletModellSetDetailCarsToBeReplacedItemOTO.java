package com.bcpraha.prj.hdsm.common.to.planer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanerPortletModellSetDetailCarsToBeReplacedItemOTO}
 * </p>
 * <p>
 * Description: Information about cars that have to be replaced (because the Karenzzeit or Ausnahmegenehmigung will run out).
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 10.09.2020 10:04
 */
@PlTO
@BlTO
public interface BCiPlanerPortletModellSetDetailCarsToBeReplacedItemOTO extends BCiOutputDataObject {

	/**
	 * @return Information whether the cars are missing already now. (=RED bar)
	 */
	Boolean getAreCarsMissingAlreadyNow();

	/**
	 * @return count of remaining days for replacing of the car. If the dealer does not replace the cars the count of the missing cars will grow up.
	 */
	Integer getCountOfDays();

	/**
	 * @return count of cars that have to be replaced
	 */
	Integer getCountOfCars();

	/**
	 * @return A message describing the upcoming problem (e.g. "2 Fahrzeuge ersetzen in 1 Tag!!")
	 */
	String getWarningMessage();

}
