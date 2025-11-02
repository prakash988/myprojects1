package com.bcpraha.prj.sdsc.dal.eo.system;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDistrictEO}
 * </p>
 * <p>
 * Description: District EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/21/2018 1:58 PM
 */
@Entity
@Table(name = BCcgMetadata.DSY_DISTRICT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_DISTRICT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_DISTRICT_ENTITY.SEQUENCE_NAME)
})
public class BCcDistrictEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_DISTRICT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_ID_NULLABLE, unique = true)
	private BCcDataId districtId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DISTRICT_ENTITY.REGION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DISTRICT_ENTITY.REGION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DISTRICT_ENTITY.REGION_ID_NULLABLE)
	private BCcRegionEO region;

	@Nullable(BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_CODE_NULLABLE, length = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_CODE_LENGTH)
	private String districtCode;

	@Nullable(BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_NAME_NULLABLE, length = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_NAME_LENGTH)
	private String districtName;

	@Nullable(BCcgMetadata.DSY_DISTRICT_ENTITY.EXTERNAL_DISTRICT_ID_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DISTRICT_ENTITY.EXTERNAL_DISTRICT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DISTRICT_ENTITY.EXTERNAL_DISTRICT_ID_NULLABLE)
	private Long externalDistrictIdent;

	/**
	 * Construct {@link BCcDistrictEO}
	 */
	public BCcDistrictEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getDistrictId();
	}

	/**
	 * @return the districtId
	 */
	public BCcDataId getDistrictId() {
		return districtId;
	}

	/**
	 * @return the Region
	 */
	public BCcRegionEO getRegion() {
		return region;
	}

	/**
	 * @param aRegion the Region to set
	 */
	public void setRegion(BCcRegionEO aRegion) {
		region = aRegion;
	}

	/**
	 * @return the districtCode
	 */
	public String getDistrictCode() {
		return districtCode;
	}

	/**
	 * @param aDistrictCode the districtCode to set
	 */
	public void setDistrictCode(String aDistrictCode) {
		districtCode = aDistrictCode;
	}

	/**
	 * @return the districtName
	 */
	public String getDistrictName() {
		return districtName;
	}

	/**
	 * @param aDistrictName the districtName to set
	 */
	public void setDistrictName(String aDistrictName) {
		districtName = aDistrictName;
	}

	/**
	 * @return the externalDistrictId
	 */
	public Long getExternalDistrictIdent() {
		return externalDistrictIdent;
	}

	/**
	 * @param aExternalDistrictId the externalDistrictId to set
	 */
	public void setExternalDistrictIdent(Long aExternalDistrictId) {
		externalDistrictIdent = aExternalDistrictId;
	}
}
