package com.bcpraha.prj.psafs.dal.eo.extsys.isis;

import java.math.BigDecimal;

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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcIsisEfftEO}
 * </p>
 * <p>
 * Description: ISIS EFFT
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/8/2022 2:00 PM
 */
@Entity
@Table(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.SEQUENCE_NAME)
})
public class BCcIsisEfftEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.ISIS_EFFT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.ISIS_EFFT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.ISIS_EFFT_ID_NULLABLE, unique = true)
	private BCcDataId isisEfftId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.IND_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.IND_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.IND_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.IND_APPLI_NULLABLE, length = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.IND_APPLI_LENGTH)
	private String indAppli;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.DO_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.DO_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.DO_TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.DO_TYPE_NULLABLE, length = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.DO_TYPE_LENGTH)
	private String doType;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.DO_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.DO_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.DO_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.DO_NUMBER_NULLABLE, length = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.DO_NUMBER_LENGTH)
	private String doNumber;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.VIN_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.VIN_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.VIN_NULLABLE, length = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.VIN_LENGTH)
	private String vin;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_CODE_NULLABLE, length = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_CODE_LENGTH)
	private String ceElementCode;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_TYPE_NULLABLE, length = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_TYPE_LENGTH)
	private String ceElementType;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_TYPE_DET_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_TYPE_DET_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_TYPE_DET_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_TYPE_DET_NULLABLE, length = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_ELEMENT_TYPE_DET_LENGTH)
	private String ceElementTypeDet;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_BT_CATALOG_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_BT_CATALOG_AMOUNT_PRECISION, scale = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_BT_CATALOG_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_BT_CATALOG_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_BT_CATALOG_AMOUNT_NULLABLE)
	private BigDecimal ceBtCatalogAmount;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_BT_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_BT_AMOUNT_PRECISION, scale = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_BT_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_BT_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_BT_AMOUNT_NULLABLE)
	private BigDecimal ceBtAmount;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_DISCOUNT_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_DISCOUNT_PERCENTAGE_PRECISION, scale = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_DISCOUNT_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_DISCOUNT_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_DISCOUNT_PERCENTAGE_NULLABLE)
	private BigDecimal ceDiscountPercentage;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_DISCOUNT_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_DISCOUNT_AMOUNT_PRECISION, scale = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_DISCOUNT_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_DISCOUNT_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.CE_DISCOUNT_AMOUNT_NULLABLE)
	private BigDecimal ceDiscountAmount;

	@Nullable(BCcgMetadata.ESY_ISIS_EFFT_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_EFFT_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getIsisEfftId();
	}

	/**
	 * Gets cronos isis id
	 *
	 * @return the cronos isis id
	 */
	public BCcDataId getIsisEfftId() {
		return isisEfftId;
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
	 * Gets ind appli
	 *
	 * @return the ind appli
	 */
	public String getIndAppli() {
		return indAppli;
	}

	/**
	 * Sets ind appli
	 *
	 * @param aIndAppli the a ind appli
	 */
	public void setIndAppli(String aIndAppli) {
		indAppli = aIndAppli;
	}

	/**
	 * @return do type
	 */
	public String getDoType() {
		return doType;
	}

	/**
	 * @param aDoType do type
	 */
	public void setDoType(String aDoType) {
		doType = aDoType;
	}

	/**
	 * @return do number
	 */
	public String getDoNumber() {
		return doNumber;
	}

	/**
	 * @param aDoNumber do number
	 */
	public void setDoNumber(String aDoNumber) {
		doNumber = aDoNumber;
	}

	/**
	 * @return vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * @param aVin vin
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	/**
	 * @return ce element code
	 */
	public String getCeElementCode() {
		return ceElementCode;
	}

	/**
	 * @param aCeElementCode ce element code
	 */
	public void setCeElementCode(String aCeElementCode) {
		ceElementCode = aCeElementCode;
	}

	/**
	 * @return ce element type
	 */
	public String getCeElementType() {
		return ceElementType;
	}

	/**
	 * @param aCeElementType ce element type
	 */
	public void setCeElementType(String aCeElementType) {
		ceElementType = aCeElementType;
	}

	/**
	 * @return ce element type det
	 */
	public String getCeElementTypeDet() {
		return ceElementTypeDet;
	}

	/**
	 * @param aCeElementTypeDet ce element type det
	 */
	public void setCeElementTypeDet(String aCeElementTypeDet) {
		ceElementTypeDet = aCeElementTypeDet;
	}

	/**
	 * @return ce bt catalog amount
	 */
	public BigDecimal getCeBtCatalogAmount() {
		return ceBtCatalogAmount;
	}

	/**
	 * @param aCeBtCatalogAmount ce bt catalog amount
	 */
	public void setCeBtCatalogAmount(BigDecimal aCeBtCatalogAmount) {
		ceBtCatalogAmount = aCeBtCatalogAmount;
	}

	/**
	 * @return ce bt amount
	 */
	public BigDecimal getCeBtAmount() {
		return ceBtAmount;
	}

	/**
	 * @param aCeBtAmount ce bt amount
	 */
	public void setCeBtAmount(BigDecimal aCeBtAmount) {
		ceBtAmount = aCeBtAmount;
	}

	/**
	 * @return ce discount percentage
	 */
	public BigDecimal getCeDiscountPercentage() {
		return ceDiscountPercentage;
	}

	/**
	 * @param aCeDiscountPercentage ce discount percentage
	 */
	public void setCeDiscountPercentage(BigDecimal aCeDiscountPercentage) {
		ceDiscountPercentage = aCeDiscountPercentage;
	}

	/**
	 * @return ce discount amount
	 */
	public BigDecimal getCeDiscountAmount() {
		return ceDiscountAmount;
	}

	/**
	 * @param aCeDiscountAmount ce discount amount
	 */
	public void setCeDiscountAmount(BigDecimal aCeDiscountAmount) {
		ceDiscountAmount = aCeDiscountAmount;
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
