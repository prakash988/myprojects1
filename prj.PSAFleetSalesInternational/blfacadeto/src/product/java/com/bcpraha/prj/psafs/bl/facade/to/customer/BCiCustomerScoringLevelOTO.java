package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiCustomerScoringLevelOTO}
 * </p>
 * <p>
 * Description: Customer scoring level OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.09.2023 11:03
 */
@PlTO
public interface BCiCustomerScoringLevelOTO extends BCiOutputDataObject {

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets scoring level.
	 *
	 * @return the scoring level
	 */
	Integer getScoringLevel();
}
