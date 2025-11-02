package com.bcpraha.prj.sdbp.pl.to.grid;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCiSeatdebpExportDataFilterITO}
 * </p>
 * <p>
 * Description: SDBP export data filter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Oct 21, 2014 4:01:22 PM
 */
@DisableValidation
public interface BCiSeatdebpExportDataFilterITO extends BCiExportDataFilterITO<String>, BCiSeatdebpDataFilterITO {
}