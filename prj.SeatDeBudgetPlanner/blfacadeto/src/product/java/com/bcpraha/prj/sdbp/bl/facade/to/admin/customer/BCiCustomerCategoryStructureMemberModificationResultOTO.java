package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureMemberModificationResultOTO}
 * </p>
 * <p>
 * Description: Customer category structure member modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2023 14:55
 */
@PlTO
public interface BCiCustomerCategoryStructureMemberModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * @return customer category id
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * Gets customer category structure member list.
	 *
	 * @return customer category structure item list
	 */
	@Valid
	List<BCiCustomerCategoryStructureMemberItemOTO> getCustomerCategoryStructureMemberList();

}
