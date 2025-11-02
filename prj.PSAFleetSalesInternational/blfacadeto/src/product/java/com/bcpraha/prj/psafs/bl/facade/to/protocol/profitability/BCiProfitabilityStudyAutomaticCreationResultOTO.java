package com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability;

import java.util.List;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyAutomaticCreationResultOTO}
 * </p>
 * <p>
 * Description: Profitability study creation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.01.2022 12:07
 */
@PlTO
public interface BCiProfitabilityStudyAutomaticCreationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return force creation possible
	 */
	boolean isForceCreationPossible();

	/**
	 * @return is manual creation required
	 */
	boolean isManualCreationRequired();

	/**
	 * @return warning list
	 */
	List<BCiMessageOTO> getConfirmationMessageList();

	/**
	 * @return message
	 */
	BCiMessageOTO getMessage();

}
