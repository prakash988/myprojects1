package com.bcpraha.prj.psafs.bl.common.to.admin.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiExternalSystemConfigurationItemOTO}
 * </p>
 * <p>
 * Description: External system configuration item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.11.2022 8:27
 */
@PlTO(idProperty = "externalSystemConfigurationId")
@BlTO
public interface BCiExternalSystemConfigurationItemOTO extends BCiOutputDataObject {

	/**
	 * @return external system configuration
	 */
	BCcDataId getExternalSystemConfigurationId();

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Gets mandant.
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return external system code
	 */
	String getExternalSystemCode();

	/**
	 * @return external system name
	 */
	String getExternalSystemName();

	/**
	 * Gets external market code.
	 *
	 * @return external market code
	 */
	String getExternalMarketCode();

	/**
	 * Gets external mandant code.
	 *
	 * @return external mandant code
	 */
	String getExternalMandantCode();

	/**
	 * Gets external mandant subsidiary code.
	 *
	 * @return external mandant subsidiary code
	 */
	String getExternalMandantSubsidiaryCode();

	/**
	 * Gets isExternalSystemSupported.
	 *
	 * @return isExternalSystemSupported
	 */
	boolean isExternalSystemSupported();

	/**
	 * Gets isImportSupported.
	 *
	 * @return isImportSupported
	 */
	boolean isImportSupported();

	/**
	 * Gets isExportSupported.
	 *
	 * @return isExportSupported
	 */
	boolean isExportSupported();

	/**
	 * Gets isExportProcessingSupported.
	 *
	 * @return isExportProcessingSupported
	 */
	boolean isExportProcessingSupported();

	/**
	 * Gets export file name pattern.
	 *
	 * @return export file name pattern
	 */
	String getExportFileNamePattern();
}
