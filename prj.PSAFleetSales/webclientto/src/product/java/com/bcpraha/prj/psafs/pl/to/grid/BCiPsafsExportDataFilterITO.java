package com.bcpraha.prj.psafs.pl.to.grid;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCiPsafsExportDataFilterITO}
 * </p>
 * <p>
 * Description: Data filter for the general export.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 15.3.2013 16:46:42
 * @version $Rev: 313 $
 */
@DisableValidation
public interface BCiPsafsExportDataFilterITO extends BCiExportDataFilterITO<String>, BCiPsafsDataFilterITO {}
