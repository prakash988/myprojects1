package com.bcpraha.prj.hdsm.dal.eo.extsys;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCiLibraryItemEO;

/**
 * <p>
 * Title: {@link BCcExternalSystemEO}
 * </p>
 * <p>
 * Description: External system EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 27.2.2013 19:29:58
 * @version $Rev: 100 $
 */
/*
@Entity
@Table(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.SEQUENCE_NAME)
})
*/
public class BCcExternalSystemEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

//	@Id
//	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.SEQUENCE_NAME)
//	@Type(type = BCcCommonDataIdBenutzerType.PATH, parameters = @Parameter(name = BCcCommonDataIdBenutzerType.ROOT_FIELD, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY))
//	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE, unique = true)
	private Long externalSystemId;

//	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_NULLABLE)
//	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_LENGTH)
//	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_LENGTH)
	private String externalSystemCode;

//	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_NULLABLE)
//	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_LENGTH)
//	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_LENGTH)
	private String externalSystemName;

	/**
	 * Constructs {@link BCcExternalSystemEO}
	 */
	public BCcExternalSystemEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalSystemId();
	}

	/**
	 * @return the externalSystemId
	 */
	public Long getExternalSystemId() {
		return externalSystemId;
	}

	@Override
	public Long getItemId() {
		return getExternalSystemId();
	}

	/**
	 * @return the externalSystemCode
	 */
	public String getExternalSystemCode() {
		return externalSystemCode;
	}

	@Override
	public String getItemCode() {
		return getExternalSystemCode();
	}

	/**
	 * @param aExternalSystemCode the externalSystemCode to set
	 */
	public void setExternalSystemCode(String aExternalSystemCode) {
		externalSystemCode = aExternalSystemCode;
	}

	/**
	 * @return the externalSystemName
	 */
	public String getExternalSystemName() {
		return externalSystemName;
	}

	@Override
	public String getItemName() {
		return getExternalSystemName();
	}

	/**
	 * @param aExternalSystemName the externalSystemName to set
	 */
	public void setExternalSystemName(String aExternalSystemName) {
		externalSystemName = aExternalSystemName;
	}

}
