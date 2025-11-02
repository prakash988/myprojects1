package com.bcpraha.prj.psafs.dal.eo.extsys;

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
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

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

@Entity
@Table(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalSystemEO extends BCcCommonPersistentEO implements BCiMandantDependentEO, BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE, unique = true)
	private BCcDataId externalSystemId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_LENGTH)
	private String externalSystemCode;

	@Nullable(BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_NULLABLE, length = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_LENGTH)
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
	public BCcDataId getExternalSystemId() {
		return externalSystemId;
	}

	@Override
	public BCcDataId getItemId() {
		return getExternalSystemId();
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}
	
	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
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
