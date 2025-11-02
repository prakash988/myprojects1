package com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration;

import java.math.BigDecimal;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBonusLevelTO}
 * </p>
 * <p>
 * Description: The bonus level TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 04.08.2021 15:46:12
 * @version $Rev$
 */
public interface BCiBonusLevelTO {

	/**
	 * @return the identification of the bonus level
	 */
	@NotNull
	String getBonusLevelIdent();

	/**
	 * @return the volume "from" value
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_LEVEL_ENTITY.VOLUME_FROM_NULLABLE)
	@Min(value = 1)
	@Max(value = 9999999)
	Integer getVolumeFrom();

	/**
	 * @return the volume "to" value
	 */
	@Nullable(true)
	@Min(value = 1)
	@Max(value = 9999999)
	Integer getVolumeTo();

	/**
	 * @return the bonus value
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_VALUE_NULLABLE)
	BigDecimal getBonusValue();

}
