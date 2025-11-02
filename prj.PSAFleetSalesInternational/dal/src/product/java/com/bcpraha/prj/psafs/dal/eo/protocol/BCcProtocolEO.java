package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolDealerAccessTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolResponsibleUserGroupEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiConfidentialAwareEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiDataOriginDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolEO}
 * </p>
 * <p>
 * Description: Protocol EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 269 $
 * @date 22.9.2020 21:34:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolEO extends BCcCommonPersistentEO implements BCiDataOriginDependentEO, BCiMarketMandantDependentEO,
		BCiConfidentialAwareEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE, unique = true)
	private BCcDataId protocolId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.KAM_DISTRICT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	private BCcKamDistrictEO kamDistrict;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ENTITY.SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO salesArea;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_CODE_LENGTH)
	private String protocolCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_NULLABLE)
	@Type(type = BCcProtocolStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_NULLABLE)
	private BCnProtocolState protocolState;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_CHANGED_BY_NULLABLE)
	private BCcUserEO protocolStateChangedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_CHANGED_AT_NULLABLE)
	private Date protocolStateChangedAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.RESPONSIBLE_USER_GROUP_NULLABLE)
	@Type(type = BCcProtocolResponsibleUserGroupEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.RESPONSIBLE_USER_GROUP_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.RESPONSIBLE_USER_GROUP_NULLABLE)
	private BCnProtocolResponsibleUserGroup responsibleUserGroup;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.FINANCING_TYPE_NULLABLE)
	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.FINANCING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.FINANCING_TYPE_NULLABLE)
	private BCnProtocolFinancingType protocolFinancingType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.TCO_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_ENTITY.TCO_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.TCO_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.TCO_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_ENTITY.TCO_CODE_LENGTH)
	private String tcoCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_LENGTH)
	private String cashCcbCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_LENGTH)
	private String leaserCcbCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_SENT_TO_CUSTOMER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_SENT_TO_CUSTOMER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_SENT_TO_CUSTOMER_NULLABLE)
	private boolean isSentToCustomer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_SIGNED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_SIGNED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_SIGNED_NULLABLE)
	private boolean isSigned;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.INTERNAL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.INTERNAL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.INTERNAL_COMMENT_NULLABLE)
	private String internalComment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	private boolean isConfidential;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.DEALER_ACCESS_TYPE_NULLABLE)
	@Type(type = BCcProtocolDealerAccessTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.DEALER_ACCESS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.DEALER_ACCESS_TYPE_NULLABLE)
	private BCnProtocolDealerAccessType protocolDealerAccessType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_LEASER_MANDATORY_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_LEASER_MANDATORY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.IS_LEASER_MANDATORY_NULLABLE)
	private boolean isLeaserMandatory;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.ORIGIN_TYPE_NULLABLE)
	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.ORIGIN_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_ENTITY.ORIGIN_TYPE_LENGTH)
	private BCnDataOriginType originType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.CURRENT_PROFITABILITY_STUDY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ENTITY.CURRENT_PROFITABILITY_STUDY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.CURRENT_PROFITABILITY_STUDY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.CURRENT_PROFITABILITY_STUDY_ID_NULLABLE)
	private BCcProfitabilityStudyEO currentProfitabilityStudy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.CURRENT_FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ENTITY.CURRENT_FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.CURRENT_FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.CURRENT_FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO currentFinancialApproval;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ENTITY.LAST_PROTOCOL_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ENTITY.LAST_PROTOCOL_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ENTITY.LAST_PROTOCOL_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ENTITY.LAST_PROTOCOL_HISTORY_ID_NULLABLE)
	private BCcProtocolHistoryEO lastProtocolHistory;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_HISTORY_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcProtocolHistoryEO> protocolHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_PROMO_CODE_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolPromoCodeEO> protocolPromoCodeCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BENEFIT_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolBenefitEO> protocolBenefitCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_CAR_MODEL_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolCarModelEO> protocolCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolCustomerSubsidiaryAccessEO> protocolCustomerSubsidiaryAccessCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_DEALER_ACCESS_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolDealerAccessEO> protocolDealerAccessCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_LEASER_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolLeaserEO> protocolLeaserCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_PROTOCOL_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalProtocolEO> externalProtocolCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolRequestEO> protocolRequestCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROFITABILITY_STUDY_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProfitabilityStudyEO> profitabilityStudyCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.BONUS_PROTOCOL_EO.PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBonusProtocolEO> bonusProtocolCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolEO}
	 */
	public BCcProtocolEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolId();
	}

	/**
	 * @return the protocolId
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the kamDistrict
	 */
	public BCcKamDistrictEO getKamDistrict() {
		return kamDistrict;
	}

	/**
	 * @param aKamDistrict the kamDistrict
	 */
	public void setKamDistrict(BCcKamDistrictEO aKamDistrict) {
		kamDistrict = aKamDistrict;
	}

	/**
	 * @return the salesArea
	 */
	public BCcSalesAreaEO getSalesArea() {
		return salesArea;
	}

	/**
	 * @param aSalesArea the salesArea
	 */
	public void setSalesArea(BCcSalesAreaEO aSalesArea) {
		salesArea = aSalesArea;
	}

	/**
	 * @return the protocolCode
	 */
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @param aProtocolCode the protocolCode
	 */
	public void setProtocolCode(String aProtocolCode) {
		protocolCode = aProtocolCode;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the protocolBaseCondition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * @param aProtocolBaseCondition the protocolBaseCondition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * @return the protocolState
	 */
	public BCnProtocolState getProtocolState() {
		return protocolState;
	}

	/**
	 * @param aProtocolState the protocolState
	 */
	public void setProtocolState(BCnProtocolState aProtocolState) {
		protocolState = aProtocolState;
	}

	/**
	 * @return the protocolStateChangedBy
	 */
	public BCcUserEO getProtocolStateChangedBy() {
		return protocolStateChangedBy;
	}

	/**
	 * @param aProtocolStateChangedBy the protocolStateChangedBy
	 */
	public void setProtocolStateChangedBy(BCcUserEO aProtocolStateChangedBy) {
		protocolStateChangedBy = aProtocolStateChangedBy;
	}

	/**
	 * @return the protocolStateChangedAt
	 */
	public Date getProtocolStateChangedAt() {
		return protocolStateChangedAt;
	}

	/**
	 * @param aProtocolStateChangedAt the protocolStateChangedAt
	 */
	public void setProtocolStateChangedAt(Date aProtocolStateChangedAt) {
		protocolStateChangedAt = aProtocolStateChangedAt;
	}

	/**
	 * @return the responsibleUserGroup
	 */
	public BCnProtocolResponsibleUserGroup getResponsibleUserGroup() {
		return responsibleUserGroup;
	}

	/**
	 * @param aResponsibleUserGroup the responsibleUserGroup
	 */
	public void setResponsibleUserGroup(BCnProtocolResponsibleUserGroup aResponsibleUserGroup) {
		responsibleUserGroup = aResponsibleUserGroup;
	}

	/**
	 * @return the protocolFinancingType
	 */
	public BCnProtocolFinancingType getProtocolFinancingType() {
		return protocolFinancingType;
	}

	/**
	 * @param aProtocolFinancingType the protocolFinancingType
	 */
	public void setProtocolFinancingType(BCnProtocolFinancingType aProtocolFinancingType) {
		protocolFinancingType = aProtocolFinancingType;
	}

	/**
	 * @return the tcoCode
	 */
	public String getTcoCode() {
		return tcoCode;
	}

	/**
	 * @param aTcoCode the tcoCode
	 */
	public void setTcoCode(String aTcoCode) {
		tcoCode = aTcoCode;
	}

	/**
	 * @return the ccbCode
	 */
	public String getCashCcbCode() {
		return cashCcbCode;
	}

	/**
	 * @param aCcbCode the ccbCode
	 */
	public void setCashCcbCode(String aCcbCode) {
		cashCcbCode = aCcbCode;
	}

	/**
	 * @return the leaser ccb code
	 */
	public String getLeaserCcbCode() {
		return leaserCcbCode;
	}

	/**
	 * @param aLeaserCcbCode leaser ccb code
	 */
	public void setLeaserCcbCode(String aLeaserCcbCode) {
		leaserCcbCode = aLeaserCcbCode;
	}

	/**
	 * @return the sentToCustomer
	 */
	public boolean isSentToCustomer() {
		return isSentToCustomer;
	}

	/**
	 * @param aSentToCustomer the sentToCustomer
	 */
	public void setSentToCustomer(boolean aSentToCustomer) {
		isSentToCustomer = aSentToCustomer;
	}

	/**
	 * @return the signed
	 */
	public boolean isSigned() {
		return isSigned;
	}

	/**
	 * @param aSigned the signed
	 */
	public void setSigned(boolean aSigned) {
		isSigned = aSigned;
	}

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	/**
	 * @return the internalComment
	 */
	public String getInternalComment() {
		return internalComment;
	}

	/**
	 * @param aInternalComment the internalComment
	 */
	public void setInternalComment(String aInternalComment) {
		internalComment = aInternalComment;
	}

	/**
	 * @return the confidential
	 */
	@Override
	public boolean isConfidential() {
		return isConfidential;
	}

	/**
	 * @param aConfidential the confidential
	 */
	public void setConfidential(boolean aConfidential) {
		isConfidential = aConfidential;
	}

	/**
	 * @return the protocolDealerAccessType
	 */
	public BCnProtocolDealerAccessType getProtocolDealerAccessType() {
		return protocolDealerAccessType;
	}

	/**
	 * @param aProtocolDealerAccessType the protocolDealerAccessType
	 */
	public void setProtocolDealerAccessType(BCnProtocolDealerAccessType aProtocolDealerAccessType) {
		protocolDealerAccessType = aProtocolDealerAccessType;
	}

	/**
	 * @return the leaserMandatory
	 */
	public boolean isLeaserMandatory() {
		return isLeaserMandatory;
	}

	/**
	 * @param aLeaserMandatory the leaserMandatory
	 */
	public void setLeaserMandatory(boolean aLeaserMandatory) {
		isLeaserMandatory = aLeaserMandatory;
	}

	/**
	 * @return data origin type
	 */
	@Override
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * @param aDataOriginType data origin type
	 */
	public void setOriginType(BCnDataOriginType aDataOriginType) {
		originType = aDataOriginType;
	}

	/**
	 * @return current profitability study
	 */
	public BCcProfitabilityStudyEO getCurrentProfitabilityStudy() {
		return currentProfitabilityStudy;
	}

	/**
	 * @param aCurrentProfitabilityStudy profitability study
	 */
	public void setCurrentProfitabilityStudy(BCcProfitabilityStudyEO aCurrentProfitabilityStudy) {
		currentProfitabilityStudy = aCurrentProfitabilityStudy;
	}

	/**
	 * @return the currentFinancialApproval
	 */
	public BCcFinancialApprovalEO getCurrentFinancialApproval() {
		return currentFinancialApproval;
	}

	/**
	 * @param aCurrentFinancialApproval the currentFinancialApproval
	 */
	public void setCurrentFinancialApproval(BCcFinancialApprovalEO aCurrentFinancialApproval) {
		currentFinancialApproval = aCurrentFinancialApproval;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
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

	/**
	 * @return the lastProtocolHistory
	 */
	public BCcProtocolHistoryEO getLastProtocolHistory() {
		return lastProtocolHistory;
	}

	/**
	 * @param aLastProtocolHistory the lastProtocolHistory
	 */
	public void setLastProtocolHistory(BCcProtocolHistoryEO aLastProtocolHistory) {
		lastProtocolHistory = aLastProtocolHistory;
	}

	/**
	 * @return the protocolHistoryCollection
	 */
	public Collection<BCcProtocolHistoryEO> getProtocolHistoryCollection() {
		return protocolHistoryCollection;
	}

	/**
	 * @return the protocolPromoCodeCollection
	 */
	public Collection<BCcProtocolPromoCodeEO> getProtocolPromoCodeCollection() {
		return protocolPromoCodeCollection;
	}

	/**
	 * @return the protocolBenefitCollection
	 */
	public Collection<BCcProtocolBenefitEO> getProtocolBenefitCollection() {
		return protocolBenefitCollection;
	}

	/**
	 * @return the protocolCarModelCollection
	 */
	public Collection<BCcProtocolCarModelEO> getProtocolCarModelCollection() {
		return protocolCarModelCollection;
	}

	/**
	 * @return the protocolCustomerSubsidiaryAccessCollection
	 */
	public Collection<BCcProtocolCustomerSubsidiaryAccessEO> getProtocolCustomerSubsidiaryAccessCollection() {
		return protocolCustomerSubsidiaryAccessCollection;
	}

	/**
	 * @return the protocolDealerAccessCollection
	 */
	public Collection<BCcProtocolDealerAccessEO> getProtocolDealerAccessCollection() {
		return protocolDealerAccessCollection;
	}

	/**
	 * @return the protocolLeaserCollection
	 */
	public Collection<BCcProtocolLeaserEO> getProtocolLeaserCollection() {
		return protocolLeaserCollection;
	}

	/**
	 * @return the externalProtocolCollection
	 */
	public Collection<BCcExternalProtocolEO> getExternalProtocolCollection() {
		return externalProtocolCollection;
	}

	/**
	 * @return the protocolRequestCollection
	 */
	public Collection<BCcProtocolRequestEO> getProtocolRequestCollection() {
		return protocolRequestCollection;
	}

	/**
	 * @return the profitability study collection
	 */
	public Collection<BCcProfitabilityStudyEO> getProfitabilityStudyCollection() {
		return profitabilityStudyCollection;
	}

	/**
	 * @return the bonus protocol collection
	 */
	public Collection<BCcBonusProtocolEO> getBonusProtocolCollection() {
		return bonusProtocolCollection;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		BCcProtocolBaseConditionEO protocolBaseConditionEO = getProtocolBaseCondition();
		return protocolBaseConditionEO != null ? protocolBaseConditionEO.getMarketMandant() : null;
	}
}
