package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCigdGridFieldDefinitionOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCiSecurityActionFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiSecurityActionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSecurityActionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdSecurityActionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdSecurityActionGridConfigurationOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcApplicationVersionEO;

/**
 * <p>
 * Title: {@link BCcSecurityActionTOHelper}
 * </p>
 * <p>
 * Description: Security Action TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 20-04-2023 11:29
 */
@Service
public class BCcSecurityActionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiSecurityActionBrowseViewOTO}
	 *
	 * @param aSecurityActionBrowseViewOTO SecurityActionBrowseViewOTO
	 * @param aApplicationVersionEO application version
	 * @param aSecurityActionItemList SecurityActionItemOTOList
	 * @param aTotalCount TotalCount
	 * @param aSecurityActionListExportPermissionLevel SecurityActionListExportPermissionLevel
	 * @return BCiSecurityActionBrowseViewOTO
	 */
	public BCiSecurityActionBrowseViewOTO fillSecurityActionBrowseViewOTO(
			BCigdSecurityActionBrowseViewOTO aSecurityActionBrowseViewOTO,
			BCcApplicationVersionEO aApplicationVersionEO,
			List<BCiSecurityActionItemOTO> aSecurityActionItemList,
			Long aTotalCount,
			BCnPermissionLevel aSecurityActionListExportPermissionLevel) {
		fillBaseDataList(aSecurityActionBrowseViewOTO, aSecurityActionItemList, aTotalCount);
		aSecurityActionBrowseViewOTO.setApplicationVersion(fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				aApplicationVersionEO.getApplicationVersionId(),
				aApplicationVersionEO.getVersionNumber()));
		aSecurityActionBrowseViewOTO.setSecurityActionListExportPermissionLevel(aSecurityActionListExportPermissionLevel);
		return aSecurityActionBrowseViewOTO;
	}

	/**
	 * Fills {@link BCigdSecurityActionGridConfigurationOTO}
	 *
	 * @param aActionGridConfigurationOTO ActionGridConfigurationOTO
	 * @param aGridConfigurationOTO GridConfigurationOTO
	 * @param aGridFieldDefinitionOTOList GridFieldDefinitionOTOList
	 * @return SecurityActionGridConfigurationOTO
	 */
	public BCigdSecurityActionGridConfigurationOTO fillSecurityActionGridConfigurationOTO(
			BCigdSecurityActionGridConfigurationOTO aActionGridConfigurationOTO,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			List<BCiGridFieldDefinitionOTO> aGridFieldDefinitionOTOList) {

		BCsBeanUtils.copyObjectProperties(aActionGridConfigurationOTO, aGridConfigurationOTO);
		aActionGridConfigurationOTO.setFieldDefinitionList(aGridFieldDefinitionOTOList);
		return aActionGridConfigurationOTO;
	}

	/**
	 * Fills {@link BCigdGridFieldDefinitionOTO}
	 *
	 * @param aGridFieldDefinitionOTO GridFieldDefinitionOTO
	 * @param aSecurityActionFieldDefinition SecurityActionFieldDefinition
	 * @return GridFieldDefinitionOTO
	 */
	public BCigdGridFieldDefinitionOTO fillSecurityActionGridFieldDefinitionOTO(
			BCigdGridFieldDefinitionOTO aGridFieldDefinitionOTO,
			BCiSecurityActionFieldDefinition aSecurityActionFieldDefinition) {

		aGridFieldDefinitionOTO.setSystemName(aSecurityActionFieldDefinition.getFieldIndent());
		aGridFieldDefinitionOTO.setDisplayName(BCsLocalizator.getText(aSecurityActionFieldDefinition.getUserRole().getLocalizationKey()));
		aGridFieldDefinitionOTO.setDataType(Boolean.class.getSimpleName());
		aGridFieldDefinitionOTO.setTooltip(null);
		aGridFieldDefinitionOTO.setWidth(160);
		aGridFieldDefinitionOTO.setFilterable(true);
		aGridFieldDefinitionOTO.setHideable(true);
		aGridFieldDefinitionOTO.setSortable(false);
		return aGridFieldDefinitionOTO;
	}
}
