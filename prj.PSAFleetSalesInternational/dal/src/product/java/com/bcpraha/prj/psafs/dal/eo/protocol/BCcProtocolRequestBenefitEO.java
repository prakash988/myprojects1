package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiBenefitAssignmentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestBenefitEO}
 * </p>
 * <p>
 * Description: Protocol request benefit
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.11.2022 12:59
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestBenefitEO extends BCcCommonPersistentEO implements BCiBenefitAssignmentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.PROTOCOL_REQUEST_BENEFIT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.PROTOCOL_REQUEST_BENEFIT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.PROTOCOL_REQUEST_BENEFIT_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestBenefitId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.BENEFIT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.BENEFIT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE)
	private BCcBenefitEO benefit;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.BENEFIT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.BENEFIT_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.BENEFIT_NAME_LENGTH)
	private String benefitName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.IS_CURRENT_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.IS_CURRENT_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.IS_CURRENT_SELECTED_NULLABLE)
	private Boolean isCurrentSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.IS_SELECTED_NULLABLE)
	private Boolean isSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.CURRENT_DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.CURRENT_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.CURRENT_DESCRIPTION_NULLABLE)
	private String currentDescription;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	/**
	 * {@link BCcProtocolRequestBenefitEO}
	 */
	public BCcProtocolRequestBenefitEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestBenefitId();
	}

	/**
	 * Gets protocol request benefit id.
	 *
	 * @return the protocol request benefit id
	 */
	public BCcDataId getProtocolRequestBenefitId() {
		return protocolRequestBenefitId;
	}

	/**
	 * Gets protocol request.
	 *
	 * @return the protocol request
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		return protocolRequest;
	}

	/**
	 * Sets protocol request.
	 *
	 * @param aProtocolRequest the protocol request
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
	}

	/**
	 * Gets benefit.
	 *
	 * @return the benefit
	 */
	public BCcBenefitEO getBenefit() {
		return benefit;
	}

	/**
	 * Sets benefit.
	 *
	 * @param aBenefit the benefit
	 */
	public void setBenefit(BCcBenefitEO aBenefit) {
		benefit = aBenefit;
	}

	/**
	 * Gets benefit name.
	 *
	 * @return the benefit name
	 */
	public String getBenefitName() {
		return benefitName;
	}

	/**
	 * Sets benefit name.
	 *
	 * @param aBenefitName the benefit name
	 */
	public void setBenefitName(String aBenefitName) {
		benefitName = aBenefitName;
	}

	/**
	 * Gets current selected.
	 *
	 * @return the current selected
	 */
	public Boolean getCurrentSelected() {
		return isCurrentSelected;
	}

	/**
	 * Sets current selected.
	 *
	 * @param aCurrentSelected the current selected
	 */
	public void setCurrentSelected(Boolean aCurrentSelected) {
		isCurrentSelected = aCurrentSelected;
	}

	/**
	 * Gets selected.
	 *
	 * @return the selected
	 */
	public Boolean getSelected() {
		return isSelected;
	}

	/**
	 * Sets selected.
	 *
	 * @param aSelected the selected
	 */
	public void setSelected(Boolean aSelected) {
		isSelected = aSelected;
	}

	/**
	 * @return current description
	 */
	public String getCurrentDescription() {
		return currentDescription;
	}

	/**
	 * @param aCurrentDescription current description
	 */
	public void setCurrentDescription(String aCurrentDescription) {
		currentDescription = aCurrentDescription;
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
	 * Is deleted boolean.
	 *
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}
}
