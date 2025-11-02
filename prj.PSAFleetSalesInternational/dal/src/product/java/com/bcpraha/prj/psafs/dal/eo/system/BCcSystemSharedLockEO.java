package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSystemSharedLockEO}
 * </p>
 * <p>
 * Description: The system shared lock EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 10:26
 */
@Entity
@Table(name = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SEQUENCE_NAME)
})
public class BCcSystemSharedLockEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SYSTEM_SHARED_LOCK_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SYSTEM_SHARED_LOCK_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SYSTEM_SHARED_LOCK_ID_NULLABLE, unique = true)
	private BCcDataId systemSharedLockId;

	@Nullable(BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SYSTEM_SHARED_LOCK_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SYSTEM_SHARED_LOCK_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SYSTEM_SHARED_LOCK_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SYSTEM_SHARED_LOCK_CODE_NULLABLE, length = BCcgMetadata.LSY_SYSTEM_SHARED_LOCK_ENTITY.SYSTEM_SHARED_LOCK_CODE_LENGTH)
	private String systemSharedLockCode;

	@Override
	protected Object getBusinessKey() {
		return getSystemSharedLockId();
	}

	/**
	 * @return the systemSharedLockId
	 */
	public BCcDataId getSystemSharedLockId() {
		return systemSharedLockId;
	}

	/**
	 * @return the systemSharedLockCode
	 */
	public String getSystemSharedLockCode() {
		return systemSharedLockCode;
	}
}
