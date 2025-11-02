package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupChangeRequestITO}
 * </p>
 * <p>
 * Description: Scoring group change request ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.11.2023 10:14
 */
@PlTO
public interface BCiScoringGroupChangeRequestITO extends BCiInputDataObject {

	/**
	 * @return scoring group id
	 */
	@NotNull
	BCcDataId getScoringGroupId();

	/**
	 * if null use the current model set
	 *
	 * @return car model set id
	 */
	BCcDataId getCarModelSetId();

}
