package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcMandantEO}</p>
 * <p>Description: Mandant EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 15:58:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.LSY_MANDANT_ENTITY.ENTITY_NAME)
public class BCcMandantEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Column(name = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_CODE_NULLABLE, length = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_CODE_LENGTH, insertable = false, updatable = false)
	private String mandantCode;

	@Column(name = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_NAME_NULLABLE, length = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_NAME_LENGTH, insertable = false, updatable = false)
	private String mandantName;

	@Type(type=BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_CODE_NULLABLE, length = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_CODE_LENGTH, insertable = false, updatable = false)
	private BCnMandant mandant;
	
	/**
	 * Constructs {@link BCcMandantEO}
	 */
	public BCcMandantEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getMandantId();
	}

	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}
	
	@Override
	public BCcDataId getItemId() {
		return getMandantId();
	}

	/**
	 * @return the mandantCode
	 */
	public String getMandantCode() {
		return mandantCode;
	}

	@Override
	public String getItemCode() {
		return getMandantCode();
	}

	/**
	 * @return the mandantName
	 */
	public String getMandantName() {
		return mandantName;
	}

	@Override
	public String getItemName() {
		return getMandantName();
	}
	
	/**
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}
	
}
