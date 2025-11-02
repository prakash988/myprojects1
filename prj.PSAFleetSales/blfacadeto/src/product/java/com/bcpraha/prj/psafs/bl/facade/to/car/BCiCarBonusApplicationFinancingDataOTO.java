package com.bcpraha.prj.psafs.bl.facade.to.car;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFinancingType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationFinancingDataOTO}
 * </p>
 * <p>
 * Description: Car bonus application financing data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.12.2018 12:39
 */
@PlTO
public interface BCiCarBonusApplicationFinancingDataOTO extends BCiOutputDataObject {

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
	 * @return original bank product number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORIGINAL_BANK_PRODUCT_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORIGINAL_BANK_PRODUCT_NUMBER_LENGTH)
	String getOriginalBankProductNumber();

	/**
	 * @return financing provider
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_PROVIDER_ID_NULLABLE)
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getFinancingProvider();

}
