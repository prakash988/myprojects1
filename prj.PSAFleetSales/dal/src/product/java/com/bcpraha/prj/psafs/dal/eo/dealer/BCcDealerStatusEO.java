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
 * Title: {@link BCcDealerStatusEO}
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
@Table(name = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.SEQUENCE_NAME)
})
public class BCcDealerStatusEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.DEALER_STATUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.DEALER_STATUS_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.DEALER_STATUS_ID_NULLABLE, unique = true)
	private BCcDataId dealerStatusId;

	@Nullable(BCcgMetadata.LSY_DEALER_STATUS_ENTITY.STATUS_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.STATUS_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.STATUS_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.STATUS_CODE_NULLABLE, length = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.STATUS_CODE_LENGTH)
	private String statusCode;

	@Nullable(BCcgMetadata.LSY_DEALER_STATUS_ENTITY.STATUS_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.STATUS_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.STATUS_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.STATUS_NAME_NULLABLE, length = BCcgMetadata.LSY_DEALER_STATUS_ENTITY.STATUS_NAME_LENGTH)
	private String statusName;

	/**
	 * Constructs {@link BCcDealerStatusEO}
	 */
	public BCcDealerStatusEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getDealerStatusId();
	}

	/**
	 * @return the dealerStatusId
	 */
	public BCcDataId getDealerStatusId() {
		return dealerStatusId;
	}

	@Override
	public BCcDataId getItemId() {
		return getDealerStatusId();
	}

	/**
	 * @return the statusCode
	 */
	public String getStatusCode() {
		return statusCode;
	}

	@Override
	public String getItemCode() {
		return getStatusCode();
	}
	
	/**
	 * @param aStatusCode the statusCode to set
	 */
	public void setStatusCode(String aStatusCode) {
		statusCode = aStatusCode;
	}

	/**
	 * @return the statusName
	 */
	public String getStatusName() {
		return statusName;
	}

	@Override
	public String getItemName() {
		return getStatusName();
	}
	
	/**
	 * @param aStatusName the statusName to set
	 */
	public void setStatusName(String aStatusName) {
		statusName = aStatusName;
	}

}
