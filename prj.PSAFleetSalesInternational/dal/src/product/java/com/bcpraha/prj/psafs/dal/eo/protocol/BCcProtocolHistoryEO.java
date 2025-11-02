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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolDealerAccessTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolResponsibleUserGroupEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolHistoryEO}
 * </p>
 * <p>
 * Description: Protocol history EO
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
 * @date 22.9.2020 22:08:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId protocolHistoryId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.KAM_DISTRICT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	private BCcKamDistrictEO kamDistrict;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO salesArea;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_OWNER_USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_OWNER_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_OWNER_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_OWNER_USER_ID_NULLABLE)
	private BCcUserEO protocolOwnerUser;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_STATE_NULLABLE)
	@Type(type = BCcProtocolStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_STATE_NULLABLE)
	private BCnProtocolState protocolState;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.RESPONSIBLE_USER_GROUP_NULLABLE)
	@Type(type = BCcProtocolResponsibleUserGroupEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.RESPONSIBLE_USER_GROUP_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.RESPONSIBLE_USER_GROUP_NULLABLE)
	private BCnProtocolResponsibleUserGroup responsibleUserGroup;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.FINANCING_TYPE_NULLABLE)
	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.FINANCING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.FINANCING_TYPE_NULLABLE)
	private BCnProtocolFinancingType protocolFinancingType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.TCO_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.TCO_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.TCO_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.TCO_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.TCO_CODE_LENGTH)
	private String tcoCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CASH_CCB_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CASH_CCB_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CASH_CCB_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CASH_CCB_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CASH_CCB_CODE_LENGTH)
	private String cashCcbCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.LEASER_CCB_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.LEASER_CCB_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.LEASER_CCB_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.LEASER_CCB_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.LEASER_CCB_CODE_LENGTH)
	private String leaserCcbCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.IS_SENT_TO_CUSTOMER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.IS_SENT_TO_CUSTOMER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.IS_SENT_TO_CUSTOMER_NULLABLE)
	private boolean isSentToCustomer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.IS_SIGNED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.IS_SIGNED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.IS_SIGNED_NULLABLE)
	private boolean isSigned;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.INTERNAL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.INTERNAL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.INTERNAL_COMMENT_NULLABLE)
	private String internalComment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	private boolean isConfidential;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.DEALER_ACCESS_TYPE_NULLABLE)
	@Type(type = BCcProtocolDealerAccessTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.DEALER_ACCESS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.DEALER_ACCESS_TYPE_NULLABLE)
	private BCnProtocolDealerAccessType protocolDealerAccessType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_REQUEST_STATE_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_REQUEST_STATE_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_REQUEST_STATE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.PROTOCOL_REQUEST_STATE_HISTORY_ID_NULLABLE)
	private BCcProtocolRequestStateHistoryEO protocolRequestStateHistory;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE)
	private BCcFinancialApprovalStateHistoryEO financialApprovalStateHistory;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_PROMO_CODE_HISTORY_EO.PROTOCOL_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolPromoCodeHistoryEO> protocolPromoCodeHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_CAR_MODEL_HISTORY_EO.PROTOCOL_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_CAR_MODEL_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcProtocolCarModelHistoryEO> protocolCarModelHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_DEALER_ACCESS_HISTORY_EO.PROTOCOL_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_DEALER_ACCESS_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcProtocolDealerAccessHistoryEO> protocolDealerAccessHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_LEASER_HISTORY_EO.PROTOCOL_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_LEASER_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcProtocolLeaserHistoryEO> protocolLeaserHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BENEFIT_HISTORY_EO.PROTOCOL_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_BENEFIT_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcProtocolBenefitHistoryEO> protocolBenefitHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolHistoryEO}
	 */
	public BCcProtocolHistoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolHistoryId();
	}

	/**
	 * @return the protocolHistoryId
	 */
	public BCcDataId getProtocolHistoryId() {
		return protocolHistoryId;
	}

	/**
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol the protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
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
	 * @return the protocolOwnerUser
	 */
	public BCcUserEO getProtocolOwnerUser() {
		return protocolOwnerUser;
	}

	/**
	 * @param aProtocolOwnerUser the protocolOwnerUser
	 */
	public void setProtocolOwnerUser(BCcUserEO aProtocolOwnerUser) {
		protocolOwnerUser = aProtocolOwnerUser;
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
	 * @return the cashCcbCode
	 */
	public String getCashCcbCode() {
		return cashCcbCode;
	}

	/**
	 * @param aCashCcbCode the cashCcbCode
	 */
	public void setCashCcbCode(String aCashCcbCode) {
		cashCcbCode = aCashCcbCode;
	}

	/**
	 * @return the leaserCcbCode
	 */
	public String getLeaserCcbCode() {
		return leaserCcbCode;
	}

	/**
	 * @param aLeaserCcbCode the leaserCcbCode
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
	 * @return the protocolRequest
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		return protocolRequest;
	}

	/**
	 * @param aProtocolRequest the protocolRequest
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
	}

	/**
	 * @return the protocolRequestStateHistory
	 */
	public BCcProtocolRequestStateHistoryEO getProtocolRequestStateHistory() {
		return protocolRequestStateHistory;
	}

	/**
	 * @param aProtocolRequestStateHistory the protocolRequestStateHistory
	 */
	public void setProtocolRequestStateHistory(BCcProtocolRequestStateHistoryEO aProtocolRequestStateHistory) {
		protocolRequestStateHistory = aProtocolRequestStateHistory;
	}

	/**
	 * @return the financialApprovalStateHistory
	 */
	public BCcFinancialApprovalStateHistoryEO getFinancialApprovalStateHistory() {
		return financialApprovalStateHistory;
	}

	/**
	 * @param aFinancialApprovalStateHistory the financialApprovalStateHistory
	 */
	public void setFinancialApprovalStateHistory(BCcFinancialApprovalStateHistoryEO aFinancialApprovalStateHistory) {
		financialApprovalStateHistory = aFinancialApprovalStateHistory;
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
	 * @return the protocolPromoCodeHistoryCollection
	 */
	public Collection<BCcProtocolPromoCodeHistoryEO> getProtocolPromoCodeHistoryCollection() {
		return protocolPromoCodeHistoryCollection;
	}

	/**
	 * @return teh protocol car model history collection
	 */
	public Collection<BCcProtocolCarModelHistoryEO> getProtocolCarModelHistoryCollection() {
		return protocolCarModelHistoryCollection;
	}

	/**
	 * @return protocol dealer access history collection
	 */
	public Collection<BCcProtocolDealerAccessHistoryEO> getProtocolDealerAccessHistoryCollection() {
		return protocolDealerAccessHistoryCollection;
	}

	/**
	 * @return protocol leaser history collection
	 */
	public Collection<BCcProtocolLeaserHistoryEO> getProtocolLeaserHistoryCollection() {
		return protocolLeaserHistoryCollection;
	}

	/**
	 * @return the protocolBenefitHistoryCollection
	 */
	public Collection<BCcProtocolBenefitHistoryEO> getProtocolBenefitHistoryCollection() {
		return protocolBenefitHistoryCollection;
	}

}
