package com.bcpraha.prj.psafs.dal.eo.bonus;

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
 * Title: {@link BCcBonusPaymentTransactionEO}
 * </p>
 * <p>
 * Description: bonus payment transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/4/2022 9:36 AM
 */

@Entity
@Table(name = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusPaymentTransactionEO extends BCcCommonPersistentEO implements BCiTransactionalDataEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.BONUS_PAYMENT_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.BONUS_PAYMENT_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.BONUS_PAYMENT_TRN_ID_NULLABLE, unique = true)
	private BCcDataId bonusPaymentTransactionId;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.BONUS_PAYMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.BONUS_PAYMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.BONUS_PAYMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.BONUS_PAYMENT_ID_NULLABLE)
	private BCcBonusPaymentEO bonusPayment;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.IS_SELECTED_NULLABLE)
	private boolean isSelected;

	@Nullable(BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PAYMENT_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * Constructs {@link BCcBonusPaymentTransactionEO}
	 */
	public BCcBonusPaymentTransactionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBonusPaymentTransactionId();
	}

	/**
	 * @return bonus payment transaction id
	 */
	public BCcDataId getBonusPaymentTransactionId() {
		return bonusPaymentTransactionId;
	}

	/**
	 * @return bonus payment
	 */
	public BCcBonusPaymentEO getBonusPayment() {
		return bonusPayment;
	}

	/**
	 * @param aBonusPayment bonus payment
	 */
	public void setBonusPayment(BCcBonusPaymentEO aBonusPayment) {
		bonusPayment = aBonusPayment;
	}

	/**
	 * @return bonus payment id
	 */
	public BCcDataId getBonusPaymentId() {
		if (bonusPayment != null) {
			return bonusPayment.getBonusPaymentId();
		}
		else {
			return null;
		}
	}

	/**
	 * @return bonus transaction
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * @param aTransaction transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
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
	 * @return is selected
	 */
	public boolean isSelected() {
		return isSelected;
	}

	/**
	 * @param aSelected is selected
	 */
	public void setSelected(boolean aSelected) {
		isSelected = aSelected;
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
