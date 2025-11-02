package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBenefitHistoryEO}
 * </p>
 * <p>
 * Description: Protocol benefit history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.6.2021 23:20
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBenefitHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_BENEFIT_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_BENEFIT_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_BENEFIT_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId protocolBenefitHistoryId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	private BCcProtocolHistoryEO protocolHistory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_BENEFIT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_BENEFIT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_BENEFIT_ID_NULLABLE)
	private BCcProtocolBenefitEO protocolBenefit;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_REQUEST_BENEFIT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_REQUEST_BENEFIT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.PROTOCOL_REQUEST_BENEFIT_ID_NULLABLE)
	private BCcProtocolRequestBenefitEO protocolRequestBenefit;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.BENEFIT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.BENEFIT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.BENEFIT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.BENEFIT_ID_NULLABLE)
	private BCcBenefitEO benefit;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.BENEFIT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.BENEFIT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.BENEFIT_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.BENEFIT_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.BENEFIT_NAME_LENGTH)
	private String benefitName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * {@link BCcProtocolBenefitHistoryEO}
	 */
	public BCcProtocolBenefitHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBenefitHistoryId();
	}

	/**
	 * Gets protocol benefit history id.
	 *
	 * @return the protocol benefit history id
	 */
	public BCcDataId getProtocolBenefitHistoryId() {
		return protocolBenefitHistoryId;
	}

	/**
	 * Gets protocol history.
	 *
	 * @return the protocol history
	 */
	public BCcProtocolHistoryEO getProtocolHistory() {
		return protocolHistory;
	}

	/**
	 * Sets protocol history.
	 *
	 * @param aProtocolHistory the protocol history
	 */
	public void setProtocolHistory(BCcProtocolHistoryEO aProtocolHistory) {
		protocolHistory = aProtocolHistory;
	}

	/**
	 * @return the protocol benefit
	 */
	public BCcProtocolBenefitEO getProtocolBenefit() {
		return protocolBenefit;
	}

	/**
	 * @param aProtocolBenefit the protocol benefit
	 */
	public void setProtocolBenefit(BCcProtocolBenefitEO aProtocolBenefit) {
		protocolBenefit = aProtocolBenefit;
	}

	/**
	 * @return the protocolRequestBenefit
	 */
	public BCcProtocolRequestBenefitEO getProtocolRequestBenefit() {
		return protocolRequestBenefit;
	}

	/**
	 * @param aProtocolRequestBenefit the protocolRequestBenefit
	 */
	public void setProtocolRequestBenefit(BCcProtocolRequestBenefitEO aProtocolRequestBenefit) {
		protocolRequestBenefit = aProtocolRequestBenefit;
	}

	/**
	 * @return the benefit
	 */
	public BCcBenefitEO getBenefit() {
		return benefit;
	}

	/**
	 * @param aBenefit the benefit
	 */
	public void setBenefit(BCcBenefitEO aBenefit) {
		benefit = aBenefit;
	}

	/**
	 * @return the benefitName
	 */
	public String getBenefitName() {
		return benefitName;
	}

	/**
	 * @param aBenefitName the benefitName
	 */
	public void setBenefitName(String aBenefitName) {
		benefitName = aBenefitName;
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
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}
}
