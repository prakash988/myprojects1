package com.bcpraha.prj.hdsm.common.to.penetrationsRate;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPenetrationsRateFahrzeugeBrowseExportOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 28.06.2023
 */
@PlTO
public interface BCiPenetrationsRateFahrzeugeBrowseExportOTO extends BCiOutputDataObject {

	Date getReportErstellt();

	List<Object[]> getPenetrationsRateFahrzeugeBrowseExportData();

	Map<Integer,String> getHeader();
}
