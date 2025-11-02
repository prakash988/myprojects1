package com.bcpraha.prj.psafs.bl.facade.to.sales;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSaleCarModelOptionItemOTO}
 * </p>
 * <p>
 * Description: Sales Car Model Option OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.04.2022 8:37
 */
@PlTO
public interface BCiSaleCarModelOptionItemOTO extends BCiOutputDataObject {

	/**
	 * Gets car model option type.
	 *
	 * @return the car model option type
	 */
	@Nullable(true)
	BCnCarModelOptionType getCarModelOptionType();

	/**
	 * Gets car model option code.
	 *
	 * @return the car model option code
	 */
	@Nullable(BCcgTOConstraintMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_NULLABLE)
	String getCarModelOptionCode();

	/**
	 * Gets car model option name.
	 *
	 * @return the car model option name
	 */
	@Nullable(BCcgTOConstraintMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_NULLABLE)
	String getCarModelOptionName();

	/**
	 * Gets catalogue price.
	 *
	 * @return the catalogue price
	 */
	@Nullable(BCcgTOConstraintMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_NULLABLE)
	BigDecimal getCataloguePrice();

	/**
	 * Gets catalogue price including vat.
	 *
	 * @return the catalogue price including vat
	 */
	@Nullable(BCcgTOConstraintMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.CATALOGUE_PRICE_INCLUDING_VAT_NULLABLE)
	BigDecimal getCataloguePriceIncludingVat();

	/**
	 * Gets invoice amount.
	 *
	 * @return the invoice amount
	 */
	@Nullable(BCcgTOConstraintMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_NULLABLE)
	BigDecimal getInvoiceAmount();

	/**
	 * Gets invoice amount including vat.
	 *
	 * @return the invoice amount including vat
	 */
	@Nullable(BCcgTOConstraintMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.INVOICE_AMOUNT_INCLUDING_VAT_NULLABLE)
	BigDecimal getInvoiceAmountIncludingVat();

	/**
	 * Gets discount.
	 *
	 * @return the discount
	 */
	@Nullable(BCcgTOConstraintMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_NULLABLE)
	BigDecimal getDiscount();

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	@Nullable(BCcgTOConstraintMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	BigDecimal getDiscountAmount();

	/**
	 * Gets discount amount including vat.
	 *
	 * @return the discount amount including vat
	 */
	@Nullable(BCcgTOConstraintMetadata.DSA_SALE_CAR_MODEL_OPTION_ENTITY.DISCOUNT_AMOUNT_INCLUDING_VAT_NULLABLE)
	BigDecimal getDiscountAmountIncludingVat();

}
