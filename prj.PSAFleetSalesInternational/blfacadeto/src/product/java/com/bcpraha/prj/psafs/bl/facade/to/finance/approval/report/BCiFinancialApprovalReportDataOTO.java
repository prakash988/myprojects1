package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalReportDataOTO}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Report Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2022 15:01
 */
public interface BCiFinancialApprovalReportDataOTO extends BCiOutputDataObject {

	/**
	 * Gets financial approval authorization report item list
	 *
	 * @return financial approval authorization report item list
	 */
	List<BCiFinancialApprovalReportItemOTO> getFinancialApprovalReportItemList();

}
