package com.bcpraha.prj.psafs.dal.eo.bonus;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentScheduleType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusCalculationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPaymentScheduleTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPaymentTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusRecipientTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcReferenceDateTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerCareTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.sales.BCcSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusPaymentForGridEO}
 * </p>
 * <p>
 * Description: the bonus payment for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 04.04.2022 23:52
 */
@Entity
@Table(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcBonusPaymentForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_PAYMENT_ENTITY.BONUS_PAYMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_PAYMENT_ID_FIELD_NAME, unique = true)
	private BCcDataId bonusPaymentId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId bonusId;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String bonusCode;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String bonusName;

	@Type(type = BCcBonusTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnBonusType bonusType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Type(type = BCcBonusRecipientTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_RECIPIENT_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnBonusRecipientType bonusRecipientType;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_RECIPIENT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String bonusRecipientCode;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_RECIPIENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String bonusRecipientName;

	@Type(type = BCcCustomerCareTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_RECIPIENT_CARE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerCareType bonusRecipientCareType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolId;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolCode;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolTypeName;

	@Type(type = BCcProtocolLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.PROTOCOL_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolLevel protocolLevel;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.PROMO_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String promoCode;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discount;

	@Type(type = BCcSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnSalesType salesType;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.VIN_FIELD_NAME, insertable = false, updatable = false)
	private String vin;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.ORDER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String orderNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.ORDER_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date orderDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.DELIVERY_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date deliveryDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.REGISTRATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date registrationDate;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.IS_SALES_CANCELLED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isSalesCancelled;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.SALES_CANCELLATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date salesCancellationDate;

	@Type(type = BCcReferenceDateTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.REFERENCE_DATE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnReferenceDateType referenceDateType;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date bonusValidSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date bonusValidUntil;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private String bonusLevel;

	@Type(type = BCcBonusPaymentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.PAYMENT_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnBonusPaymentType paymentType;

	@Type(type = BCcBonusCalculationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_CALCULATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnBonusCalculationType bonusCalculationType;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.EVALUATED_SALE_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer evaluatedSaleCount;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_CALCULATION_BASE_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal bonusCalculationBaseAmount;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_CALCULATION_BASE_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal bonusCalculationBasePercentage;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal bonusAmount;

	@Type(type = BCcBonusPaymentScheduleTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.BONUS_PAYMENT_SCHEDULE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnBonusPaymentScheduleType bonusPaymentScheduleType;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.IS_PAID_FIELD_NAME, insertable = false, updatable = false)
	private boolean isPaid;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.IS_EXPORTED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isExported;

	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.EXPORTED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String exportedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_PAYMENT_FOR_GRID_ENTITY.EXPORTED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date exportedAt;

	/**
	 * Constructs {@link BCcBonusPaymentForGridEO}
	 */
	public BCcBonusPaymentForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBonusPaymentId();
	}

	/**
	 * @return bonus payment id
	 */
	public BCcDataId getBonusPaymentId() {
		return bonusPaymentId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the bonusId
	 */
	public BCcDataId getBonusId() {
		return bonusId;
	}

	/**
	 * @return the bonusCode
	 */
	public String getBonusCode() {
		return bonusCode;
	}

	/**
	 * @return the bonusName
	 */
	public String getBonusName() {
		return bonusName;
	}

	/**
	 * @return the bonusType
	 */
	public BCnBonusType getBonusType() {
		return bonusType;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the bonusRecipientType
	 */
	public BCnBonusRecipientType getBonusRecipientType() {
		return bonusRecipientType;
	}

	/**
	 * @return the bonusRecipientCode
	 */
	public String getBonusRecipientCode() {
		return bonusRecipientCode;
	}

	/**
	 * @return the bonusRecipientName
	 */
	public String getBonusRecipientName() {
		return bonusRecipientName;
	}

	/**
	 * @return the bonusRecipientCareType
	 */
	public BCnCustomerCareType getBonusRecipientCareType() {
		return bonusRecipientCareType;
	}

	/**
	 * @return the protocolId
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * @return the protocolCode
	 */
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @return the protocolTypeName
	 */
	public String getProtocolTypeName() {
		return protocolTypeName;
	}

	/**
	 * @return the protocolLevel
	 */
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	/**
	 * @return the promoCode
	 */
	public String getPromoCode() {
		return promoCode;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return the discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @return the salesType
	 */
	public BCnSalesType getSalesType() {
		return salesType;
	}

	/**
	 * @return the vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the orderNumber
	 */
	public String getOrderNumber() {
		return orderNumber;
	}

	/**
	 * @return the orderDate
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * @return the deliveryDate
	 */
	public Date getDeliveryDate() {
		return deliveryDate;
	}

	/**
	 * @return the registrationDate
	 */
	public Date getRegistrationDate() {
		return registrationDate;
	}

	/**
	 * @return the salesCancelled
	 */
	public boolean isSalesCancelled() {
		return isSalesCancelled;
	}

	/**
	 * @return the salesCancellationDate
	 */
	public Date getSalesCancellationDate() {
		return salesCancellationDate;
	}

	/**
	 * @return the referenceDateType
	 */
	public BCnReferenceDateType getReferenceDateType() {
		return referenceDateType;
	}

	/**
	 * @return the bonusValidSince
	 */
	public Date getBonusValidSince() {
		return bonusValidSince;
	}

	/**
	 * @return the bonusValidUntil
	 */
	public Date getBonusValidUntil() {
		return bonusValidUntil;
	}

	/**
	 * @return the bonusLevel
	 */
	public String getBonusLevel() {
		return bonusLevel;
	}

	/**
	 * @return the paymentType
	 */
	public BCnBonusPaymentType getPaymentType() {
		return paymentType;
	}

	/**
	 * @return the bonusCalculationType
	 */
	public BCnBonusCalculationType getBonusCalculationType() {
		return bonusCalculationType;
	}

	/**
	 * @return the evaluatedSaleCount
	 */
	public Integer getEvaluatedSaleCount() {
		return evaluatedSaleCount;
	}

	/**
	 * @return the bonusCalculationBaseAmount
	 */
	public BigDecimal getBonusCalculationBaseAmount() {
		return bonusCalculationBaseAmount;
	}

	/**
	 * @return the bonusCalculationBasePercentage
	 */
	public BigDecimal getBonusCalculationBasePercentage() {
		return bonusCalculationBasePercentage;
	}

	/**
	 * @return the bonusAmount
	 */
	public BigDecimal getBonusAmount() {
		return bonusAmount;
	}

	/**
	 * @return the bonusPaymentScheduleType
	 */
	public BCnBonusPaymentScheduleType getBonusPaymentScheduleType() {
		return bonusPaymentScheduleType;
	}

	/**
	 * @return the paid
	 */
	public boolean isPaid() {
		return isPaid;
	}

	/**
	 * @return the exported
	 */
	public boolean isExported() {
		return isExported;
	}

	/**
	 * @return the exportedByUserName
	 */
	public String getExportedByUserName() {
		return exportedByUserName;
	}

	/**
	 * @return the exportedAt
	 */
	public Date getExportedAt() {
		return exportedAt;
	}
}
