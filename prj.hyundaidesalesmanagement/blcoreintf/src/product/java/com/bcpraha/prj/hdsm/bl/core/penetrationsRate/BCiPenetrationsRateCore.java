package com.bcpraha.prj.hdsm.bl.core.penetrationsRate;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateItemOTO;

/**
 * <p>
 * Title: {@link BCiPenetrationsRateCore}
 * </p>
 * <p>
 * Description: PenetrationsRateCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023
 */
public interface BCiPenetrationsRateCore {
	/**
	 * return basic info
	 *
	 * @return defaults
	 */
	BCiPenetrationsRateBasicInfoOTO getBasicInfo();

	/**
	 * returns main data for PenetrationsRate tree grid
	 *
	 * @param aDate status datum
	 * @param aIdHaendler idHaendler
	 * @param aIdRegion idRegion
	 * @param aIdDistrikt idDistrikt
	 * @param aIsExport the result set will contain all nodes (some might be in children[] otherwise)
	 * @return rows of main grid
	 */
	List<BCiPenetrationsRateItemOTO> getData(
			Date aDate,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt,
			boolean aIsExport);

	/**
	 * Get portlet data
	 *
	 * @param aStatusDatum status datum
	 * @param aIdHaendler idHaendler
	 * @param aIdRegion idRegion
	 * @param aIdDistrikt idDistrikt
	 * @return single row of main grid
	 */
	BCiPenetrationsRateItemOTO getPortletData(
			Date aStatusDatum,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt);

	/**
	 * return data of main grid for export
	 *
	 * @param aDate status datum
	 * @param aSessionBenutzer sessionBenutzer
	 * @return data
	 */
	List<BCiPenetrationsRateItemOTO> getDataForExport(
			Date aDate,
			BCiSessionBenutzer aSessionBenutzer);

}
