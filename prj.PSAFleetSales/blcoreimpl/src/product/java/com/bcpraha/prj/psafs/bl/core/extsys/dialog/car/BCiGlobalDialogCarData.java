package com.bcpraha.prj.psafs.bl.core.extsys.dialog.car;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiGlobalDialogCarData}
 * </p>
 * <p>
 * Description: The global dialog car data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13. 12. 2015 20:09:45
 * @version $Rev$
 */
public interface BCiGlobalDialogCarData {

	/**
	 * @return the export date
	 */
	Date getExportDate();

	/**
	 * Sets the export date
	 * 
	 * @param aExportDate the export date
	 */
	void setExportDate(Date aExportDate);

}
