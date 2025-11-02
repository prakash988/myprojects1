package com.bcpraha.prj.psafs.bl.facade.to.bonus.base;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBonusCreationResultOTO}
 * </p>
 * <p>
 * Description: The bonus creation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 25.10.2020 10:27
 */
@PlTO
public interface BCiBonusCreationResultOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of just created protocol
	 */
	BCcDataId getBonusId();

	/**
	 * @return information about next steps
	 */
	List<BCnBonusModificationStep> getNextSteps();

}
