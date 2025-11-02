package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelItemOTO}
 * </p>
 * <p>
 * Description: Protocol Mass Modification Car Model Rule Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 17.05.2024 11:05
 */
@BlTO
@PlTO(idProperty = "protocolMassModificationCarModelId")
public interface BCiProtocolMassModificationCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model id
	 */
	BCcDataId getProtocolMassModificationCarModelId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return protocol mass modification car model update rule cell value
	 */
	@Valid
	@NotNull
	BCiProtocolMassModificationCarModelUpdateRuleCellValueOTO getCarModelUpdateRule();

	/**
	 * @return new discount basis type cell value
	 */
	@Valid
	@NotNull
	BCiProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO getDiscountBasisType();

	/**
	 * @return discount
	 */
	@Valid
	@NotNull
	BCiProtocolMassModificationCarModelDiscountCellValueOTO getDiscount();

	/**
	 * @return permission level
	 */
	BCnPermissionLevel getProtocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel();

}
