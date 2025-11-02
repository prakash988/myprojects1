package com.bcpraha.prj.psafs.dal.eo.car;

import java.math.BigDecimal;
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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationPaymentTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationPaymentEO}
 * </p>
 * <p>
 * Description: Car bonus application payment EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 27.2.2014 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcCarBonusApplicationPaymentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.CAR_BONUS_APPLICATION_PAYMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.CAR_BONUS_APPLICATION_PAYMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.CAR_BONUS_APPLICATION_PAYMENT_ID_NULLABLE, unique = true)
	private BCcDataId carBonusApplicationPaymentId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.CAR_BONUS_APPLICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	private BCcCarBonusApplicationEO carBonusApplication;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.EXTERNAL_PAYMENT_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.EXTERNAL_PAYMENT_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.EXTERNAL_PAYMENT_IDENT_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.EXTERNAL_PAYMENT_IDENT_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.EXTERNAL_PAYMENT_IDENT_LENGTH)
	private String externalPaymentIdent;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_NUMBER_LENGTH)
	private String paymentNumber;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_TYPE_NULLABLE)
	@Type(type = BCcCarBonusApplicationPaymentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_TYPE_NULLABLE)
	private BCnCarBonusApplicationPaymentType paymentType;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_DATE_NULLABLE)
	private Date paymentDate;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.AMOUNT_NULLABLE)
	private BigDecimal amount;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.DEALER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.DEALER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.DEALER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.DEALER_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.DEALER_NUMBER_LENGTH)
	private String dealerNumber;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.INVOICE_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.INVOICE_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.INVOICE_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.INVOICE_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.INVOICE_NUMBER_LENGTH)
	private String invoiceNumber;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.INVOICE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.INVOICE_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.INVOICE_DATE_NULLABLE)
	private Date invoiceDate;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.CAR_PRICE_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.CAR_PRICE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.CAR_PRICE_NULLABLE)
	private BigDecimal carPrice;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ACTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ACTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ACTION_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ACTION_CODE_LENGTH)
	private String actionCode;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ACTION_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ACTION_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ACTION_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ACTION_DESCRIPTION_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.ACTION_DESCRIPTION_LENGTH)
	private String actionDescription;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.EXTERNAL_PAYMENT_CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.EXTERNAL_PAYMENT_CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.EXTERNAL_PAYMENT_CREATED_AT_NULLABLE)
	private Date externalPaymentCreatedAt;

	/**
	 * Constructs {@link BCcCarBonusApplicationPaymentEO}
	 */
	public BCcCarBonusApplicationPaymentEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarBonusApplicationPaymentId();
	}

	/**
	 * @return the carBonusApplicationPaymentId
	 */
	public BCcDataId getCarBonusApplicationPaymentId() {
		return carBonusApplicationPaymentId;
	}

	/**
	 * @return the carBonusApplication
	 */
	public BCcCarBonusApplicationEO getCarBonusApplication() {
		return carBonusApplication;
	}

	/**
	 * @param aCarBonusApplication the carBonusApplication to set
	 */
	public void setCarBonusApplication(BCcCarBonusApplicationEO aCarBonusApplication) {
		carBonusApplication = aCarBonusApplication;
	}

	/**
	 * @return the externalPaymentIdent
	 */
	public String getExternalPaymentIdent() {
		return externalPaymentIdent;
	}

	/**
	 * @param aExternalPaymentIdent the externalPaymentIdent to set
	 */
	public void setExternalPaymentIdent(String aExternalPaymentIdent) {
		externalPaymentIdent = aExternalPaymentIdent;
	}

	/**
	 * @return the paymentNumber
	 */
	public String getPaymentNumber() {
		return paymentNumber;
	}

	/**
	 * @param aPaymentNumber the paymentNumber to set
	 */
	public void setPaymentNumber(String aPaymentNumber) {
		paymentNumber = aPaymentNumber;
	}

	/**
	 * @return the paymentType
	 */
	public BCnCarBonusApplicationPaymentType getPaymentType() {
		return paymentType;
	}

	/**
	 * @param aPaymentType the paymentType
	 */
	public void setPaymentType(BCnCarBonusApplicationPaymentType aPaymentType) {
		paymentType = aPaymentType;
	}

	/**
	 * @return the paymentDate
	 */
	public Date getPaymentDate() {
		return paymentDate;
	}

	/**
	 * @param aPaymentDate the paymentDate to set
	 */
	public void setPaymentDate(Date aPaymentDate) {
		paymentDate = aPaymentDate;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param aAmount the amount to set
	 */
	public void setAmount(BigDecimal aAmount) {
		amount = aAmount;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @param aDealerNumber the dealerNumber to set
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * @return the invoiceNumber
	 */
	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	/**
	 * @param aInvoiceNumber the invoiceNumber to set
	 */
	public void setInvoiceNumber(String aInvoiceNumber) {
		invoiceNumber = aInvoiceNumber;
	}

	/**
	 * @return the invoiceDate
	 */
	public Date getInvoiceDate() {
		return invoiceDate;
	}

	/**
	 * @param aInvoiceDate the invoiceDate to set
	 */
	public void setInvoiceDate(Date aInvoiceDate) {
		invoiceDate = aInvoiceDate;
	}

	/**
	 * @return the carPrice
	 */
	public BigDecimal getCarPrice() {
		return carPrice;
	}

	/**
	 * @param aCarPrice the carPrice to set
	 */
	public void setCarPrice(BigDecimal aCarPrice) {
		carPrice = aCarPrice;
	}

	/**
	 * @return the actionCode
	 */
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * @param aActionCode the actionCode to set
	 */
	public void setActionCode(String aActionCode) {
		actionCode = aActionCode;
	}

	/**
	 * @return the actionDescription
	 */
	public String getActionDescription() {
		return actionDescription;
	}

	/**
	 * @param aActionDescription the actionDescription to set
	 */
	public void setActionDescription(String aActionDescription) {
		actionDescription = aActionDescription;
	}

	/**
	 * @return the externalPaymentCreatedAt
	 */
	public Date getExternalPaymentCreatedAt() {
		return externalPaymentCreatedAt;
	}

	/**
	 * @param aExternalPaymentCreatedAt the externalPaymentCreatedAt to set
	 */
	public void setExternalPaymentCreatedAt(Date aExternalPaymentCreatedAt) {
		externalPaymentCreatedAt = aExternalPaymentCreatedAt;
	}

}
