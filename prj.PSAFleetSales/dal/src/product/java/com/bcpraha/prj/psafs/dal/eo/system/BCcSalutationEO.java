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
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalutationEO}
 * </p>
 * <p>
 * Description: Dealer status EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 19:23:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.LSY_SALUTATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_SALUTATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_SALUTATION_ENTITY.SEQUENCE_NAME)
})
public class BCcSalutationEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_SALUTATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_ID_NULLABLE, unique = true)
	private BCcDataId salutationId;

	@Nullable(BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_CODE_NULLABLE, length = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_CODE_LENGTH)
	private String salutationCode;

	@Nullable(BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_NAME_NULLABLE, length = BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_NAME_LENGTH)
	private String salutationName;

	/**
	 * Constructs {@link BCcSalutationEO}
	 */
	public BCcSalutationEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getSalutationId();
	}

	/**
	 * @return the dealerStatusId
	 */
	public BCcDataId getSalutationId() {
		return salutationId;
	}

	
	@Override
	public BCcDataId getItemId() {
		return getSalutationId();
	}

	/**
	 * @return the salutationCode
	 */
	public String getSalutationCode() {
		return salutationCode;
	}

	@Override
	public String getItemCode() {
		return getSalutationCode();
	}
	
	/**
	 * @param aSalutationCode the salutationCode to set
	 */
	public void setSalutationCode(String aSalutationCode) {
		salutationCode = aSalutationCode;
	}

	
	/**
	 * @return the salutationName
	 */
	public String getSalutationName() {
		return salutationName;
	}

	@Override
	public String getItemName() {
		return getSalutationName();
	}
	
	/**
	 * @param aSalutationName the salutationName to set
	 */
	public void setSalutationName(String aSalutationName) {
		salutationName = aSalutationName;
	}

}
