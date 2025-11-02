package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiCustomerScoringInfoOTO}
 * </p>
 * <p>
 * Description: Customer scoring info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2023 17:25
 */
@PlTO
public interface BCiCustomerScoringInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets total.
	 *
	 * @return the total
	 */
	@Valid
	BCiCustomerScoringItemOTO getTotalCustomerScoringItem();

	/**
	 * Gets customer scoring item list.
	 *
	 * @return the customer scoring item list
	 */
	@Valid
	List<BCiCustomerScoringItemOTO> getCustomerScoringItemList();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * Gets protocol request code.
	 *
	 * @return the protocol request code
	 */
	String getProtocolRequestCode();

	/**
	 * Gets protocol request mandant.
	 *
	 * @return the protocol request mandant
	 */
	BCnMandant getProtocolRequestMandant();

	/**
	 * Gets protocol request changed by user name
	 *
	 * @return the protocol request changed by user name
	 */
	String getProtocolRequestChangedByUserName();

	/**
	 * Gets customer scoring level list.
	 *
	 * @return the customer scoring level list
	 */
	@Valid
	List<BCiCustomerScoringLevelOTO> getCustomerScoringLevelList();

	/* Permission */

	/**
	 * @return permission
	 */
	BCnPermissionLevel getProtocolRequestViewingPermissionLevel();
}
