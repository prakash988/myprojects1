package com.bcpraha.prj.psafs.ws.svc4omni;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.ValidTO;

/**
 * <p>
 * Title: {@link BCiOmniProtocolConditionServerBusinessEndpoint}
 * </p>
 * <p>
 * Description: OMNI Protocol Condition Server Business Endpoint
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 13.12.2022 13:08
 */
public interface BCiOmniProtocolConditionServerBusinessEndpoint {

	/**
	 * @param aRequest request
	 * @return BCiListModelsForPromoCodeResponseTO
	 */
	BCiOmniProtocolConditionsForVersionsResponseTO getProtocolConditionsForVersions(
			@NotNull @Valid @ValidTO BCiOmniProtocolConditionsForVersionsRequestTO aRequest);

}
