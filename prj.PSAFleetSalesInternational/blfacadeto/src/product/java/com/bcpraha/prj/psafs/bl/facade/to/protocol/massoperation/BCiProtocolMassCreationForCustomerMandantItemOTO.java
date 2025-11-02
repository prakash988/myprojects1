package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationForCustomerMandantItemOTO}
 * </p>
 * <p>
 * Description: Protocol mass creation for customer mandant item OTO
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
public interface BCiProtocolMassCreationForCustomerMandantItemOTO extends BCiOutputDataObject {

	/**
	 * @return mandant id
	 */
	@NotNull
	BCcDataId getMandantId();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return protocol type
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getProtocolType();

	/**
	 * @return promo code list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getPromoCodeList();

}
