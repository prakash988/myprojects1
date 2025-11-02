package com.bcpraha.prj.psafs.bl.core.extsys;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCcGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;

/**
 * <p>
 * Title: {@link BCcExternalSystemSecurityResolver}
 * </p>
 * <p>
 * Description: External System Security Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.10.2019 12:23
 */
@Service
public class BCcExternalSystemSecurityResolver extends BCcCommonSecurityResolver<BCnExternalSystemSecurityAction>
		implements BCiExternalSystemSecurityResolver {

	@Override
	public Class<BCnExternalSystemSecurityAction> getSecurityActionClass() {
		return BCnExternalSystemSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnExternalSystemSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnExternalSystemSecurityAction aSecurityAction) {
		if (BCnExternalSystemSecurityAction.SCHEDULE_EXTERNAL_SYSTEM_DATA_EXPORT.equals(aSecurityAction)) {
			return resolveExternalSystemDataExportSchedulingPermissionLevel(aSessionUser);
		}
		if (BCnExternalSystemSecurityAction.SCHEDULE_EXTERNAL_IFDB_INIT_DATA_EXPORT.equals(aSecurityAction)) {
			return resolveExternalIfdbInitDataExportSchedulingPermissionLevel(aSessionUser);
		}
		if (BCnExternalSystemSecurityAction.SCHEDULE_EXTERNAL_FAD_INIT_DATA_EXPORT.equals(aSecurityAction)) {
			return resolveExternalFadInitDataExportSchedulingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.VIEW_EXTERNAL_SYSTEM_LOG_LIST.equals(aSecurityAction)) {
			return resolveExternalSystemLogListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_SYSTEM_LOG_LIST.equals(aSecurityAction)) {
			return resolveExternalSystemLogListExportPermissionLevel(aSessionUser);
		}
		if (BCnExternalSystemSecurityAction.UPDATE_EXTERNAL_ARCAD_DATA.equals(aSecurityAction)) {
			return resolveExternalArcadDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ARCAD_DATA.equals(aSecurityAction)) {
			return resolveExternalArcadDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_GEOS_DATA.equals(aSecurityAction)) {
			return resolveExternalGeosDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_FPC_DATA.equals(aSecurityAction)) {
			return resolveExternalFpcDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_CRONOS_DATA.equals(aSecurityAction)) {
			return resolveExternalCronosDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ISIS_DATA.equals(aSecurityAction)) {
			return resolveExternalIsisDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_RECLID_DATA.equals(aSecurityAction)) {
			return resolveExternalReclidDataExportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_IFDB_DATA.equals(aSecurityAction)) {
			return resolveExternalIfdbDataExportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_FT_DATA.equals(aSecurityAction)) {
			return resolveExternalFtDataExportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_FAD_DATA.equals(aSecurityAction)) {
			return resolveExternalFadDataExportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_FAD_DATA.equals(aSecurityAction)) {
			return resolveExternalFadDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_DIALOG_DATA.equals(aSecurityAction)) {
			return resolveExternalDialogDataExportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_C1ST_DATA.equals(aSecurityAction)) {
			return resolveExternalC1stDataExportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_C1ST_INIT_DATA.equals(aSecurityAction)) {
			return resolveExternalC1stInitDataExportingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemDataExportSchedulingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.SCHEDULE_EXTERNAL_SYSTEM_DATA_EXPORT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalIfdbInitDataExportSchedulingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.SCHEDULE_EXTERNAL_IFDB_INIT_DATA_EXPORT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalFadInitDataExportSchedulingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.SCHEDULE_EXTERNAL_FAD_INIT_DATA_EXPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemDataExportMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aExternalSystemId);
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemDataExportMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aExternalSystemId);
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveExternalSystemDataExportSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMarketMandantCondition marketMandantCondition = BCsCommonSecurityUtils.resolveMarketMandantCondition(
				aSessionUser,
				daoManager,
				null,
				true,
				null,
				null,
				true);

		if (aExternalSystemId == null) {
			return new BCcGeneralMarketMandantSecurityCondition(marketMandantCondition);
		}

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		List<BCcExternalSystemConfigurationEO> externalSystemConfigurationList = externalSystemDAO.getExternalSystemConfigurationList(
				aExternalSystemId, null, null, null, null);

		Map<BCcDataId, Set<BCcDataId>> exportableMarketMandantMap = externalSystemConfigurationList.stream().filter(
				BCcExternalSystemConfigurationEO::isExportSupported).collect(
				Collectors.groupingBy(
						BCiMarketDependentEO::getMarketId,
						Collectors.mapping(BCiMandantDependentEO::getMandantId, Collectors.toSet())));

		Map<BCcDataId, Set<BCcDataId>> marketMandantIdMap = marketMandantCondition.getMarketMandantIdMap();
		if (!exportableMarketMandantMap.isEmpty()) {

			for (Map.Entry<BCcDataId, Set<BCcDataId>> entry : exportableMarketMandantMap.entrySet()) {
				Set<BCcDataId> mandantIdSet = marketMandantIdMap.get(entry.getKey());
				if (mandantIdSet == null) {
					if (!marketMandantIdMap.containsKey(entry.getKey())) {
						continue;
					}
					marketMandantIdMap.put(entry.getKey(), entry.getValue());
				}
				else {
					mandantIdSet.removeIf(e -> !entry.getValue().contains(e));
				}
			}
		}
		else {
			marketMandantIdMap.clear();
		}

		return new BCcGeneralMarketMandantSecurityCondition(marketMandantCondition);
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemLogListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.VIEW_EXTERNAL_SYSTEM_LOG_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemLogListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_SYSTEM_LOG_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemLogDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aExternalSystemLogId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.DOWNLOAD_EXTERNAL_SYSTEM_LOG_DOCUMENT);
		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveExternalSystemLogSecurityCondition(BCiSessionUser aSessionUser) {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				false,
				false);

		return marketMandantSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveExternalArcadDataUpdatingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.UPDATE_EXTERNAL_ARCAD_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalArcadDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ARCAD_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalGeosDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_GEOS_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalFpcDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_FPC_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalCronosDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_CRONOS_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalIsisDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ISIS_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalIfdbDataExportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_IFDB_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalReclidDataExportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_RECLID_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalFtDataExportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_FT_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalFadDataExportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_FAD_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalFadDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_FAD_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalDialogDataExportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_DIALOG_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalC1stDataExportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_C1ST_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalC1stInitDataExportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_C1ST_INIT_DATA);
		return permissionLevel;
	}

}
