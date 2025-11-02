package com.bcpraha.prj.sdsc.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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
 * Title: {@link BCcRegionEO}
 * </p>
 * <p>
 * Description: Region EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/21/2018 2:14 PM
 */
@Entity
@Table(name = BCcgMetadata.DSY_REGION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_REGION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_REGION_ENTITY.SEQUENCE_NAME)
})
public class BCcRegionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_REGION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_REGION_ENTITY.REGION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_REGION_ENTITY.REGION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_REGION_ENTITY.REGION_ID_NULLABLE, unique = true)
	private BCcDataId regionId;

	@Nullable(BCcgMetadata.DSY_REGION_ENTITY.REGION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_REGION_ENTITY.REGION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSY_REGION_ENTITY.REGION_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_REGION_ENTITY.REGION_CODE_NULLABLE, length = BCcgMetadata.DSY_REGION_ENTITY.REGION_CODE_LENGTH)
	private String regionCode;

	@Nullable(BCcgMetadata.DSY_REGION_ENTITY.REGION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_REGION_ENTITY.REGION_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_REGION_ENTITY.REGION_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_REGION_ENTITY.REGION_NAME_NULLABLE, length = BCcgMetadata.DSY_REGION_ENTITY.REGION_NAME_LENGTH)
	private String regionName;

	@Nullable(BCcgMetadata.DSY_REGION_ENTITY.EXTERNAL_REGION_ID_NULLABLE)
	@Column(name = BCcgMetadata.DSY_REGION_ENTITY.EXTERNAL_REGION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_REGION_ENTITY.EXTERNAL_REGION_ID_NULLABLE)
	private Long externalRegionIdent;

	/**
	 * Constructs {@link BCcRegionEO}
	 */
	public BCcRegionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getRegionId();
	}

	/**
	 * @return the regionId
	 */
	public BCcDataId getRegionId() {
		return regionId;
	}

	/**
	 * @return the regionCode
	 */
	public String getRegionCode() {
		return regionCode;
	}

	/**
	 * @param aRegionCode the regionCode to set
	 */
	public void setRegionCode(String aRegionCode) {
		regionCode = aRegionCode;
	}

	/**
	 * @return the regionName
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * @param aRegionName the regionName to set
	 */
	public void setRegionName(String aRegionName) {
		regionName = aRegionName;
	}

	/**
	 * @return the externalRegionId
	 */
	public Long getExternalRegionIdent() {
		return externalRegionIdent;
	}

	/**
	 * @param aExternalRegionId the externalRegionId to set
	 */
	public void setExternalRegionIdent(Long aExternalRegionId) {
		externalRegionIdent = aExternalRegionId;
	}
}
