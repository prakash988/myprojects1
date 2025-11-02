package com.bcpraha.prj.hdsm.common.to.anfrage;


import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiBrowseExportOTO;

/**
 * <p>
 * Title: {@link BCiKulanzquoteReportOTO}
 * </p>
 * <p>
 * Description: BCiKulanzquoteReportOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 23-06-2023 11:08
 */
@PlTO
public interface BCiKulanzquoteReportOTO extends BCiBrowseExportOTO {

	Integer getJahr();

}
