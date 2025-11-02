package com.bcpraha.prj.sdbp.dal.eo.planning.parameter;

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
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.parameter.BCcPlanningParameterDiscriminatorEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.parameter.BCcPlanningParameterTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCorrectionPlanningParameterEO}
 * </p>
 * <p>
 * Description: Correction Planning Parameter EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 15/05/2021 13:20
 */
@Entity
@Table(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.SEQUENCE_NAME)
})
public class BCcCorrectionPlanningParameterEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE, unique = true)
	private BCcDataId correctionPlanningParameterId;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_CODE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_CODE_NULLABLE, length = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_CODE_LENGTH)
	private String correctionPlanningParameterCode;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_ENTITY.PLANNING_PARAM_DISCRIMINATOR_NULLABLE)
	@Type(type = BCcPlanningParameterDiscriminatorEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.PLANNING_PARAM_DISCRIMINATOR_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.PLANNING_PARAM_DISCRIMINATOR_NULLABLE)
	private BCnPlanningParameterDiscriminator planningParameterDiscriminator;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_ENTITY.PLANNING_PARAMETER_TYPE_NULLABLE)
	@Type(type = BCcPlanningParameterTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.PLANNING_PARAMETER_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.PLANNING_PARAMETER_TYPE_NULLABLE)
	private BCnPlanningParameterType planningParameterType;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_IN_DAYS_NULLABLE)
	private Integer correctionInDays;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@OneToMany(mappedBy = BCcgEntityMetadata.CORRECTION_PLANNING_PARAMETER_CUSTOMER_CATEGORY_EO.CORRECTION_PLANNING_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCorrectionPlanningParameterCustomerCategoryEO> correctionPlanningParameterCustomerCategoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CORRECTION_PLANNING_PARAMETER_PR_CODE_EO.CORRECTION_PLANNING_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCorrectionPlanningParameterPrCodeEO> correctionPlanningParameterPrCodeCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CORRECTION_PLANNING_PARAMETER_NADIN_ACTION_EO.CORRECTION_PLANNING_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCorrectionPlanningParameterNadinActionEO> correctionPlanningParameterNadinActionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_EO.CORRECTION_PLANNING_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCorrectionPlanningParameterCarModelEO> correctionPlanningParameterCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CORRECTION_PLANNING_PARAMETER_HISTORY_EO.CORRECTION_PLANNING_PARAMETER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.CORRECTION_PLANNING_PARAMETER_HISTORY_EO.CHANGED_AT + " DESC")
	private final Collection<BCcCorrectionPlanningParameterHistoryEO> correctionPlanningParameterHistoryCollection = new ArrayList<>();

	/**
	 * {@link BCcCorrectionPlanningParameterEO}
	 */
	public BCcCorrectionPlanningParameterEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCorrectionPlanningParameterId();
	}

	/**
	 * Gets correction planning parameter id.
	 *
	 * @return the correction planning parameter id
	 */
	public BCcDataId getCorrectionPlanningParameterId() {
		return correctionPlanningParameterId;
	}

	/**
	 * Gets correction planning parameter code.
	 *
	 * @return the correction planning parameter code
	 */
	public String getCorrectionPlanningParameterCode() {
		return correctionPlanningParameterCode;
	}

	/**
	 * Sets correction planning parameter code.
	 *
	 * @param aCorrectionPlanningParameterCode the correction planning parameter code
	 */
	public void setCorrectionPlanningParameterCode(String aCorrectionPlanningParameterCode) {
		correctionPlanningParameterCode = aCorrectionPlanningParameterCode;
	}

	/**
	 * Gets planning parameter discriminator.
	 *
	 * @return the planning parameter discriminator
	 */
	public BCnPlanningParameterDiscriminator getPlanningParameterDiscriminator() {
		return planningParameterDiscriminator;
	}

	/**
	 * Sets planning parameter discriminator.
	 *
	 * @param aPlanningParameterDiscriminator the planning parameter discriminator
	 */
	public void setPlanningParameterDiscriminator(BCnPlanningParameterDiscriminator aPlanningParameterDiscriminator) {
		planningParameterDiscriminator = aPlanningParameterDiscriminator;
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
	 * Gets planning parameter type.
	 *
	 * @return the planning parameter type
	 */
	public BCnPlanningParameterType getPlanningParameterType() {
		return planningParameterType;
	}

	/**
	 * Sets planning parameter type.
	 *
	 * @param aPlanningParameterType the planning parameter type
	 */
	public void setPlanningParameterType(BCnPlanningParameterType aPlanningParameterType) {
		planningParameterType = aPlanningParameterType;
	}

	/**
	 * Gets correction in days.
	 *
	 * @return the correction in days
	 */
	public Integer getCorrectionInDays() {
		return correctionInDays;
	}

	/**
	 * Sets correction in days.
	 *
	 * @param aCorrectionInDays the correction in days
	 */
	public void setCorrectionInDays(Integer aCorrectionInDays) {
		correctionInDays = aCorrectionInDays;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription the description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	/**
	 * Is default boolean.
	 *
	 * @return the boolean
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * Sets default.
	 *
	 * @param aDefault the default
	 */
	public void setDefault(boolean aDefault) {
		isDefault = aDefault;
	}

	/**
	 * Is active boolean.
	 *
	 * @return the boolean
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Sets active.
	 *
	 * @param aActive the active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * Gets correction planning parameter customer category list.
	 *
	 * @return the correction planning parameter customer category list
	 */
	public Collection<BCcCorrectionPlanningParameterCustomerCategoryEO> getCorrectionPlanningParameterCustomerCategoryCollection() {
		return correctionPlanningParameterCustomerCategoryCollection;
	}

	/**
	 * Gets correction planning parameter pr code list.
	 *
	 * @return the correction planning parameter pr code list
	 */
	public Collection<BCcCorrectionPlanningParameterPrCodeEO> getCorrectionPlanningParameterPrCodeCollection() {
		return correctionPlanningParameterPrCodeCollection;
	}

	/**
	 * Gets correction planning parameter NADIN action list.
	 *
	 * @return the correction planning parameter NADIN action list
	 */
	public Collection<BCcCorrectionPlanningParameterNadinActionEO> getCorrectionPlanningParameterNadinActionCollection() {
		return correctionPlanningParameterNadinActionCollection;
	}

	/**
	 * @return the correctionPlanningParameterCarModelCollection
	 */
	public Collection<BCcCorrectionPlanningParameterCarModelEO> getCorrectionPlanningParameterCarModelCollection() {
		return correctionPlanningParameterCarModelCollection;
	}

	/**
	 * Gets correction planning parameter history list.
	 *
	 * @return the correction planning parameter history list
	 */
	public Collection<BCcCorrectionPlanningParameterHistoryEO> getCorrectionPlanningParameterHistoryCollection() {
		return correctionPlanningParameterHistoryCollection;
	}
}
