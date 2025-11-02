package com.bcpraha.prj.psafs.dal.eo.bonus;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarUtilizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusCarUtilizationExclusionEO}
 * </p>
 * <p>
 * Description: Bonus car utilization exclusion EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 10:41
 */
@Entity
@Table(name = BCcgMetadata.DBO_BONUS_CAR_UTILIZATION_EXCLUSION_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DBO_BONUS_CAR_UTILIZATION_EXCLUSION_ENTITY.BONUS_EXCLUSION_ID_FIELD_NAME)
public class BCcBonusCarUtilizationExclusionEO extends BCcBonusExclusionEO {

	@Nullable(BCcgMetadata.DBO_BONUS_CAR_UTILIZATION_EXCLUSION_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	@Type(type = BCcCarUtilizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_CAR_UTILIZATION_EXCLUSION_ENTITY.CAR_UTILIZATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CAR_UTILIZATION_EXCLUSION_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	private BCnCarUtilizationType carUtilizationType;

	/**
	 * Gets car utilization type.
	 *
	 * @return the car utilization type
	 */
	public BCnCarUtilizationType getCarUtilizationType() {
		return carUtilizationType;
	}

	/**
	 * Sets car utilization type.
	 *
	 * @param aCarUtilizationType the car utilization type
	 */
	public void setCarUtilizationType(BCnCarUtilizationType aCarUtilizationType) {
		carUtilizationType = aCarUtilizationType;
	}
}
