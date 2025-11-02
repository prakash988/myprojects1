package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolOverlappingFixConfigurationOTO}
 * </p>
 * <p>
 * Description: Protocol overlapping fix configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.04.2022 9:43
 */
@PlTO
public interface BCiProtocolOverlappingFixConfigurationOTO extends BCiOutputDataObject {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return mandant
	 */
	@ValidTO
	BCiMandantKeyValueOTO getMandant();

	/**
	 * @return customer
	 */
	@ValidTO
	BCiCustomerKeyValueOTO getCustomer();

	/**
	 * @return mandant list
	 */
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList();

}
