package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiScoringGroupKeyValueOTO}
 * </p>
 * <p>
 * Description: Available scoring group OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.09.2023 12:43
 */
@PlTO
public interface BCiScoringGroupKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return promo code field permission level
	 */
	BCnPermissionLevel getPromoCodeFieldPermissionLevel();

}
