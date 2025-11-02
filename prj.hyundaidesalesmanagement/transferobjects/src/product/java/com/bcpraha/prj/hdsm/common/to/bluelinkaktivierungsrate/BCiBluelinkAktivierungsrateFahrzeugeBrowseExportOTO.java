package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateFahrzeugeBrowseExportOTO}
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
public interface BCiBluelinkAktivierungsrateFahrzeugeBrowseExportOTO extends BCiOutputDataObject {

	Date getReportErstellt();

	List<Object[]> getBluelinkAktivierungsrateFahrzeugeBrowseExportData();

	Map<Integer,String> getHeader();
}
