package com.bcpraha.prj.sdsc.bl.facade.to.prize;

import java.math.BigDecimal;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiAcceptedPrizeItemOTO;

/**
 * <p>
 * Title: {@link BCiAcceptedPrizeBrowseViewOTO}
 * </p>
 * <p>
 * Description: The accepted prize browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.04.2019 9:28
 */
@PlTO
public interface BCiAcceptedPrizeBrowseViewOTO extends BCiBaseDataListOTO<BCiAcceptedPrizeItemOTO> {

	/**
	 * @return the selected year
	 */
	Integer getSelectedYear();

	/**
	 * @return total tax paid by SEAT
	 */
	BigDecimal getTotalTaxPaidBySeat();

	/**
	 * @return max tax paid by SEAT
	 */
	BigDecimal getMaxTaxPaidBySeat();

	/* Action permissions */

	/**
	 * Indicates whether the accepted prize list can be exported
	 *
	 * @return permission level for the accepted prize list export
	 */
	BCnPermissionLevel getAcceptedPrizeListExportPermissionLevel();

	/**
	 * @return permission level for generation of the profit taxation report
	 */
	BCnPermissionLevel getProfitTaxationReportGenerationPermissionLevel();

}
