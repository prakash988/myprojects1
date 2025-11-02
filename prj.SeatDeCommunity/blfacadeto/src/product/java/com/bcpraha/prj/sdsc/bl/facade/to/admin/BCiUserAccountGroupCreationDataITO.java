package com.bcpraha.prj.sdsc.bl.facade.to.admin;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiUserAccountGroupCreationDataITO}
 * </p>
 * <p>
 * Description: Account group creation data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2019 11:09
 */
@PlTO
public interface BCiUserAccountGroupCreationDataITO extends BCiInputDataObject {

	/**
	 * @return master salesman id
	 */
	@NotNull
	BCcDataId getMasterSalesmanId();

	/**
	 * @return slave salesman id
	 */
	@NotNull
	BCcDataId getSlaveSalesmanId();

}
