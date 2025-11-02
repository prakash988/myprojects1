package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeGroupItemOTO;

/**
 * <p>
 * Title: {@link BCiPromoCodeGroupBrowseViewOTO}
 * </p>
 * <p>
 * Description: Promo code group browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.8.2020 22:23
 */
@PlTO
public interface BCiPromoCodeGroupBrowseViewOTO extends BCiBaseDataListOTO<BCiPromoCodeGroupItemOTO> {

	/* Action securities */

	/**
	 * Indicates whether a promo code group can be created or not
	 *
	 * @return permission level for the promo code group creation
	 */
	BCnPermissionLevel getPromoCodeGroupCreationPermissionLevel();

	/**
	 * @return the permission level for the promo code group list exporting
	 */
	BCnPermissionLevel getPromoCodeGroupListExportPermissionLevel();
}
