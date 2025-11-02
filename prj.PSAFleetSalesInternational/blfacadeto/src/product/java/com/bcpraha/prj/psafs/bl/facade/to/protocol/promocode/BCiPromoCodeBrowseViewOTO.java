package com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeItemOTO;

/**
 * <p>
 * Title: {@link BCiPromoCodeBrowseViewOTO}
 * </p>
 * <p>
 * Description: promo code browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/1/2020 4:19 PM
 */
@PlTO
public interface BCiPromoCodeBrowseViewOTO extends BCiBaseDataListOTO<BCiPromoCodeItemOTO> {

	/* Action securities */

	/**
	 * Indicates whether a promo code can be created or not
	 *
	 * @return permission level for the promo code creation
	 */
	BCnPermissionLevel getPromoCodeCreationPermissionLevel();

	/**
	 * @return the permission level for the promo code list exporting
	 */
	BCnPermissionLevel getPromoCodeListExportPermissionLevel();
}
