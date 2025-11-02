package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerProtocolStatisticsOTO}
 * </p>
 * <p>
 * Description: customer protocol statistics OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/18/2021 3:13 PM
 */
@PlTO
public interface BCiCustomerProtocolStatisticsOTO extends BCiOutputDataObject {

	/**
	 * @return protocol info list
	 */
	@Valid
	@NotNull
	List<BCiCustomerProtocolInfoOTO> getCustomerProtocolInfoList();
}
