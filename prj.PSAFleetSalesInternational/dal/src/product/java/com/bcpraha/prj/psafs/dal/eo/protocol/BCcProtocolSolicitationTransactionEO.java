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
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationTransactionEO}
 * </p>
 * <p>
 * Description: Protocol solicitation transaction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 12:06
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolSolicitationTransactionEO extends BCcCommonPersistentEO implements BCiTransactionalDataEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_SOLICITATION_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_SOLICITATION_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_SOLICITATION_TRN_ID_NULLABLE, unique = true)
	private BCcDataId protocolSolicitationTransactionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	private BCcProtocolSolicitationEO protocolSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	private BCcProtocolTypeEO protocolType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.ORIGINAL_PROTOCOL_SOLICITATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.ORIGINAL_PROTOCOL_SOLICITATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.ORIGINAL_PROTOCOL_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.ORIGINAL_PROTOCOL_SOLICITATION_ID_NULLABLE)
	private BCcProtocolSolicitationEO originalProtocolSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.IS_CAR_POOL_COMMITTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.IS_CAR_POOL_COMMITTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.IS_CAR_POOL_COMMITTED_NULLABLE)
	private boolean isCarPoolCommitted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.IS_CAR_MODEL_DATA_COMMITTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.IS_CAR_MODEL_DATA_COMMITTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.IS_CAR_MODEL_DATA_COMMITTED_NULLABLE)
	private boolean isCarModelDataCommitted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * {@link BCcProtocolSolicitationTransactionEO}
	 */
	public BCcProtocolSolicitationTransactionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolSolicitationTransactionId();
	}

	/**
	 * Gets protocol solicitation transaction id.
	 *
	 * @return the protocol solicitation transaction id
	 */
	public BCcDataId getProtocolSolicitationTransactionId() {
		return protocolSolicitationTransactionId;
	}

	/**
	 * Gets protocol solicitation.
	 *
	 * @return the protocol solicitation
	 */
	public BCcProtocolSolicitationEO getProtocolSolicitation() {
		return protocolSolicitation;
	}

	/**
	 * Sets protocol solicitation.
	 *
	 * @param aProtocolSolicitation the protocol solicitation
	 */
	public void setProtocolSolicitation(BCcProtocolSolicitationEO aProtocolSolicitation) {
		protocolSolicitation = aProtocolSolicitation;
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
	 * Gets transaction.
	 *
	 * @return the transaction
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * Sets transaction.
	 *
	 * @param aTransaction the transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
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
	 * @return the originalProtocolSolicitation
	 */
	public BCcProtocolSolicitationEO getOriginalProtocolSolicitation() {
		return originalProtocolSolicitation;
	}

	/**
	 * @param aOriginalProtocolSolicitation the originalProtocolSolicitation
	 */
	public void setOriginalProtocolSolicitation(BCcProtocolSolicitationEO aOriginalProtocolSolicitation) {
		originalProtocolSolicitation = aOriginalProtocolSolicitation;
	}

	/**
	 * @return the carPoolCommitted
	 */
	public boolean isCarPoolCommitted() {
		return isCarPoolCommitted;
	}

	/**
	 * @param aCarPoolCommitted the carPoolCommitted
	 */
	public void setCarPoolCommitted(boolean aCarPoolCommitted) {
		isCarPoolCommitted = aCarPoolCommitted;
	}

	/**
	 * @return the carModelDataCommitted
	 */
	public boolean isCarModelDataCommitted() {
		return isCarModelDataCommitted;
	}

	/**
	 * @param aCarModelDataCommitted the carModelDataCommitted
	 */
	public void setCarModelDataCommitted(boolean aCarModelDataCommitted) {
		isCarModelDataCommitted = aCarModelDataCommitted;
	}

	@Override
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	@Override
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}
}
