package com.bcpraha.prj.hdsm.bl.core.meinefzg;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCigdMeineFzgBrowseOTO;

/**
 * <p>
 * Title: {@link BCiMeineFzgCore}
 * </p>
 * <p>
 * Description: Meine Fahrzeuge Core
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 05.12.2019 07:22:14
 */
public interface BCiMeineFzgCore {

	/**
	 * Get browse data for Meine Fahrzeuge browse
	 *
	 * @param aDataFilter filter settings
	 * @param aJahr year
	 * @param aCurrentIdHaendler ID Haendler for who is data restricted (typically logged in user)
	 * @return browse data
	 */
	BCigdMeineFzgBrowseOTO getBrowseData(BCiDataFilterITO<?> aDataFilter, int aJahr, Long aCurrentIdHaendler);

	/**
	 * Get MeineFzg Browse export data
	 * @param aDataFilter
	 * @param aJahr
	 * @param aCurrentIdHaendler
	 * @return MeineFzg Browse export data
	 */
	List<BCiMeineFzgBrowseItemOTO> getBrowseExportData(BCiDataFilterITO<?> aDataFilter, int aJahr, Long aCurrentIdHaendler);

	Long getBrowseItemListCount(BCiDataFilterITO<?> aDataFilter, int aJahr, Long aCurrentIdHaendler);

	List<BCiKeyValueOTO<String, String>> getPossibleValuesTagenInterval();

	List<BCiKeyValueOTO<String, String>> getPossibleValuesBestellungPhase();

	List<BCiKeyValueOTO<String, String>> getPossibleValuesFor(String aTOPropertyName);


}
