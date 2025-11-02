package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProcessingTypeDescriptionOTO}
 * </p>
 * <p>
 * Description: Processing type description OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2023 10:43
 */
@PlTO
public interface BCiProcessingTypeDescriptionOTO extends BCiOutputDataObject {

	/**
	 * @return processing type description
	 */
	String getProcessingTypeName();

	/**
	 * @return customer cluster description list
	 */
	@Valid
	List<BCiCustomerClusterDescriptionOTO> getCustomerClusterDescriptionList();

}
