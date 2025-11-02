package com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyMessageItemOTO}
 * </p>
 * <p>
 * Description: Profitability study message item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.09.2021 9:33
 */
@PlTO(idProperty = "profitabilityStudyMessageId")
public interface BCiProfitabilityStudyMessageItemOTO extends BCiMessageOTO {

	/**
	 * @return profitability study message
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.PROFITABILITY_STUDY_MESSAGE_ID_NULLABLE)
	BCcDataId getProfitabilityStudyMessageId();

	/**
	 * @return message code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY.MESSAGE_CODE_NULLABLE)
	String getMessageCode();

}
