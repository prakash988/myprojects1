package com.bcpraha.prj.hdsm.dal.dao.kundenauftragsbank;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeItemOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankItemOTO;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankDAO}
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
 * @date 01.11.2022 9:14
 */
public interface BCiKundenauftragsbankDAO {

	/**
	 * @param aDataFilter grid filter
	 * @return list of items
	 */
	List<BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO> getKundenauftragsbankFahrzeugeItemList(BCiDataFilterITO<?> aDataFilter, BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj,boolean aForExport);

	/**
	 * @param aDataFilter grid filter
	 * @return count of records
	 */
	Long getKundenauftragsbankFahrzeugeItemCount(BCiDataFilterITO<?> aDataFilter, BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj);

	/**
	 * getKundenauftragsbankMinDate
	 * @return
	 */
	Date getKundenauftragsbankMinDate();

	/**
	 * getKundenauftragsbankData
	 * @param aDate
	 * @param aIdHaendler
	 * @param aIsFlat
	 * @return
	 */
	List<BCiKundenauftragsbankItemOTO> getKundenauftragsbankData(Date aDate, Long aIdHaendler, Long aIdRegion, Long aIdDistrikt, boolean aIsHaendlernetzGesamt, boolean aIsFlat);

	/**
	 * getKundenauftragsbankFahrzeugeData
	 * @param aDate
	 * @return
	 */
	List<BCiKundenauftragsbankFahrzeugeItemOTO> getKundenauftragsbankFahrzeugeData();

}
