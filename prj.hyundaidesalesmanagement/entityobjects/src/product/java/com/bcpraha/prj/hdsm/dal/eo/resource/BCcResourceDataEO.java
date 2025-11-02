package com.bcpraha.prj.hdsm.dal.eo.resource;

import com.bcpraha.prj.hdsm.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;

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
 * @version $Rev: 3176 $
 */

//@Entity
//@Table(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.ENTITY_NAME)
public class BCcResourceDataEO extends BCcCommonPersistentEO {

//	@Id
//	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.SEQUENCE_NAME)
//	@Type(type = BCcCommonDataIdBenutzerType.PATH, parameters = @Parameter(name = BCcCommonDataIdBenutzerType.ROOT_FIELD, value = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_ID_ROOT_PRIMARY_KEY))
//	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_ID_NULLABLE, unique = true)
	private Long resourceDataId;

//	@Basic(fetch = FetchType.LAZY)
//	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.BIN_RESOURCE_DATA_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.BIN_RESOURCE_DATA_NULLABLE)
	private byte[] binaryData;

//	@Basic(fetch = FetchType.LAZY)
//	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.TEXT_RESOURCE_DATA_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.TEXT_RESOURCE_DATA_NULLABLE)
	private String textData;

//	@Type(type = BCcResourceDataFormatTypeEnumUserType.PATH)
//	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_FORMAT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_FORMAT_TYPE_NULLABLE, length = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.RESOURCE_DATA_FORMAT_TYPE_LENGTH)
	private BCnResourceDataFormatType resourceDataFormatType;

//	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.DATA_SIZE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.DATA_SIZE_NULLABLE)
	private Integer dataSize;

//	@Column(name = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.STORED_DATA_SIZE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_DATA_ENTITY.STORED_DATA_SIZE_NULLABLE)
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
	public Long getResourceDataId() {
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

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
