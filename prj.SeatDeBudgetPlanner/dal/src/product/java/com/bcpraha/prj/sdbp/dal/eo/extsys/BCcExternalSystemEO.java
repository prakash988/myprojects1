package com.bcpraha.prj.sdbp.dal.eo.extsys;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemEO}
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
 * @version $Rev: 705 $
 * @date 11.11.2014 10:45:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalSystemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE, unique = true)
	private BCcDataId externalSystemId;

	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_LENGTH)
	private String externalSystemCode;

	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_LENGTH)
	private String externalSystemName;

	/**
	 * Constructs {@link com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemEO}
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
	public BCcDataId getExternalSystemId() {
		return externalSystemId;
	}

	/**
	 * @return the externalSystemCode
	 */
	public String getExternalSystemCode() {
		return externalSystemCode;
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

	/**
	 * @param aExternalSystemName the externalSystemName to set
	 */
	public void setExternalSystemName(String aExternalSystemName) {
		externalSystemName = aExternalSystemName;
	}

}
