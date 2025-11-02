package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupProtocolTypeModificationResultOTO}
 * </p>
 * <p>
 * Description: Scoring group protocol type modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2023 16:51
 */
@PlTO
public interface BCiScoringGroupProtocolTypeModificationResultOTO extends BCiModificationResultOTO, BCiScoringGroupValidationResultOTO {

	/**
	 * @return car model set key value OTO
	 */
	BCiKeyValueOTO<BCcDataId, String> getCarModelSet();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();
}
