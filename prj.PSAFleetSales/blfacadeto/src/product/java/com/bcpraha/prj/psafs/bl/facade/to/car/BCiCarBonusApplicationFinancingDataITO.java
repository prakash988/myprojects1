package com.bcpraha.prj.psafs.bl.facade.to.car;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFinancingType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationFinancingDataITO}
 * </p>
 * <p>
 * Description: Car bonus application financing data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.12.2018 12:45
 */
@PlTO
public interface BCiCarBonusApplicationFinancingDataITO extends BCiInputDataObject {

	/**
	 * @return financing type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_TYPE_NULLABLE)
	BCnCarBonusApplicationFinancingType getFinancingType();

	/**
	 * @return bank product number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BANK_PRODUCT_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BANK_PRODUCT_NUMBER_LENGTH)
	String getBankProductNumber();

	/**
	 * @return financing provider
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_PROVIDER_ID_NULLABLE)
	BCcDataId getFinancingProviderId();

}
