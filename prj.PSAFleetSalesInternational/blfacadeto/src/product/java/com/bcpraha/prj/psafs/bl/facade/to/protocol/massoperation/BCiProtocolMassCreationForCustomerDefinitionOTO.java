package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationForCustomerDefinitionOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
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
@BlTO
public interface BCiProtocolMassCreationForCustomerDefinitionOTO extends BCiOutputDataObject {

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
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return mandant list
	 */
	@Valid
	List<BCiProtocolMassCreationForCustomerMandantItemOTO> getMandantList();
}
