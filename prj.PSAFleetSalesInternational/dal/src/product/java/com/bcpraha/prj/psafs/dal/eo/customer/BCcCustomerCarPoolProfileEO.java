package com.bcpraha.prj.psafs.dal.eo.customer;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCarPoolProfileEO}
 * </p>
 * <p>
 * Description: Customer car pool profile EO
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
 * @date 13.12.2020 22:42:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCarPoolProfileEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_NULLABLE, unique = true)
	private BCcDataId customerCarPoolProfileId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.PASSENGER_CAR_LIFETIME_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.PASSENGER_CAR_LIFETIME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.PASSENGER_CAR_LIFETIME_NULLABLE)
	private Integer passengerCarLifetime;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ANNUAL_PASSENGER_CAR_MILEAGE_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ANNUAL_PASSENGER_CAR_MILEAGE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ANNUAL_PASSENGER_CAR_MILEAGE_NULLABLE)
	private Integer annualPassengerCarMileage;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.COMMERCIAL_CAR_LIFETIME_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.COMMERCIAL_CAR_LIFETIME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.COMMERCIAL_CAR_LIFETIME_NULLABLE)
	private Integer commercialCarLifetime;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ANNUAL_COMMERCIAL_CAR_MILEAGE_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ANNUAL_COMMERCIAL_CAR_MILEAGE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ANNUAL_COMMERCIAL_CAR_MILEAGE_NULLABLE)
	private Integer annualCommercialCarMileage;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.TOTAL_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.TOTAL_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.TOTAL_ANNUAL_DEMAND_NULLABLE)
	private Integer totalAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.PEUGEOT_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.PEUGEOT_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.PEUGEOT_ANNUAL_DEMAND_NULLABLE)
	private Integer peugeotAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CITROEN_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CITROEN_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CITROEN_ANNUAL_DEMAND_NULLABLE)
	private Integer citroenAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.DS_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.DS_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.DS_ANNUAL_DEMAND_NULLABLE)
	private Integer dsAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.OPEL_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.OPEL_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.OPEL_ANNUAL_DEMAND_NULLABLE)
	private Integer opelAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ELECTRIC_THERMIC_SHARE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ELECTRIC_THERMIC_SHARE_PRECISION, scale = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ELECTRIC_THERMIC_SHARE_SCALE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ELECTRIC_THERMIC_SHARE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ELECTRIC_THERMIC_SHARE_NULLABLE)
	private BigDecimal electricThermicShare;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.FINANCING_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.FINANCING_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.FINANCING_TYPE_ID_NULLABLE)
	private BCcFinancingTypeEO financingType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_PASSENGER_CAR_LIFETIME_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_PASSENGER_CAR_LIFETIME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_PASSENGER_CAR_LIFETIME_NULLABLE)
	private Integer leaserPassengerCarLifetime;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ANNUAL_PASSENGER_CAR_MILEAGE_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ANNUAL_PASSENGER_CAR_MILEAGE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ANNUAL_PASSENGER_CAR_MILEAGE_NULLABLE)
	private Integer leaserAnnualPassengerCarMileage;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_COMMERCIAL_CAR_LIFETIME_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_COMMERCIAL_CAR_LIFETIME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_COMMERCIAL_CAR_LIFETIME_NULLABLE)
	private Integer leaserCommercialCarLifetime;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ANNUAL_COMMERCIAL_CAR_MILEAGE_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ANNUAL_COMMERCIAL_CAR_MILEAGE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ANNUAL_COMMERCIAL_CAR_MILEAGE_NULLABLE)
	private Integer leaserAnnualCommercialCarMileage;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_TOTAL_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_TOTAL_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_TOTAL_ANNUAL_DEMAND_NULLABLE)
	private Integer leaserTotalAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_PEUGEOT_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_PEUGEOT_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_PEUGEOT_ANNUAL_DEMAND_NULLABLE)
	private Integer leaserPeugeotAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_CITROEN_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_CITROEN_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_CITROEN_ANNUAL_DEMAND_NULLABLE)
	private Integer leaserCitroenAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_DS_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_DS_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_DS_ANNUAL_DEMAND_NULLABLE)
	private Integer leaserDsAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_OPEL_ANNUAL_DEMAND_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_OPEL_ANNUAL_DEMAND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_OPEL_ANNUAL_DEMAND_NULLABLE)
	private Integer leaserOpelAnnualDemand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ELECTRIC_THERMIC_SHARE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ELECTRIC_THERMIC_SHARE_PRECISION, scale = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ELECTRIC_THERMIC_SHARE_SCALE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ELECTRIC_THERMIC_SHARE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ELECTRIC_THERMIC_SHARE_NULLABLE)
	private BigDecimal leaserElectricThermicShare;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CONVERTERS_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CONVERTERS_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CONVERTERS_NULLABLE)
	private String converters;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CAR_POOL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CAR_POOL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CAR_POOL_CAR_COUNT_NULLABLE)
	private Integer carPoolCarCount;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CAR_POOL_EO.CUSTOMER_CAR_POOL_PROFILE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerCarPoolEO> customerCarPoolCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CAR_POOL_PROFILE_LEASER_EO.CUSTOMER_CAR_POOL_PROFILE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerCarPoolProfileLeaserEO> customerCarPoolProfileLeaserCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerCarPoolProfileEO}
	 */
	public BCcCustomerCarPoolProfileEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCarPoolProfileId();
	}

	/**
	 * @return the customerCarPoolProfileId
	 */
	public BCcDataId getCustomerCarPoolProfileId() {
		return customerCarPoolProfileId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return the passengerCarLifetime
	 */
	public Integer getPassengerCarLifetime() {
		return passengerCarLifetime;
	}

	/**
	 * @param aPassengerCarLifetime the passengerCarLifetime
	 */
	public void setPassengerCarLifetime(Integer aPassengerCarLifetime) {
		passengerCarLifetime = aPassengerCarLifetime;
	}

	/**
	 * @return the annualPassengerCarMileage
	 */
	public Integer getAnnualPassengerCarMileage() {
		return annualPassengerCarMileage;
	}

	/**
	 * @param aAnnualPassengerCarMileage the annualPassengerCarMileage
	 */
	public void setAnnualPassengerCarMileage(Integer aAnnualPassengerCarMileage) {
		annualPassengerCarMileage = aAnnualPassengerCarMileage;
	}

	/**
	 * @return the commercialCarLifetime
	 */
	public Integer getCommercialCarLifetime() {
		return commercialCarLifetime;
	}

	/**
	 * @param aCommercialCarLifetime the commercialCarLifetime
	 */
	public void setCommercialCarLifetime(Integer aCommercialCarLifetime) {
		commercialCarLifetime = aCommercialCarLifetime;
	}

	/**
	 * @return the annualCommercialCarMileage
	 */
	public Integer getAnnualCommercialCarMileage() {
		return annualCommercialCarMileage;
	}

	/**
	 * @param aAnnualCommercialCarMileage the annualCommercialCarMileage
	 */
	public void setAnnualCommercialCarMileage(Integer aAnnualCommercialCarMileage) {
		annualCommercialCarMileage = aAnnualCommercialCarMileage;
	}

	/**
	 * @return the totalAnnualDemand
	 */
	public Integer getTotalAnnualDemand() {
		return totalAnnualDemand;
	}

	/**
	 * @param aTotalAnnualDemand the totalAnnualDemand
	 */
	public void setTotalAnnualDemand(Integer aTotalAnnualDemand) {
		totalAnnualDemand = aTotalAnnualDemand;
	}

	/**
	 * @return the peugeotAnnualDemand
	 */
	public Integer getPeugeotAnnualDemand() {
		return peugeotAnnualDemand;
	}

	/**
	 * @param aPeugeotAnnualDemand the peugeotAnnualDemand
	 */
	public void setPeugeotAnnualDemand(Integer aPeugeotAnnualDemand) {
		peugeotAnnualDemand = aPeugeotAnnualDemand;
	}

	/**
	 * @return the citroenAnnualDemand
	 */
	public Integer getCitroenAnnualDemand() {
		return citroenAnnualDemand;
	}

	/**
	 * @param aCitroenAnnualDemand the citroenAnnualDemand
	 */
	public void setCitroenAnnualDemand(Integer aCitroenAnnualDemand) {
		citroenAnnualDemand = aCitroenAnnualDemand;
	}

	/**
	 * @return the dsAnnualDemand
	 */
	public Integer getDsAnnualDemand() {
		return dsAnnualDemand;
	}

	/**
	 * @param aDsAnnualDemand the dsAnnualDemand
	 */
	public void setDsAnnualDemand(Integer aDsAnnualDemand) {
		dsAnnualDemand = aDsAnnualDemand;
	}

	/**
	 * @return the opelAnnualDemand
	 */
	public Integer getOpelAnnualDemand() {
		return opelAnnualDemand;
	}

	/**
	 * @param aOpelAnnualDemand the opelAnnualDemand
	 */
	public void setOpelAnnualDemand(Integer aOpelAnnualDemand) {
		opelAnnualDemand = aOpelAnnualDemand;
	}

	/**
	 * @return the electricThermicShare
	 */
	public BigDecimal getElectricThermicShare() {
		return electricThermicShare;
	}

	/**
	 * @param aElectricThermicShare the electricThermicShare
	 */
	public void setElectricThermicShare(BigDecimal aElectricThermicShare) {
		electricThermicShare = aElectricThermicShare;
	}

	/**
	 * @return the financingType
	 */
	public BCcFinancingTypeEO getFinancingType() {
		return financingType;
	}

	/**
	 * @param aFinancingType the financingType
	 */
	public void setFinancingType(BCcFinancingTypeEO aFinancingType) {
		financingType = aFinancingType;
	}

	/**
	 * @return the leaserPassengerCarLifetime
	 */
	public Integer getLeaserPassengerCarLifetime() {
		return leaserPassengerCarLifetime;
	}

	/**
	 * @param aLeaserPassengerCarLifetime the leaserPassengerCarLifetime
	 */
	public void setLeaserPassengerCarLifetime(Integer aLeaserPassengerCarLifetime) {
		leaserPassengerCarLifetime = aLeaserPassengerCarLifetime;
	}

	/**
	 * @return the leaserAnnualPassengerCarMileage
	 */
	public Integer getLeaserAnnualPassengerCarMileage() {
		return leaserAnnualPassengerCarMileage;
	}

	/**
	 * @param aLeaserAnnualPassengerCarMileage the leaserAnnualPassengerCarMileage
	 */
	public void setLeaserAnnualPassengerCarMileage(Integer aLeaserAnnualPassengerCarMileage) {
		leaserAnnualPassengerCarMileage = aLeaserAnnualPassengerCarMileage;
	}

	/**
	 * @return the leaserCommercialCarLifetime
	 */
	public Integer getLeaserCommercialCarLifetime() {
		return leaserCommercialCarLifetime;
	}

	/**
	 * @param aLeaserCommercialCarLifetime the leaserCommercialCarLifetime
	 */
	public void setLeaserCommercialCarLifetime(Integer aLeaserCommercialCarLifetime) {
		leaserCommercialCarLifetime = aLeaserCommercialCarLifetime;
	}

	/**
	 * @return the leaserAnnualCommercialCarMileage
	 */
	public Integer getLeaserAnnualCommercialCarMileage() {
		return leaserAnnualCommercialCarMileage;
	}

	/**
	 * @param aLeaserAnnualCommercialCarMileage the leaserAnnualCommercialCarMileage
	 */
	public void setLeaserAnnualCommercialCarMileage(Integer aLeaserAnnualCommercialCarMileage) {
		leaserAnnualCommercialCarMileage = aLeaserAnnualCommercialCarMileage;
	}

	/**
	 * @return the leaserTotalAnnualDemand
	 */
	public Integer getLeaserTotalAnnualDemand() {
		return leaserTotalAnnualDemand;
	}

	/**
	 * @param aLeaserTotalAnnualDemand the leaserTotalAnnualDemand
	 */
	public void setLeaserTotalAnnualDemand(Integer aLeaserTotalAnnualDemand) {
		leaserTotalAnnualDemand = aLeaserTotalAnnualDemand;
	}

	/**
	 * @return the leaserPeugeotAnnualDemand
	 */
	public Integer getLeaserPeugeotAnnualDemand() {
		return leaserPeugeotAnnualDemand;
	}

	/**
	 * @param aLeaserPeugeotAnnualDemand the leaserPeugeotAnnualDemand
	 */
	public void setLeaserPeugeotAnnualDemand(Integer aLeaserPeugeotAnnualDemand) {
		leaserPeugeotAnnualDemand = aLeaserPeugeotAnnualDemand;
	}

	/**
	 * @return the leaserCitroenAnnualDemand
	 */
	public Integer getLeaserCitroenAnnualDemand() {
		return leaserCitroenAnnualDemand;
	}

	/**
	 * @param aLeaserCitroenAnnualDemand the leaserCitroenAnnualDemand
	 */
	public void setLeaserCitroenAnnualDemand(Integer aLeaserCitroenAnnualDemand) {
		leaserCitroenAnnualDemand = aLeaserCitroenAnnualDemand;
	}

	/**
	 * @return the leaserDsAnnualDemand
	 */
	public Integer getLeaserDsAnnualDemand() {
		return leaserDsAnnualDemand;
	}

	/**
	 * @param aLeaserDsAnnualDemand the leaserDsAnnualDemand
	 */
	public void setLeaserDsAnnualDemand(Integer aLeaserDsAnnualDemand) {
		leaserDsAnnualDemand = aLeaserDsAnnualDemand;
	}

	/**
	 * @return the leaserOpelAnnualDemand
	 */
	public Integer getLeaserOpelAnnualDemand() {
		return leaserOpelAnnualDemand;
	}

	/**
	 * @param aLeaserOpelAnnualDemand the leaserOpelAnnualDemand
	 */
	public void setLeaserOpelAnnualDemand(Integer aLeaserOpelAnnualDemand) {
		leaserOpelAnnualDemand = aLeaserOpelAnnualDemand;
	}

	/**
	 * @return the leaserElectricThermicShare
	 */
	public BigDecimal getLeaserElectricThermicShare() {
		return leaserElectricThermicShare;
	}

	/**
	 * @param aLeaserElectricThermicShare the leaserElectricThermicShare
	 */
	public void setLeaserElectricThermicShare(BigDecimal aLeaserElectricThermicShare) {
		leaserElectricThermicShare = aLeaserElectricThermicShare;
	}

	/**
	 * @return the converters
	 */
	public String getConverters() {
		return converters;
	}

	/**
	 * @param aConverters the converters
	 */
	public void setConverters(String aConverters) {
		converters = aConverters;
	}

	/**
	 * @return the carPoolCarCount
	 */
	public Integer getCarPoolCarCount() {
		return carPoolCarCount;
	}

	/**
	 * @param aCarPoolCarCount the carPoolCarCount
	 */
	public void setCarPoolCarCount(Integer aCarPoolCarCount) {
		carPoolCarCount = aCarPoolCarCount;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the customerCarPoolCollection
	 */
	public Collection<BCcCustomerCarPoolEO> getCustomerCarPoolCollection() {
		return customerCarPoolCollection;
	}

	/**
	 * @return the customerCarPoolProfileLeaserCollection
	 */
	public Collection<BCcCustomerCarPoolProfileLeaserEO> getCustomerCarPoolProfileLeaserCollection() {
		return customerCarPoolProfileLeaserCollection;
	}

}
