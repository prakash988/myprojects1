package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiDealerDetailOTO}
 * </p>
 * <p>
 * Description: Dealer detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 14.2.2013 9:43:24
 */

@PlTO
public interface BCiDealerDetailOTO extends BCiDealerInfoOTO, BCiVersionable {

	/**
	 * @return if the scoring tool is supported
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.IS_SCORING_TOOL_SUPPORTED_NULLABLE)
	Boolean getIsScoringToolSupported();

	/* Action securities */

	/**
	 * @return permission level for accessing dealer contact list
	 */
	BCnPermissionLevel getViewDealerContactListPermissionLevel();

	/**
	 * @return permission level for accessing dealer person list
	 */
	BCnPermissionLevel getViewDealerPersonListPermissionLevel();

	/**
	 * @return permission level for accessing dealer person list
	 */
	BCnPermissionLevel getViewDealerDocumentListPermissionLevel();

	/**
	 * @return permission level for accessing dealer care data
	 */
	BCnPermissionLevel getViewDealerCareDataPermissionLevel();
}
