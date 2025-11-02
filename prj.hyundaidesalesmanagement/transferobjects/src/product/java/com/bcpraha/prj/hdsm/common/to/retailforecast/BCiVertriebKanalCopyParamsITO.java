package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

/**
 * <p>
 * Title: {@link BCiVertriebKanalCopyParamsITO}
 * </p>
 * <p>
 * Description: BCiVertriebKanalCopyParamsITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/19/2020 1:53 PM
 */
@PlTO
public interface BCiVertriebKanalCopyParamsITO extends BCiInputDataObject {
	Integer getSourceJahr();

	BCnMonat getSourceMonat();

	Integer getTargetJahr();

	BCnMonat getTargetMonat();

	Boolean getCopyStandard();

	Boolean getCopyOptional();

	Boolean getOverride();
}
