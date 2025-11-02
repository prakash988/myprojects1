package com.bcpraha.prj.psafs.bl.core.extsys.dialog.car;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcGlobalDialogCarData}
 * </p>
 * <p>
 * Description: The global Dialog data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13. 12. 2015 20:11:33
 * @version $Rev$
 */
public class BCcGlobalDialogCarData implements BCiGlobalDialogCarData {

	private Date exportDate;

	@Override
	public Date getExportDate() {
		return exportDate;
	}

	@Override
	public void setExportDate(Date aExportDate) {
		exportDate = aExportDate;
	}

}
