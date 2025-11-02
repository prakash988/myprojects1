package com.bcpraha.prj.hdsm.dal.dao.reportarchiv;

import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportArchivEO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportTypEO;

/**
 * <p>
 * Title: {@link BCiReportArchivDAO}
 * </p>
 * <p>
 * Description: Report archiv DAO interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 8:10 AM
 */
public interface BCiReportArchivDAO extends BCiCommonDAO {

	/**
	 * Get Report archiv item list
	 * @param aDataFilter filter
	 *
	 * @return Return List of filled OTO
	 */
	List<BCiReportArchivItemOTO> getReportArchivList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get report archiv item count
	 *
	 * @param aDataFilter data filter
	 * @return TOTAL count of item in Report Archiv
	 */
	Long getReportArchivItemCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get Report Typ List
	 *
	 * @return List of {@link BCcReportTypEO}
	 */
	List<BCcReportTypEO> getReportTypList();

	/**
	 * Get Report typ
	 *
	 * @param aReportTyp report typ
	 * @return BCcReportTypEO
	 */
	BCcReportTypEO getReportTyp(BCnReportTyp aReportTyp);

	/**
	 * Gets {@link BCcReportArchivEO} by id
	 *
	 * @param aIdReportArchiv id report archiv
	 * @return BCcReportArchivEO
	 */
	BCcReportArchivEO getReportArchivById(Long aIdReportArchiv);

	/**
	 * Get {@link BCcReportArchivEO} for specific {@link BCcReportTypEO}
	 *
	 * @param aReportTyp {@link BCnReportTyp}
	 * @return BCcReportArchivEO
	 */
	BCcReportArchivEO getLastReportArchiveForSpecificReportType(BCnReportTyp aReportTyp);

	/**
	 * Insert report archiv
	 *
	 * @param aReportArchivEO {@link BCcReportArchivEO}
	 * @return Updated report archiv with id
	 */
	BCcReportArchivEO insertReportArchiv(BCcReportArchivEO aReportArchivEO);

	/**
	 * @return list of all report archiv
	 */
	List<BCcReportArchivEO> getReportArchivListForUpdateCreator();
}
