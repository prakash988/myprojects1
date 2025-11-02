package com.bcpraha.prj.sdbp.dal.eo.system;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTransshipPointEO}
 * </p>
 * <p>
 * Description: Transship point
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.05.2021 10:07
 */
@Entity
@Table(name = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.SEQUENCE_NAME)
})
public class BCcTransshipPointEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_ID_NULLABLE, unique = true)
	private BCcDataId transshipPointId;

	@Nullable(BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_CODE_NULLABLE, length = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_CODE_LENGTH)
	private String transshipPointCode;

	@Nullable(BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_NAME_NULLABLE, length = BCcgMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_NAME_LENGTH)
	private String transshipPointName;

	/**
	 * {@link BCcTransshipPointEO}
	 */
	public BCcTransshipPointEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getTransshipPointId();
	}

	/**
	 * Gets transship point id.
	 *
	 * @return the transship point id
	 */
	public BCcDataId getTransshipPointId() {
		return transshipPointId;
	}

	/**
	 * Gets transship point code.
	 *
	 * @return the transship point code
	 */
	public String getTransshipPointCode() {
		return transshipPointCode;
	}

	/**
	 * Sets transship point code.
	 *
	 * @param aTransshipPointCode the transship point code
	 */
	public void setTransshipPointCode(String aTransshipPointCode) {
		transshipPointCode = aTransshipPointCode;
	}

	/**
	 * Gets transship point name.
	 *
	 * @return the transship point name
	 */
	public String getTransshipPointName() {
		return transshipPointName;
	}

	/**
	 * Sets transship point name.
	 *
	 * @param aTransshipPointName the transship point name
	 */
	public void setTransshipPointName(String aTransshipPointName) {
		transshipPointName = aTransshipPointName;
	}
}
