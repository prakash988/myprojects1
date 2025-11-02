package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAccountingDefinitionGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.accounting.BCiProtocolAccountingDefinitionFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.protocol.accounting.BCcProtocolAccountingDefinitionTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.accounting.BCcProtocolAccountingImportParser;
import com.bcpraha.prj.psafs.bl.facade.protocol.accounting.BCiProtocolAccountingDefinitionImportReportService;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdProtocolAccountingDefinitionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdProtocolAccountingDefinitionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdProtocolAccountingDefinitionImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdProtocolAccountingDefinitionImportReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdProtocolAccountingDefinitionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdProtocolAccountingValidityKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiChangedProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiNewProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingValidityKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingDefinitionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingDefinitionImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingDefinitionItemOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAccountingDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionFacade}
 * </p>
 * <p>
 * Description: Protocol accounting definition facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.05.2023 10:41
 */
@Service
public class BCcProtocolAccountingDefinitionFacade extends BCcCommonFacade implements BCiProtocolAccountingDefinitionFacade {

	private static final String PROTOCOL_ACCOUNTING_DEFINITION_ID_PARAM_NAME = "aProtocolAccountingDefinitionId";

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiProtocolAccountingDefinitionImportReportService protocolAccountingDefinitionImportReportService;

	@Autowired
	private BCcProtocolAccountingImportParser protocolAccountingImportParser;

