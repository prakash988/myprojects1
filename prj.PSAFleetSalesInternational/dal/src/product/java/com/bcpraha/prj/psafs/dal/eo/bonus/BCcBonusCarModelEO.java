package com.bcpraha.prj.psafs.dal.eo.bonus;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusCarModelEO}
 * </p>
 * <p>
 * Description: Bonus car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 10:39
 */
@Entity
@Table(name = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId bonusCarModelId;

	@Nullable(BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_ID_NULLABLE)
	private BCcBonusEO bonus;

	@Nullable(BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_CAR_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.BONUS_CAR_MODEL_CODE_LENGTH)
	private String bonusCarModelCode;

	@Nullable(BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.TARGET_VOLUME_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.TARGET_VOLUME_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.TARGET_VOLUME_NULLABLE)
	private Integer targetVolume;

	@Nullable(BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CAR_MODEL_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_BONUS_CAR_MODEL_EO.BONUS_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalBonusCarModelEO> externalBonusCarModelCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getBonusCarModelId();
	}

	/**
	 * Gets bonus car model id.
	 *
	 * @return the bonus car model id
	 */
	public BCcDataId getBonusCarModelId() {
		return bonusCarModelId;
	}

	/**
	 * Gets bonus.
	 *
	 * @return the bonus
	 */
	public BCcBonusEO getBonus() {
		return bonus;
	}

	/**
	 * Sets bonus.
	 *
	 * @param aBonus the bonus
	 */
	public void setBonus(BCcBonusEO aBonus) {
		bonus = aBonus;
	}

	/**
	 * Gets car model.
	 *
	 * @return the car model
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * Sets car model.
	 *
	 * @param aCarModel the car model
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return the bonusCarModelCode
	 */
	public String getBonusCarModelCode() {
		return bonusCarModelCode;
	}

	/**
	 * @param aBonusCarModelCode the bonusCarModelCode
	 */
	public void setBonusCarModelCode(String aBonusCarModelCode) {
		bonusCarModelCode = aBonusCarModelCode;
	}

	/**
	 * Gets target volume.
	 *
	 * @return the target volume
	 */
	public Integer getTargetVolume() {
		return targetVolume;
	}

	/**
	 * Sets target volume.
	 *
	 * @param aTargetVolume the target volume
	 */
	public void setTargetVolume(Integer aTargetVolume) {
		targetVolume = aTargetVolume;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * @return external bonus collection
	 */
	public Collection<BCcExternalBonusCarModelEO> getExternalBonusCarModelCollection() {
		return externalBonusCarModelCollection;
	}

}
