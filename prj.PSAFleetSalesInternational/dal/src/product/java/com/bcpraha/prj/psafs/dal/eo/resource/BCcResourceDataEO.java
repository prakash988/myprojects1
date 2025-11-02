package com.bcpraha.prj.psafs.dal.eo.resource;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.resource.BCcResourceDataFormatTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcResourceDataEO}
 * </p>
 * <p>
 * Description:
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
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.SEQUENCE_NAME)
})
public class BCcResourceDataEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_ID_NULLABLE, unique = true)
	private BCcDataId resourceDataId;

	@Basic(fetch = FetchType.LAZY)
	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.BIN_RESOURCE_DATA_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.BIN_RESOURCE_DATA_NULLABLE)
	private byte[] binaryData;

	@Nullable(BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.TEXT_RESOURCE_DATA_NULLABLE)
	@Basic(fetch = FetchType.LAZY)
	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.TEXT_RESOURCE_DATA_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.TEXT_RESOURCE_DATA_NULLABLE)
	private String textData;

	@Nullable(BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_FORMAT_TYPE_NULLABLE)
	@Type(type = BCcResourceDataFormatTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_FORMAT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_FORMAT_TYPE_NULLABLE, length = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_FORMAT_TYPE_LENGTH)
	private BCnResourceDataFormatType resourceDataFormatType;

	@Nullable(BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.DATA_SIZE_NULLABLE)
	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.DATA_SIZE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.DATA_SIZE_NULLABLE)
	private Integer dataSize;

	@Nullable(BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.STORED_DATA_SIZE_NULLABLE)
	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.STORED_DATA_SIZE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.STORED_DATA_SIZE_NULLABLE)
	private Integer storedDataSize;

	/**
	 * Constructs {@link BCcResourceDataEO}
	 */
	public BCcResourceDataEO() {}

	@Override
	protected Object getBusinessKey() {
		return getResourceDataId();
	}

	/**
	 * @return the resourceDataId
	 */
	public BCcDataId getResourceDataId() {
		return resourceDataId;
	}

	/**
	 * @return the binaryData
	 */
	public byte[] getBinaryData() {
		return binaryData;
	}

	/**
	 * @param aBinaryData the binaryData to set
	 */
	public void setBinaryData(byte[] aBinaryData) {
		binaryData = aBinaryData;
	}

	/**
	 * @return the textData
	 */
	public String getTextData() {
		return textData;
	}

	/**
	 * @param aTextData the textData to set
	 */
	public void setTextData(String aTextData) {
		textData = aTextData;
	}

	/**
	 * @return the resourceDataFormatType
	 */
	public BCnResourceDataFormatType getResourceDataFormatType() {
		return resourceDataFormatType;
	}

	/**
	 * @param aResourceDataFormatType the resourceDataFormatType to set
	 */
	public void setResourceDataFormatType(BCnResourceDataFormatType aResourceDataFormatType) {
		resourceDataFormatType = aResourceDataFormatType;
	}

	/**
	 * @return the dataSize
	 */
	public Integer getDataSize() {
		return dataSize;
	}

	/**
	 * @param aDataSize the dataSize to set
	 */
	public void setDataSize(Integer aDataSize) {
		dataSize = aDataSize;
	}

	/**
	 * @return the storedDataSize
	 */
	public Integer getStoredDataSize() {
		return storedDataSize;
	}

	/**
	 * @param aStoredDataSize the storedDataSize to set
	 */
	public void setStoredDataSize(Integer aStoredDataSize) {
		storedDataSize = aStoredDataSize;
	}

}
