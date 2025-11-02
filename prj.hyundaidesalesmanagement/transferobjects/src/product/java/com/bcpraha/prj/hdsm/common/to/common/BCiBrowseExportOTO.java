package com.bcpraha.prj.hdsm.common.to.common;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiBrowseExportOTO}
 * </p>
 * <p>
 * Description: Browse export transfer object
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 21-06-2023 13:05
 */
public interface BCiBrowseExportOTO extends BCiOutputDataObject {

	Date getReportErstellt();

	List<Object[]> getBrowseExportData();

	Map<Integer,String> getHeader();
}
