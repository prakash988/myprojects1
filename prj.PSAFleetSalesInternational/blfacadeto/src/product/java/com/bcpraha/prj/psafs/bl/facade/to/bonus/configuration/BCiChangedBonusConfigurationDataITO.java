package com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedBonusConfigurationDataITO}
 * </p>
 * <p>
 * Description: Changed Bonus Configuration Data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29.07.2021 14:19
 */
@PlTO
public interface BCiChangedBonusConfigurationDataITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * Gets bonus id.
	 *
	 * @return the bonus id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_ID_NULLABLE)
	BCcDataId getBonusId();

	/**
	 * @return the bonus calculation type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_CALCULATION_TYPE_NULLABLE)
	BCnBonusCalculationType getBonusCalculationType();

	/**
	 * @return the list of bonus levels
	 */
	@NotNull
	@Valid
	List<BCiBonusLevelITO> getBonusLevelList();

	/**
	 * @return the total target volume
	 */
	@Min(0)
	Integer getTotalTargetVolume();

	/**
	 * @return the price per car
	 */
	@Min(0)
	BigDecimal getPricePerCar();

	/**
	 * @return the list of the bonus car models
	 */
	@Valid
	List<BCiBonusCarModelItemITO> getBonusCarModelList();

}
