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
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolDealerAccessTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationExecutionStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationDataConsistencyStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCreationDescriptorEO}
 * </p>
 * <p>
 * Description: Protocol operation descriptor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.06.2023 10:32
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolCreationDescriptorEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE, unique = true)
	private BCcDataId protocolCreationDescriptorId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	private BCcProtocolMassOperationEO protocolMassOperation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.ADDED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.ADDED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.ADDED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.ADDED_BY_NULLABLE)
	private BCcUserEO addedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.ADDED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.ADDED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.ADDED_AT_NULLABLE)
	private Date addedAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.EXECUTION_STATE_NULLABLE)
	@Type(type = BCcProtocolOperationExecutionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.EXECUTION_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.EXECUTION_STATE_NULLABLE)
	private BCnProtocolOperationExecutionState executionState;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.EXECUTION_RESULT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.EXECUTION_RESULT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.EXECUTION_RESULT_NULLABLE)
	private String executionResult;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.OPERATION_TYPE_NULLABLE)
	@Type(type = BCcProtocolOperationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.OPERATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.OPERATION_TYPE_NULLABLE)
	private BCnProtocolOperationType operationType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.DATA_CONSISTENCY_STATE_NULLABLE)
	@Type(type = BCcProtocolOperationDataConsistencyStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.DATA_CONSISTENCY_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.DATA_CONSISTENCY_STATE_NULLABLE)
	private BCnProtocolOperationDataConsistencyState dataConsistencyState;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	private String customerNationalIdent;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_NAME_LENGTH)
	private String customerName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_STATE_NULLABLE)
	@Type(type = BCcProtocolStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_STATE_NULLABLE)
	private BCnProtocolState protocolState;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.KAM_DISTRICT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	private BCcKamDistrictEO kamDistrict;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO salesArea;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.OWNER_AREA_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.OWNER_AREA_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.OWNER_AREA_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.OWNER_AREA_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.OWNER_AREA_NAME_LENGTH)
	private String ownerAreaName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	private BCcProtocolTypeEO protocolType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_DEALER_ACCESS_TYPE_NULLABLE)
	@Type(type = BCcProtocolDealerAccessTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_DEALER_ACCESS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_DEALER_ACCESS_TYPE_NULLABLE)
	private BCnProtocolDealerAccessType protocolDealerAccessType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.TCO_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.TCO_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.TCO_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.TCO_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.TCO_CODE_LENGTH)
	private String tcoCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CASH_CCB_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CASH_CCB_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CASH_CCB_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CASH_CCB_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CASH_CCB_CODE_LENGTH)
	private String cashCcbCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.LEASER_CCB_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.LEASER_CCB_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.LEASER_CCB_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.LEASER_CCB_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.LEASER_CCB_CODE_LENGTH)
	private String leaserCcbCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.FOLLOW_UP_PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.FOLLOW_UP_PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.FOLLOW_UP_PROTOCOL_CREATION_DESCRIPTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.FOLLOW_UP_PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	private BCcProtocolCreationDescriptorEO followUpProtocolCreationDescriptor;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_CHANGE_DATE_NULLABLE)
	private Date customerChangeDate;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_DEFINITION_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_DEFINITION_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_DEFINITION_CHANGE_DATE_NULLABLE)
	private Date protocolMassOperationDefinitionChangeDate;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_EO.PROTOCOL_CREATION_DESCRIPTOR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolCreationDescriptorPromoCodeEO> protocolCreationDescriptorPromoCodeCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_CREATION_DESCRIPTOR_DEALER_EO.PROTOCOL_CREATION_DESCRIPTOR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolCreationDescriptorDealerEO> protocolCreationDescriptorDealerCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_CREATION_DESCRIPTOR_DEALER_EO.PROTOCOL_CREATION_DESCRIPTOR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolCreationDescriptorLeaserEO> protocolCreationDescriptorLeaserCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_EO.PROTOCOL_CREATION_DESCRIPTOR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolOperationDescriptorMessageEO> protocolOperationDescriptorMessageCollection = new ArrayList<>();

	/**
	 * {@link BCcProtocolCreationDescriptorEO}
	 */
	public BCcProtocolCreationDescriptorEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCreationDescriptorId();
	}

	/**
	 * Gets protocol operation descriptor id.
	 *
	 * @return the protocol operation descriptor id
	 */
	public BCcDataId getProtocolCreationDescriptorId() {
		return protocolCreationDescriptorId;
	}

	/**
	 * Gets protocol mass operation.
	 *
	 * @return the protocol mass operation
	 */
	public BCcProtocolMassOperationEO getProtocolMassOperation() {
		return protocolMassOperation;
	}

	/**
	 * Sets protocol mass operation.
	 *
	 * @param aProtocolMassOperation the protocol mass operation
	 */
	public void setProtocolMassOperation(BCcProtocolMassOperationEO aProtocolMassOperation) {
		protocolMassOperation = aProtocolMassOperation;
	}

	/**
	 * @return the addedBy
	 */
	public BCcUserEO getAddedBy() {
		return addedBy;
	}

	/**
	 * @param aAddedBy the addedBy
	 */
	public void setAddedBy(BCcUserEO aAddedBy) {
		addedBy = aAddedBy;
	}

	/**
	 * @return the addedAt
	 */
	public Date getAddedAt() {
		return addedAt;
	}

	/**
	 * @param aAddedAt the addedAt
	 */
	public void setAddedAt(Date aAddedAt) {
		addedAt = aAddedAt;
	}

	/**
	 * @return the executionState
	 */
	public BCnProtocolOperationExecutionState getExecutionState() {
		return executionState;
	}

	/**
	 * @param aExecutionState the executionState
	 */
	public void setExecutionState(BCnProtocolOperationExecutionState aExecutionState) {
		executionState = aExecutionState;
	}

	/**
	 * @return the executionResult
	 */
	public String getExecutionResult() {
		return executionResult;
	}

	/**
	 * @param aExecutionResult the executionResult
	 */
	public void setExecutionResult(String aExecutionResult) {
		executionResult = aExecutionResult;
	}

	/**
	 * Gets operation type.
	 *
	 * @return the operation type
	 */
	public BCnProtocolOperationType getOperationType() {
		return operationType;
	}

	/**
	 * Sets operation type.
	 *
	 * @param aOperationType the operation type
	 */
	public void setOperationType(BCnProtocolOperationType aOperationType) {
		operationType = aOperationType;
	}

	/**
	 * Gets data consistency state.
	 *
	 * @return the data consistency state
	 */
	public BCnProtocolOperationDataConsistencyState getDataConsistencyState() {
		return dataConsistencyState;
	}

	/**
	 * Sets data consistency state.
	 *
	 * @param aDataConsistencyState the data consistency state
	 */
	public void setDataConsistencyState(BCnProtocolOperationDataConsistencyState aDataConsistencyState) {
		dataConsistencyState = aDataConsistencyState;
	}

	/**
	 * Gets customer.
	 *
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * Sets customer.
	 *
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * Sets customer national ident.
	 *
	 * @param aCustomerNationalIdent the customer national ident
	 */
	public void setCustomerNationalIdent(String aCustomerNationalIdent) {
		customerNationalIdent = aCustomerNationalIdent;
	}

	/**
	 * Gets customer name.
	 *
	 * @return the customer name
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * Sets customer name.
	 *
	 * @param aCustomerName the customer name
	 */
	public void setCustomerName(String aCustomerName) {
		customerName = aCustomerName;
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
	 * Gets kam district.
	 *
	 * @return the kam district
	 */
	public BCcKamDistrictEO getKamDistrict() {
		return kamDistrict;
	}

	/**
	 * Sets kam district.
	 *
	 * @param aKamDistrict the kam district
	 */
	public void setKamDistrict(BCcKamDistrictEO aKamDistrict) {
		kamDistrict = aKamDistrict;
	}

	/**
	 * Gets sales area.
	 *
	 * @return the sales area
	 */
	public BCcSalesAreaEO getSalesArea() {
		return salesArea;
	}

	/**
	 * Sets sales area.
	 *
	 * @param aSalesArea the sales area
	 */
	public void setSalesArea(BCcSalesAreaEO aSalesArea) {
		salesArea = aSalesArea;
	}

	/**
	 * Gets owner area name.
	 *
	 * @return the owner area name
	 */
	public String getOwnerAreaName() {
		return ownerAreaName;
	}

	/**
	 * Sets owner area name.
	 *
	 * @param aOwnerAreaName the owner area name
	 */
	public void setOwnerAreaName(String aOwnerAreaName) {
		ownerAreaName = aOwnerAreaName;
	}

	/**
	 * @return the protocolType
	 */
	public BCcProtocolTypeEO getProtocolType() {
		return protocolType;
	}

	/**
	 * @param aProtocolType the protocolType
	 */
	public void setProtocolType(BCcProtocolTypeEO aProtocolType) {
		protocolType = aProtocolType;
	}

	/**
	 * Gets protocol dealer access type.
	 *
	 * @return the protocol dealer access type
	 */
	public BCnProtocolDealerAccessType getProtocolDealerAccessType() {
		return protocolDealerAccessType;
	}

	/**
	 * Sets protocol dealer access type.
	 *
	 * @param aProtocolDealerAccessType the protocol dealer access type
	 */
	public void setProtocolDealerAccessType(BCnProtocolDealerAccessType aProtocolDealerAccessType) {
		protocolDealerAccessType = aProtocolDealerAccessType;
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
	 * @return the followUpProtocolCreationDescriptor
	 */
	public BCcProtocolCreationDescriptorEO getFollowUpProtocolCreationDescriptor() {
		return followUpProtocolCreationDescriptor;
	}

	/**
	 * @param aFollowUpProtocolCreationDescriptor the followUpProtocolCreationDescriptor
	 */
	public void setFollowUpProtocolCreationDescriptor(BCcProtocolCreationDescriptorEO aFollowUpProtocolCreationDescriptor) {
		followUpProtocolCreationDescriptor = aFollowUpProtocolCreationDescriptor;
	}

	/**
	 * @return the customerChangeDate
	 */
	public Date getCustomerChangeDate() {
		return customerChangeDate;
	}

	/**
	 * @param aCustomerChangeDate the customerChangeDate
	 */
	public void setCustomerChangeDate(Date aCustomerChangeDate) {
		customerChangeDate = aCustomerChangeDate;
	}

	/**
	 * @return the protocolMassOperationDefinitionChangeDate
	 */
	public Date getProtocolMassOperationDefinitionChangeDate() {
		return protocolMassOperationDefinitionChangeDate;
	}

	/**
	 * @param aProtocolMassOperationDefinitionChangeDate the protocolMassOperationDefinitionChangeDate
	 */
	public void setProtocolMassOperationDefinitionChangeDate(Date aProtocolMassOperationDefinitionChangeDate) {
		protocolMassOperationDefinitionChangeDate = aProtocolMassOperationDefinitionChangeDate;
	}

	/**
	 * Gets protocol operation descriptor promo code collection.
	 *
	 * @return the protocol operation descriptor promo code collection
	 */
	public Collection<BCcProtocolCreationDescriptorPromoCodeEO> getProtocolCreationDescriptorPromoCodeCollection() {
		return protocolCreationDescriptorPromoCodeCollection;
	}

	/**
	 * Gets protocol creation descriptor dealer collection.
	 *
	 * @return the protocol creation descriptor dealer collection
	 */
	public Collection<BCcProtocolCreationDescriptorDealerEO> getProtocolCreationDescriptorDealerCollection() {
		return protocolCreationDescriptorDealerCollection;
	}

	/**
	 * Gets protocol operation descriptor leaser collection.
	 *
	 * @return the protocol operation descriptor leaser collection
	 */
	public Collection<BCcProtocolCreationDescriptorLeaserEO> getProtocolCreationDescriptorLeaserCollection() {
		return protocolCreationDescriptorLeaserCollection;
	}

	/**
	 * Gets protocol operation descriptor message collection.
	 *
	 * @return the protocol operation descriptor message collection
	 */
	public Collection<BCcProtocolOperationDescriptorMessageEO> getProtocolOperationDescriptorMessageCollection() {
		return protocolOperationDescriptorMessageCollection;
	}
}
