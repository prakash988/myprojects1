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
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancingTypeEO}
 * </p>
 * <p>
 * Description: Financing type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev: 100 $
 */

@Entity
@Table(name = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancingTypeEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId financingTypeId;

	@Nullable(BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_CODE_NULLABLE, length = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_CODE_LENGTH)
	private String financingTypeCode;

	@Nullable(BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_NAME_NULLABLE, length = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.FINANCING_TYPE_NAME_LENGTH)
	private String financingTypeName;

	@Nullable(BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.IS_FINANCING_PROVIDER_NECESSARY_NULLABLE)
	@Column(name = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.IS_FINANCING_PROVIDER_NECESSARY_FIELD_NAME, nullable = BCcgMetadata.LSY_FINANCING_TYPE_ENTITY.IS_FINANCING_PROVIDER_NECESSARY_NULLABLE)
	private boolean isFinancingProviderNecessary;
	
	/**
	 * Constructs {@link BCcFinancingTypeEO}
	 */
	public BCcFinancingTypeEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getFinancingTypeId();
	}

	@Override
	public BCcDataId getItemId() {
		return getFinancingTypeId();
	}

	@Override
	public String getItemCode() {
		return getFinancingTypeCode();
	}

	@Override
	public String getItemName() {
		return getFinancingTypeName();
	}

	/**
	 * @return the financingTypeId
	 */
	public BCcDataId getFinancingTypeId() {
		return financingTypeId;
	}
	
	/**
	 * @return the financingTypeCode
	 */
	public String getFinancingTypeCode() {
		return financingTypeCode;
	}

	/**
	 * @return the financingTypeName
	 */
	public String getFinancingTypeName() {
		return financingTypeName;
	}

	/**
	 * @return the isFinancingProviderNecessary
	 */
	public boolean isFinancingProviderNecessary() {
		return isFinancingProviderNecessary;
	}

	/**
	 * @return indicates whether the financing type is leasing
	 */
	public boolean isLeasing() {
		return BCsObjectUtils.objectsEqual(financingTypeCode, "L");
	}
	
}
