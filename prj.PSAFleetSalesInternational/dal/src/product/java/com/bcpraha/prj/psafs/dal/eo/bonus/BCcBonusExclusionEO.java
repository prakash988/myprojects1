package com.bcpraha.prj.psafs.dal.eo.bonus;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusExclusionConditionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusExclusionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusExclusionEO}
 * </p>
 * <p>
 * Description: Bonus exclusion EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 10:40
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusExclusionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_EXCLUSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_EXCLUSION_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_EXCLUSION_ID_NULLABLE, unique = true)
	private BCcDataId bonusExclusionId;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_ID_NULLABLE)
	private BCcBonusEO bonus;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_EXCLUSION_CONDITION_TYPE_NULLABLE)
	@Type(type = BCcBonusExclusionConditionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_EXCLUSION_CONDITION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_EXCLUSION_CONDITION_TYPE_NULLABLE)
	private BCnBonusExclusionConditionType bonusExclusionConditionType;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_EXCLUSION_TYPE_NULLABLE)
	@Type(type = BCcBonusExclusionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_EXCLUSION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.BONUS_EXCLUSION_TYPE_NULLABLE)
	private BCnBonusExclusionType bonusExclusionType;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUSION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@OneToMany(mappedBy = BCcgEntityMetadata.BONUS_EXCLUDED_CUSTOMER_EO.BONUS_EXCLUSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBonusExcludedCustomerEO> bonusExcludedCustomerCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.BONUS_EXCLUDED_CAR_MODEL_EO.BONUS_EXCLUSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBonusExcludedCarModelEO> bonusExcludedCarModelCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getBonusExclusionId();
	}

	/**
	 * Gets bonus exclusion id.
	 *
	 * @return the bonus exclusion id
	 */
	public BCcDataId getBonusExclusionId() {
		return bonusExclusionId;
	}

	/**
	 * Sets bonus exclusion id.
	 *
	 * @param aBonusExclusionId the bonus exclusion id
	 */
	public void setBonusExclusionId(BCcDataId aBonusExclusionId) {
		bonusExclusionId = aBonusExclusionId;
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
	 * Gets bonus exclusion condition type.
	 *
	 * @return the bonus exclusion condition type
	 */
	public BCnBonusExclusionConditionType getBonusExclusionConditionType() {
		return bonusExclusionConditionType;
	}

	/**
	 * Sets bonus exclusion condition type.
	 *
	 * @param aBonusExclusionConditionType the bonus exclusion condition type
	 */
	public void setBonusExclusionConditionType(BCnBonusExclusionConditionType aBonusExclusionConditionType) {
		bonusExclusionConditionType = aBonusExclusionConditionType;
	}

	/**
	 * Gets bonus exclusion type.
	 *
	 * @return the bonus exclusion type
	 */
	public BCnBonusExclusionType getBonusExclusionType() {
		return bonusExclusionType;
	}

	/**
	 * Sets bonus exclusion type.
	 *
	 * @param aBonusExclusionType the bonus exclusion type
	 */
	public void setBonusExclusionType(BCnBonusExclusionType aBonusExclusionType) {
		bonusExclusionType = aBonusExclusionType;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Sets valid since.
	 *
	 * @param aValidSince the valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Sets valid until.
	 *
	 * @param aValidUntil the valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return bonus excluded customer collection
	 */
	public Collection<BCcBonusExcludedCustomerEO> getBonusExcludedCustomerCollection() {
		return bonusExcludedCustomerCollection;
	}

	/**
	 * @return bonus excluded car model collection
	 */
	public Collection<BCcBonusExcludedCarModelEO> getBonusExcludedCarModelCollection() {
		return bonusExcludedCarModelCollection;
	}
}
