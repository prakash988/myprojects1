package com.bcpraha.prj.hdsm.dal.penetrationsRate;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateItemOTO;

/**
 * <p>
 * Title: {@link BCiPenetrationsRateDAO}
 * </p>
 * <p>
 * Description: PenetrationsRateDAO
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
public interface BCiPenetrationsRateDAO {

	/**
	 * @param aDataFilter grid filter
	 * @return list of items
	 */
	List<BCiPenetrationsRateFahrzeugeBrowseViewItemOTO> getFahrzeugeItemList(
			BCiDataFilterITO<?> aDataFilter,
			BCiPenetrationsRateFahrzeugeFilterITO aFilterObj,
			boolean aForExport);

	/**
	 * @param aDataFilter grid filter
	 * @return count of records
	 */
	Long getFahrzeugeItemCount(BCiDataFilterITO<?> aDataFilter, BCiPenetrationsRateFahrzeugeFilterITO aFilterObj);

	/**
	 * getPossibleValuesForStatusDatum
	 *
	 * @return possible values for status datum combobox
	 */
	List<Date> getPossibleValuesForStatusDatum();

	/**
	 * getPenetrationsRateData
	 *
	 * @param aDate
	 * @param aIdHaendler
	 * @param aIsFlat == is for export (so not expanded)
	 * @return
	 */
	List<BCiPenetrationsRateItemOTO> getData(
			Date aDate,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt,
			boolean aIsFlat);

	BCiPenetrationsRateItemOTO getPortletData(
			Date aStatusDatum,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt);

}
