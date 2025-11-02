package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCarPoolEO}
 * </p>
 * <p>
 * Description: Customer car pool EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 159 $
 * @date 13.12.2020 22:52:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCarPoolEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CUSTOMER_CAR_POOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CUSTOMER_CAR_POOL_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CUSTOMER_CAR_POOL_ID_NULLABLE, unique = true)
	private BCcDataId customerCarPoolId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_NULLABLE)
	private BCcCustomerCarPoolProfileEO customerCarPoolProfile;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_BRAND_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_BRAND_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_BRAND_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_BRAND_ID_NULLABLE)
	private BCcCarBrandEO carBrand;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.IS_TOTAL_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.IS_TOTAL_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.IS_TOTAL_NULLABLE)
	private boolean isTotal;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.IS_OTHER_CAR_BRANDS_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.IS_OTHER_CAR_BRANDS_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.IS_OTHER_CAR_BRANDS_NULLABLE)
	private boolean isOtherCarBrands;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	private BCcCarSegmentEO carSegment;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	/**
	 * Constructs {@link BCcCustomerCarPoolEO}
	 */
	public BCcCustomerCarPoolEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCarPoolId();
	}

	/**
	 * @return the customerCarPoolId
	 */
	public BCcDataId getCustomerCarPoolId() {
		return customerCarPoolId;
	}

	/**
	 * @return the customerCarPoolProfile
	 */
	public BCcCustomerCarPoolProfileEO getCustomerCarPoolProfile() {
		return customerCarPoolProfile;
	}

	/**
	 * @param aCustomerCarPoolProfile the customerCarPoolProfile
	 */
	public void setCustomerCarPoolProfile(BCcCustomerCarPoolProfileEO aCustomerCarPoolProfile) {
		customerCarPoolProfile = aCustomerCarPoolProfile;
	}

	/**
	 * @return the carBrand
	 */
	public BCcCarBrandEO getCarBrand() {
		return carBrand;
	}

	/**
	 * @param aCarBrand the carBrand
	 */
	public void setCarBrand(BCcCarBrandEO aCarBrand) {
		carBrand = aCarBrand;
	}

	/**
	 * @return the total
	 */
	public boolean isTotal() {
		return isTotal;
	}

	/**
	 * @param aTotal the total
	 */
	public void setTotal(boolean aTotal) {
		isTotal = aTotal;
	}

	/**
	 * @return the otherCarBrands
	 */
	public boolean isOtherCarBrands() {
		return isOtherCarBrands;
	}

	/**
	 * @param aOtherCarBrands the otherCarBrands
	 */
	public void setOtherCarBrands(boolean aOtherCarBrands) {
		isOtherCarBrands = aOtherCarBrands;
	}

	/**
	 * @return the carSegment
	 */
	public BCcCarSegmentEO getCarSegment() {
		return carSegment;
	}

	/**
	 * @param aCarSegment the carSegment
	 */
	public void setCarSegment(BCcCarSegmentEO aCarSegment) {
		carSegment = aCarSegment;
	}

	/**
	 * @return the carCount
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @param aCarCount the carCount
	 */
	public void setCarCount(Integer aCarCount) {
		carCount = aCarCount;
	}
}
