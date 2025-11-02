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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarPoolEO}
 * </p>
 * <p>
 * Description: The protocol request car pool EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.12.2020 21:55:00
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestCarPoolEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.PROTOCOL_REQUEST_CAR_POOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.PROTOCOL_REQUEST_CAR_POOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.PROTOCOL_REQUEST_CAR_POOL_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestCarPoolId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.PROTOCOL_REQUEST_CAR_POOL_PROFILE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.PROTOCOL_REQUEST_CAR_POOL_PROFILE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.PROTOCOL_REQUEST_CAR_POOL_PROFILE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.PROTOCOL_REQUEST_CAR_POOL_PROFILE_ID_NULLABLE)
	private BCcProtocolRequestCarPoolProfileEO protocolRequestCarPoolProfile;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.CAR_BRAND_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.CAR_BRAND_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.CAR_BRAND_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.CAR_BRAND_ID_NULLABLE)
	private BCcCarBrandEO carBrand;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.CAR_BRAND_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.CAR_BRAND_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.CAR_BRAND_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.CAR_BRAND_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.CAR_BRAND_NAME_LENGTH)
	private String carBrandName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.PASSENGER_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.PASSENGER_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.PASSENGER_CAR_COUNT_NULLABLE)
	private Integer passengerCarCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.COMMERCIAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.COMMERCIAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.COMMERCIAL_CAR_COUNT_NULLABLE)
	private Integer commercialCarCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.TOTAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.TOTAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY.TOTAL_CAR_COUNT_NULLABLE)
	private Integer totalCarCount;

	/**
	 * Constructs {@link BCcProtocolRequestCarPoolEO}
	 */
	public BCcProtocolRequestCarPoolEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestCarPoolId();
	}

	/**
	 * @return protocol request car pool ID
	 */
	public BCcDataId getProtocolRequestCarPoolId() {
		return protocolRequestCarPoolId;
	}

	/**
	 * @return the protocolRequestCarPoolProfile
	 */
	public BCcProtocolRequestCarPoolProfileEO getProtocolRequestCarPoolProfile() {
		return protocolRequestCarPoolProfile;
	}

	/**
	 * @param aProtocolRequestCarPoolProfile the protocolRequestCarPoolProfile
	 */
	public void setProtocolRequestCarPoolProfile(BCcProtocolRequestCarPoolProfileEO aProtocolRequestCarPoolProfile) {
		protocolRequestCarPoolProfile = aProtocolRequestCarPoolProfile;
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
	 * @return the passengerCarCount
	 */
	public Integer getPassengerCarCount() {
		return passengerCarCount;
	}

	/**
	 * @param aPassengerCarCount the passengerCarCount
	 */
	public void setPassengerCarCount(Integer aPassengerCarCount) {
		passengerCarCount = aPassengerCarCount;
	}

	/**
	 * @return the commercialCarCount
	 */
	public Integer getCommercialCarCount() {
		return commercialCarCount;
	}

	/**
	 * @param aCommercialCarCount the commercialCarCount
	 */
	public void setCommercialCarCount(Integer aCommercialCarCount) {
		commercialCarCount = aCommercialCarCount;
	}

	/**
	 * @return the totalCarCount
	 */
	public Integer getTotalCarCount() {
		return totalCarCount;
	}

	/**
	 * @param aTotalCarCount the totalCarCount
	 */
	public void setTotalCarCount(Integer aTotalCarCount) {
		totalCarCount = aTotalCarCount;
	}
}
