package com.bcpraha.prj.hdsm.common.to.planer.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiPlanerJahresReportItemOTO}
 * </p>
 * <p>
 * Description: BCiPlanerJahresReportItemOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 6:42 PM
 */
public interface BCiPlanerJahresReportItemOTO extends BCiOutputDataObject {
	/**
	 * @return haendler
	 */
	BCiReportHaendlerOTO getHaendler();

	/**
	 * @return byte[] of result for eachdays for year
	 */
	byte[] getLwDataResult();

	/**
	 * @return byte[] of result for eachdays for year
	 */
	byte[] getVfwDataResult();

	/**
	 * @return byte[] of result for eachdays for year
	 */
	byte[] getFbcDataResult();

	/**
	 * @return byte[] of result for eachdays for year
	 */
	byte[] getVfwFillialenDataResult();

}
