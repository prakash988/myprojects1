package com.bcpraha.prj.hdsm.common.to.anfrage;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiAbstractSimpleKulanzInfoITO}
 * </p>
 * <p>
 * Description: Simple Kulanz Info ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 05-07-2023 10:20
 */
public interface BCiAbstractSimpleKulanzInfoITO extends BCiInputDataObject, BCiAnfrageBasicInfoRequestITO
		 {

	/**
	 * @return
	 */
	BCnAnfrageStatus getStatus();

	@Nullable(value = true)
	Long getChangeTimestamp();

}
