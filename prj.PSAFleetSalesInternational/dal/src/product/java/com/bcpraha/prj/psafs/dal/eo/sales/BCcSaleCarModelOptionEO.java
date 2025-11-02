package com.bcpraha.prj.psafs.dal.eo.sales;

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
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSaleCarModelOptionEO}
 * </p>
 * <p>
 * Description: Sale car model option EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.03.2022 0:22
 */
@Entity
@Table(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME)
})
public class BCcSaleCarModelOptionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.SALE_CAR_MODEL_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.SALE_CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.SALE_CAR_MODEL_OPTION_ID_NULLABLE, unique = true)
	private BCcDataId saleCarModelOptionId;

	@Nullable(BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.SALE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.SALE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.SALE_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.SALE_ID_NULLABLE)
	private BCcSaleEO sale;

	@Nullable(BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	private BCcExternalCarModelOptionEO externalCarModelOption;

	@Nullable(BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_NULLABLE, length = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_LENGTH)
	private String carModelOptionCode;

	@Nullable(BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_PRECISION, scale = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_NULLABLE)
	private BigDecimal cataloguePrice;

	@Nullable(BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_PRECISION, scale = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_NULLABLE)
	private BigDecimal cataloguePriceIncludingVat;

	@Nullable(BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_PRECISION, scale = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_NULLABLE)
	private BigDecimal invoiceAmount;

	@Nullable(BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_PRECISION, scale = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_NULLABLE)
	private BigDecimal invoiceAmountIncludingVat;

	@Nullable(BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_PRECISION, scale = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	private BigDecimal discountAmount;

	@Nullable(BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_INCLUDING_VAT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_INCLUDING_VAT_PRECISION, scale = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_INCLUDING_VAT_SCALE)
	@Column(name = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_INCLUDING_VAT_FIELD_NAME, nullable = BCcgMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_INCLUDING_VAT_NULLABLE)
	private BigDecimal discountAmountIncludingVat;

	@Override
	protected Object getBusinessKey() {
		return getSaleCarModelOptionId();
	}

	/**
	 * @return the sale car model option identifier
	 */
	public BCcDataId getSaleCarModelOptionId() {
		return saleCarModelOptionId;
	}

	/**
	 * @return the sale
	 */
	public BCcSaleEO getSale() {
		return sale;
	}

	/**
	 * @param aSale the sale
	 */
	public void setSale(BCcSaleEO aSale) {
		sale = aSale;
	}

	/**
	 * @return the externalCarModelOption
	 */
	public BCcExternalCarModelOptionEO getExternalCarModelOption() {
		return externalCarModelOption;
	}

	/**
	 * @param aExternalCarModelOption the externalCarModelOption
	 */
	public void setExternalCarModelOption(BCcExternalCarModelOptionEO aExternalCarModelOption) {
		externalCarModelOption = aExternalCarModelOption;
	}

	/**
	 * @return the carModelOptionCode
	 */
	public String getCarModelOptionCode() {
		return carModelOptionCode;
	}

	/**
	 * @param aCarModelOptionCode the carModelOptionCode
	 */
	public void setCarModelOptionCode(String aCarModelOptionCode) {
		carModelOptionCode = aCarModelOptionCode;
	}

	/**
	 * @return the cataloguePrice
	 */
	public BigDecimal getCataloguePrice() {
		return cataloguePrice;
	}

	/**
	 * @param aCataloguePrice the cataloguePrice
	 */
	public void setCataloguePrice(BigDecimal aCataloguePrice) {
		cataloguePrice = aCataloguePrice;
	}

	/**
	 * @return the cataloguePriceIncludingVat
	 */
	public BigDecimal getCataloguePriceIncludingVat() {
		return cataloguePriceIncludingVat;
	}

	/**
	 * @param aCataloguePriceIncludingVat the cataloguePriceIncludingVat
	 */
	public void setCataloguePriceIncludingVat(BigDecimal aCataloguePriceIncludingVat) {
		cataloguePriceIncludingVat = aCataloguePriceIncludingVat;
	}

	/**
	 * @return the invoiceAmount
	 */
	public BigDecimal getInvoiceAmount() {
		return invoiceAmount;
	}

	/**
	 * @param aInvoiceAmount the invoiceAmount
	 */
	public void setInvoiceAmount(BigDecimal aInvoiceAmount) {
		invoiceAmount = aInvoiceAmount;
	}

	/**
	 * @return the invoiceAmountIncludingVat
	 */
	public BigDecimal getInvoiceAmountIncludingVat() {
		return invoiceAmountIncludingVat;
	}

	/**
	 * @param aInvoiceAmountIncludingVat the invoiceAmountIncludingVat
	 */
	public void setInvoiceAmountIncludingVat(BigDecimal aInvoiceAmountIncludingVat) {
		invoiceAmountIncludingVat = aInvoiceAmountIncludingVat;
	}

	/**
	 * @return the discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aDiscount the discount
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}

	/**
	 * @return the discountAmount
	 */
	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	/**
	 * @param aDiscountAmount the discountAmount
	 */
	public void setDiscountAmount(BigDecimal aDiscountAmount) {
		discountAmount = aDiscountAmount;
	}

	/**
	 * @return the discountAmountIncludingVat
	 */
	public BigDecimal getDiscountAmountIncludingVat() {
		return discountAmountIncludingVat;
	}

	/**
	 * @param aDiscountAmountIncludingVat the discountAmountIncludingVat
	 */
	public void setDiscountAmountIncludingVat(BigDecimal aDiscountAmountIncludingVat) {
		discountAmountIncludingVat = aDiscountAmountIncludingVat;
	}
}
