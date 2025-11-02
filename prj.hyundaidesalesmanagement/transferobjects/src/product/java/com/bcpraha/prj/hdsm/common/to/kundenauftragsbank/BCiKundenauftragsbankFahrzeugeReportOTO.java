package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankFahrzeugeReportOTO}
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
 * @author nishanth.valappil
 * @date 12.12.2022 22:25
 */
@PlTO
public interface BCiKundenauftragsbankFahrzeugeReportOTO extends BCiOutputDataObject {

    Date getReportErstellt();

    List<Object[]> getKundenauftragsbankFahrzeugeReportData();

}