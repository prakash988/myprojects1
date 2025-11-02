package com.bcpraha.prj.psafs.bl.core.extsys.dialog.car;

/**
 * <p>
 * Title: {@link BCcDialogDataIdentification}
 * </p>
 * <p>
 * Description: The DIALOG data identification
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 19. 11. 2015 15:01:29
 * @version $Rev$
 */
public class BCcDialogDataIdentification implements BCiDialogDataIdentification {

	private String fileName;
	private BCnExternalDialogDataIdentificationType dataIdentificationType;
	private BCnExternalDialogDataOperationType operationType;
	private String carIdentification;

	@Override
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param aFileName the fileName to set
	 */
	public void setFileName(String aFileName) {
		fileName = aFileName;
	}

	@Override
	public BCnExternalDialogDataIdentificationType getDataIdentificationType() {
		return dataIdentificationType;
	}

	/**
	 * @param aDataIdentificationType the dataIdentificationType to set
	 */
	public void setDataIdentificationType(BCnExternalDialogDataIdentificationType aDataIdentificationType) {
		dataIdentificationType = aDataIdentificationType;
	}

	@Override
	public BCnExternalDialogDataOperationType getOperationType() {
		return operationType;
	}

	/**
	 * @param aOperationType the operationType to set
	 */
	public void setOperationType(BCnExternalDialogDataOperationType aOperationType) {
		operationType = aOperationType;
	}

	@Override
	public String getCarIdentification() {
		return carIdentification;
	}

	/**
	 * @param aCarIdentification the car identification to set
	 */
	public void setCarIdentification(String aCarIdentification) {
		carIdentification = aCarIdentification;
	}

	@Override
	public String getPosition() {
		return null;
	}

}
