package com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCentralAccountITO}
 * </p>
 * <p>
 * Description: Changed central account ito
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 10.07.2024 14:34
 */
@PlTO
public interface BCiChangedCentralAccountITO extends BCiCentralAccountITO, BCiVersionable {

	/**
	 * Retrieves the central account ID.
	 *
	 * @return central account id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CENTRAL_ACCOUNT_ID_NULLABLE)
	BCcDataId getCentralAccountId();

}
