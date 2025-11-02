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
 * Title: {@link BCcProtocolTransactionEO}
 * </p>
 * <p>
 * Description: Protocol transaction EO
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
 * @date 3.11.2020 21:51:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolTransactionEO extends BCcCommonPersistentEO implements BCiTransactionalDataEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_TRN_ID_NULLABLE, unique = true)
	private BCcDataId protocolTransactionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.IS_NEW_PROTOCOL_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.IS_NEW_PROTOCOL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.IS_NEW_PROTOCOL_NULLABLE)
	private boolean isNewProtocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.IS_CURRENT_PROFITABILITY_STUDY_VALID_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.IS_CURRENT_PROFITABILITY_STUDY_VALID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.IS_CURRENT_PROFITABILITY_STUDY_VALID_NULLABLE)
	private boolean isCurrentProfitabilityStudyValid;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * Constructs {@link BCcProtocolTransactionEO}
	 */
	public BCcProtocolTransactionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolTransactionId();
	}

	/**
	 * @return the protocolId
	 */
	public BCcDataId getProtocolTransactionId() {
		return protocolTransactionId;
	}

	/**
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @return the identifier of the protocol
	 */
	public BCcDataId getProtocolId() {
		if (protocol != null) {
			return protocol.getProtocolId();
		}
		else {
			return null;
		}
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
	 * @return the identifier of the transaction
	 */
	public BCcDataId getTransactionId() {

		if (transaction != null) {
			return transaction.getTransactionId();
		}
		else {
			return null;
		}
	}

	/**
	 * @param aTransaction the transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
	}

	/**
	 * @return the newProtocol
	 */
	public boolean isNewProtocol() {
		return isNewProtocol;
	}

	/**
	 * @param aNewProtocol the newProtocol
	 */
	public void setNewProtocol(boolean aNewProtocol) {
		isNewProtocol = aNewProtocol;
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
	 * @return the currentProfitabilityStudyValid
	 */
	public boolean isCurrentProfitabilityStudyValid() {
		return isCurrentProfitabilityStudyValid;
	}

	/**
	 * @param aCurrentProfitabilityStudyValid the currentProfitabilityStudyValid
	 */
	public void setCurrentProfitabilityStudyValid(boolean aCurrentProfitabilityStudyValid) {
		isCurrentProfitabilityStudyValid = aCurrentProfitabilityStudyValid;
	}

	/**
	 * @return the originalChangeDate
	 */
	@Override
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	/**
	 * @param aOriginalChangeDate the originalChangeDate
	 */
	@Override
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}

}
