package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationForCustomerDefinitionITO}
 * </p>
 * <p>
 * Description: Protocol mass creation for customer definition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.09.2024 13:13
 */
@PlTO
public interface BCiProtocolMassCreationForCustomerDefinitionITO extends BCiOutputDataObject {

	/**
	 * @return valid since
	 */
	@NotNull
	Date getValidSince();

	/**
	 * @return valid until
	 */
	@NotNull
	Date getValidUntil();

	/**
	 * @return mandant list
	 */
	@Valid
	List<BCiProtocolMassCreationForCustomerMandantItemITO> getMandantList();
}
