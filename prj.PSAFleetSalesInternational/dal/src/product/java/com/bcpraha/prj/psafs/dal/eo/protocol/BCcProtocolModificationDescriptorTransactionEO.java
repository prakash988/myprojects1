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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolModificationDescriptorTransactionEO}
 * </p>
 * <p>
 * Description: Protocol modification descriptor transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.04.2024 15:15
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolModificationDescriptorTransactionEO extends BCcCommonPersistentEO implements BCiTransactionalDataEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ID_NULLABLE, unique = true)
	private BCcDataId protocolModificationDescriptorTransactionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE)
	private BCcProtocolModificationDescriptorEO protocolModificationDescriptor;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	private BCcProtocolMassOperationEO protocolMassOperation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.IS_SELECTED_NULLABLE)
	private boolean isSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;


	/**
	 * {@link BCcProtocolModificationDescriptorTransactionEO}
	 */
	public BCcProtocolModificationDescriptorTransactionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolModificationDescriptorTransactionId();
	}

	/**
	 * Gets protocol modification descriptor transaction id.
	 *
	 * @return the protocol modification descriptor transaction id
	 */
	public BCcDataId getProtocolModificationDescriptorTransactionId() {
		return protocolModificationDescriptorTransactionId;
	}

	/**
	 * @return the protocolModificationDescriptor
	 */
	public BCcProtocolModificationDescriptorEO getProtocolModificationDescriptor() {
		return protocolModificationDescriptor;
	}

	/**
	 * @param aProtocolModificationDescriptor the protocolModificationDescriptor
	 */
	public void setProtocolModificationDescriptor(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptor) {
		protocolModificationDescriptor = aProtocolModificationDescriptor;
	}

	/**
	 * @return the protocolMassOperation
	 */
	public BCcProtocolMassOperationEO getProtocolMassOperation() {
		return protocolMassOperation;
	}

	/**
	 * @param aProtocolMassOperation the protocolMassOperation
	 */
	public void setProtocolMassOperation(BCcProtocolMassOperationEO aProtocolMassOperation) {
		protocolMassOperation = aProtocolMassOperation;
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
	 * @return the transaction
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * @param aTransaction the transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
	}

	/**
	 * @return the selected
	 */
	public boolean isSelected() {
		return isSelected;
	}

	/**
	 * @param aSelected the selected
	 */
	public void setSelected(boolean aSelected) {
		isSelected = aSelected;
	}

	/**
	 * @return the originalChangeDate
	 */
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	/**
	 * @param aOriginalChangeDate the originalChangeDate
	 */
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}
}
