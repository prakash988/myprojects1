package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateFahrzeugeReportOTO}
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
 * @author radka.kolembusova
 * @date 22.06.2023
 */
@PlTO
public interface BCiBluelinkAktivierungsrateFahrzeugeReportOTO extends BCiOutputDataObject {

    Date getReportErstellt();

    List<Object[]> getBluelinkAktivierungsrateFahrzeugeReportData();

}