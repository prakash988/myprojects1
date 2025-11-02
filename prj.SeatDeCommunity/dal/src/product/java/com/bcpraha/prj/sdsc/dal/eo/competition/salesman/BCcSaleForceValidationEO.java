package com.bcpraha.prj.sdsc.dal.eo.competition.salesman;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSaleForceValidationEO}
 * </p>
 * <p>
 * Description: Sale force validation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.09.2023 9:50
 */
@Entity
@Table(name = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.SEQUENCE_NAME)
})
public class BCcSaleForceValidationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.SALE_FORCE_VALIDATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.SALE_FORCE_VALIDATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.SALE_FORCE_VALIDATION_ID_NULLABLE, unique = true)
	private BCcDataId saleForceValidationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.COMPETITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.COMPETITION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.COMPETITION_ID_NULLABLE)
	private BCcSalesCompetitionEO salesCompetition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.SALE_REGISTRATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.SALE_REGISTRATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.SALE_REGISTRATION_ID_NULLABLE)
	private BCcSaleRegistrationEO saleRegistration;

	@Nullable(BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.DESCRIPTION_LENGTH)
	private String description;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_FORCE_VALIDATION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return getSaleForceValidationId();
	}

	/**
	 * Gets sale force validation id.
	 *
	 * @return the sale force validation id
	 */
	public BCcDataId getSaleForceValidationId() {
		return saleForceValidationId;
	}

	/**
	 * Gets sales competition.
	 *
	 * @return the sales competition
	 */
	public BCcSalesCompetitionEO getSalesCompetition() {
		return salesCompetition;
	}

	/**
	 * Sets sales competition.
	 *
	 * @param aSalesCompetition the sales competition
	 */
	public void setSalesCompetition(BCcSalesCompetitionEO aSalesCompetition) {
		salesCompetition = aSalesCompetition;
	}

	/**
	 * Gets sale registration.
	 *
	 * @return the sale registration
	 */
	public BCcSaleRegistrationEO getSaleRegistration() {
		return saleRegistration;
	}

	/**
	 * Sets sale registration.
	 *
	 * @param aSaleRegistration the sale registration
	 */
	public void setSaleRegistration(BCcSaleRegistrationEO aSaleRegistration) {
		saleRegistration = aSaleRegistration;
	}

	/**
	 * Gets description.
	 *
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets description.
	 *
	 * @param aDescription the description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	/**
	 * Gets created by.
	 *
	 * @return the created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * Sets created by.
	 *
	 * @param aCreatedBy the created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets created at.
	 *
	 * @param aCreatedAt the created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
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
}
