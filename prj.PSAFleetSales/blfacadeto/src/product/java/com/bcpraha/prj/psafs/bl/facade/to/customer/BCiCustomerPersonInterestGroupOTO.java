package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerPersonInterestGroupOTO}
 * </p>
 * <p>
 * Description: Customer person interest group OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.10.2013 15:14:39
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerPersonInterestGroupOTO extends BCiOutputDataObject {

	/**
	 * @return name of the group
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_NAME_LENGTH)
	String getGroupName();

	/**
	 * @return list of customer person interest items fro the group
	 */
	@Valid
	@Nullable(false)
	@Size(min = 1)
	List<BCiCustomerPersonInterestOTO> getCustomerPersonInterestList();
}
