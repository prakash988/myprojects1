package com.bcpraha.prj.hdsm.common.to.anfrage;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;

/**
 * <p>
 * Title: {@link BCiAnfrageStatusInfoITO}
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
 * @author hp
 * @date 03-07-2023 11:29
 */
@PlTO()
public interface BCiAnfrageStatusInfoITO extends BCiInputDataObject, BCiAnfrageBasicInfoRequestITO {
	/**
	 * @return list of changed Freigaben
	 */
	@Valid
	List<BCiAnfrageFreigabeItemITO> getFreigabeList();

	/**
	 * @return Anfrage status selected in the status dialog (if user changes it) or current status of this Anfrage
	 */
	BCnAnfrageStatus getStatus();
}
