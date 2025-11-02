package com.bcpraha.prj.hdsm.dal.dao.bluelinkaktivierungsrate;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateItemOTO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateDAO}
 * </p>
 * <p>
 * Description: BluelinkAktivierungsrateDAO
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
public interface BCiBluelinkAktivierungsrateDAO {

	/**
	 * @param aDataFilter grid filter
	 * @return list of items
	 */
	List<BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO> getFahrzeugeItemList(
			BCiDataFilterITO<?> aDataFilter,
			BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj,
			boolean aForExport);

	/**
	 * @param aDataFilter grid filter
	 * @return count of records
	 */
	Long getFahrzeugeItemCount(BCiDataFilterITO<?> aDataFilter, BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj);

	/**
	 * getPossibleValuesForStatusDatum
	 *
	 * @return possible values for status datum combobox
	 */
	List<Date> getPossibleValuesForStatusDatum();

	/**
	 * getBluelinkAktivierungsrateData
	 *
	 * @param aDate
	 * @param aIdHaendler
	 * @param aIsFlat == is for export (so not expanded)
	 * @return
	 */
	List<BCiBluelinkAktivierungsrateItemOTO> getData(
			Date aDate,
			BCnShowDelivered aShowOnlyDelivered,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt,
			boolean aIsFlat);

	BCiBluelinkAktivierungsrateItemOTO getPortletData(
			Date aStatusDatum,
			BCnShowDelivered aShowOnlyDelivered,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt);

}
