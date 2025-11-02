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
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestResponsibleUserGroupEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestEO}
 * </p>
 * <p>
 * Description: protocol request EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11 /23/2020 10:06 AM
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_CODE_LENGTH)
	private String protocolRequestCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_TYPE_NULLABLE)
	@Type(type = BCcProtocolRequestTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_TYPE_NULLABLE)
	private BCnProtocolRequestType protocolRequestType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROFITABILITY_STUDY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROFITABILITY_STUDY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROFITABILITY_STUDY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROFITABILITY_STUDY_ID_NULLABLE)
	private BCcProfitabilityStudyEO currentProfitabilityStudy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO currentFinancialApproval;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_NULLABLE)
	@Type(type = BCcProtocolRequestStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_NULLABLE)
	private BCnProtocolRequestState protocolRequestState;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_CHANGED_BY_NULLABLE)
	private BCcUserEO protocolRequestStateChangedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_CHANGED_AT_NULLABLE)
	private Date protocolRequestStateChangedAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	private BCcUserEO responsibleUser;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.RESPONSIBLE_USER_GROUP_NULLABLE)
	@Type(type = BCcProtocolRequestResponsibleUserGroupEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.RESPONSIBLE_USER_GROUP_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.RESPONSIBLE_USER_GROUP_NULLABLE)
	private BCnProtocolRequestResponsibleUserGroup responsibleUserGroup;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.ORIGINAL_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.ORIGINAL_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.ORIGINAL_VALID_SINCE_NULLABLE)
	private Date originalValidSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_PROTOCOL_DATA_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_PROTOCOL_DATA_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_PROTOCOL_DATA_SUPPORTED_NULLABLE)
	private boolean isProtocolDataSupported;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_VALID_SINCE_NULLABLE)
	private Date currentProtocolValidSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_VALID_UNTIL_NULLABLE)
	private Date currentProtocolValidUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_FINANCING_TYPE_NULLABLE)
	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_FINANCING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_FINANCING_TYPE_NULLABLE)
	private BCnProtocolFinancingType currentProtocolFinancingType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_COMMENT_NULLABLE)
	private String currentProtocolComment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_VALID_SINCE_NULLABLE)
	private Date protocolValidSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_VALID_UNTIL_NULLABLE)
	private Date protocolValidUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_FINANCING_TYPE_NULLABLE)
	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_FINANCING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_FINANCING_TYPE_NULLABLE)
	private BCnProtocolFinancingType protocolFinancingType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_COMMENT_NULLABLE)
	private String protocolComment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_PROTOCOL_DATA_CHANGED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_PROTOCOL_DATA_CHANGED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_PROTOCOL_DATA_CHANGED_NULLABLE)
	private boolean isProtocolDataChanged;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_PROTOCOL_CAR_MODEL_DATA_CHANGED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_PROTOCOL_CAR_MODEL_DATA_CHANGED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_PROTOCOL_CAR_MODEL_DATA_CHANGED_NULLABLE)
	private boolean isProtocolCarModelDataChanged;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_CAR_MODEL_SET_INCONSISTENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_CAR_MODEL_SET_INCONSISTENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.IS_CAR_MODEL_SET_INCONSISTENT_NULLABLE)
	private Boolean isCarModelSetInconsistent;

	@OneToOne(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_CAR_POOL_PROFILE_EO.PROTOCOL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private BCcProtocolRequestCarPoolProfileEO protocolRequestCarPoolProfile;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.LAST_PROTOCOL_REQUEST_STATE_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.LAST_PROTOCOL_REQUEST_STATE_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.LAST_PROTOCOL_REQUEST_STATE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.LAST_PROTOCOL_REQUEST_STATE_HISTORY_ID_NULLABLE)
	private BCcProtocolRequestStateHistoryEO lastProtocolRequestStateHistory;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_PROMO_CODE_EO.PROTOCOL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolRequestPromoCodeEO> protocolRequestPromoCodeCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_BENEFIT_EO.PROTOCOL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolRequestBenefitEO> protocolRequestBenefitCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_CAR_MODEL_EO.PROTOCOL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolRequestCarModelEO> protocolRequestCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_DEALER_PERSON_EO.PROTOCOL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolRequestDealerPersonEO> protocolRequestDealerPersonCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_CONTACT_PERSON_EO.PROTOCOL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolRequestContactPersonEO> protocolRequestContactPersonCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROFITABILITY_STUDY_EO.PROTOCOL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProfitabilityStudyEO> profitabilityStudyCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_PROTOCOL_REQUEST_EO.PROTOCOL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalProtocolRequestEO> externalProtocolRequestCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_STATE_HISTORY_EO.PROTOCOL_REQUEST, fetch = FetchType.LAZY)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_REQUEST_STATE_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcProtocolRequestStateHistoryEO> protocolRequestStateHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolRequestEO}
	 */
	public BCcProtocolRequestEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestId();
	}

	/**
	 * Gets protocol request id.
	 *
	 * @return the protocol request Id
	 */
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	/**
	 * Gets protocol.
	 *
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * Sets protocol.
	 *
	 * @param aProtocol the protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * Gets protocol request code.
	 *
	 * @return the protocol request code
	 */
	public String getProtocolRequestCode() {
		return protocolRequestCode;
	}

	/**
	 * Sets protocol request code.
	 *
	 * @param aProtocolRequestCode the protocol request code
	 */
	public void setProtocolRequestCode(String aProtocolRequestCode) {
		protocolRequestCode = aProtocolRequestCode;
	}

	/**
	 * Gets protocol request type.
	 *
	 * @return the protocol request type
	 */
	public BCnProtocolRequestType getProtocolRequestType() {
		return protocolRequestType;
	}

	/**
	 * Sets protocol request type.
	 *
	 * @param aProtocolRequestType the protocol request type
	 */
	public void setProtocolRequestType(BCnProtocolRequestType aProtocolRequestType) {
		protocolRequestType = aProtocolRequestType;
	}

	/**
	 * Gets dealer.
	 *
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * Sets dealer.
	 *
	 * @param aDealer the dealer
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * Gets protocol base condition.
	 *
	 * @return the protocol base condition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * Sets protocol base condition.
	 *
	 * @param aProtocolBaseCondition the protocol base condition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * Gets current profitability study.
	 *
	 * @return the current profitability study
	 */
	public BCcProfitabilityStudyEO getCurrentProfitabilityStudy() {
		return currentProfitabilityStudy;
	}

	/**
	 * Sets current profitability study.
	 *
	 * @param aCurrentProfitabilityStudy the current profitability study
	 */
	public void setCurrentProfitabilityStudy(BCcProfitabilityStudyEO aCurrentProfitabilityStudy) {
		currentProfitabilityStudy = aCurrentProfitabilityStudy;
	}

	/**
	 * Gets current financial approval.
	 *
	 * @return the current financial approval
	 */
	public BCcFinancialApprovalEO getCurrentFinancialApproval() {
		return currentFinancialApproval;
	}

	/**
	 * Sets current financial approval.
	 *
	 * @param aCurrentFinancialApproval the current financial approval
	 */
	public void setCurrentFinancialApproval(BCcFinancialApprovalEO aCurrentFinancialApproval) {
		currentFinancialApproval = aCurrentFinancialApproval;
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
	 * Gets protocol request state.
	 *
	 * @return the protocol request state
	 */
	public BCnProtocolRequestState getProtocolRequestState() {
		return protocolRequestState;
	}

	/**
	 * Sets protocol request state.
	 *
	 * @param aProtocolRequestState the protocol request state
	 */
	public void setProtocolRequestState(BCnProtocolRequestState aProtocolRequestState) {
		protocolRequestState = aProtocolRequestState;
	}

	/**
	 * @return the protocolRequestStateChangedBy
	 */
	public BCcUserEO getProtocolRequestStateChangedBy() {
		return protocolRequestStateChangedBy;
	}

	/**
	 * @param aProtocolRequestStateChangedBy the protocolRequestStateChangedBy
	 */
	public void setProtocolRequestStateChangedBy(BCcUserEO aProtocolRequestStateChangedBy) {
		protocolRequestStateChangedBy = aProtocolRequestStateChangedBy;
	}

	/**
	 * @return the protocolRequestStateChangedAt
	 */
	public Date getProtocolRequestStateChangedAt() {
		return protocolRequestStateChangedAt;
	}

	/**
	 * @param aProtocolRequestStateChangedAt the protocolRequestStateChangedAt
	 */
	public void setProtocolRequestStateChangedAt(Date aProtocolRequestStateChangedAt) {
		protocolRequestStateChangedAt = aProtocolRequestStateChangedAt;
	}

	/**
	 * Gets responsible user.
	 *
	 * @return the responsible user
	 */
	public BCcUserEO getResponsibleUser() {
		return responsibleUser;
	}

	/**
	 * Sets responsible user.
	 *
	 * @param aResponsibleUser the responsible user
	 */
	public void setResponsibleUser(BCcUserEO aResponsibleUser) {
		responsibleUser = aResponsibleUser;
	}

	/**
	 * @return responsible user group
	 */
	public BCnProtocolRequestResponsibleUserGroup getResponsibleUserGroup() {
		return responsibleUserGroup;
	}

	/**
	 * @param aResponsibleUserGroup responsible user group
	 */
	public void setResponsibleUserGroup(BCnProtocolRequestResponsibleUserGroup aResponsibleUserGroup) {
		responsibleUserGroup = aResponsibleUserGroup;
	}

	/**
	 * Gets original valid since.
	 *
	 * @return the original valid since
	 */
	public Date getOriginalValidSince() {
		return originalValidSince;
	}

	/**
	 * Sets original valid since.
	 *
	 * @param aOriginalValidSince the original valid since
	 */
	public void setOriginalValidSince(Date aOriginalValidSince) {
		originalValidSince = aOriginalValidSince;
	}

	/**
	 * Gets comment.
	 *
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * Sets comment.
	 *
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	/**
	 * Is protocol data supported boolean.
	 *
	 * @return the boolean
	 */
	public boolean isProtocolDataSupported() {
		return isProtocolDataSupported;
	}

	/**
	 * Sets protocol data supported.
	 *
	 * @param aProtocolDataSupported the protocol data supported
	 */
	public void setProtocolDataSupported(boolean aProtocolDataSupported) {
		isProtocolDataSupported = aProtocolDataSupported;
	}

	/**
	 * Gets current protocol valid since.
	 *
	 * @return the current protocol valid since
	 */
	public Date getCurrentProtocolValidSince() {
		return currentProtocolValidSince;
	}

	/**
	 * Sets current protocol valid since.
	 *
	 * @param aCurrentProtocolValidSince the current protocol valid since
	 */
	public void setCurrentProtocolValidSince(Date aCurrentProtocolValidSince) {
		currentProtocolValidSince = aCurrentProtocolValidSince;
	}

	/**
	 * Gets current protocol valid until.
	 *
	 * @return the current protocol valid until
	 */
	public Date getCurrentProtocolValidUntil() {
		return currentProtocolValidUntil;
	}

	/**
	 * Sets current protocol valid until.
	 *
	 * @param aCurrentProtocolValidUntil the current protocol valid until
	 */
	public void setCurrentProtocolValidUntil(Date aCurrentProtocolValidUntil) {
		currentProtocolValidUntil = aCurrentProtocolValidUntil;
	}

	/**
	 * @return current protocol financing type
	 */
	public BCnProtocolFinancingType getCurrentProtocolFinancingType() {
		return currentProtocolFinancingType;
	}

	/**
	 * @param aCurrentProtocolFinancingType current protocol financing type
	 */
	public void setCurrentProtocolFinancingType(BCnProtocolFinancingType aCurrentProtocolFinancingType) {
		currentProtocolFinancingType = aCurrentProtocolFinancingType;
	}

	/**
	 * Gets current protocol comment.
	 *
	 * @return the current protocol comment
	 */
	public String getCurrentProtocolComment() {
		return currentProtocolComment;
	}

	/**
	 * Sets current protocol comment.
	 *
	 * @param aCurrentProtocolComment the current protocol comment
	 */
	public void setCurrentProtocolComment(String aCurrentProtocolComment) {
		currentProtocolComment = aCurrentProtocolComment;
	}

	/**
	 * /**
	 * Gets protocol valid since.
	 *
	 * @return the protocol valid since
	 */
	public Date getProtocolValidSince() {
		return protocolValidSince;
	}

	/**
	 * Sets protocol valid since.
	 *
	 * @param aProtocolValidSince the protocol valid since
	 */
	public void setProtocolValidSince(Date aProtocolValidSince) {
		protocolValidSince = aProtocolValidSince;
	}

	/**
	 * Gets protocol valid until.
	 *
	 * @return the protocol valid until
	 */
	public Date getProtocolValidUntil() {
		return protocolValidUntil;
	}

	/**
	 * Sets protocol valid until.
	 *
	 * @param aProtocolValidUntil the protocol valid until
	 */
	public void setProtocolValidUntil(Date aProtocolValidUntil) {
		protocolValidUntil = aProtocolValidUntil;
	}

	/**
	 * @return effective protocol valid since
	 */
	public Date getEffectiveProtocolValidSince() {
		if (this.isProtocolDataSupported) {
			return this.getProtocolValidSince();
		}
		return protocol.getValidSince();
	}

	/**
	 * @return effective protocol valid until
	 */
	public Date getEffectiveProtocolValidUntil() {
		if (this.isProtocolDataSupported) {
			return this.getProtocolValidUntil();
		}
		return protocol.getValidUntil();
	}

	/**
	 * @return protocol financing type
	 */
	public BCnProtocolFinancingType getProtocolFinancingType() {
		return protocolFinancingType;
	}

	/**
	 * @param aProtocolFinancingType protocol financing type
	 */
	public void setProtocolFinancingType(BCnProtocolFinancingType aProtocolFinancingType) {
		protocolFinancingType = aProtocolFinancingType;
	}

	/**
	 * Gets protocol comment.
	 *
	 * @return the protocol comment
	 */
	public String getProtocolComment() {
		return protocolComment;
	}

	/**
	 * Sets protocol comment.
	 *
	 * @param aProtocolComment the protocol comment
	 */
	public void setProtocolComment(String aProtocolComment) {
		protocolComment = aProtocolComment;
	}

	/**
	 * Is protocol data changed boolean.
	 *
	 * @return the boolean
	 */
	public boolean isProtocolDataChanged() {
		return isProtocolDataChanged;
	}

	/**
	 * Sets protocol data changed.
	 *
	 * @param aProtocolDataChanged the protocol data changed
	 */
	public void setProtocolDataChanged(boolean aProtocolDataChanged) {
		isProtocolDataChanged = aProtocolDataChanged;
	}

	/**
	 * Is protocol car model data changed boolean.
	 *
	 * @return the boolean
	 */
	public boolean isProtocolCarModelDataChanged() {
		return isProtocolCarModelDataChanged;
	}

	/**
	 * Sets protocol car model data changed.
	 *
	 * @param aProtocolCarModelDataChanged the protocol car model data changed
	 */
	public void setProtocolCarModelDataChanged(boolean aProtocolCarModelDataChanged) {
		isProtocolCarModelDataChanged = aProtocolCarModelDataChanged;
	}

	/**
	 * @return car model set inconsistent
	 */
	public Boolean getCarModelSetInconsistent() {
		return isCarModelSetInconsistent;
	}

	/**
	 * @param aCarModelSetInconsistent car model set inconsistent
	 */
	public void setCarModelSetInconsistent(Boolean aCarModelSetInconsistent) {
		isCarModelSetInconsistent = aCarModelSetInconsistent;
	}

	/**
	 * Gets protocol request car pool profile.
	 *
	 * @return the protocol request car pool profile
	 */
	public BCcProtocolRequestCarPoolProfileEO getProtocolRequestCarPoolProfile() {
		return protocolRequestCarPoolProfile;
	}

	/**
	 * Sets protocol request car pool profile.
	 *
	 * @param aProtocolRequestCarPoolProfile the protocol request car pool profile
	 */
	public void setProtocolRequestCarPoolProfile(BCcProtocolRequestCarPoolProfileEO aProtocolRequestCarPoolProfile) {
		protocolRequestCarPoolProfile = aProtocolRequestCarPoolProfile;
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

	/**
	 * @return the lastProtocolRequestStateHistory
	 */
	public BCcProtocolRequestStateHistoryEO getLastProtocolRequestStateHistory() {
		return lastProtocolRequestStateHistory;
	}

	/**
	 * @param aLastProtocolRequestStateHistory the lastProtocolRequestStateHistory
	 */
	public void setLastProtocolRequestStateHistory(BCcProtocolRequestStateHistoryEO aLastProtocolRequestStateHistory) {
		lastProtocolRequestStateHistory = aLastProtocolRequestStateHistory;
	}

	/**
	 * Gets protocol request promo code collection.
	 *
	 * @return the protocol request promo code collection
	 */
	public Collection<BCcProtocolRequestPromoCodeEO> getProtocolRequestPromoCodeCollection() {
		return protocolRequestPromoCodeCollection;
	}

	/**
	 * Gets protocol request benefit collection.
	 *
	 * @return the protocol request benefit collection
	 */
	public Collection<BCcProtocolRequestBenefitEO> getProtocolRequestBenefitCollection() {
		return protocolRequestBenefitCollection;
	}

	/**
	 * Gets protocol request car model collection.
	 *
	 * @return the protocol request car model collection
	 */
	public Collection<BCcProtocolRequestCarModelEO> getProtocolRequestCarModelCollection() {
		return protocolRequestCarModelCollection;
	}

	/**
	 * Gets protocol request dealer person collection.
	 *
	 * @return the protocol request dealer person collection
	 */
	public Collection<BCcProtocolRequestDealerPersonEO> getProtocolRequestDealerPersonCollection() {
		return protocolRequestDealerPersonCollection;
	}

	/**
	 * Gets protocol request contact person collection.
	 *
	 * @return the protocol request contact person collection
	 */
	public Collection<BCcProtocolRequestContactPersonEO> getProtocolRequestContactPersonCollection() {
		return protocolRequestContactPersonCollection;
	}

	/**
	 * Gets profitability study collection.
	 *
	 * @return the profitability study collection
	 */
	public Collection<BCcProfitabilityStudyEO> getProfitabilityStudyCollection() {
		return profitabilityStudyCollection;
	}

	/**
	 * @return external protocol request collection
	 */
	public Collection<BCcExternalProtocolRequestEO> getExternalProtocolRequestCollection() {
		return externalProtocolRequestCollection;
	}

	/**
	 * @return the protocolRequestStateHistoryCollection
	 */
	public Collection<BCcProtocolRequestStateHistoryEO> getProtocolRequestStateHistoryCollection() {
		return protocolRequestStateHistoryCollection;
	}
}
