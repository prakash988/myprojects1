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
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.SEQUENCE_NAME)
})
public class BCcResourceDataEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_ID_NULLABLE, unique = true)
	private BCcDataId fResourceDataId;

	@Basic(fetch = FetchType.LAZY)
	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.BIN_RESOURCE_DATA_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.BIN_RESOURCE_DATA_NULLABLE)
	private byte[] fBinaryData;

	@Basic(fetch = FetchType.LAZY)
	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.TEXT_RESOURCE_DATA_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.TEXT_RESOURCE_DATA_NULLABLE)
	private String fTextData;

	@Type(type = BCcResourceDataFormatTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_FORMAT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_FORMAT_TYPE_NULLABLE, length = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_FORMAT_TYPE_LENGTH)
	private BCnResourceDataFormatType resourceDataFormatType;

	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.DATA_SIZE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.DATA_SIZE_NULLABLE)
	private Integer fDataSize;

	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.STORED_DATA_SIZE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.STORED_DATA_SIZE_NULLABLE)
	private Integer fStoredDataSize;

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
		return fResourceDataId;
	}

	/**
	 * @return the binaryData
	 */
	public byte[] getBinaryData() {
		return fBinaryData;
	}

	/**
	 * @param aBinaryData the binaryData to set
	 */
	public void setBinaryData(byte[] aBinaryData) {
		fBinaryData = aBinaryData;
	}

	/**
	 * @return the textData
	 */
	public String getTextData() {
		return fTextData;
	}

	/**
	 * @param aTextData the textData to set
	 */
	public void setTextData(String aTextData) {
		fTextData = aTextData;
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
		return fDataSize;
	}

	/**
	 * @param aDataSize the dataSize to set
	 */
	public void setDataSize(Integer aDataSize) {
		fDataSize = aDataSize;
	}

	/**
	 * @return the storedDataSize
	 */
	public Integer getStoredDataSize() {
		return fStoredDataSize;
	}

	/**
	 * @param aStoredDataSize the storedDataSize to set
	 */
	public void setStoredDataSize(Integer aStoredDataSize) {
		fStoredDataSize = aStoredDataSize;
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
