package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSolicitationCarPoolTypeUserEnumType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationCarPoolEO}
 * </p>
 * <p>
 * Description: Protocol solicitation car pool EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.03.2023 16:48
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolSolicitationCarPoolEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.PROTOCOL_SOLICITATION_CAR_POOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.PROTOCOL_SOLICITATION_CAR_POOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.PROTOCOL_SOLICITATION_CAR_POOL_ID_NULLABLE, unique = true)
	private BCcDataId protocolSolicitationCarPoolId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.PROTOCOL_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	private BCcProtocolSolicitationEO protocolSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_POOL_TYPE_NULLABLE)
	@Type(type = BCcProtocolSolicitationCarPoolTypeUserEnumType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_POOL_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_POOL_TYPE_NULLABLE)
	private BCnProtocolSolicitationCarPoolType carPoolType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_BRAND_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_BRAND_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_BRAND_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_BRAND_ID_NULLABLE)
	private BCcCarBrandEO carBrand;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_BRAND_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_BRAND_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_BRAND_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_BRAND_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_BRAND_NAME_LENGTH)
	private String carBrandName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.IS_TOTAL_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.IS_TOTAL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.IS_TOTAL_NULLABLE)
	private boolean isTotal;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.IS_OTHER_CAR_BRANDS_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.IS_OTHER_CAR_BRANDS_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.IS_OTHER_CAR_BRANDS_NULLABLE)
	private boolean isOtherCarBrands;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	private BCcCarSegmentEO carSegment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	/**
	 * Instantiates a new B cc protocol solicitation car pool eo.
	 */
	public BCcProtocolSolicitationCarPoolEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return null;
	}

	/**
	 * Gets protocol solicitation car pool id.
	 *
	 * @return the protocol solicitation car pool id
	 */
	public BCcDataId getProtocolSolicitationCarPoolId() {
		return protocolSolicitationCarPoolId;
	}

	/**
	 * Gets protocol solicitation.
	 *
	 * @return the protocol solicitation
	 */
	public BCcProtocolSolicitationEO getProtocolSolicitation() {
		return protocolSolicitation;
	}

	/**
	 * Sets protocol solicitation.
	 *
	 * @param aProtocolSolicitation the protocol solicitation
	 */
	public void setProtocolSolicitation(BCcProtocolSolicitationEO aProtocolSolicitation) {
		protocolSolicitation = aProtocolSolicitation;
	}

	/**
	 * Gets car pool type.
	 *
	 * @return the car pool type
	 */
	public BCnProtocolSolicitationCarPoolType getCarPoolType() {
		return carPoolType;
	}

	/**
	 * Sets car pool type.
	 *
	 * @param aCarPoolType the car pool type
	 */
	public void setCarPoolType(BCnProtocolSolicitationCarPoolType aCarPoolType) {
		carPoolType = aCarPoolType;
	}

	/**
	 * Gets car brand.
	 *
	 * @return the car brand
	 */
	public BCcCarBrandEO getCarBrand() {
		return carBrand;
	}

	/**
	 * Sets car brand.
	 *
	 * @param aCarBrand the car brand
	 */
	public void setCarBrand(BCcCarBrandEO aCarBrand) {
		carBrand = aCarBrand;
	}

	/**
	 * @return the carBrandName
	 */
	public String getCarBrandName() {
		return carBrandName;
	}

	/**
	 * @param aCarBrandName the carBrandName
	 */
	public void setCarBrandName(String aCarBrandName) {
		carBrandName = aCarBrandName;
	}

	/**
	 * Is total boolean.
	 *
	 * @return the boolean
	 */
	public boolean isTotal() {
		return isTotal;
	}

	/**
	 * Sets total.
	 *
	 * @param aTotal the total
	 */
	public void setTotal(boolean aTotal) {
		isTotal = aTotal;
	}

	/**
	 * Is other car brands boolean.
	 *
	 * @return the boolean
	 */
	public boolean isOtherCarBrands() {
		return isOtherCarBrands;
	}

	/**
	 * Sets other car brands.
	 *
	 * @param aOtherCarBrands the other car brands
	 */
	public void setOtherCarBrands(boolean aOtherCarBrands) {
		isOtherCarBrands = aOtherCarBrands;
	}

	/**
	 * Gets car segment.
	 *
	 * @return the car segment
	 */
	public BCcCarSegmentEO getCarSegment() {
		return carSegment;
	}

	/**
	 * Sets car segment.
	 *
	 * @param aCarSegment the car segment
	 */
	public void setCarSegment(BCcCarSegmentEO aCarSegment) {
		carSegment = aCarSegment;
	}

	/**
	 * Gets car count.
	 *
	 * @return the car count
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * Sets car count.
	 *
	 * @param aCarCount the car count
	 */
	public void setCarCount(Integer aCarCount) {
		carCount = aCarCount;
	}
}
