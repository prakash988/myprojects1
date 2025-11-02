package com.bcpraha.prj.hdsm.dal.dao.meinefzg;

import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;

/**
 * <p>
 * Title: {@link BCiMeineFzgDAO}
 * </p>
 * <p>
 * Description: DAO for Meine fahrzeuge
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 04.12.2019 16:45:01
 */
public interface BCiMeineFzgDAO extends BCiCommonDAO {

	/**
	 * Get List of Haendler fahrzeuge
	 *
	 * @param aDataFilter filter
	 * @param aIdHaendlerListForCriteria used to additionally restrict result for the given list of haendler
	 * @param aForExport , is the data forexport
	 * @return List of haendler fahrzeuge
	 */
	List<BCiMeineFzgBrowseItemOTO> getBrowseItemList(BCiDataFilterITO<?> aDataFilter, List<Long> aIdHaendlerListForCriteria,boolean aForExport);

	/**
	 * Get total count of Haendler fahrzeuge
	 * @param aDataFilter a data filter
	 * @param aIdHaendlerListForCriteria used to additionally restrict result for the given list of haendler
	 * @return count of all haendler fahrzeuge
	 */
	Long getBrowseTotalCountOfItems(BCiDataFilterITO<?> aDataFilter, List<Long> aIdHaendlerListForCriteria);

	List<String> getPossibleValuesFor(String aColumnName);

}
