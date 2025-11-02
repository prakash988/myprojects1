package com.bcpraha.prj.psafs.bl.facade.to.bonus.base;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedBonusBaseDataITO}
 * </p>
 * <p>
 * Description: Changed bonus base data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20/07/2021 15:13
 */
@PlTO
public interface BCiChangedBonusBaseDataITO extends BCiBonusITO, BCiVersionable {

	/**
	 * Gets bonus id.
	 *
	 * @return the bonus id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_ID_NULLABLE)
	BCcDataId getBonusId();

}
