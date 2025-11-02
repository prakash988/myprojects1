package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateReportOTO}
 * </p>
 * <p>
 * Description: report data for creating excel file for BluelinkAktivierungsrate Report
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

@PlTO
public interface BCiBluelinkAktivierungsrateReportOTO extends BCiOutputDataObject {

	Date getReportErstellt();

	Long getIdHaendler();

	List<Object[]> getBluelinkAktivierungsrateReportData();
}
