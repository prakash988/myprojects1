package com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateItemOTO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateCore}
 * </p>
 * <p>
 * Description: BluelinkAktivierungsrateCore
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
public interface BCiBluelinkAktivierungsrateCore {
	/**
	 * return basic info
	 *
	 * @return defaults
	 */
	BCiBluelinkAktivierungsrateBasicInfoOTO getBasicInfo();

	/**
	 * returns main data for BluelinkAktivierungsrate tree grid
	 *
	 * @param aDate status datum
	 * @param aShowDelivered show only delivered cars
	 * @param aIdHaendler idHaendler
	 * @param aIdRegion idRegion
	 * @param aIdDistrikt idDistrikt
	 * @param aIsExport the result set will contain all nodes (some might be in children[] otherwise)
	 * @return rows of main grid
	 */
	List<BCiBluelinkAktivierungsrateItemOTO> getData(
			Date aDate,
			BCnShowDelivered aShowDelivered,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt,
			boolean aIsExport);

	/**
	 * Get portlet data
	 *
	 * @param aStatusDatum status datum
	 * @param aShowDelivered show only delivered cars
	 * @param aIdHaendler idHaendler
	 * @param aIdRegion idRegion
	 * @param aIdDistrikt idDistrikt
	 * @return single row of main grid
	 */
	BCiBluelinkAktivierungsrateItemOTO getPortletData(
			Date aStatusDatum,
			BCnShowDelivered aShowDelivered,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt);

	/**
	 * return data of main grid for export
	 *
	 * @param aDate status datum
	 * @param aSessionBenutzer sessionBenutzer
	 * @param aShowDelivered show only delivered cars
	 * @return data
	 */
	List<BCiBluelinkAktivierungsrateItemOTO> getDataForExport(
			Date aDate,
			BCiSessionBenutzer aSessionBenutzer,
			BCnShowDelivered aShowDelivered);

}
