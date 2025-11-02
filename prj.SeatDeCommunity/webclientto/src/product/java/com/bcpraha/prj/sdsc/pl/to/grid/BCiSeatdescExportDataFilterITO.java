package com.bcpraha.prj.sdsc.pl.to.grid;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCiSeatdescExportDataFilterITO}
 * </p>
 * <p>
 * Description: SDSC export data filter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date Oct 21, 2014 4:01:22 PM
 * @version $Rev$
 *
 */
@DisableValidation
public interface BCiSeatdescExportDataFilterITO extends BCiExportDataFilterITO<String>, BCiSeatdescDataFilterITO {}