package com.bcpraha.prj.psafs.bl.facade.to.bonus.payment;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentExportSelectionItemOTO;

/**
 * <p>
 * Title: {@link BCiBonusPaymentExportSelectionBrowseViewOTO}
 * </p>
 * <p>
 * Description: the bonus payment export selection browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 3.4.2022 17:29:00
 */
@PlTO
public interface BCiBonusPaymentExportSelectionBrowseViewOTO extends BCiBaseDataListOTO<BCiBonusPaymentExportSelectionItemOTO> {

	/**
	 * @return permission level for exporting bonus payment export selection list
	 */
	BCnPermissionLevel getBonusPaymentExportSelectionExportListPermissionLevel();

	/**
	 * @return permission level for generation bonus payment export
	 */
	BCnPermissionLevel getBonusPaymentExportGenerationPermissionLevel();

}
