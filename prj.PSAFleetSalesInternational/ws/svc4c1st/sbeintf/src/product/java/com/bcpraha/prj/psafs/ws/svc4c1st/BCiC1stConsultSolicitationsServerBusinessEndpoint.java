package com.bcpraha.prj.psafs.ws.svc4c1st;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.ValidTO;

/**
 * <p>
 * Title: {@link BCiC1stConsultSolicitationsServerBusinessEndpoint}
 * </p>
 * <p>
 * Description: C1ST Consult Solicitation Server Business Endpoint
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.02.2023 13:08
 */
public interface BCiC1stConsultSolicitationsServerBusinessEndpoint {

	/**
	 * @param aRequest request
	 * @return BCiListModelsForPromoCodeResponseTO
	 */
	BCiC1stConsultSolicitationsResponseTO getConsultation4Solicitation(
			@NotNull @Valid @ValidTO BCiC1stConsultSolicitationsRequestTO aRequest);

}
