package com.bcpraha.prj.psafs.dal.eo.bonus;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusLevelEO}
 * </p>
 * <p>
 * Description: bonus level
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/27/2021 1:10 PM
 */
@Entity
@Table(name = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusLevelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_LEVEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_LEVEL_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_LEVEL_ID_NULLABLE, unique = true)
	private BCcDataId bonusLevelId;

	@Nullable(BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_ID_NULLABLE)
	private BCcBonusEO bonus;

	@Nullable(BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.VOLUME_FROM_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.VOLUME_FROM_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.VOLUME_FROM_NULLABLE)
	private Integer volumeFrom;

	@Nullable(BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.VOLUME_TO_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.VOLUME_TO_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.VOLUME_TO_NULLABLE)
	private Integer volumeTo;

	@Nullable(BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_VALUE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_VALUE_PRECISION, scale = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_VALUE_SCALE)
	@Column(name = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_VALUE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_VALUE_NULLABLE)
	private BigDecimal bonusValue;

	/**
	 * Constructs {@link BCcBonusLevelEO}
	 */
	public BCcBonusLevelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBonusLevelId();
	}

	/**
	 * @return bonus level id
	 */
	public BCcDataId getBonusLevelId() {
		return bonusLevelId;
	}

	/**
	 * @return bonus
	 */
	public BCcBonusEO getBonus() {
		return bonus;
	}

	/**
	 * @param aBonus bonus
	 */
	public void setBonus(BCcBonusEO aBonus) {
		bonus = aBonus;
	}

	/**
	 * @return volume from
	 */
	public Integer getVolumeFrom() {
		return volumeFrom;
	}

	/**
	 * @param aVolumeFrom volume to
	 */
	public void setVolumeFrom(Integer aVolumeFrom) {
		volumeFrom = aVolumeFrom;
	}

	/**
	 * @return volume to
	 */
	public Integer getVolumeTo() {
		return volumeTo;
	}

	/**
	 * @param aVolumeTo volume to
	 */
	public void setVolumeTo(Integer aVolumeTo) {
		volumeTo = aVolumeTo;
	}

	/**
	 * @return bonus value
	 */
	public BigDecimal getBonusValue() {
		return bonusValue;
	}

	/**
	 * @param aBonusValue bonus value
	 */
	public void setBonusValue(BigDecimal aBonusValue) {
		bonusValue = aBonusValue;
	}
}