	@Autowired
	private BCcProtocolAccountingDefinitionTOHelper protocolAccountingDefinitionTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_ACCOUNTING_DEFINITION_LIST)
	public BCiProtocolAccountingDefinitionBrowseViewOTO getProtocolAccountingDefinitionBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition protocolAccountingDefinitionSecurityCondition = protocolSecurityResolver.resolveProtocolAccountingDefinitionSecurityCondition(
				sessionUser,
				false);

		List<BCiProtocolAccountingDefinitionFlatItemOTO> protocolAccountingDefinitionFlatItemList = protocolDAO.getProtocolAccountingDefinitionItemList(
				protocolAccountingDefinitionSecurityCondition.getMarketMandantCondition(),
				aDataFilter);
		Long protocolAccountingDefinitionItemCount = protocolDAO.getProtocolAccountingDefinitionItemCount(
				protocolAccountingDefinitionSecurityCondition.getMarketMandantCondition(),
				aDataFilter);

		List<BCiProtocolAccountingDefinitionItemOTO> protocolAccountingDefinitionItemList = protocolAccountingDefinitionFlatItemList.stream()
				.map(e -> convertProtocolAccountingItem(sessionUser, e))
				.collect(Collectors.toList());

		BCnPermissionLevel protocolAccountingDefinitionListExportPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel protocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel(
				sessionUser);
		BCnPermissionLevel protocolAccountingDefinitionDataImportPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionDataImportPermissionLevel(
				sessionUser);

		BCigdProtocolAccountingDefinitionBrowseViewOTO protocolAccountingDefinitionBrowseViewOTO = protocolAccountingDefinitionTOHelper.fillProtocolAccountingDefinitionBrowseViewOTO(
				new BCcgdProtocolAccountingDefinitionBrowseViewOTO(),
				protocolAccountingDefinitionItemList,
				protocolAccountingDefinitionItemCount,
				protocolAccountingDefinitionListExportPermissionLevel,
				protocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel,
				protocolAccountingDefinitionDataImportPermissionLevel);

		return protocolAccountingDefinitionBrowseViewOTO;
	}

	private BCiProtocolAccountingDefinitionItemOTO convertProtocolAccountingItem(
			BCiSessionUser aSessionUser,
			BCiProtocolAccountingDefinitionFlatItemOTO aProtocolAccountingDefinitionFlatItemOTO) {

		/* HPTASK simon.kohout 22.05.2023 10:25 the encoded id should be no longer necessary */
//		BCcDataId protocolAccountingDefinitionDataId = protocolCoreService.encodeProtocolAccountingDefinitionDataId(
//				aProtocolAccountingDefinitionFlatItemOTO.getProtocolAccountingDefinitionId(),
//				aProtocolAccountingDefinitionFlatItemOTO.getPromoCodeId()
//				, aProtocolAccountingDefinitionFlatItemOTO.getSubSubChannelId());

		BCnPermissionLevel protocolAccountingDefinitionViewingPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionViewingPermissionLevel(
				aSessionUser,
				aProtocolAccountingDefinitionFlatItemOTO.getProtocolAccountingDefinitionId());
		BCnPermissionLevel protocolAccountingDefinitionCreationPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionCreationPermissionLevel(
				aSessionUser,
				aProtocolAccountingDefinitionFlatItemOTO.getPromoCodeId(),
				aProtocolAccountingDefinitionFlatItemOTO.getSubSubChannelId());
		BCnPermissionLevel protocolAccountingDefinitionSplittingPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionSplittingPermissionLevel(
				aSessionUser,
				aProtocolAccountingDefinitionFlatItemOTO.getProtocolAccountingDefinitionId());

		BCigdProtocolAccountingDefinitionItemOTO protocolAccountingDefinitionItemOTO = protocolAccountingDefinitionTOHelper.fillProtocolAccountingDefinitionItemOTO(
				new BCcgdProtocolAccountingDefinitionItemOTO(),
				aProtocolAccountingDefinitionFlatItemOTO,
				protocolAccountingDefinitionViewingPermissionLevel,
				protocolAccountingDefinitionCreationPermissionLevel,
				protocolAccountingDefinitionSplittingPermissionLevel);

		return protocolAccountingDefinitionItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_ACCOUNTING_DEFINITION_LIST)
	public BCiGridConfigurationOTO modifyProtocolAccountingDefinitionGridConfiguration(
			BCnProtocolAccountingDefinitionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(aGridConfiguration, null, null, createProtocolAccountingDefinitionHiddenGridFieldNameSet(getSessionUser()));

		return aGridConfiguration;
	}

	private Set<String> createProtocolAccountingDefinitionHiddenGridFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> fields = new HashSet<>();
		appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				fields,
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.MANDANT);

		return fields;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_ACCOUNTING_DEFINITION_LIST)
	public String getProtocolAccountingDefinitionBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolBaseConditionBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolBaseConditionBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition protocolAccountingDefinitionSecurityCondition = protocolSecurityResolver.resolveProtocolAccountingDefinitionSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolAccountingDefinitionItemList(
						protocolAccountingDefinitionSecurityCondition.getMarketMandantCondition(),
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.GENERATE_PROTOCOL_ACCOUNTING_DEFINITION_DATA_IMPORT_TEMPLATE)
	public String getProtocolAccountingDefinitionDataImportTemplateAsyncProcess() {
		BCiSessionUser sessionUser = getSessionUser();
		String pId = this.getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolAccountingDefinitionDataImportTemplate(
				sessionUser,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolAccountingDefinitionDataImportTemplate(
			BCiSessionUser aSessionUser,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				protocolAccountingDefinitionImportReportService,
				aProcessTask,
				() -> resolveProtocolAccountingDefinitionImportReportDataOTO(
						aSessionUser));
		return docId;
	}

	private BCiProtocolAccountingDefinitionImportReportDataOTO resolveProtocolAccountingDefinitionImportReportDataOTO(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition protocolAccountingDefinitionSecurityCondition = protocolSecurityResolver.resolveProtocolAccountingDefinitionSecurityCondition(
				aSessionUser,
				true);

		BCcMarketEO marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		Date currentDate = normalizeValidSince(BCsDateTimeUtils.createCurrentDate());
		Map<BCcPromoCodeSubSubChannelEO, BCcProtocolAccountingDefinitionEO> protocolAccountingDefinitionMap = protocolDAO.getProtocolAccountingDefinitionMap(
				marketEO.getMarketId(),
				protocolAccountingDefinitionSecurityCondition.getMarketMandantCondition(),
				currentDate);

		List<BCiProtocolAccountingDefinitionImportReportItemOTO> reportItemList = protocolAccountingDefinitionMap.entrySet().stream()
				.map(e -> protocolAccountingDefinitionTOHelper.fillProtocolAccountingDefinitionImportReportItemTO(
						new BCcgdProtocolAccountingDefinitionImportReportItemOTO(),
						e.getKey(),
						e.getValue(),
						currentDate))
				.collect(Collectors.toList());

		BCigdProtocolAccountingDefinitionImportReportDataOTO reportDataOTO = protocolAccountingDefinitionTOHelper.fillProtocolAccountingDefinitionImportReportDataOTO(
				new BCcgdProtocolAccountingDefinitionImportReportDataOTO(),
				marketEO,
				userEO,
				reportItemList);
		return reportDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.IMPORT_PROTOCOL_ACCOUNTING_DEFINITION_DATA)
	public String getImportProtocolAccountingDefinitionDataAsyncProcess(BCcDataId aDocumentId) {
		BCiSessionUser sessionUser = getSessionUser();
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask -> importProtocolAccountingDefinitionData(
				sessionUser,
				aDocumentId,
				aProcessTask));
	}

	private void importProtocolAccountingDefinitionData(
			BCiSessionUser aSessionUser,
			BCcDataId aDocumentId,
			BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

		byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
		ByteArrayInputStream is = new ByteArrayInputStream(resourceData);

		BCiProtocolAccountingDefinitionImportDataITO protocolAccountingDefinitionImportDataITO = protocolAccountingImportParser.parse(is);
		if (!BCsObjectUtils.objectsEqual(protocolAccountingDefinitionImportDataITO.getMarketId(), aSessionUser.getCurrentMarketId())
				|| !BCsObjectUtils.objectsEqual(protocolAccountingDefinitionImportDataITO.getUserId(), aSessionUser.getUserId())) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLACCOUNTINGDEFINITION_PARSER_INVALIDFILECONTE),
					BCnMessageType.ERROR);
		}
		List<BCiProtocolAccountingDefinitionImportItemITO> importItemList = protocolAccountingDefinitionImportDataITO.getImportItemList();
		if (importItemList.isEmpty()) {
			return;
		}

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		BCiProgressHolder progressHolder;
		if (aProcessTask != null) {
			int size = importItemList.size();
			progressHolder = new BCcProgressHolder(aProcessTask, size);
		}
		else {
			progressHolder = null;
		}

		BCiGeneralMarketMandantSecurityCondition protocolAccountingDefinitionSecurityCondition = protocolSecurityResolver.resolveProtocolAccountingDefinitionSecurityCondition(
				aSessionUser,
				true);

		for (BCiProtocolAccountingDefinitionImportItemITO protocolAccountingDefinitionImportItemITO : importItemList) {

			BCcPromoCodeSubSubChannelEO promoCodeSubSubChannelEO = protocolDAO.findPromoCodeSubSubChannel(
					protocolAccountingDefinitionImportItemITO.getPromoCodeId(),
					protocolAccountingDefinitionImportItemITO.getSubSubChannelId());
			if (promoCodeSubSubChannelEO == null) {
				throw new IllegalStateException(
						"No promocode/sub sub channel relation exists [" + protocolAccountingDefinitionImportItemITO.getPromoCodeId() + "/"
								+ protocolAccountingDefinitionImportItemITO.getSubSubChannelId() + "]!");
			}

			BCcPromoCodeEO promoCodeEO = promoCodeSubSubChannelEO.getPromoCode();
			BCcSubSubChannelEO subSubChannelEO = promoCodeSubSubChannelEO.getSubSubChannel();

			validateMarketMandant(
					protocolAccountingDefinitionSecurityCondition.getMarketMandantCondition(),
					promoCodeEO.getMarketMandant());

			Date validSince = normalizeValidSince(protocolAccountingDefinitionImportItemITO.getValidSince());
			Date validUntil = normalizeValidUntil(protocolAccountingDefinitionImportItemITO.getValidUntil());

			if (protocolAccountingDefinitionImportItemITO.getProtocolAccountingDefinitionId() != null) {
				BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = protocolDAO.getProtocolAccountingDefinition(
						protocolAccountingDefinitionImportItemITO.getProtocolAccountingDefinitionId(),
						LockMode.NONE);

				BCcDateRange validityRange = BCcDateRange.of(
						protocolAccountingDefinitionEO.getValidSince(),
						protocolAccountingDefinitionEO.getValidUntil());

				if (BCsCommonUtils.resolveIsInDateRange(validityRange, validSince)
						&& BCsObjectUtils.objectsEqual(validUntil, protocolAccountingDefinitionEO.getValidUntil())
						&& BCsObjectUtils.objectsEqual(
						protocolAccountingDefinitionImportItemITO.getOpeCode(),
						protocolAccountingDefinitionEO.getOpeCode())
						&& BCsObjectUtils.objectsEqual(
						protocolAccountingDefinitionImportItemITO.getEotpCode(),
						protocolAccountingDefinitionEO.getEotpCode())) {

					if (progressHolder != null) {
						progressHolder.update();
					}

					continue;
				}
			}

			validateDate(validSince, null, validUntil, "validSince");
			validateDate(validUntil, validSince, null, "validUntil");

			List<BCcProtocolAccountingDefinitionEO> protocolAccountingDefinitionList = protocolDAO.getProtocolAccountingDefinitionList(
					promoCodeEO.getPromoCodeId(),
					subSubChannelEO.getSubSubChannelId(),
					BCcDateRange.of(null, validUntil),
					BCcDateRange.of(validSince, null));

			for (BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO : protocolAccountingDefinitionList) {
				if (protocolAccountingDefinitionEO.getValidSince().compareTo(validSince) < 0) {
					protocolAccountingDefinitionEO.setValidUntil(normalizeValidUntil(validSince, -1));
					protocolAccountingDefinitionEO.setChangedAt(modificationContext.getModificationDate());
					protocolAccountingDefinitionEO.setChangedBy(modificationContext.getModificationUser());
				}
				else {
					/* HPTASK simon.kohout 20.05.2023 16:06 we have to check if the record was exported... */
					protocolDAO.deleteProtocolAccountingDefinition(protocolAccountingDefinitionEO);
				}
			}

			BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = new BCcProtocolAccountingDefinitionEO();

			validateEotpCode(protocolAccountingDefinitionEO, protocolAccountingDefinitionImportItemITO.getEotpCode());

			protocolAccountingDefinitionEO.setPromoCode(promoCodeEO);
			protocolAccountingDefinitionEO.setSubSubChannel(subSubChannelEO);
			protocolAccountingDefinitionEO.setOpeCode(protocolAccountingDefinitionImportItemITO.getOpeCode());
			protocolAccountingDefinitionEO.setEotpCode(protocolAccountingDefinitionImportItemITO.getEotpCode());
			protocolAccountingDefinitionEO.setValidSince(validSince);
			protocolAccountingDefinitionEO.setValidUntil(validUntil);
			protocolAccountingDefinitionEO.setCreatedAt(modificationContext.getModificationDate());
			protocolAccountingDefinitionEO.setCreatedBy(modificationContext.getModificationUser());
			protocolAccountingDefinitionEO.setChangedAt(modificationContext.getModificationDate());
			protocolAccountingDefinitionEO.setChangedBy(modificationContext.getModificationUser());

			protocolDAO.insertProtocolAccountingDefinition(protocolAccountingDefinitionEO);

			if (progressHolder != null) {
				progressHolder.update();
			}
		}

	}

	private void validateEotpCode(BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO, String aEotpCode) {
		if (StringUtils.isEmpty(aEotpCode)) {
			return;
		}
		if (BCsObjectUtils.objectsEqual(aProtocolAccountingDefinitionEO.getEotpCode(), aEotpCode)) {
			return;
		}
		boolean isValid = aEotpCode.matches(BCsCommonConsts.PROTOCOL_ACCOUNTING_EOTP_CODE_REGULAR_EXPRESSION);
		if (!isValid) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLACCOUNTINGDEFINITION_FASADE_INVALIDEOTPCODE, aEotpCode),
					BCnMessageType.WARNING);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_ACCOUNTING_DEFINITION, paramName = PROTOCOL_ACCOUNTING_DEFINITION_ID_PARAM_NAME)
	public BCiProtocolAccountingDefinitionDetailOTO getProtocolAccountingDefinitionDetail(BCcDataId aProtocolAccountingDefinitionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = protocolDAO.getProtocolAccountingDefinition(
				aProtocolAccountingDefinitionId,
				LockMode.NONE);

		BCcPromoCodeEO promoCodeEO = protocolAccountingDefinitionEO.getPromoCode();
		BCiProtocolAccountingValidityKeyValueOTO promoCodeKeyValueOTO = protocolAccountingDefinitionTOHelper.fillProtocolAccountingValidityKeyValueOTO(
				new BCcgdProtocolAccountingValidityKeyValueOTO(),
				promoCodeEO.getPromoCodeId(),
				promoCodeEO.getPromoCodeName(),
				promoCodeEO.getValidSince(),
				promoCodeEO.getValidUntil());

		BCcSubSubChannelEO subSubChannelEO = protocolAccountingDefinitionEO.getSubSubChannel();
		BCiProtocolAccountingValidityKeyValueOTO subSubChannelKeyValueOTO = protocolAccountingDefinitionTOHelper.fillProtocolAccountingValidityKeyValueOTO(
				new BCcgdProtocolAccountingValidityKeyValueOTO(),
				subSubChannelEO.getSubSubChannelId(),
				subSubChannelEO.getSubSubChannelName(),
				subSubChannelEO.getValidSince(),
				subSubChannelEO.getValidUntil());

		Date minimalValidSince = resolveMinimalValidSince(
				protocolAccountingDefinitionEO,
				null,
				protocolAccountingDefinitionEO.getPromoCode(),
				protocolAccountingDefinitionEO.getSubSubChannel());
		Date maximalValidSince = resolveMaximalValidSince(
				protocolAccountingDefinitionEO,
				null,
				protocolAccountingDefinitionEO.getPromoCode(),
				protocolAccountingDefinitionEO.getSubSubChannel());
		Date minimalValidUntil = resolveMinimalValidUntil(
				protocolAccountingDefinitionEO,
				protocolAccountingDefinitionEO.getPromoCode(),
				protocolAccountingDefinitionEO.getSubSubChannel());
		Date maximalValidUntil = resolveMaximalValidUntil(
				protocolAccountingDefinitionEO,
				null,
				protocolAccountingDefinitionEO.getPromoCode(),
				protocolAccountingDefinitionEO.getSubSubChannel());

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionDataMarketFieldPermissionLevel(
				sessionUser, aProtocolAccountingDefinitionId);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionDataMandantFieldPermissionLevel(
				sessionUser, aProtocolAccountingDefinitionId);

		BCnPermissionLevel protocolAccountingDefinitionModificationPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionModificationPermissionLevel(
				sessionUser, aProtocolAccountingDefinitionId);
		BCnPermissionLevel protocolAccountingDefinitionDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionDeletionPermissionLevel(
				sessionUser, aProtocolAccountingDefinitionId);
		BCnPermissionLevel protocolAccountingDefinitionTerminationPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionTerminationPermissionLevel(
				sessionUser, aProtocolAccountingDefinitionId);

		BCiProtocolAccountingDefinitionDetailOTO protocolAccountingDefinitionDetailOTO = protocolAccountingDefinitionTOHelper.fillProtocolAccountingDefinitionDetailOTO(
				new BCcgdProtocolAccountingDefinitionDetailOTO(),
				protocolAccountingDefinitionEO,
				promoCodeKeyValueOTO,
				subSubChannelKeyValueOTO,
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				maximalValidUntil,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolAccountingDefinitionModificationPermissionLevel,
				protocolAccountingDefinitionDeletionPermissionLevel,
				protocolAccountingDefinitionTerminationPermissionLevel);

		return protocolAccountingDefinitionDetailOTO;
	}

	private Date resolveMinimalValidSince(
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			BCcProtocolAccountingDefinitionEO aSourceProtocolAccountingDefinitionEO,
			BCcPromoCodeEO aPromoCodeEO,
			BCcSubSubChannelEO aSubSubChannelEO) {

		Date todayValidSince = normalizeValidSince(BCsDateTimeUtils.createCurrentDate());
		Date tomorrowValidSince = normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);

		if (aProtocolAccountingDefinitionEO != null) {
			Date definitionValidSince = aProtocolAccountingDefinitionEO.getValidSince();
			if (definitionValidSince.compareTo(tomorrowValidSince) < 0) {
				return definitionValidSince;
			}

			Date minimalAvailableValidSinceInPromoCodeSubSubChannel = resolveMinimalAvailableValidSinceInPromoCodeSubSubChannel(
					definitionValidSince, aPromoCodeEO, aSubSubChannelEO);
			if (minimalAvailableValidSinceInPromoCodeSubSubChannel.compareTo(todayValidSince) < 0) {
				return todayValidSince;
			}
			else {
				return minimalAvailableValidSinceInPromoCodeSubSubChannel;
			}
		}
		else if (aSourceProtocolAccountingDefinitionEO != null) {
			return tomorrowValidSince;
		}
		else {
			return todayValidSince;
		}
	}

	private Date resolveMaximalValidSince(
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			BCcProtocolAccountingDefinitionEO aSourceProtocolAccountingDefinitionEO,
			BCcPromoCodeEO aPromoCodeEO,
			BCcSubSubChannelEO aSubSubChannelEO) {

		Date tomorrowValidSince = normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);

		if (aProtocolAccountingDefinitionEO != null && aProtocolAccountingDefinitionEO.getProtocolAccountingDefinitionId() != null) {
			Date definitionValidSince = aProtocolAccountingDefinitionEO.getValidSince();
			if (definitionValidSince.compareTo(tomorrowValidSince) < 0) {
				return definitionValidSince;
			}

			Date maximalAvailableValidUntilInPromoCodeSubSubChannel = resolveMaximalAvailableValidUntilInPromoCodeSubSubChannel(
					aProtocolAccountingDefinitionEO.getValidUntil(), aPromoCodeEO, aSubSubChannelEO);

			return normalizeValidSince(maximalAvailableValidUntilInPromoCodeSubSubChannel);
		}
		else if (aSourceProtocolAccountingDefinitionEO != null) {
			Date maximalAvailableValidUntilInPromoCodeSubSubChannel = resolveMaximalAvailableValidUntilInPromoCodeSubSubChannel(
					aSourceProtocolAccountingDefinitionEO.getValidUntil(), aPromoCodeEO, aSubSubChannelEO);

			return normalizeValidSince(maximalAvailableValidUntilInPromoCodeSubSubChannel);
		}
		else {
			return normalizeValidSince(resolvePromoCodeSubSubChannelValidUntil(aPromoCodeEO, aSubSubChannelEO));
		}
	}

	private Date resolveMinimalValidUntil(
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			BCcPromoCodeEO aPromoCodeEO,
			BCcSubSubChannelEO aSubSubChannelEO) {

		Date tomorrowValidUntil = normalizeValidUntil(BCsDateTimeUtils.createCurrentDate(), 1);

		if (aProtocolAccountingDefinitionEO != null && aProtocolAccountingDefinitionEO.getProtocolAccountingDefinitionId() != null) {

			Date definitionValidUntil = aProtocolAccountingDefinitionEO.getValidUntil();

			Date maximalAvailableValidUntilInPromoCodeSubSubChannel = resolveMaximalAvailableValidUntilInPromoCodeSubSubChannel(
					definitionValidUntil, aPromoCodeEO, aSubSubChannelEO);

			if (maximalAvailableValidUntilInPromoCodeSubSubChannel.compareTo(tomorrowValidUntil) < 0) {
				return definitionValidUntil;
			}

			return BCsCommonUtils.resolveMinValue(definitionValidUntil, tomorrowValidUntil);
		}
		else {
			return tomorrowValidUntil;
		}
	}

	private Date resolveMaximalValidUntil(
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			BCcProtocolAccountingDefinitionEO aSourceProtocolAccountingDefinitionEO,
			BCcPromoCodeEO aPromoCodeEO,
			BCcSubSubChannelEO aSubSubChannelEO) {

		Date tomorrowValidUntil = normalizeValidUntil(BCsDateTimeUtils.createCurrentDate(), 1);

		if (aProtocolAccountingDefinitionEO != null) {
			Date definitionValidUntil = aProtocolAccountingDefinitionEO.getValidUntil();

			Date maximalAvailableValidUntilInPromoCodeSubSubChannel = resolveMaximalAvailableValidUntilInPromoCodeSubSubChannel(
					definitionValidUntil, aPromoCodeEO, aSubSubChannelEO);

			if (maximalAvailableValidUntilInPromoCodeSubSubChannel.compareTo(tomorrowValidUntil) < 0) {
				return definitionValidUntil;
			}

			return maximalAvailableValidUntilInPromoCodeSubSubChannel;
		}
		else if (aSourceProtocolAccountingDefinitionEO != null) {
			Date maximalAvailableValidUntilInPromoCodeSubSubChannel = resolveMaximalAvailableValidUntilInPromoCodeSubSubChannel(
					aSourceProtocolAccountingDefinitionEO.getValidUntil(), aPromoCodeEO, aSubSubChannelEO);

			return maximalAvailableValidUntilInPromoCodeSubSubChannel;
		}
		else {
			return resolvePromoCodeSubSubChannelValidUntil(aPromoCodeEO, aSubSubChannelEO);
		}
	}

	private Date resolvePromoCodeSubSubChannelValidSince(BCcPromoCodeEO aPromoCodeEO, BCcSubSubChannelEO aSubSubChannelEO) {
		Date promoCodeValidSince = aPromoCodeEO.getValidSince();
		Date subSubChannelValidSince = aSubSubChannelEO.getValidSince();
		return BCsCommonUtils.resolveMaxValue(promoCodeValidSince, subSubChannelValidSince);
	}

	private Date resolveMinimalAvailableValidSinceInPromoCodeSubSubChannel(
			Date aCurrentValidSince,
			BCcPromoCodeEO aPromoCodeEO,
			BCcSubSubChannelEO aSubSubChannelEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Date lastProtocolAccountingDefinitionValidUntil = protocolDAO.getMaximalProtocolAccountingDefinitionValidUntil(
				aPromoCodeEO.getPromoCodeId(),
				aSubSubChannelEO.getSubSubChannelId(),
				null,
				BCcDateRange.of(null, aCurrentValidSince));

		return lastProtocolAccountingDefinitionValidUntil != null
				? normalizeValidSince(lastProtocolAccountingDefinitionValidUntil, 1)
				: resolvePromoCodeSubSubChannelValidSince(aPromoCodeEO, aSubSubChannelEO);
	}

	private Date resolvePromoCodeSubSubChannelValidUntil(BCcPromoCodeEO aPromoCodeEO, BCcSubSubChannelEO aSubSubChannelEO) {
		Date promoCodeValidUntil = aPromoCodeEO.getValidUntil();
		Date subSubChannelValidUntil = aSubSubChannelEO.getValidUntil();
		return BCsCommonUtils.resolveMinValue(promoCodeValidUntil, subSubChannelValidUntil);
	}

	private Date resolveMaximalAvailableValidUntilInPromoCodeSubSubChannel(
			Date aCurrentValidUntil,
			BCcPromoCodeEO aPromoCodeEO,
			BCcSubSubChannelEO aSubSubChannelEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Date firstProtocolAccountingDefinitionValidSince = protocolDAO.getMinimalProtocolAccountingDefinitionValidSince(
				aPromoCodeEO.getPromoCodeId(),
				aSubSubChannelEO.getSubSubChannelId(),
				BCcDateRange.of(aCurrentValidUntil, null),
				null);

		return firstProtocolAccountingDefinitionValidSince != null
				? normalizeValidUntil(firstProtocolAccountingDefinitionValidSince, -1)
				: resolvePromoCodeSubSubChannelValidUntil(aPromoCodeEO, aSubSubChannelEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolAccountingDefinitionDetailOTO getProtocolAccountingDefinitionDetailForNew(
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId,
			BCcDataId aSourceProtocolAccountingDefinitionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateProtocolAccountingDefinitionCreationAccess(sessionUser, aPromoCodeId, aSubSubChannelId, aSourceProtocolAccountingDefinitionId);

		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);
		BCiProtocolAccountingValidityKeyValueOTO promoCodeKeyValueOTO = protocolAccountingDefinitionTOHelper.fillProtocolAccountingValidityKeyValueOTO(
				new BCcgdProtocolAccountingValidityKeyValueOTO(),
				promoCodeEO.getPromoCodeId(),
				promoCodeEO.getPromoCodeName(),
				promoCodeEO.getValidSince(),
				promoCodeEO.getValidUntil());

		BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(aSubSubChannelId, LockMode.NONE);
		BCiProtocolAccountingValidityKeyValueOTO subSubChannelKeyValueOTO = protocolAccountingDefinitionTOHelper.fillProtocolAccountingValidityKeyValueOTO(
				new BCcgdProtocolAccountingValidityKeyValueOTO(),
				subSubChannelEO.getSubSubChannelId(),
				subSubChannelEO.getSubSubChannelName(),
				subSubChannelEO.getValidSince(),
				subSubChannelEO.getValidUntil());

		BCcProtocolAccountingDefinitionEO sourceProtocolAccountingDefinitionEO = aSourceProtocolAccountingDefinitionId == null
				? null : protocolDAO.getProtocolAccountingDefinition(aSourceProtocolAccountingDefinitionId, LockMode.NONE);

		Date validSince = normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		Date validUntil = aSourceProtocolAccountingDefinitionId == null
				? BCsCommonUtils.resolveMinValue(promoCodeEO.getValidUntil(), subSubChannelEO.getValidUntil())
				: sourceProtocolAccountingDefinitionEO.getValidUntil();

		Date minimalValidSince = resolveMinimalValidSince(null, sourceProtocolAccountingDefinitionEO, promoCodeEO, subSubChannelEO);
		Date maximalValidSince = resolveMaximalValidSince(null, sourceProtocolAccountingDefinitionEO, promoCodeEO, subSubChannelEO);
		Date minimalValidUntil = resolveMinimalValidUntil(null, promoCodeEO, subSubChannelEO);
		Date maximalValidUntil = resolveMaximalValidUntil(null, sourceProtocolAccountingDefinitionEO, promoCodeEO, subSubChannelEO);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionDataMarketFieldPermissionLevel(
				sessionUser, null);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionDataMandantFieldPermissionLevel(
				sessionUser, null);

		BCnPermissionLevel protocolAccountingDefinitionModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolAccountingDefinitionDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolAccountingDefinitionTerminationPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiProtocolAccountingDefinitionDetailOTO protocolAccountingDefinitionDetailOTO = protocolAccountingDefinitionTOHelper.fillProtocolAccountingDefinitionDetailOTOForNew(
				new BCcgdProtocolAccountingDefinitionDetailOTO(),
				promoCodeEO.getMarket(),
				promoCodeEO.getMandant(),
				sourceProtocolAccountingDefinitionEO,
				promoCodeKeyValueOTO,
				subSubChannelKeyValueOTO,
				validSince,
				validUntil,
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				maximalValidUntil,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolAccountingDefinitionModificationPermissionLevel,
				protocolAccountingDefinitionDeletionPermissionLevel,
				protocolAccountingDefinitionTerminationPermissionLevel);

		return protocolAccountingDefinitionDetailOTO;
	}

	private void validateProtocolAccountingDefinitionCreationAccess(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId,
			BCcDataId aSourceProtocolAccountingDefinitionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		if (aSourceProtocolAccountingDefinitionId != null) {

			BCcProtocolAccountingDefinitionEO sourceProtocolAccountingDefinitionEO = protocolDAO.getProtocolAccountingDefinition(
					aSourceProtocolAccountingDefinitionId,
					LockMode.NONE);

			BCnPermissionLevel splittingPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionSplittingPermissionLevel(
					aSessionUser, aSourceProtocolAccountingDefinitionId);

			if (!BCnPermissionLevel.ENABLED.equals(splittingPermissionLevel)) {
				throw new AccessDeniedException("The user is not allowed to split this definition!");
			}

			BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);
			if (!BCsObjectUtils.objectsEqual(sourceProtocolAccountingDefinitionEO.getPromoCode(), promoCodeEO)) {
				throw new IllegalArgumentException("Source protocol accounting definition is connected to different promo code than is given!");
			}

			BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(aSubSubChannelId, LockMode.NONE);
			if (!BCsObjectUtils.objectsEqual(sourceProtocolAccountingDefinitionEO.getSubSubChannel(), subSubChannelEO)) {
				throw new IllegalArgumentException("Source protocol accounting definition is connected to different sub sub channel than is given!");
			}

		}
		else {
			BCnPermissionLevel creationPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionCreationPermissionLevel(
					aSessionUser, aPromoCodeId, aSubSubChannelId);

			if (!BCnPermissionLevel.ENABLED.equals(creationPermissionLevel)) {
				throw new AccessDeniedException("The user is not allowed to create this definition!");
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCcDataId createProtocolAccountingDefinition(BCiNewProtocolAccountingDefinitionITO aNewProtocolAccountingDefinitionITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataId promoCodeId = aNewProtocolAccountingDefinitionITO.getPromoCodeId();
		BCcDataId subSubChannelId = aNewProtocolAccountingDefinitionITO.getSubSubChannelId();
		BCcDataId SourceProtocolAccountingDefinitionId = aNewProtocolAccountingDefinitionITO.getSourceProtocolAccountingDefinitionId();

		validateProtocolAccountingDefinitionCreationAccess(
				sessionUser,
				promoCodeId,
				subSubChannelId,
				SourceProtocolAccountingDefinitionId);

		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(promoCodeId, LockMode.NONE);
		BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(subSubChannelId, LockMode.NONE);

		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = new BCcProtocolAccountingDefinitionEO();
		protocolAccountingDefinitionEO.setPromoCode(promoCodeEO);
		protocolAccountingDefinitionEO.setSubSubChannel(subSubChannelEO);

		updateProtocolAccountingDefinition(
				sessionUser,
				protocolAccountingDefinitionEO,
				aNewProtocolAccountingDefinitionITO,
				aNewProtocolAccountingDefinitionITO.getPromoCodeId(),
				aNewProtocolAccountingDefinitionITO.getSubSubChannelId(),
				aNewProtocolAccountingDefinitionITO.getSourceProtocolAccountingDefinitionId());

		if (SourceProtocolAccountingDefinitionId != null) {
			BCcProtocolAccountingDefinitionEO sourceProtocolAccountingDefinitionEO =
					protocolDAO.getProtocolAccountingDefinition(SourceProtocolAccountingDefinitionId, LockMode.NONE);

			Date validUntil = normalizeValidUntil(BCsDateTimeUtils.createCurrentDate());
			sourceProtocolAccountingDefinitionEO.setValidUntil(validUntil);
		}

		protocolAccountingDefinitionEO = protocolDAO.insertProtocolAccountingDefinition(protocolAccountingDefinitionEO);

		return protocolAccountingDefinitionEO.getProtocolAccountingDefinitionId();
	}

	private void updateProtocolAccountingDefinition(
			BCiSessionUser aSessionUser,
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			BCiProtocolAccountingDefinitionITO aProtocolAccountingDefinitionITO,
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId,
			BCcDataId aSourceProtocolAccountingDefinitionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);
		BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(aSubSubChannelId, LockMode.NONE);
		BCcProtocolAccountingDefinitionEO sourceProtocolAccountingDefinitionEO = aSourceProtocolAccountingDefinitionId == null
				? null : protocolDAO.getProtocolAccountingDefinition(aSourceProtocolAccountingDefinitionId, LockMode.NONE);

		Date normalizedValidSince = normalizeValidSince(aProtocolAccountingDefinitionITO.getValidSince());
		Date normalizedValidUntil = normalizeValidUntil(aProtocolAccountingDefinitionITO.getValidUntil());

		validateValidSinceAndUntil(
				aSessionUser,
				aProtocolAccountingDefinitionEO.getProtocolAccountingDefinitionId() == null ? null : aProtocolAccountingDefinitionEO,
				sourceProtocolAccountingDefinitionEO,
				promoCodeEO,
				subSubChannelEO,
				normalizedValidSince,
				normalizedValidUntil);

		validateEotpCode(aProtocolAccountingDefinitionEO, aProtocolAccountingDefinitionITO.getEotpCode());

		boolean changed = updateValue(
				aProtocolAccountingDefinitionITO.getOpeCode(),
				aProtocolAccountingDefinitionEO.getOpeCode(),
				aProtocolAccountingDefinitionEO::setOpeCode,
				false);
		changed = updateValue(
				aProtocolAccountingDefinitionITO.getEotpCode(),
				aProtocolAccountingDefinitionEO.getEotpCode(),
				aProtocolAccountingDefinitionEO::setEotpCode,
				changed);
		changed = updateValue(
				normalizedValidSince,
				aProtocolAccountingDefinitionEO.getValidSince(),
				aProtocolAccountingDefinitionEO::setValidSince,
				changed);
		changed = updateValue(
				normalizedValidUntil,
				aProtocolAccountingDefinitionEO.getValidUntil(),
				aProtocolAccountingDefinitionEO::setValidUntil,
				changed);

		if (changed) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			if (aProtocolAccountingDefinitionEO.getProtocolAccountingDefinitionId() == null) {
				aProtocolAccountingDefinitionEO.setCreatedBy(userEO);
				aProtocolAccountingDefinitionEO.setCreatedAt(currentDate);
			}
			aProtocolAccountingDefinitionEO.setChangedBy(userEO);
			aProtocolAccountingDefinitionEO.setChangedAt(currentDate);
		}
	}

	private void validateValidSinceAndUntil(
			BCiSessionUser aSessionUser,
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			BCcProtocolAccountingDefinitionEO aSourceProtocolAccountingDefinitionEO,
			BCcPromoCodeEO aPromoCodeEO,
			BCcSubSubChannelEO aSubSubChannelEO,
			Date aNormalizedValidSince,
			Date aNormalizedValidUntil) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProtocolAccountingDefinitionEO> protocolAccountingDefinitionList = protocolDAO.getProtocolAccountingDefinitionList(
				aPromoCodeEO.getPromoCodeId(),
				aSubSubChannelEO.getSubSubChannelId(),
				BCcDateRange.of(null, aNormalizedValidUntil),
				BCcDateRange.of(aNormalizedValidSince, null));

		if (!protocolAccountingDefinitionList.isEmpty() && protocolAccountingDefinitionList.size() != 1
				&& !protocolAccountingDefinitionList.get(0).equals(aSourceProtocolAccountingDefinitionEO)) {

			String validSinceValue = BCsCommonUtils.formatShortDate(
					aNormalizedValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());
			String validUntilValue = BCsCommonUtils.formatShortDate(
					aNormalizedValidUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLACCOUNTINGDEFINITION_FASADE_VALIDITYCOLLISION,
							validSinceValue,
							validUntilValue),
					BCnMessageType.ERROR);
		}

		if (aNormalizedValidSince.after(aNormalizedValidUntil)) {
			throw new IllegalArgumentException("Invalid validSince/until");
		}

		validateValidSince(
				aProtocolAccountingDefinitionEO,
				aSourceProtocolAccountingDefinitionEO,
				aPromoCodeEO,
				aSubSubChannelEO,
				aNormalizedValidSince);
		validateValidUntil(
				aProtocolAccountingDefinitionEO,
				aSourceProtocolAccountingDefinitionEO,
				aPromoCodeEO,
				aSubSubChannelEO,
				aNormalizedValidUntil);
	}

	private void validateValidSince(
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			BCcProtocolAccountingDefinitionEO aSourceProtocolAccountingDefinitionEO,
			BCcPromoCodeEO aPromoCodeEO,
			BCcSubSubChannelEO aSubSubChannelEO,
			Date aNormalizedValidSince) {

		Date minimalValidSince = resolveMinimalValidSince(
				aProtocolAccountingDefinitionEO,
				aSourceProtocolAccountingDefinitionEO,
				aPromoCodeEO,
				aSubSubChannelEO);
		Date maximalValidSince = resolveMaximalValidSince(
				aProtocolAccountingDefinitionEO,
				aSourceProtocolAccountingDefinitionEO,
				aPromoCodeEO,
				aSubSubChannelEO);

		validateDate(
				aNormalizedValidSince,
				minimalValidSince,
				maximalValidSince,
				BCcgFacadeTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_DETAIL_OTO.VALID_SINCE);

	}

	private void validateValidUntil(
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			BCcProtocolAccountingDefinitionEO aSourceProtocolAccountingDefinitionEO,
			BCcPromoCodeEO aPromoCodeEO,
			BCcSubSubChannelEO aSubSubChannelEO,
			Date aNormalizedValidUntil) {

		Date minimalValidUntil = resolveMinimalValidUntil(aProtocolAccountingDefinitionEO, aPromoCodeEO, aSubSubChannelEO);
		Date maximalValidUntil = resolveMaximalValidUntil(
				aProtocolAccountingDefinitionEO,
				aSourceProtocolAccountingDefinitionEO,
				aPromoCodeEO,
				aSubSubChannelEO);

		validateDate(
				aNormalizedValidUntil,
				minimalValidUntil,
				maximalValidUntil,
				BCcgFacadeTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_DETAIL_OTO.VALID_UNTIL);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_ACCOUNTING_DEFINITION, paramName = "aChangedProtocolAccountingDefinitionITO.protocolAccountingDefinitionId")
	@EntityLock(entityClass = BCcProtocolAccountingDefinitionEO.class, idParamName= "aChangedProtocolAccountingDefinitionITO.protocolAccountingDefinitionId")
	public void modifyProtocolAccountingDefinition(BCiChangedProtocolAccountingDefinitionITO aChangedProtocolAccountingDefinitionITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO =
				protocolDAO.getProtocolAccountingDefinition(
						aChangedProtocolAccountingDefinitionITO.getProtocolAccountingDefinitionId(),
						LockMode.PESSIMISTIC_WRITE);

		updateProtocolAccountingDefinition(
				sessionUser,
				protocolAccountingDefinitionEO,
				aChangedProtocolAccountingDefinitionITO,
				protocolAccountingDefinitionEO.getPromoCode().getPromoCodeId(),
				protocolAccountingDefinitionEO.getSubSubChannel().getSubSubChannelId(),
				null);

		protocolAccountingDefinitionEO.setChangeTimestamp(aChangedProtocolAccountingDefinitionITO.getChangeTimestamp());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_PROTOCOL_ACCOUNTING_DEFINITION, paramName = PROTOCOL_ACCOUNTING_DEFINITION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolAccountingDefinitionEO.class, idParamName= PROTOCOL_ACCOUNTING_DEFINITION_ID_PARAM_NAME)
	public void deleteProtocolAccountingDefinition(BCcDataId aProtocolAccountingDefinitionId, Long aChangeTimestamp) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO =
				protocolDAO.getProtocolAccountingDefinition(
						aProtocolAccountingDefinitionId,
						LockMode.PESSIMISTIC_WRITE);

		protocolAccountingDefinitionEO.setChangeTimestamp(aChangeTimestamp);

		protocolDAO.deleteProtocolAccountingDefinition(protocolAccountingDefinitionEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.TERMINATE_PROTOCOL_ACCOUNTING_DEFINITION, paramName = PROTOCOL_ACCOUNTING_DEFINITION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolAccountingDefinitionEO.class, idParamName= PROTOCOL_ACCOUNTING_DEFINITION_ID_PARAM_NAME)
	public void terminateProtocolAccountingDefinition(BCcDataId aProtocolAccountingDefinitionId, Long aChangeTimestamp) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO =
				protocolDAO.getProtocolAccountingDefinition(
						aProtocolAccountingDefinitionId,
						LockMode.PESSIMISTIC_WRITE);

		Date validUntil = normalizeValidUntil(BCsDateTimeUtils.createCurrentDate());
		protocolAccountingDefinitionEO.setValidUntil(validUntil);

		protocolAccountingDefinitionEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition protocolAccountingDefinitionSecurityCondition = protocolSecurityResolver.resolveProtocolAccountingDefinitionSecurityCondition(
				getSessionUser(),
				false);
		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				protocolAccountingDefinitionSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiGeneralMarketMandantSecurityCondition protocolAccountingDefinitionSecurityCondition = protocolSecurityResolver.resolveProtocolAccountingDefinitionSecurityCondition(
				getSessionUser(),
				false);
		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				protocolAccountingDefinitionSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}
}