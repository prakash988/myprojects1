package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionData}
 * </p>
 * <p>
 * Description: Protocol Base Condition Backup
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2021 8:42
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcProtocolBaseConditionData implements BCiCommercialPolicyData {

	private String protocolBaseConditionCode;
	private String protocolBaseConditionName;
	private String protocolTypeCode;
	private String carModelSetCode;
	private Date validSince;
	private Date validUntil;
	private BCnProtocolBaseConditionState state;
	private BCnDataOriginType originType;
	private String documentName;
	private String documentComment;
	private String documentFileName;
	private String documentData;
	private BCnDiscountType defaultDiscountType;

	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.PROTOCOL_BASE_CONDITION;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnProtocolCommercialPolicyBackupDataType aDataType) {
		/* !!! Do not remove !!! */
	}

	/**
	 * Gets protocol base condition code.
	 *
	 * @return the protocol base condition code
	 */
	@CSVColumnMapping(names = "protocolBaseConditionCode", ord = 2)
	public String getProtocolBaseConditionCode() {
		return protocolBaseConditionCode;
	}

	/**
	 * Sets protocol base condition code.
	 *
	 * @param aProtocolBaseConditionCode the a protocol base condition code
	 */
	public void setProtocolBaseConditionCode(String aProtocolBaseConditionCode) {
		protocolBaseConditionCode = aProtocolBaseConditionCode;
	}

	/**
	 * Gets protocol base condition name.
	 *
	 * @return the protocol base condition name
	 */
	@CSVColumnMapping(names = "protocolBaseConditionName", ord = 3)
	public String getProtocolBaseConditionName() {
		return protocolBaseConditionName;
	}

	/**
	 * Sets protocol base condition name.
	 *
	 * @param aProtocolBaseConditionName the a protocol base condition name
	 */
	public void setProtocolBaseConditionName(String aProtocolBaseConditionName) {
		protocolBaseConditionName = aProtocolBaseConditionName;
	}

	/**
	 * Gets protocol type code.
	 *
	 * @return the protocol type code
	 */
	@CSVColumnMapping(names = "protocolTypeCode", ord = 4)
	public String getProtocolTypeCode() {
		return protocolTypeCode;
	}

	/**
	 * Sets protocol type code.
	 *
	 * @param aProtocolType the a protocol type
	 */
	public void setProtocolTypeCode(String aProtocolType) {
		protocolTypeCode = aProtocolType;
	}

	/**
	 * Gets car model set code.
	 *
	 * @return the car model set code
	 */
	@CSVColumnMapping(names = "carModelSetCode", ord = 5)
	public String getCarModelSetCode() {
		return carModelSetCode;
	}

	/**
	 * Sets car model set code.
	 *
	 * @param aCarModelSet the a car model set
	 */
	public void setCarModelSetCode(String aCarModelSet) {
		carModelSetCode = aCarModelSet;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "validSince", metadata = "dd-M-yyyy hh:mm:ss", ord = 6)
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Sets valid since.
	 *
	 * @param aValidSince the a valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "validUntil", metadata = "dd-M-yyyy hh:mm:ss", ord = 7)
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Sets valid until.
	 *
	 * @param aValidUntil the a valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * Gets state.
	 *
	 * @return the state
	 */
	@CSVColumnMapping(names = "state", ord = 8)
	public BCnProtocolBaseConditionState getState() {
		return state;
	}

	/**
	 * Sets state.
	 *
	 * @param aState the a state
	 */
	public void setState(BCnProtocolBaseConditionState aState) {
		state = aState;
	}

	/**
	 * Gets origin type.
	 *
	 * @return the origin type
	 */
	@CSVColumnMapping(names = "originType", ord = 9)
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * Sets origin type.
	 *
	 * @param aOriginType the a origin type
	 */
	public void setOriginType(BCnDataOriginType aOriginType) {
		originType = aOriginType;
	}

	/**
	 * Gets document name.
	 *
	 * @return the document name
	 */
	@CSVColumnMapping(names = "documentname", ord = 10)
	public String getDocumentName() {
		return documentName;
	}

	/**
	 * Sets document name.
	 *
	 * @param aDocumentName the a document name
	 */
	public void setDocumentName(String aDocumentName) {
		documentName = aDocumentName;
	}

	/**
	 * Gets document comment.
	 *
	 * @return the document comment
	 */
	@CSVColumnMapping(names = "documentComment", ord = 11)
	public String getDocumentComment() {
		return documentComment;
	}

	/**
	 * Sets document comment.
	 *
	 * @param aDocumentComment the a document comment
	 */
	public void setDocumentComment(String aDocumentComment) {
		documentComment = aDocumentComment;
	}

	/**
	 * Gets document file name.
	 *
	 * @return the document file name
	 */
	@CSVColumnMapping(names = "documentFileName", ord = 12)
	public String getDocumentFileName() {
		return documentFileName;
	}

	/**
	 * Sets document file name.
	 *
	 * @param aDocumentFileName the a document file name
	 */
	public void setDocumentFileName(String aDocumentFileName) {
		documentFileName = aDocumentFileName;
	}

	/**
	 * Gets document data.
	 *
	 * @return the document data
	 */
	@CSVColumnMapping(names = "documentData", ord = 13)
	public String getDocumentData() {
		return documentData;
	}

	/**
	 * Sets document data.
	 *
	 * @param aDocumentData the a document data
	 */
	public void setDocumentData(String aDocumentData) {
		documentData = aDocumentData;
	}

	/**
	 * Gets the default discount type.
	 *
	 * @return the default discount type
	 */
	@CSVColumnMapping(names = "defaultDiscountType", ord = 14)
	public BCnDiscountType getDefaultDiscountType() {
		return defaultDiscountType;
	}

	/**
	 * @param aDefaultDiscountType the defaultDiscountType
	 */
	public void setDefaultDiscountType(BCnDiscountType aDefaultDiscountType) {
		defaultDiscountType = aDefaultDiscountType;
	}

}
