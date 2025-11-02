package com.bcpraha.prj.psafs.bl.facade.to.bonus.payment;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentItemOTO;

/**
 * <p>
 * Title: {@link BCiBonusPaymentBrowseViewOTO}
 * </p>
 * <p>
 * Description: bonus payment browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/15/2022 10:01 AM
 */
@PlTO
public interface BCiBonusPaymentBrowseViewOTO extends BCiBaseDataListOTO<BCiBonusPaymentItemOTO> {

	/**
	 * @return permission level for exporting bonus payment list
	 */
	BCnPermissionLevel getBonusPaymentExportListPermissionLevel();

	/**
	 * @return permission level for marking payment as paid
	 */
	BCnPermissionLevel getBonusPaymentMarkingAsPaidPermissionLevel();

	/**
	 * @return permission level for marking payment as unpaid
	 */
	BCnPermissionLevel getBonusPaymentMarkingAsUnpaidPermissionLevel();

	/**
	 * @return permission level for preparation of the bonus payment export selection
	 */
	BCnPermissionLevel getBonusPaymentExportSelectionPreparationPermissionLevel();

}
