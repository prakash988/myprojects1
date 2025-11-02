package com.bcpraha.prj.psafs.bl.facade.to.finance.approval;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalGridViewType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalOverviewItemOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization overview item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.03.2023 10:10
 */
@PlTO
public interface BCiFinancialApprovalOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * @return count
	 */
	@Nullable(value = false)
	Integer getCount();

	/**
	 * @return grid view type
	 */
	@Nullable(value = false)
	BCnFinancialApprovalGridViewType getGridViewType();

}
