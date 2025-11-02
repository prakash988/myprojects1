package com.bcpraha.prj.psafs.dal.eo.extsys.cronos;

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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCronosCf5xEO}
 * </p>
 * <p>
 * Description: CRONOS CF5X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/8/2022 10:30 AM
 */
@Entity
@Table(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosCf5xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.CRONOS_CF5X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.CRONOS_CF5X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.CRONOS_CF5X_ID_NULLABLE, unique = true)
	private BCcDataId cronosCf5xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.MODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.MODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.MODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.MODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.MODE_LENGTH)
	private String mode;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ACTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ACTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ACTION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ACTION_LENGTH)
	private String action;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.CCF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.CCF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.CCF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.CCF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.CCF_LENGTH)
	private String ccf;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.LCDV_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.LCDV_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.LCDV_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.LCDV_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.LCDV_CODE_LENGTH)
	private String lcdvCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_PERCENTAGE_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_PERCENTAGE_NULLABLE)
	private BigDecimal discountPercentage;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_AMOUNT_WITH_VAT_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_AMOUNT_WITH_VAT_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_AMOUNT_WITH_VAT_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_AMOUNT_WITH_VAT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_AMOUNT_WITH_VAT_NULLABLE)
	private BigDecimal discountAmountWithVat;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_AMOUNT_WITHOUT_VAT_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_AMOUNT_WITHOUT_VAT_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_AMOUNT_WITHOUT_VAT_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_AMOUNT_WITHOUT_VAT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.DISCOUNT_AMOUNT_WITHOUT_VAT_NULLABLE)
	private BigDecimal discountAmountWithoutVat;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ORIGINAL_PRICE_WITH_VAT_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ORIGINAL_PRICE_WITH_VAT_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ORIGINAL_PRICE_WITH_VAT_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ORIGINAL_PRICE_WITH_VAT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ORIGINAL_PRICE_WITH_VAT_NULLABLE)
	private BigDecimal originalPriceWithVat;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ORIGINAL_PRICE_WITHOUT_VAT_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ORIGINAL_PRICE_WITHOUT_VAT_PRECISION, scale = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ORIGINAL_PRICE_WITHOUT_VAT_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ORIGINAL_PRICE_WITHOUT_VAT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.ORIGINAL_PRICE_WITHOUT_VAT_NULLABLE)
	private BigDecimal originalPriceWithoutVat;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF5X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosCf5xId();
	}

	/**
	 * Gets cronos cf 5 x id
	 *
	 * @return the cronos cf 5 x id
	 */
	public BCcDataId getCronosCf5xId() {
		return cronosCf5xId;
	}

	/**
	 * Gets market mandant
	 *
	 * @return the market mandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant
	 *
	 * @param aMarketMandant the a market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets top appli
	 *
	 * @return the top appli
	 */
	public String getTopAppli() {
		return topAppli;
	}

	/**
	 * Sets top appli
	 *
	 * @param aTopAppli the a top appli
	 */
	public void setTopAppli(String aTopAppli) {
		topAppli = aTopAppli;
	}

	/**
	 * Gets date extraction
	 *
	 * @return the date extraction
	 */
	public Date getDateExtraction() {
		return dateExtraction;
	}

	/**
	 * Sets date extraction
	 *
	 * @param aDateExtraction the a date extraction
	 */
	public void setDateExtraction(Date aDateExtraction) {
		dateExtraction = aDateExtraction;
	}

	/**
	 * @return mode
	 */
	public String getMode() {
		return mode;
	}

	/**
	 * @param aMode mode
	 */
	public void setMode(String aMode) {
		mode = aMode;
	}

	/**
	 * @return action
	 */
	public String getAction() {
		return action;
	}

	/**
	 * @param aAction action
	 */
	public void setAction(String aAction) {
		action = aAction;
	}

	/**
	 * Gets ccf
	 *
	 * @return the ccf
	 */
	public String getCcf() {
		return ccf;
	}

	/**
	 * Sets ccf
	 *
	 * @param aCcf the a ccf
	 */
	public void setCcf(String aCcf) {
		ccf = aCcf;
	}

	/**
	 * @return lcdv code
	 */
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * @param aLcdvCode lcdv code
	 */
	public void setLcdvCode(String aLcdvCode) {
		lcdvCode = aLcdvCode;
	}

	/**
	 * @return discount percentage
	 */
	public BigDecimal getDiscountPercentage() {
		return discountPercentage;
	}

	/**
	 * @param aDiscountPercentage discount percentage
	 */
	public void setDiscountPercentage(BigDecimal aDiscountPercentage) {
		discountPercentage = aDiscountPercentage;
	}

	/**
	 * @return discount amount with vat
	 */
	public BigDecimal getDiscountAmountWithVat() {
		return discountAmountWithVat;
	}

	/**
	 * @param aDiscountAmountWithVat discount amount with vat
	 */
	public void setDiscountAmountWithVat(BigDecimal aDiscountAmountWithVat) {
		discountAmountWithVat = aDiscountAmountWithVat;
	}

	/**
	 * @return discount amount without vat
	 */
	public BigDecimal getDiscountAmountWithoutVat() {
		return discountAmountWithoutVat;
	}

	/**
	 * @param aDiscountAmountWithoutVat discount amount without vat
	 */
	public void setDiscountAmountWithoutVat(BigDecimal aDiscountAmountWithoutVat) {
		discountAmountWithoutVat = aDiscountAmountWithoutVat;
	}

	/**
	 * @return original price with vat
	 */
	public BigDecimal getOriginalPriceWithVat() {
		return originalPriceWithVat;
	}

	/**
	 * @param aOriginalPriceWithVat original price with vat
	 */
	public void setOriginalPriceWithVat(BigDecimal aOriginalPriceWithVat) {
		originalPriceWithVat = aOriginalPriceWithVat;
	}

	/**
	 * @return original price without vat
	 */
	public BigDecimal getOriginalPriceWithoutVat() {
		return originalPriceWithoutVat;
	}

	/**
	 * @param aOriginalPriceWithoutVat original price without vat
	 */
	public void setOriginalPriceWithoutVat(BigDecimal aOriginalPriceWithoutVat) {
		originalPriceWithoutVat = aOriginalPriceWithoutVat;
	}

	/**
	 * @return Gets deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * Gets last external system log
	 *
	 * @return the last external system log
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * Sets last external system log
	 *
	 * @param aLastExternalSystemLog the last external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}
