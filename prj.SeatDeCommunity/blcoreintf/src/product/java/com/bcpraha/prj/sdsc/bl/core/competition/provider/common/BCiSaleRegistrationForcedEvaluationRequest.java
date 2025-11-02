package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationForcedEvaluationRequest}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.01.2023 15:34
 */
public interface BCiSaleRegistrationForcedEvaluationRequest extends BCiSaleRegistrationEvaluationResult {

	BCcDataId getSaleRegistrationId();

	BCcDataId getCompetitionId();

	BCcDataId getSaleEvaluationGroupId();

}
