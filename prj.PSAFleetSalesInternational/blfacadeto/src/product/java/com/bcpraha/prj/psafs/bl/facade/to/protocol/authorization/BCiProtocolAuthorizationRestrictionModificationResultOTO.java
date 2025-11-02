package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationCarModelItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationRestrictionModificationResultOTO}
 * </p>
 * <p>
 * Description: The protocol authorization restriction modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 11/24/2020 4:53 PM
 */
@PlTO
public interface BCiProtocolAuthorizationRestrictionModificationResultOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return the list of identified conflicts. Available if the {@link #isSuccess()} is false
	 */
	@Valid
	List<BCiProtocolAuthorizationRestrictionConflictOTO> getConflictList();

	/**
	 * @return the protocol authorization data
	 */
	@Valid
	@NotNull
	BCiProtocolAuthorizationDataOTO getProtocolAuthorizationData();

	/**
	 * @return the "current" item for the protocol authorization car model browse view. If the current item was not changed, the method returns <code>null</code>
	 */
	@Valid
	BCiProtocolAuthorizationCarModelItemOTO getCurrentProtocolAuthorizationCarModelItem();

}
