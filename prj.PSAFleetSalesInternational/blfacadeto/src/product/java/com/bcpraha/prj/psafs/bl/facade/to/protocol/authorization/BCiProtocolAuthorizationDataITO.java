package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationDataITO}
 * </p>
 * <p>
 * Description: protocol authorization data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/21/2021 1:04 PM
 */
public interface BCiProtocolAuthorizationDataITO extends BCiOutputDataObject {

	/**
	 * @return market
	 */
	@NotNull
	String getMarketCode();

	/**
	 * @return mandant
	 */
	@NotNull
	BCnMandant getMandant();

	/**
	 * @return protocol authorization level
	 */
	@NotNull
	BCnProtocolAuthorizationLevel getProtocolAuthorizationLevel();

	/**
	 * @return protocol behavior
	 */
	@NotNull
	BCnProtocolBehavior getProtocolBehavior();

	/**
	 * @return report item list
	 */
	@Valid
	@NotNull
	List<BCiProtocolAuthorizationCarModelItemITO> getProtocolAuthorizationCarModelItemList();
}
