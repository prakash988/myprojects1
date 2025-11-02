package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationForCustomerMandantItemITO}
 * </p>
 * <p>
 * Description: Protocol mass creation for customer mandant item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.09.2024 13:14
 */
@PlTO
public interface BCiProtocolMassCreationForCustomerMandantItemITO extends BCiInputDataObject {

	/**
	 * @return mandant id
	 */
	@NotNull
	BCcDataId getMandantId();

	/**
	 * @return protocol type
	 */
	@Valid
	BCcDataId getProtocolTypeId();

	/**
	 * @return promo code list
	 */
	@Valid
	List<BCcDataId> getPromoCodeIdList();

}
