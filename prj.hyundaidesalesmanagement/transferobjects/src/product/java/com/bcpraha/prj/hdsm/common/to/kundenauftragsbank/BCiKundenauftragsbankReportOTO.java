package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFExportTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankReportOTO}
 * </p>
 * <p>
 * Description: report data for creating excel file for Kundenauftragsbank Report
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 09.11.2022 08:49
 */

@PlTO
public interface BCiKundenauftragsbankReportOTO extends BCiOutputDataObject {

    Date getReportErstellt();

    Long getIdHaendler();

    List<Object[]> getKundenauftragsbankReportData();


    List<String> getLast3MonthsNames();

    /**
     * getViewLastColumns
     * @return
     */
    Boolean getViewLastColumns();
}
