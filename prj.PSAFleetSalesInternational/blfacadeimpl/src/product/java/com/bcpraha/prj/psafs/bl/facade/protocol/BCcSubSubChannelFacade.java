package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSubSubChannelGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.channel.BCiSubSubChannelItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.protocol.channel.BCcSubSubChannelTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCcgdSubSubChannelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCcgdSubSubChannelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiChangedSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiNewSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelITO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSubSubChannelFacade}
 * </p>
 * <p>
 * Description: Sub sub channel facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.04.2023 10:08
 */
@Service
public class BCcSubSubChannelFacade extends BCcCommonFacade implements BCiSubSubChannelFacade {

	private static final String SUB_SUB_CHANNEL_ID_PARAM_NAME = "aSubSubChannelId";

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcSubSubChannelTOHelper subSubChannelTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SUB_SUB_CHANNEL_LIST)
	public BCiSubSubChannelBrowseViewOTO getSubSubChannelBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiGeneralMarketSecurityCondition subSubChannelSecurityCondition = protocolSecurityResolver.resolveSubSubChannelSecurityCondition(
				sessionUser,
				false);
		BCiMarketCondition marketCondition = subSubChannelSecurityCondition.getMarketCondition();

		List<BCiSubSubChannelItemOTO> subSubChannelItemList = protocolDAO.getSubSubChannelItemList(
				marketCondition,
				aDataFilter);
		Long subSubChannelCount = protocolDAO.getSubSubChannelItemCount(marketCondition, aDataFilter);

		BCnPermissionLevel subSubChannelCreationPermissionLevel = protocolSecurityResolver.resolveSubSubChannelCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel subSubChannelListExportPermissionLevel = protocolSecurityResolver.resolveSubSubChannelListExportPermissionLevel(
				sessionUser);

		BCiSubSubChannelBrowseViewOTO subSubChannelBrowseViewOTO = subSubChannelTOHelper.fillSubSubChannelBrowseViewOTO(
				new BCcgdSubSubChannelBrowseViewOTO(),
				subSubChannelItemList,
				subSubChannelCount,
				subSubChannelCreationPermissionLevel,
				subSubChannelListExportPermissionLevel);

		return subSubChannelBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SUB_SUB_CHANNEL_LIST)
	public BCiGridConfigurationOTO modifySubSubChannelGridConfiguration(
			BCnSubSubChannelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = createSubSubChannelHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	private Set<String> createSubSubChannelHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> fields = Stream.of(
						BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.SUB_SUB_CHANNEL_CODE,
						BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CREATED_AT,
						BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CREATED_BY_USER_NAME,
						BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CHANGED_AT,
						BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CHANGED_BY_USER_NAME)
				.collect(Collectors.toSet());

		appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				fields,
				BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.MARKET_NAME,
				null);

		return fields;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_SUB_SUB_CHANNEL_LIST)
	public String getSubSubChannelBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createSubSubChannelBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}



	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createSubSubChannelBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketSecurityCondition subSubChannelSecurityCondition = protocolSecurityResolver.resolveSubSubChannelSecurityCondition(
				sessionUser,
				false);
		BCiMarketCondition marketCondition = subSubChannelSecurityCondition.getMarketCondition();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getSubSubChannelItemList(marketCondition, dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SUB_SUB_CHANNEL, paramName = SUB_SUB_CHANNEL_ID_PARAM_NAME)
	public BCiSubSubChannelDetailOTO getSubSubChannelDetail(BCcDataId aSubSubChannelId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(aSubSubChannelId, LockMode.NONE);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveSubSubChannelMarketFieldPermissionLevel(
				sessionUser,
				aSubSubChannelId);

		BCnPermissionLevel subSubChannelCodeFieldPermissionLevel = BCnPermissionLevel.DISABLED;
		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolveSubSubChannelValidSinceFieldPermissionLevel(
				sessionUser,
				aSubSubChannelId);
		BCnPermissionLevel validUntilFieldPermissionLevel = protocolSecurityResolver.resolveSubSubChannelValidUntilFieldPermissionLevel(
				sessionUser,
				aSubSubChannelId);

		BCnPermissionLevel subSubChannelModificationPermissionLevel = protocolSecurityResolver.resolveSubSubChannelModificationPermissionLevel(
				sessionUser,
				aSubSubChannelId);
		BCnPermissionLevel subSubChannelDeletionPermissionLevel = protocolSecurityResolver.resolveSubSubChannelDeletionPermissionLevel(
				sessionUser,
				aSubSubChannelId);
		BCnPermissionLevel subSubChannelTerminationPermissionLevel = protocolSecurityResolver.resolveSubSubChannelTerminationPermissionLevel(
				sessionUser,
				aSubSubChannelId);

		Date minimalValidSince = resolveMinimalSubSubChannelValidSince(subSubChannelEO);
		Date maximalValidSince = resolveMaximalSubSubChannelValidSince(subSubChannelEO);
		Date minimalValidUntil = resolveMinimalSubSubChannelValidUntil(subSubChannelEO);
		Date maximalValidUntil = resolveMaximalSubSubChannelValidUntil();

		BCiSubSubChannelDetailOTO subSubChannelDetailOTO = subSubChannelTOHelper.fillSubSubChannelDetailOTO(
				new BCcgdSubSubChannelDetailOTO(),
				subSubChannelEO,
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				maximalValidUntil,
				marketFieldPermissionLevel,
				subSubChannelCodeFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				subSubChannelModificationPermissionLevel,
				subSubChannelDeletionPermissionLevel,
				subSubChannelTerminationPermissionLevel);
		return subSubChannelDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_SUB_SUB_CHANNEL, paramName = SUB_SUB_CHANNEL_ID_PARAM_NAME)
	public BCiSubSubChannelDetailOTO getSubSubChannelDetailForNew() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = protocolSecurityResolver.resolveSubSubChannelSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketSecurityCondition.getMarketCondition());

		Date minimalValidSince = resolveMinimalSubSubChannelValidSince(null);
		Date maximalValidSince = resolveMaximalSubSubChannelValidSince(null);
		Date minimalValidUntil = resolveMinimalSubSubChannelValidUntil(null);
		Date maximalValidUntil = resolveMaximalSubSubChannelValidUntil();

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveSubSubChannelMarketFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel subSubChannelCodeFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolveSubSubChannelValidSinceFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel validUntilFieldsPermissionLevel = protocolSecurityResolver.resolveSubSubChannelValidUntilFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel subSubChannelModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel subSubChannelDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel subSubChannelTerminationPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiSubSubChannelDetailOTO subSubChannelDetailOTO = subSubChannelTOHelper.fillSubSubChannelDetailOTOForNew(
				new BCcgdSubSubChannelDetailOTO(),
				marketEO,
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				maximalValidUntil,
				marketFieldPermissionLevel,
				subSubChannelCodeFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldsPermissionLevel,
				subSubChannelModificationPermissionLevel,
				subSubChannelDeletionPermissionLevel,
				subSubChannelTerminationPermissionLevel);

		return subSubChannelDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_SUB_SUB_CHANNEL)
	public BCcDataId createSubSubChannel(BCiNewSubSubChannelITO aNewSubSubChannelITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = protocolSecurityResolver.resolveSubSubChannelSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO = systemDAO.getMarket(aNewSubSubChannelITO.getMarketId());
		validateMarket(marketSecurityCondition.getMarketCondition(), marketEO);

		String subSubChannelCode = getBusinessCodeGeneratorProvider().generateSubSubChannelCode(marketEO.getMarketId());

		BCcSubSubChannelEO newSubSubChannelEO = new BCcSubSubChannelEO();
		newSubSubChannelEO.setMarket(marketEO);
		newSubSubChannelEO.setSubSubChannelCode(subSubChannelCode);

		updateSubSubChannelData(sessionUser, newSubSubChannelEO, aNewSubSubChannelITO);

		newSubSubChannelEO = protocolDAO.insertSubSubChannel(newSubSubChannelEO);

		return newSubSubChannelEO.getSubSubChannelId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_SUB_SUB_CHANNEL, paramName = "aChangedSubSubChannelITO.subSubChannelId")
	@EntityLock(entityClass =	BCcSubSubChannelEO.class, idParamName= "aChangedSubSubChannelITO.subSubChannelId")
	public void modifySubSubChannel(BCiChangedSubSubChannelITO aChangedSubSubChannelITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(
				aChangedSubSubChannelITO.getSubSubChannelId(),
				LockMode.PESSIMISTIC_WRITE);

		updateSubSubChannelData(sessionUser, subSubChannelEO, aChangedSubSubChannelITO);

		subSubChannelEO.setChangeTimestamp(aChangedSubSubChannelITO.getChangeTimestamp());
	}

	/**
	 * Updates sub sub channel
	 *
	 * @param aSubSubChannelEO Sub sub channel EO
	 * @param aSubSubChannelITO Input data
	 */
	private boolean updateSubSubChannelData(
			BCiSessionUser aSessionUser,
			BCcSubSubChannelEO aSubSubChannelEO,
			BCiSubSubChannelITO aSubSubChannelITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Date normalizedValidSince = normalizeValidSince(aSubSubChannelITO.getValidSince());
		Date normalizedValidUntil = normalizeValidUntil(aSubSubChannelITO.getValidUntil());

		if (normalizedValidSince.after(normalizedValidUntil)) {
			String validSinceValue = BCsCommonUtils.formatShortDate(
					normalizedValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());
			String validUntilValue = BCsCommonUtils.formatShortDate(
					normalizedValidUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.SUBSUBCHANNEL_FASADE_SUBSUBCHANNELSTARTAFTER,
							validSinceValue,
							validUntilValue),
					BCnMessageType.ERROR);
		}

		validateSubSubChannelName(aSubSubChannelEO, aSubSubChannelITO.getSubSubChannelName());
		validateValidSince(
				aSessionUser,
				aSubSubChannelEO,
				normalizedValidSince);
		validateValidUntil(
				aSessionUser,
				aSubSubChannelEO,
				normalizedValidUntil);

		boolean changed = updateValue(
				aSubSubChannelITO.getSubSubChannelName(),
				aSubSubChannelEO.getSubSubChannelName(),
				aSubSubChannelEO::setSubSubChannelName,
				false);
		changed = updateValue(normalizedValidSince, aSubSubChannelEO.getValidSince(), aSubSubChannelEO::setValidSince, changed);
		changed = updateValue(normalizedValidUntil, aSubSubChannelEO.getValidUntil(), aSubSubChannelEO::setValidUntil, changed);

		if (changed) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			if (aSubSubChannelEO.getSubSubChannelId() == null) {
				aSubSubChannelEO.setCreatedBy(userEO);
				aSubSubChannelEO.setCreatedAt(currentDate);
			}
			aSubSubChannelEO.setChangedBy(userEO);
			aSubSubChannelEO.setChangedAt(currentDate);
		}
		return changed;
	}

	private void validateValidSince(
			BCiSessionUser aSessionUser,
			BCcSubSubChannelEO aSubSubChannelEO,
			Date aNormalizedValidSince) {

		Date minimalValidSince = resolveMinimalSubSubChannelValidSince(aSubSubChannelEO);
		Date maximalValidSince = resolveMaximalSubSubChannelValidSince(aSubSubChannelEO);

		validateDate(
				aNormalizedValidSince,
				minimalValidSince,
				maximalValidSince,
				BCcgFacadeTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_DETAIL_OTO.VALID_SINCE);

		validateValue(
				aNormalizedValidSince,
				aSubSubChannelEO.getValidSince(),
				!BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_SINCE_NULLABLE,
				() -> protocolSecurityResolver.resolveSubSubChannelValidSinceFieldPermissionLevel(
						aSessionUser,
						aSubSubChannelEO.getSubSubChannelId()),
				BCcgFacadeTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_DETAIL_OTO.VALID_SINCE);
	}

	private void validateValidUntil(
			BCiSessionUser aSessionUser,
			BCcSubSubChannelEO aSubSubChannelEO,
			Date aNormalizedValidUntil) {

		Date minimalValidUntil = resolveMinimalSubSubChannelValidUntil(aSubSubChannelEO);
		Date maximalValidUntil = resolveMaximalSubSubChannelValidUntil();

		validateDate(
				aNormalizedValidUntil,
				minimalValidUntil,
				maximalValidUntil,
				BCcgFacadeTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_DETAIL_OTO.VALID_UNTIL);

		Date originalValidUntil = aSubSubChannelEO.getValidUntil();
		boolean valueChanged = BCsCommonUtils.resolveValueChanged(aNormalizedValidUntil, originalValidUntil, false);
		if (valueChanged) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			Date tomorrowValidUntil = normalizeValidUntil(currentDate, 1);

			if (tomorrowValidUntil.compareTo(aNormalizedValidUntil) > 0) {
				throw localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.SUBSUBCHANNEL_FASADE_SUBSUBCHANNELPASTVALIDUNTILMODIFICATION),
						BCnMessageType.WARNING);
			}
		}

		validateValue(
				aNormalizedValidUntil,
				originalValidUntil,
				!BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_UNTIL_NULLABLE,
				() -> protocolSecurityResolver.resolveSubSubChannelValidUntilFieldPermissionLevel(
						aSessionUser,
						aSubSubChannelEO.getSubSubChannelId()),
				BCcgFacadeTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_DETAIL_OTO.VALID_UNTIL);
	}

	/**
	 * Validate sub sub channel name
	 *
	 * @param aSubSubChannelEO sub sub channel EO
	 * @param aSubSubChannelName Tested sub sub channel name
	 */
	private void validateSubSubChannelName(
			BCcSubSubChannelEO aSubSubChannelEO,
			String aSubSubChannelName) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aSubSubChannelEO,
				aSubSubChannelName,
				(aValue) -> protocolDAO.getSubSubChannelList(
						aSubSubChannelEO.getMarketId(),
						aValue,
						null,
						null,
						null),
				BCrgPSAFSBundle.SUBSUBCHANNEL_FASADE_SUBSUBCHANNELNAMEALREADYEXIST,
				BCcgFacadeTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_DETAIL_OTO.SUB_SUB_CHANNEL_NAME);
	}

	private Date resolveMinimalSubSubChannelValidSince(BCcSubSubChannelEO aSubSubChannelEO) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date currentDateValidSince = normalizeValidSince(currentDate);

		if (aSubSubChannelEO == null || aSubSubChannelEO.getSubSubChannelId() == null) {
			return currentDateValidSince;
		}

		if (currentDate.after(aSubSubChannelEO.getValidSince())) {
			return aSubSubChannelEO.getValidSince();
		}

		return currentDateValidSince;
	}

	private Date resolveMaximalSubSubChannelValidSince(BCcSubSubChannelEO aSubSubChannelEO) {

		if (aSubSubChannelEO == null || aSubSubChannelEO.getSubSubChannelId() == null) {
			return null;
		}

		if (BCsDateTimeUtils.createCurrentDate().after(aSubSubChannelEO.getValidSince())) {
			return aSubSubChannelEO.getValidSince();
		}

		return null;
	}

	private Date resolveMinimalSubSubChannelValidUntil(BCcSubSubChannelEO aSubSubChannelEO) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date tomorrowValidUntil = normalizeValidUntil(currentDate, 1);
		if (aSubSubChannelEO == null || aSubSubChannelEO.getSubSubChannelId() == null) {
			return tomorrowValidUntil;
		}

		Date minValidUntil = BCsCommonUtils.resolveMinValue(tomorrowValidUntil, aSubSubChannelEO.getValidUntil());
		return minValidUntil;
	}

	private Date resolveMaximalSubSubChannelValidUntil() {
		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_SUB_SUB_CHANNEL, paramName = SUB_SUB_CHANNEL_ID_PARAM_NAME)
	@EntityLock(entityClass =	BCcSubSubChannelEO.class, idParamName= SUB_SUB_CHANNEL_ID_PARAM_NAME)
	public void deleteSubSubChannel(BCcDataId aSubSubChannelId, Long aChangeTimestamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(
				aSubSubChannelId,
				LockMode.PESSIMISTIC_WRITE);

		subSubChannelEO.setChangeTimestamp(aChangeTimestamp);

		protocolDAO.deleteSubSubChannel(subSubChannelEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.TERMINATE_SUB_SUB_CHANNEL, paramName = SUB_SUB_CHANNEL_ID_PARAM_NAME)
	@EntityLock(entityClass =	BCcSubSubChannelEO.class, idParamName= SUB_SUB_CHANNEL_ID_PARAM_NAME)
	public void terminateSubSubChannel(BCcDataId aSubSubChannelId, Long aChangeTimestamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(
				aSubSubChannelId,
				LockMode.PESSIMISTIC_WRITE);

		Date normalizedValidUntil = normalizeValidUntil(BCsDateTimeUtils.createCurrentDate());

		subSubChannelEO.setValidUntil(normalizedValidUntil);
		subSubChannelEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketSecurityCondition marketSecurityCondition = protocolSecurityResolver.resolveSubSubChannelSecurityCondition(
				getSessionUser(),
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketSecurityCondition.getMarketCondition(),
				true);
		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketSecurityCondition marketSecurityCondition = protocolSecurityResolver.resolveSubSubChannelSecurityCondition(
				sessionUser,
				false);
		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketSecurityCondition.getMarketCondition(),
				true);
		return availableMarketNameList;

	}

}