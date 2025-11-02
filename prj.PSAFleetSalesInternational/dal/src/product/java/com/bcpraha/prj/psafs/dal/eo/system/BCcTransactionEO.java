package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTransactionEO}
 * </p>
 * <p>
 * Description: Transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:36 AM
 */
@Entity
@Table(name = BCcgMetadata.DSY_TRANSACTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_TRANSACTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_TRANSACTION_ENTITY.SEQUENCE_NAME)
})
public class BCcTransactionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_TRANSACTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_ID_NULLABLE, unique = true)
	private BCcDataId transactionId;

	@Nullable(BCcgMetadata.DSY_TRANSACTION_ENTITY.USER_SESSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_TRANSACTION_ENTITY.USER_SESSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_TRANSACTION_ENTITY.USER_SESSION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_TRANSACTION_ENTITY.USER_SESSION_ID_NULLABLE)
	private BCcUserSessionEO userSession;

	@Nullable(BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_CODE_NULLABLE, length = BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_CODE_LENGTH)
	private String transactionCode;

	@Nullable(BCcgMetadata.DSY_TRANSACTION_ENTITY.PARENT_TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_TRANSACTION_ENTITY.PARENT_TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_TRANSACTION_ENTITY.PARENT_TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_TRANSACTION_ENTITY.PARENT_TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO parentTransaction;

	/**
	 * Constructs {@link BCcTransactionEO}
	 */
	public BCcTransactionEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getTransactionId();
	}

	/**
	 * @return the transactionId
	 */
	public BCcDataId getTransactionId() {
		return transactionId;
	}

	/**
	 * @return the userSession
	 */
	public BCcUserSessionEO getUserSession() {
		return userSession;
	}

	/**
	 * @param aUserSession the userSession to set
	 */
	public void setUserSession(BCcUserSessionEO aUserSession) {
		userSession = aUserSession;
	}

	/**
	 * @return the transactionCode
	 */
	public String getTransactionCode() {
		return transactionCode;
	}

	/**
	 * @param aTransactionCode the transactionCode to set
	 */
	public void setTransactionCode(String aTransactionCode) {
		transactionCode = aTransactionCode;
	}

	/**
	 * @return the parentTransaction
	 */
	public BCcTransactionEO getParentTransaction() {
		return parentTransaction;
	}

	/**
	 * @param aParentTransaction the parentTransaction
	 */
	public void setParentTransaction(BCcTransactionEO aParentTransaction) {
		parentTransaction = aParentTransaction;
	}

}
