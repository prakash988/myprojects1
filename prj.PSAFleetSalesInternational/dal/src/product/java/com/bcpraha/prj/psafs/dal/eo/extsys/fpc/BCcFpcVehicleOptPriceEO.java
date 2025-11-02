package com.bcpraha.prj.psafs.dal.eo.extsys.fpc;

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
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFpcVehicleOptPriceEO}
 * </p>
 * <p>
 * Description: Vehicle opt price
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:32
 */
@Entity
@Table(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcVehicleOptPriceEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.FPC_VEHICLE_OPT_PRICE_ID_FIELD_NAME))
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.FPC_VEHICLE_OPT_PRICE_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.FPC_VEHICLE_OPT_PRICE_ID_NULLABLE, unique = true)
	private BCcDataId fpcVehicleOptPriceId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.BMVSS_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.BMVSS_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.BMVSS_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.BMVSS_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.BMVSS_CODE_LENGTH)
	private String bmvsCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.OPTIONAL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.OPTIONAL_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.OPTIONAL_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.OPTIONAL_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.OPTIONAL_CODE_LENGTH)
	private String optionalCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.PRICE_LISTS_CATEGORIES_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.PRICE_LISTS_CATEGORIES_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.PRICE_LISTS_CATEGORIES_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.PRICE_LISTS_CATEGORIES_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.PRICE_LISTS_CATEGORIES_CODE_LENGTH)
	private String priceListsCategoriesCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.BASE_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.BASE_PRICE_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.BASE_PRICE_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.BASE_PRICE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.BASE_PRICE_NULLABLE)
	private BigDecimal basePrice;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.PRICE_TURNKEY_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.PRICE_TURNKEY_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.PRICE_TURNKEY_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.PRICE_TURNKEY_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.PRICE_TURNKEY_NULLABLE)
	private BigDecimal priceTurnkey;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_1_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_1_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_1_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_1_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_1_NULLABLE)
	private BigDecimal define1;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_2_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_2_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_2_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_2_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_2_NULLABLE)
	private BigDecimal define2;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_3_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_3_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_3_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_3_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_3_NULLABLE)
	private BigDecimal define3;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_4_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_4_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_4_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_4_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_4_NULLABLE)
	private BigDecimal define4;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_5_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_5_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_5_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_5_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_5_NULLABLE)
	private BigDecimal define5;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_6_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_6_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_6_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_6_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_6_NULLABLE)
	private BigDecimal define6;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_7_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_7_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_7_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_7_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_7_NULLABLE)
	private BigDecimal define7;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_8_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_8_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_8_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_8_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEFINE_8_NULLABLE)
	private BigDecimal define8;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEALER_CONTRIBUTION_MARGIN_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEALER_CONTRIBUTION_MARGIN_PRECISION, scale = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEALER_CONTRIBUTION_MARGIN_SCALE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEALER_CONTRIBUTION_MARGIN_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.DEALER_CONTRIBUTION_MARGIN_NULLABLE)
	private BigDecimal dealerContributionMargin;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_OPT_PRICE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcFpcVehicleOptPriceEO}
	 */
	public BCcFpcVehicleOptPriceEO() {

	}

	@Override
	protected Object getBusinessKey() {
		return getFpcVehicleOptPriceId();
	}

	/**
	 * Gets fpc vehicle opt price id.
	 *
	 * @return the fpc vehicle opt price id
	 */
	public BCcDataId getFpcVehicleOptPriceId() {
		return fpcVehicleOptPriceId;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets bmvs code.
	 *
	 * @return the bmvs code
	 */
	public String getBmvsCode() {
		return bmvsCode;
	}

	/**
	 * Sets bmvs code.
	 *
	 * @param aBmvsCode the bmvs code
	 */
	public void setBmvsCode(String aBmvsCode) {
		bmvsCode = aBmvsCode;
	}

	/**
	 * Gets optional code.
	 *
	 * @return the optional code
	 */
	public String getOptionalCode() {
		return optionalCode;
	}

	/**
	 * Sets optional code.
	 *
	 * @param aOptionalCode the optional code
	 */
	public void setOptionalCode(String aOptionalCode) {
		optionalCode = aOptionalCode;
	}

	/**
	 * Gets price lists categories code.
	 *
	 * @return the price lists categories code
	 */
	public String getPriceListsCategoriesCode() {
		return priceListsCategoriesCode;
	}

	/**
	 * Sets price lists categories code.
	 *
	 * @param aPriceListsCategoriesCode the price lists categories code
	 */
	public void setPriceListsCategoriesCode(String aPriceListsCategoriesCode) {
		priceListsCategoriesCode = aPriceListsCategoriesCode;
	}

	/**
	 * Gets base price.
	 *
	 * @return the base price
	 */
	public BigDecimal getBasePrice() {
		return basePrice;
	}

	/**
	 * Sets base price.
	 *
	 * @param aBasePrice the base price
	 */
	public void setBasePrice(BigDecimal aBasePrice) {
		basePrice = aBasePrice;
	}

	/**
	 * Gets price turnkey.
	 *
	 * @return the price turnkey
	 */
	public BigDecimal getPriceTurnkey() {
		return priceTurnkey;
	}

	/**
	 * Sets price turnkey.
	 *
	 * @param aPriceTurnkey the price turnkey
	 */
	public void setPriceTurnkey(BigDecimal aPriceTurnkey) {
		priceTurnkey = aPriceTurnkey;
	}

	/**
	 * Gets define 1.
	 *
	 * @return the define 1
	 */
	public BigDecimal getDefine1() {
		return define1;
	}

	/**
	 * Sets define 1.
	 *
	 * @param aDefine1 the define 1
	 */
	public void setDefine1(BigDecimal aDefine1) {
		define1 = aDefine1;
	}

	/**
	 * Gets define 2.
	 *
	 * @return the define 2
	 */
	public BigDecimal getDefine2() {
		return define2;
	}

	/**
	 * Sets define 2.
	 *
	 * @param aDefine2 the define 2
	 */
	public void setDefine2(BigDecimal aDefine2) {
		define2 = aDefine2;
	}

	/**
	 * Gets define 3.
	 *
	 * @return the define 3
	 */
	public BigDecimal getDefine3() {
		return define3;
	}

	/**
	 * Sets define 3.
	 *
	 * @param aDefine3 the define 3
	 */
	public void setDefine3(BigDecimal aDefine3) {
		define3 = aDefine3;
	}

	/**
	 * Gets define 4.
	 *
	 * @return the define 4
	 */
	public BigDecimal getDefine4() {
		return define4;
	}

	/**
	 * Sets define 4.
	 *
	 * @param aDefine4 the define 4
	 */
	public void setDefine4(BigDecimal aDefine4) {
		define4 = aDefine4;
	}

	/**
	 * Gets define 5.
	 *
	 * @return the define 5
	 */
	public BigDecimal getDefine5() {
		return define5;
	}

	/**
	 * Sets define 5.
	 *
	 * @param aDefine5 the define 5
	 */
	public void setDefine5(BigDecimal aDefine5) {
		define5 = aDefine5;
	}

	/**
	 * Gets define 6.
	 *
	 * @return the define 6
	 */
	public BigDecimal getDefine6() {
		return define6;
	}

	/**
	 * Sets define 6.
	 *
	 * @param aDefine6 the define 6
	 */
	public void setDefine6(BigDecimal aDefine6) {
		define6 = aDefine6;
	}

	/**
	 * Gets define 7.
	 *
	 * @return the define 7
	 */
	public BigDecimal getDefine7() {
		return define7;
	}

	/**
	 * Sets define 7.
	 *
	 * @param aDefine7 the define 7
	 */
	public void setDefine7(BigDecimal aDefine7) {
		define7 = aDefine7;
	}

	/**
	 * Gets define 8.
	 *
	 * @return the define 8
	 */
	public BigDecimal getDefine8() {
		return define8;
	}

	/**
	 * Sets define 8.
	 *
	 * @param aDefine8 the define 8
	 */
	public void setDefine8(BigDecimal aDefine8) {
		define8 = aDefine8;
	}

	/**
	 * Gets dealer contribution margin.
	 *
	 * @return the dealer contribution margin
	 */
	public BigDecimal getDealerContributionMargin() {
		return dealerContributionMargin;
	}

	/**
	 * Sets dealer contribution margin.
	 *
	 * @param aDealerContributionMargin the dealer contribution margin
	 */
	public void setDealerContributionMargin(BigDecimal aDealerContributionMargin) {
		dealerContributionMargin = aDealerContributionMargin;
	}

	/**
	 * @return deleted
	 */
	public boolean isDeleted() {
		return deleted;
	}

	/**
	 * @param aDeleted deleted
	 */
	public void setDeleted(boolean aDeleted) {
		deleted = aDeleted;
	}

	/**
	 * @return last external system log
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * @param aLastExternalSystemLog last external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}
