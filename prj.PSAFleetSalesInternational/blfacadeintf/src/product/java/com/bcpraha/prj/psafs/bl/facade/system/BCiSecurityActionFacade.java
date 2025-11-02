package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSecurityActionGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSecurityActionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSecurityActionGridConfigurationOTO;

/**
 * <p>
 * Title: {@link BCiSecurityActionFacade}
 * </p>
 * <p>
 * Description: Security action facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18.04.2023 08:41
 */
@Validated
public interface BCiSecurityActionFacade {

	/**
	 * @param aApplicationVersionId ApplicationVersionId
	 * @param aDataFilter protocol request data filter
	 * @return view for security action data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSecurityActionBrowseViewOTO getSecurityActionBrowseView(
			BCcDataId aApplicationVersionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @return modified grid filter
	 */
	@ValidTO
	@NotNull
	@Valid
	BCiSecurityActionGridConfigurationOTO modifySecurityActionGridConfiguration(
			@NotNull BCnSecurityActionGridViewType aViewType,
			@ValidTO @NotNull @Valid BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * Creates the asynchronous process for exporting security action grid data
	 *
	 * @param aApplicationVersionId ApplicationVersionId
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getSecurityActionBrowseExportAsyncProcess(
			@NotNull BCcDataId aApplicationVersionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * get the available Application Version
	 *
	 * @return latest application version
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableApplicationVersionList();
}
