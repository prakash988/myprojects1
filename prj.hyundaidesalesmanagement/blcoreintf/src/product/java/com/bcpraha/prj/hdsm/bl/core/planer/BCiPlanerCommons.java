package com.bcpraha.prj.hdsm.bl.core.planer;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletDataOTO;

/**
 * <p>
 * Title: {@link BCiPlanerCommons}
 * </p>
 * <p>
 * Description: Very basic common methods which belongs logically to planer module but can be used without need of specific planer (LW/VFW)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.03.2020 06:30:50
 */
public interface BCiPlanerCommons {

	/**
	 * Method to get date to be used for calculation. Depends on the input year, if it is current year then calculation date is now. Otherwise
	 * if year is from past then calculation date is last date of year '31.12.'
	 *
	 * In case when input year is to the future it returns first day of that year.
	 *
	 * @param aJahr input year
	 * @return calculation date
	 */
	@Deprecated
	Date resolveCalculationDateWithTime(int aJahr);

	/**
	 * Method to get date without time to be used for calculation. Depends on the input year, if it is current year then calculation date is today.
	 * Otherwise if the year is in the past, then calculation date is the last day of the year '31.12.'.
	 * Otherwise if the year is in the future, then calculation date is the first day of the year '1.1.'.
	 * @param aJahr input year
	 * @return calculation date
	 */
	Date resolveCalculationDateWithoutTime(int aJahr);

		/**
		 * Method to resolve default calculation jahr.
		 * @param aModellSetGruppe modell set gruppe (LW, VFW).
		 * @return jahr to be used for calculation of data in planers.
		 */
	Integer getDefaultJahr(BCnModellSetGruppe aModellSetGruppe);

	/**
	 * Method to resolve default calculation date.
	 * @param aModellSetGruppe modell set gruppe (LW, VFW).
	 * @return jahr to be used for calculation of data in planers.
	 */
	Date getDefaultCalculationDate(BCnModellSetGruppe aModellSetGruppe);

	/**
	 * Return year for today.
	 *
	 * @return year
	 */
	Integer getCurrentJahr();

	/**
	 * Get list of supported jahre for the given modell set gruppe.
	 * @param aModellSetGruppe modell set gruppe (LW, VFW).
	 * @return list of supported jahre - usable for calculations
	 */
	List<Integer> getSupportedJahre(BCnModellSetGruppe aModellSetGruppe);

	/**
	 * @param aPlanerCache
	 * @param planCore
	 * @return
	 */
	BCiPortletDataOTO resolvePortletDataFromCache(BCiPlanerCache aPlanerCache, BCiAbstractPlanerCore planCore);


}
