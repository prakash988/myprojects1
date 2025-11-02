package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCorrectionPlanningParameterNadinActionITO}
 * </p>
 * <p>
 * Description: Correction Planning Parameter Nadin Action ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 11.06.2021 10:08
 */
@PlTO
public interface BCiCorrectionPlanningParameterNadinActionITO extends BCiInputDataObject {

	/**
	 * @return external nadin action definition id
	 */
	BCcDataId getExternalNadinActionDefinitionId();

	/**
	 * @return external nadin action code
	 */
	String getExternalNadinActionCode();
}
