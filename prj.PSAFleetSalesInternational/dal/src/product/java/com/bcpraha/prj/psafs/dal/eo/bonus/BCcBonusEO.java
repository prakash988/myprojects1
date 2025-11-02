package com.bcpraha.prj.psafs.dal.eo.bonus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentScheduleType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusTripartiteSalesInclusionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusCalculationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPaymentRecipientTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPaymentScheduleTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPerimeterEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusRecipientTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusTripartiteSalesInclusionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcReferenceDateTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusEO}
 * </p>
 * <p>
 * Description: bonus EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/27/2021 12:09 AM
 */
@Entity
@Table(name = BCcgMetadata.DBO_BONUS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_ID_NULLABLE, unique = true)
	private BCcDataId bonusId;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_ENTITY.KAM_DISTRICT_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	private BCcKamDistrictEO kamDistrict;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_ENTITY.SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO salesArea;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.BONUS_PERIMETER_NULLABLE)
	@Type(type = BCcBonusPerimeterEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_PERIMETER_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_PERIMETER_NULLABLE)
	private BCnBonusPerimeter bonusPerimeter;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.BONUS_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_CODE_LENGTH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_CODE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_CODE_NULLABLE, length = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_CODE_LENGTH)
	private String bonusCode;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.BONUS_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_NAME_LENGTH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_NAME_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_NAME_NULLABLE, length = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_NAME_LENGTH)
	private String bonusName;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.BONUS_SHORT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_SHORT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_SHORT_NAME_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_SHORT_NAME_NULLABLE, length = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_SHORT_NAME_LENGTH)
	private String bonusShortName;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.BONUS_TYPE_NULLABLE)
	@Type(type = BCcBonusTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_TYPE_NULLABLE)
	private BCnBonusType bonusType;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.BONUS_STATE_NULLABLE)
	@Type(type = BCcBonusStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_STATE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_STATE_NULLABLE)
	private BCnBonusState bonusState;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.BONUS_RECIPIENT_TYPE_NULLABLE)
	@Type(type = BCcBonusRecipientTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_RECIPIENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_RECIPIENT_TYPE_NULLABLE)
	private BCnBonusRecipientType bonusRecipientType;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.REFERENCE_DATE_TYPE_NULLABLE)
	@Type(type = BCcReferenceDateTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.REFERENCE_DATE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.REFERENCE_DATE_TYPE_NULLABLE)
	private BCnReferenceDateType referenceDateType;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.PRODUCTION_YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.PRODUCTION_YEAR_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.PRODUCTION_YEAR_NULLABLE)
	private Integer productionYear;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.PAYMENT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.PAYMENT_DATE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.PAYMENT_DATE_NULLABLE)
	private Date paymentDate;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.TOTAL_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DBO_BONUS_ENTITY.TOTAL_AMOUNT_PRECISION, scale = BCcgMetadata.DBO_BONUS_ENTITY.TOTAL_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.TOTAL_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.TOTAL_AMOUNT_NULLABLE)
	private BigDecimal totalAmount;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.BONUS_CALCULATION_TYPE_NULLABLE)
	@Type(type = BCcBonusCalculationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_CALCULATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_CALCULATION_TYPE_NULLABLE)
	private BCnBonusCalculationType bonusCalculationType;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.TOTAL_TARGET_VOLUME_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.TOTAL_TARGET_VOLUME_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.TOTAL_TARGET_VOLUME_NULLABLE)
	private Integer totalTargetVolume;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.PRICE_PER_CAR_NULLABLE)
	@Numeric(precision = BCcgMetadata.DBO_BONUS_ENTITY.PRICE_PER_CAR_PRECISION, scale = BCcgMetadata.DBO_BONUS_ENTITY.PRICE_PER_CAR_SCALE)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.PRICE_PER_CAR_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.PRICE_PER_CAR_NULLABLE)
	private BigDecimal pricePerCar;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.BONUS_PAYMENT_SCHEDULE_TYPE_NULLABLE)
	@Type(type = BCcBonusPaymentScheduleTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_PAYMENT_SCHEDULE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_PAYMENT_SCHEDULE_TYPE_NULLABLE)
	private BCnBonusPaymentScheduleType bonusPaymentScheduleType;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.BONUS_PAYMENT_RECIPIENT_TYPE_NULLABLE)
	@Type(type = BCcBonusPaymentRecipientTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_PAYMENT_RECIPIENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_PAYMENT_RECIPIENT_TYPE_NULLABLE)
	private BCnBonusPaymentRecipientType bonusPaymentRecipientType;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.TRIPARTITE_SALES_INCLUSION_TYPE_NULLABLE)
	@Type(type = BCcBonusTripartiteSalesInclusionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.TRIPARTITE_SALES_INCLUSION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.TRIPARTITE_SALES_INCLUSION_TYPE_NULLABLE)
	private BCnBonusTripartiteSalesInclusionType tripartiteSalesInclusionType;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.INTERNAL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.INTERNAL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.INTERNAL_COMMENT_NULLABLE)
	private String internalComment;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.IS_BONUS_SALE_EVALUATION_UPDATE_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.IS_BONUS_SALE_EVALUATION_UPDATE_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.IS_BONUS_SALE_EVALUATION_UPDATE_REQUIRED_NULLABLE)
	private boolean isBonusSaleEvaluationUpdateRequired;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.IS_BONUS_PAYMENT_UPDATE_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.IS_BONUS_PAYMENT_UPDATE_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.IS_BONUS_PAYMENT_UPDATE_REQUIRED_NULLABLE)
	private boolean isBonusPaymentUpdateRequired;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DBO_BONUS_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.BONUS_CUSTOMER_EO.BONUS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBonusCustomerEO> bonusCustomerCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.BONUS_PROTOCOL_EO.BONUS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBonusProtocolEO> bonusProtocolCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.BONUS_LEVEL_EO.BONUS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBonusLevelEO> bonusLevelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.BONUS_CAR_MODEL_EO.BONUS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBonusCarModelEO> bonusCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.BONUS_EXCLUSION_EO.BONUS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBonusExclusionEO> bonusExclusionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_BONUS_EO.BONUS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalBonusEO> externalBonusCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcBonusEO}
	 */
	public BCcBonusEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBonusId();
	}

	@Override
	public BCcDataId getItemId() {
		return getBonusId();
	}

	@Override
	public String getItemCode() {
		return getBonusCode();
	}

	@Override
	public String getItemName() {
		return getBonusName();
	}

	/**
	 * @return bonus Id
	 */
	public BCcDataId getBonusId() {
		return bonusId;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return kam district
	 */
	public BCcKamDistrictEO getKamDistrict() {
		return kamDistrict;
	}

	/**
	 * @param aKamDistrict kam district
	 */
	public void setKamDistrict(BCcKamDistrictEO aKamDistrict) {
		kamDistrict = aKamDistrict;
	}

	/**
	 * @return sales area
	 */
	public BCcSalesAreaEO getSalesArea() {
		return salesArea;
	}

	/**
	 * @param aSalesArea sales area
	 */
	public void setSalesArea(BCcSalesAreaEO aSalesArea) {
		salesArea = aSalesArea;
	}

	/**
	 * @return bonus perimeter
	 */
	public BCnBonusPerimeter getBonusPerimeter() {
		return bonusPerimeter;
	}

	/**
	 * @param aBonusPerimeter bonus perimeter
	 */
	public void setBonusPerimeter(BCnBonusPerimeter aBonusPerimeter) {
		bonusPerimeter = aBonusPerimeter;
	}

	/**
	 * @return bonus code
	 */
	public String getBonusCode() {
		return bonusCode;
	}

	/**
	 * @param aBonusCode bonus code
	 */
	public void setBonusCode(String aBonusCode) {
		bonusCode = aBonusCode;
	}

	/**
	 * @return bonus name
	 */
	public String getBonusName() {
		return bonusName;
	}

	/**
	 * @param aBonusName bonus name
	 */
	public void setBonusName(String aBonusName) {
		bonusName = aBonusName;
	}

	/**
	 * @return bonus short name
	 */
	public String getBonusShortName() {
		return bonusShortName;
	}

	/**
	 * @param aBonusShortName bonus short name
	 */
	public void setBonusShortName(String aBonusShortName) {
		bonusShortName = aBonusShortName;
	}

	/**
	 * @return valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return bonus type
	 */
	public BCnBonusType getBonusType() {
		return bonusType;
	}

	/**
	 * @param aBonusType bonus type
	 */
	public void setBonusType(BCnBonusType aBonusType) {
		bonusType = aBonusType;
	}

	/**
	 * @return bonus state
	 */
	public BCnBonusState getBonusState() {
		return bonusState;
	}

	/**
	 * @param aBonusState bonus state
	 */
	public void setBonusState(BCnBonusState aBonusState) {
		bonusState = aBonusState;
	}

	/**
	 * @return bonus recipient type
	 */
	public BCnBonusRecipientType getBonusRecipientType() {
		return bonusRecipientType;
	}

	/**
	 * @param aBonusRecipientType bonus recipient type
	 */
	public void setBonusRecipientType(BCnBonusRecipientType aBonusRecipientType) {
		bonusRecipientType = aBonusRecipientType;
	}

	/**
	 * @return reference date type
	 */
	public BCnReferenceDateType getReferenceDateType() {
		return referenceDateType;
	}

	/**
	 * @param aReferenceDateType reference date type
	 */
	public void setReferenceDateType(BCnReferenceDateType aReferenceDateType) {
		referenceDateType = aReferenceDateType;
	}

	/**
	 * @return the productionYear
	 */
	public Integer getProductionYear() {
		return productionYear;
	}

	/**
	 * @param aProductionYear the productionYear
	 */
	public void setProductionYear(Integer aProductionYear) {
		productionYear = aProductionYear;
	}

	/**
	 * @return payment date
	 */
	public Date getPaymentDate() {
		return paymentDate;
	}

	/**
	 * @param aPaymentDate payment date
	 */
	public void setPaymentDate(Date aPaymentDate) {
		paymentDate = aPaymentDate;
	}

	/**
	 * @return total amount
	 */
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	/**
	 * @param aTotalAmount total amount
	 */
	public void setTotalAmount(BigDecimal aTotalAmount) {
		totalAmount = aTotalAmount;
	}

	/**
	 * @return bonus calculation type
	 */
	public BCnBonusCalculationType getBonusCalculationType() {
		return bonusCalculationType;
	}

	/**
	 * @param aBonusCalculationType bonus calculation type
	 */
	public void setBonusCalculationType(BCnBonusCalculationType aBonusCalculationType) {
		bonusCalculationType = aBonusCalculationType;
	}

	/**
	 * @return total target volume
	 */
	public Integer getTotalTargetVolume() {
		return totalTargetVolume;
	}

	/**
	 * @param aTotalTargetVolume total target volume
	 */
	public void setTotalTargetVolume(Integer aTotalTargetVolume) {
		totalTargetVolume = aTotalTargetVolume;
	}

	/**
	 * @return price per car
	 */
	public BigDecimal getPricePerCar() {
		return pricePerCar;
	}

	/**
	 * @param aPricePerCar price per car
	 */
	public void setPricePerCar(BigDecimal aPricePerCar) {
		pricePerCar = aPricePerCar;
	}

	/**
	 * @return payment schedule type
	 */
	public BCnBonusPaymentScheduleType getBonusPaymentScheduleType() {
		return bonusPaymentScheduleType;
	}

	/**
	 * @param aBonusPaymentScheduleType payment schedule type
	 */
	public void setBonusPaymentScheduleType(BCnBonusPaymentScheduleType aBonusPaymentScheduleType) {
		bonusPaymentScheduleType = aBonusPaymentScheduleType;
	}

	/**
	 * @return payment recipient type
	 */
	public BCnBonusPaymentRecipientType getBonusPaymentRecipientType() {
		return bonusPaymentRecipientType;
	}

	/**
	 * @param aBonusPaymentRecipientType payment recipient type
	 */
	public void setBonusPaymentRecipientType(BCnBonusPaymentRecipientType aBonusPaymentRecipientType) {
		bonusPaymentRecipientType = aBonusPaymentRecipientType;
	}

	/**
	 * @return the tripartiteSalesInclusionType
	 */
	public BCnBonusTripartiteSalesInclusionType getTripartiteSalesInclusionType() {
		return tripartiteSalesInclusionType;
	}

	/**
	 * @param aTripartiteSalesInclusionType the tripartiteSalesInclusionType
	 */
	public void setTripartiteSalesInclusionType(BCnBonusTripartiteSalesInclusionType aTripartiteSalesInclusionType) {
		tripartiteSalesInclusionType = aTripartiteSalesInclusionType;
	}

	/**
	 * @return comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	/**
	 * @return internal comment
	 */
	public String getInternalComment() {
		return internalComment;
	}

	/**
	 * @param aInternalComment internal comment
	 */
	public void setInternalComment(String aInternalComment) {
		internalComment = aInternalComment;
	}

	/**
	 * @return the bonusSaleEvaluationUpdateRequired
	 */
	public boolean isBonusSaleEvaluationUpdateRequired() {
		return isBonusSaleEvaluationUpdateRequired;
	}

	/**
	 * @param aBonusSaleEvaluationUpdateRequired the bonusSaleEvaluationUpdateRequired
	 */
	public void setBonusSaleEvaluationUpdateRequired(boolean aBonusSaleEvaluationUpdateRequired) {
		isBonusSaleEvaluationUpdateRequired = aBonusSaleEvaluationUpdateRequired;
	}

	/**
	 * @return the bonusPaymentUpdateRequired
	 */
	public boolean isBonusPaymentUpdateRequired() {
		return isBonusPaymentUpdateRequired;
	}

	/**
	 * @param aBonusPaymentUpdateRequired the bonusPaymentUpdateRequired
	 */
	public void setBonusPaymentUpdateRequired(boolean aBonusPaymentUpdateRequired) {
		isBonusPaymentUpdateRequired = aBonusPaymentUpdateRequired;
	}

	/**
	 * @return created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the bonusCustomerCollection
	 */
	public Collection<BCcBonusCustomerEO> getBonusCustomerCollection() {
		return bonusCustomerCollection;
	}

	/**
	 * @return the bonusProtocolCollection
	 */
	public Collection<BCcBonusProtocolEO> getBonusProtocolCollection() {
		return bonusProtocolCollection;
	}

	/**
	 * @return the bonusLevelCollection
	 */
	public Collection<BCcBonusLevelEO> getBonusLevelCollection() {
		return bonusLevelCollection;
	}

	/**
	 * @return the bonusCarModelCollection
	 */
	public Collection<BCcBonusCarModelEO> getBonusCarModelCollection() {
		return bonusCarModelCollection;
	}

	/**
	 * @return the bonusExclusionCollection
	 */
	public Collection<BCcBonusExclusionEO> getBonusExclusionCollection() {
		return bonusExclusionCollection;
	}

	/**
	 * @return the externalBonusCollection
	 */
	public Collection<BCcExternalBonusEO> getExternalBonusCollection() {
		return externalBonusCollection;
	}
}
