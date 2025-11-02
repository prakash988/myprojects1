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
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.parameter.BCcPlanningParameterDiscriminatorEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.parameter.BCcPlanningParameterTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCorrectionPlanningParameterHistoryEO}
 * </p>
 * <p>
 * Description: Correction Planning Parameter History EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 17/05/2021 09:02
 */
@Entity
@Table(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCorrectionPlanningParameterHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CORRECTION_PP_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId correctionPlanningParameterHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.CORRECTION_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_NA_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	private BCcCorrectionPlanningParameterEO correctionPlanningParameter;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.PLANNING_PARAM_DISCRIMINATOR_NULLABLE)
	@Type(type = BCcPlanningParameterDiscriminatorEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.PLANNING_PARAM_DISCRIMINATOR_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.PLANNING_PARAM_DISCRIMINATOR_NULLABLE)
	private BCnPlanningParameterDiscriminator planningParameterDiscriminator;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.PLANNING_PARAMETER_TYPE_NULLABLE)
	@Type(type = BCcPlanningParameterTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.PLANNING_PARAMETER_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.PLANNING_PARAMETER_TYPE_NULLABLE)
	private BCnPlanningParameterType planningParameterType;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CORRECTION_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CORRECTION_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CORRECTION_IN_DAYS_NULLABLE)
	private Integer correctionInDays;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPL_CORRECTION_PP_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CORRECTION_PLANNING_PARAMETER_CUSTOMER_CATEGORY_HISTORY_EO.CORRECTION_PLANNING_PARAMETER_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCorrectionPlanningParameterCustomerCategoryHistoryEO> correctionPlanningParameterCustomerCategoryHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CORRECTION_PLANNING_PARAMETER_PR_CODE_HISTORY_EO.CORRECTION_PLANNING_PARAMETER_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCorrectionPlanningParameterPrCodeHistoryEO> correctionPlanningParameterPrCodeHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CORRECTION_PLANNING_PARAMETER_NADIN_ACTION_HISTORY_EO.CORRECTION_PLANNING_PARAMETER_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCorrectionPlanningParameterNadinActionHistoryEO> correctionPlanningParameterNadinActionHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_HISTORY_EO.CORRECTION_PLANNING_PARAMETER_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCorrectionPlanningParameterCarModelHistoryEO> correctionPlanningParameterCarModelHistoryCollection = new ArrayList<>();

	/**
	 * {@link BCcCorrectionPlanningParameterHistoryEO}
	 */
	public BCcCorrectionPlanningParameterHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCorrectionPlanningParameterHistoryId();
	}

	/**
	 * Gets correction planning parameter history id.
	 *
	 * @return the correction planning parameter history id
	 */
	public BCcDataId getCorrectionPlanningParameterHistoryId() {
		return correctionPlanningParameterHistoryId;
	}

	/**
	 * Gets correction planning parameter.
	 *
	 * @return the correction planning parameter
	 */
	public BCcCorrectionPlanningParameterEO getCorrectionPlanningParameter() {
		return correctionPlanningParameter;
	}

	/**
	 * Sets correction planning parameter.
	 *
	 * @param aCorrectionPlanningParameter the correction planning parameter
	 */
	public void setCorrectionPlanningParameter(BCcCorrectionPlanningParameterEO aCorrectionPlanningParameter) {
		correctionPlanningParameter = aCorrectionPlanningParameter;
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
	 * Gets changed by.
	 *
	 * @return the changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by.
	 *
	 * @param aChangedBy the changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * Gets correction planning parameter customer category history list.
	 *
	 * @return the correction planning parameter customer category history list
	 */
	public Collection<BCcCorrectionPlanningParameterCustomerCategoryHistoryEO> getCorrectionPlanningParameterCustomerCategoryHistoryCollection() {
		return correctionPlanningParameterCustomerCategoryHistoryCollection;
	}

	/**
	 * Gets correction planning parameter pr code history list.
	 *
	 * @return the correction planning parameter pr code history list
	 */
	public Collection<BCcCorrectionPlanningParameterPrCodeHistoryEO> getCorrectionPlanningParameterPrCodeHistoryCollection() {
		return correctionPlanningParameterPrCodeHistoryCollection;
	}

	/**
	 * Gets correction planning parameter NADIN action history list.
	 *
	 * @return the correction planning parameter NADIN action history list
	 */
	public Collection<BCcCorrectionPlanningParameterNadinActionHistoryEO> getCorrectionPlanningParameterNadinActionHistoryCollection() {
		return correctionPlanningParameterNadinActionHistoryCollection;
	}

	/**
	 * @return the correctionPlanningParameterCarModelHistoryCollection
	 */
	public Collection<BCcCorrectionPlanningParameterCarModelHistoryEO> getCorrectionPlanningParameterCarModelHistoryCollection() {
		return correctionPlanningParameterCarModelHistoryCollection;
	}
}
