package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemConfigurationDetailOTO}
 * </p>
 * <p>
 * Description: External system configuration detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.11.2022 8:36
 */
@PlTO
@BlTO
public interface BCiExternalSystemConfigurationDetailOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiVersionable {

	/**
	 * @return external system configuration id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_CONFIGURATION_ID_NULLABLE)
	BCcDataId getExternalSystemConfigurationId();

	/**
	 * @return external system name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_CODE_NULLABLE)
	String getExternalSystemCode();

	/**
	 * @return external system name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_NAME_NULLABLE)
	String getExternalSystemName();

	/**
	 * Gets external market code.
	 *
	 * @return external market code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MARKET_CODE_NULLABLE)
	String getExternalMarketCode();

	/**
	 * Gets external mandant code.
	 *
	 * @return external mandant code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_CODE_NULLABLE)
	String getExternalMandantCode();

	/**
	 * Gets external mandant subsidiary code.
	 *
	 * @return external mandant subsidiary code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_MANDANT_SUBSIDIARY_CODE_NULLABLE)
	String getExternalMandantSubsidiaryCode();

	/**
	 * Gets isExternalSystemSupported.
	 *
	 * @return isExternalSystemSupported
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXTERNAL_SYSTEM_SUPPORTED_NULLABLE)
	Boolean isExternalSystemSupported();

	/**
	 * Gets isImportSupported.
	 *
	 * @return isImportSupported
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_IMPORT_SUPPORTED_NULLABLE)
	Boolean isImportSupported();

	/**
	 * Gets isExportSupported.
	 *
	 * @return isExportSupported
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXPORT_SUPPORTED_NULLABLE)
	Boolean isExportSupported();

	/**
	 * Gets isExportProcessingSupported.
	 *
	 * @return isExportProcessingSupported
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.IS_EXPORT_PROCESSING_SUPPORTED_NULLABLE)
	Boolean isExportProcessingSupported();

	/**
	 * Gets export file name pattern.
	 *
	 * @return export file name pattern
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXPORT_FILE_NAME_PATTERN_NULLABLE)
	String getExportFileNamePattern();
}
