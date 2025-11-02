package com.bcpraha.prj.psafs.dal.eo.dealer;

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
 * Title: {@link BCcUsedCarDealerTypeEO}
 * </p>
 * <p>
 * Description: Used car dealer type EO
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
@Table(name = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcUsedCarDealerTypeEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId usedCarDealerTypeId;

	@Nullable(BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_CODE_NULLABLE, length = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_CODE_LENGTH)
	private String usedCarDealerTypeCode;

	@Nullable(BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_NAME_NULLABLE, length = BCcgMetadata.LSY_USED_CAR_DEALER_TYPE_ENTITY.USED_CAR_DEALER_TYPE_NAME_LENGTH)
	private String usedCarDealerTypeName;

	/**
	 * Constructs {@link BCcUsedCarDealerTypeEO}
	 */
	public BCcUsedCarDealerTypeEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getUsedCarDealerTypeId();
	}

	/**
	 * @return the dealerStatusId
	 */
	public BCcDataId getUsedCarDealerTypeId() {
		return usedCarDealerTypeId;
	}
	
	@Override
	public BCcDataId getItemId() {
		return getUsedCarDealerTypeId();
	}

	/**
	 * @return the usedCarDealerTypeCode
	 */
	public String getUsedCarDealerTypeCode() {
		return usedCarDealerTypeCode;
	}

	@Override
	public String getItemCode() {
		return getUsedCarDealerTypeCode();
	}
	
	/**
	 * @param aUsedCarDealerTypeCode the usedCarDealerTypeCode to set
	 */
	public void setUsedCarDealerTypeCode(String aUsedCarDealerTypeCode) {
		usedCarDealerTypeCode = aUsedCarDealerTypeCode;
	}

	
	/**
	 * @return the usedCarDealerTypeName
	 */
	public String getUsedCarDealerTypeName() {
		return usedCarDealerTypeName;
	}

	@Override
	public String getItemName() {
		return getUsedCarDealerTypeName();
	}
	
	/**
	 * @param aUsedCarDealerTypeName the usedCarDealerTypeName to set
	 */
	public void setUsedCarDealerTypeName(String aUsedCarDealerTypeName) {
		usedCarDealerTypeName = aUsedCarDealerTypeName;
	}


}
