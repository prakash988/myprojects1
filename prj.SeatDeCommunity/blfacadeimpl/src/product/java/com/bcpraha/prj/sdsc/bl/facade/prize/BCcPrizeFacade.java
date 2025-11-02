package com.bcpraha.prj.sdsc.bl.facade.prize;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.orm.concurrency.BCcAbstractTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineNotificationType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeState;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnAcceptedPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnNewPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnRefusedPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiAcceptedPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiNewPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiRefusedPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.prize.BCiPrizeCoreService;
import com.bcpraha.prj.sdsc.bl.core.prize.BCiPrizeSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.prize.report.BCiProfitTaxationReportService;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdAcceptedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdNewPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdPrizeAcceptanceDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdPrizeModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdPrizeModificationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdRefusedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiAcceptedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiNewPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeAcceptanceDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeAcceptanceITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeModificationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiRefusedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCnPrizeAcceptanceDecisionType;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPrizeFacade}
 * </p>
 * <p>
 * Description: Prize facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 5/3/2019 10:42 AM
 */
@Service
public class BCcPrizeFacade extends BCcCommonFacade implements BCiPrizeFacade {

	private static final String PRIZE_ID_PARAM_NAME = "aPrizeId";

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiPrizeTOResolver prizeTOResolver;

	@Autowired
	private BCiProfitTaxationReportService profitTaxationReportService;

	@Autowired
	private BCiPrizeSecurityResolver prizeSecurityResolver;

	@Autowired
	private BCcPrizeTOHelper prizeTOHelper;

	@Autowired
	private BCiPrizeCoreService prizeCoreService;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_SALESMAN_PRIZE)
	public BCiViewConfigurationOTO modifySalesmanPrizeViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.SALESMAN_PRIZE);
		BCiSessionUser sessionUser = getSessionUser();

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextMap = new HashMap<>();

		BCnPermissionLevel newPrizeListViewingPermissionLevel = prizeSecurityResolver.resolveNewPrizeListViewingPermissionLevel(sessionUser);
		widgetPermissionLevelMap.put(BCnWidgetType.NEW_PRIZE_LIST, newPrizeListViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.NEW_PRIZE_LIST, null);

		BCnPermissionLevel acceptedPrizeListViewingPermissionLevel = prizeSecurityResolver.resolveAcceptedPrizeListViewingPermissionLevel(
				sessionUser);
		widgetPermissionLevelMap.put(BCnWidgetType.ACCEPTED_PRIZE_LIST, acceptedPrizeListViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.ACCEPTED_PRIZE_LIST, null);

		BCnPermissionLevel refusedPrizeListViewingPermissionLevel = prizeSecurityResolver.resolveRefusedPrizeListViewingPermissionLevel(
				sessionUser);
		widgetPermissionLevelMap.put(BCnWidgetType.REFUSED_PRIZE_LIST, refusedPrizeListViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.REFUSED_PRIZE_LIST, null);

		systemTOResolver.resolveSalesmanContextSelectionWidgetConfiguration(sessionUser, null, widgetPermissionLevelMap, widgetContextMap);
		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_NEW_PRIZE_LIST)
	public BCiNewPrizeBrowseViewOTO getNewPrizeBrowseView(Integer aPrizeAvailableYear, BCiDataFilterITO<?> aDataFilter) {

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, false);
		Integer selectedYear = resolveYear(sessionUser, aPrizeAvailableYear);

		List<BCiNewPrizeItemOTO> newPrizeItemList;
		Long newPrizeItemCount;

		if (salesmanId != null) {
			Set<BCcDataId> salesmanIdSet = systemCoreService.resolveGroupedSalesmanIdSet(sessionUser.getCurrentDepartmentId(), salesmanId);

			newPrizeItemList = prizeDAO.getNewPrizeItemList(sessionUser.getCurrentDepartmentId(), salesmanIdSet, selectedYear, aDataFilter);
			newPrizeItemCount = prizeDAO.getNewPrizeItemCount(sessionUser.getCurrentDepartmentId(), salesmanIdSet, selectedYear, aDataFilter);
		}
		else {
			newPrizeItemList = Collections.emptyList();
			newPrizeItemCount = 0L;
		}

		BCnPermissionLevel viewNewPrizePermissionLevel = prizeSecurityResolver.resolveNewPrizeListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel prizeAcceptanceDecidingPermissionLevel = prizeSecurityResolver.resolvePrizeAcceptanceDecidingPermissionLevel(
				sessionUser,
				null);

		BCiNewPrizeBrowseViewOTO newPrizeBrowseViewOTO = prizeTOHelper.fillNewPrizeBrowseViewOTO(
				new BCcgdNewPrizeBrowseViewOTO(),
				newPrizeItemList,
				newPrizeItemCount,
				selectedYear,
				viewNewPrizePermissionLevel,
				prizeAcceptanceDecidingPermissionLevel);

		return newPrizeBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_NEW_PRIZE_LIST)
	public BCiGridConfigurationOTO modifyNewPrizeGridConfiguration(
			BCnNewPrizeGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_NEW_PRIZE_LIST)
	public String getNewPrizeBrowseExportAsyncProcess(Integer aPrizeAvailableYear, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createNewPrizeBrowseExport(aPrizeAvailableYear, aFilter, processTask));

		return pId;
	}

	private BCcDataId createNewPrizeBrowseExport(
			Integer aPrizeAvailableYear,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> resolvePrizeItemListForExport(
						sessionUser,
						salesmanIdSet -> getDaoManager().getPrizeDAO().getNewPrizeItemList(
								sessionUser.getCurrentDepartmentId(),
								salesmanIdSet,
								aPrizeAvailableYear,
								filter))));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.DECIDE_PRIZE_ACCEPTANCE, paramName = PRIZE_ID_PARAM_NAME)
	public BCiPrizeAcceptanceDataOTO getPrizeAcceptanceData(BCcDataId aPrizeId) {

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();

		BCcPrizeEO prizeEO = prizeDAO.getPrize(aPrizeId, LockMode.NONE);

		List<BCnPrizeAcceptanceDecisionType> availablePrizeAcceptanceDecisionTypeList = resolveAvailablePrizeAcceptanceDecisionTypeList(aPrizeId);

		BCiPrizeAcceptanceDataOTO prizeAcceptanceDataOTO = prizeTOHelper.fillPrizeAcceptanceDataOTO(
				new BCcgdPrizeAcceptanceDataOTO(),
				prizeEO,
				availablePrizeAcceptanceDecisionTypeList);

		return prizeAcceptanceDataOTO;
	}

	private List<BCnPrizeAcceptanceDecisionType> resolveAvailablePrizeAcceptanceDecisionTypeList(BCcDataId aPrizeId) {

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();
		BCcPrizeEO prizeEO = prizeDAO.getPrize(aPrizeId, LockMode.NONE);
		BCcPrizeDefinitionEO prizeDefinitionEO = prizeEO.getPrizeDefinition();

		List<BCnPrizeAcceptanceDecisionType> availablePrizeAcceptanceDecisionTypeList = new ArrayList<>();
		availablePrizeAcceptanceDecisionTypeList.add(BCnPrizeAcceptanceDecisionType.ACCEPT);
		availablePrizeAcceptanceDecisionTypeList.add(BCnPrizeAcceptanceDecisionType.REFUSE);

		if (prizeDefinitionEO.isPrizeSplitPossible() && prizeEO.getPrizeCount() > 1) {
			availablePrizeAcceptanceDecisionTypeList.add(BCnPrizeAcceptanceDecisionType.PARTIAL_ACCEPTANCE);
		}

		return availablePrizeAcceptanceDecisionTypeList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.DECIDE_PRIZE_ACCEPTANCE, paramName = "aPrizeAcceptanceITO.prizeId")
	public void decidePrizeAcceptance(BCiPrizeAcceptanceITO aPrizeAcceptanceITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId prizeId = aPrizeAcceptanceITO.getPrizeId();
		BCnPrizeAcceptanceDecisionType prizeAcceptanceDecisionType = aPrizeAcceptanceITO.getPrizeAcceptanceDecisionType();

		if (!resolveAvailablePrizeAcceptanceDecisionTypeList(prizeId).contains(prizeAcceptanceDecisionType)) {
			throw new IllegalStateException("Invalid prize acceptance decision type [" + prizeAcceptanceDecisionType + "]!");
		}

		if (BCnPrizeAcceptanceDecisionType.ACCEPT.equals(prizeAcceptanceDecisionType)) {
			prizeCoreService.acceptPrize(sessionUser, prizeId);
		}
		else if (BCnPrizeAcceptanceDecisionType.REFUSE.equals(prizeAcceptanceDecisionType)) {
			prizeCoreService.refusePrize(sessionUser, prizeId);
		}
		else if (BCnPrizeAcceptanceDecisionType.PARTIAL_ACCEPTANCE.equals(prizeAcceptanceDecisionType)) {
			prizeCoreService.partiallyAcceptPrize(sessionUser, prizeId, aPrizeAcceptanceITO.getAcceptedPrizeCount());
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_ACCEPTED_PRIZE_LIST)
	public BCiAcceptedPrizeBrowseViewOTO getAcceptedPrizeBrowseView(Integer aPrizeAvailableYear, BCiDataFilterITO<?> aDataFilter) {

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, false);
		Integer selectedYear = resolveYear(sessionUser, aPrizeAvailableYear);

		List<BCiAcceptedPrizeItemOTO> acceptedPrizeItemList;
		Long acceptedPrizeItemCount;
		BigDecimal totalTaxPaidBySeat;

		if (salesmanId != null) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			Integer currentYear = BCsDateTimeUtils.createYearOfDate(
					currentDate,
					sessionUser.getCurrentTimeZone(),
					sessionUser.getCurrentLocale());

			Set<BCcDataId> salesmanIdSet = systemCoreService.resolveGroupedSalesmanIdSet(sessionUser.getCurrentDepartmentId(), salesmanId);

			acceptedPrizeItemList = prizeDAO.getAcceptedPrizeItemList(
					sessionUser.getCurrentDepartmentId(),
					salesmanIdSet,
					selectedYear,
					aDataFilter);
			acceptedPrizeItemCount = prizeDAO.getAcceptedPrizeCount(
					sessionUser.getCurrentDepartmentId(),
					salesmanIdSet,
					selectedYear,
					aDataFilter);
			totalTaxPaidBySeat = prizeDAO.getAcceptedPrizeTotalPrice(sessionUser.getCurrentDepartmentId(), salesmanIdSet, currentYear, true);
			totalTaxPaidBySeat = totalTaxPaidBySeat == null ? BigDecimal.ZERO : totalTaxPaidBySeat;
		}
		else {
			acceptedPrizeItemList = Collections.emptyList();
			acceptedPrizeItemCount = 0L;
			totalTaxPaidBySeat = BigDecimal.ZERO;
		}

		BCnPermissionLevel viewAcceptedPrizePermissionLevel = prizeSecurityResolver.resolveAcceptedPrizeListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel profitTaxationReportGenerationPermissionLevel = prizeSecurityResolver.resolveProfitTaxationReportGenerationPermissionLevel(
				sessionUser);

		BCiAcceptedPrizeBrowseViewOTO acceptedPrizeBrowseViewOTO = prizeTOHelper.fillAcceptedPrizeBrowseViewOTO(
				new BCcgdAcceptedPrizeBrowseViewOTO(),
				acceptedPrizeItemList,
				acceptedPrizeItemCount,
				selectedYear,
				totalTaxPaidBySeat,
				BCsCommonDaoConsts.MAX_PRICE_WITHOUT_TAX,
				viewAcceptedPrizePermissionLevel, profitTaxationReportGenerationPermissionLevel);

		return acceptedPrizeBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_ACCEPTED_PRIZE_LIST)
	public BCiGridConfigurationOTO modifyAcceptedPrizeGridConfiguration(
			BCnAcceptedPrizeGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_ACCEPTED_PRIZE_LIST)
	public String getAcceptedPrizeBrowseExportAsyncProcess(Integer aPrizeAvailableYear, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createAcceptedPrizeBrowseExport(aPrizeAvailableYear, aFilter, processTask));

		return pId;
	}

	private BCcDataId createAcceptedPrizeBrowseExport(
			Integer aPrizeAvailableYear,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter ->
						resolvePrizeItemListForExport(sessionUser, salesmanIdSet -> getDaoManager().getPrizeDAO().getAcceptedPrizeItemList(
								sessionUser.getCurrentDepartmentId(),
								salesmanIdSet,
								aPrizeAvailableYear,
								filter))));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.GENERATE_PROFIT_TAXATION_REPORT)
	public String getProfitTaxationReportAsyncProcess(Integer aYear) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createProfitTaxationReport(getSessionUser(), aYear, processTask));
		return pId;
	}

	/**
	 * @param aSessionUser session user
	 * @param aYear the year
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored report document
	 */
	private BCcDataId createProfitTaxationReport(
			BCiSessionUser aSessionUser,
			Integer aYear,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(aSessionUser, true);

		BCcDataId dataId = getDataReportExecutor().generateReport(
				profitTaxationReportService,
				aProcessTask,
				() -> prizeTOResolver.resolveProfitTaxationReportData(aSessionUser, salesmanId, aYear));
		return dataId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.GENERATE_PROFIT_TAXATION_REPORT)
	public List<Integer> getAvailableProfitTaxationYearList() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, true);
		Set<BCcDataId> salesmanIdSet = systemCoreService.resolveGroupedSalesmanIdSet(sessionUser.getCurrentDepartmentId(), salesmanId);

		List<Integer> prizeAvailableYearList = prizeDAO.getAcceptedPrizeAvailableYearList(sessionUser.getCurrentDepartmentId(), salesmanIdSet);
		return prizeAvailableYearList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_REFUSED_PRIZE_LIST)
	public BCiRefusedPrizeBrowseViewOTO getRefusedPrizeBrowseView(Integer aPrizeAvailableYear, BCiDataFilterITO<?> aDataFilter) {

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, false);
		Integer selectedYear = resolveYear(sessionUser, aPrizeAvailableYear);
		BCnPermissionLevel viewNewPrizePermissionLevel = prizeSecurityResolver.resolveRefusedPrizeListViewingPermissionLevel(sessionUser);

		List<BCiRefusedPrizeItemOTO> refusedPrizeItemList;
		Long refusedItemCount;

		if (salesmanId != null) {
			Set<BCcDataId> salesmanIdSet = systemCoreService.resolveGroupedSalesmanIdSet(sessionUser.getCurrentDepartmentId(), salesmanId);

			refusedPrizeItemList = prizeDAO.getRefusedPrizeItemList(
					sessionUser.getCurrentDepartmentId(),
					salesmanIdSet,
					selectedYear,
					aDataFilter);
			refusedItemCount = prizeDAO.getRefusedPrizeCount(sessionUser.getCurrentDepartmentId(), salesmanIdSet, selectedYear, aDataFilter);
		}
		else {
			refusedPrizeItemList = Collections.emptyList();
			refusedItemCount = 0L;
		}

		BCiRefusedPrizeBrowseViewOTO refusedPrizeBrowseViewOTO = prizeTOHelper.fillRefusedPrizeBrowseViewOTO(
				new BCcgdRefusedPrizeBrowseViewOTO(),
				refusedPrizeItemList, refusedItemCount, selectedYear,
				viewNewPrizePermissionLevel);

		return refusedPrizeBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_REFUSED_PRIZE_LIST)
	public BCiGridConfigurationOTO modifyRefusedPrizeGridConfiguration(
			BCnRefusedPrizeGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_REFUSED_PRIZE_LIST)
	public String getRefusedPrizeBrowseExportAsyncProcess(Integer aPrizeAvailableYear, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createRefusedPrizeBrowseExport(aPrizeAvailableYear, aFilter, processTask));

		return pId;
	}

	private BCcDataId createRefusedPrizeBrowseExport(
			Integer aYear,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> resolvePrizeItemListForExport(
						sessionUser,
						salesmanIdSet -> getDaoManager().getPrizeDAO().getRefusedPrizeItemList(
								sessionUser.getCurrentDepartmentId(),
								salesmanIdSet,
								aYear,
								filter))));

		return exportDocId;
	}

	private <T extends BCiOutputDataObject> List<T> resolvePrizeItemListForExport(
			BCiSessionUser aSessionUser,
			Function<Set<BCcDataId>, List<T>> aPrizeItemResolver) {
		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(aSessionUser, false);

		if (salesmanId == null) {
			return Collections.emptyList();
		}

		Set<BCcDataId> salesmanIdSet = systemCoreService.resolveGroupedSalesmanIdSet(aSessionUser.getCurrentDepartmentId(), salesmanId);
		/* HPTASK simon.kohout 16.09.2020 17:49 department */
		List<T> list = aPrizeItemResolver.apply(salesmanIdSet);
		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.NOTIFY_PRIZE_REFUSAL_DEADLINE)
	public void notifyPrizeRefusalDeadline(BCnPrizeRefusalDeadlineNotificationType aPrizeRefusalDeadlineNotificationType) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();

		int remainingDaysCount = aPrizeRefusalDeadlineNotificationType.getRemainingDaysCount();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		calendar.add(Calendar.DATE, remainingDaysCount);

		Date prizeRefusalDeadlineStartDate = BCsDateTimeUtils.getStartOfDay(calendar);
		Date prizeRefusalDeadlineEndDate = BCsDateTimeUtils.getEndOfDay(calendar);

		List<BCcPrizeEO> prizeList = prizeDAO.getPrizeList(BCnPrizeState.NEW, prizeRefusalDeadlineStartDate, prizeRefusalDeadlineEndDate);

		for (BCcPrizeEO prize : prizeList) {

			Long notificationCount = prizeDAO.getPrizeNotificationCount(prize.getPrizeId(), aPrizeRefusalDeadlineNotificationType);
			if (notificationCount > 0) {
				continue;
			}

			getTransactionalConcurrencyMediator().execute(
					() -> prizeCoreService.notifyPrizeRefusalDeadline(sessionUser, prize.getPrizeId(), aPrizeRefusalDeadlineNotificationType),
					BCcAbstractTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Prize refusal deadline notification"
			);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_PRIZE_LIST)
	public BCiViewConfigurationOTO modifyPrizeListViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.PRIZE_LIST);
		BCiSessionUser sessionUser = getSessionUser();

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextMap = new HashMap<>();

		BCnPermissionLevel prizeListViewingPermissionLevel = prizeSecurityResolver.resolvePrizeListViewingPermissionLevel(sessionUser);
		widgetPermissionLevelMap.put(BCnWidgetType.PRIZE_LIST, prizeListViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.PRIZE_LIST, null);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_PRIZE_LIST)
	public BCiPrizeBrowseViewOTO getPrizeBrowseView(
			BCcDataId aSalesmanId,
			Integer aPrizeAvailableYear,
			Boolean aActive,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();

		Set<BCcDataId> salesmanIdSet =
				aSalesmanId != null ? systemCoreService.resolveGroupedSalesmanIdSet(sessionUser.getCurrentDepartmentId(), aSalesmanId) : null;

		List<BCiPrizeItemOTO> prizeItemList = prizeDAO.getPrizeItemList(
				sessionUser.getCurrentDepartmentId(),
				salesmanIdSet,
				aPrizeAvailableYear,
				aActive,
				aDataFilter);
		Long prizeItemCount = prizeDAO.getPrizeCount(
				sessionUser.getCurrentDepartmentId(),
				salesmanIdSet,
				aPrizeAvailableYear,
				aActive,
				aDataFilter);

		BCnPermissionLevel viewPrizePermissionLevel = prizeSecurityResolver.resolvePrizeListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel prizeModificationPermissionLevel = prizeSecurityResolver.resolvePrizeModificationPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel prizeImportPermissionLevel = prizeSecurityResolver.resolvePrizeImportPermissionLevel(sessionUser);

		BCiPrizeBrowseViewOTO prizeBrowseViewOTO = prizeTOHelper.fillPrizeBrowseViewOTO(
				new BCcgdPrizeBrowseViewOTO(),
				prizeItemList,
				prizeItemCount,
				aPrizeAvailableYear,
				viewPrizePermissionLevel,
				prizeModificationPermissionLevel,
				prizeImportPermissionLevel);

		return prizeBrowseViewOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_PRIZE_LIST)
	public BCiGridConfigurationOTO modifyPrizeGridConfiguration(
			BCnPrizeGridViewType aViewType,
			BCiGridConfigurationOTO
					aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_PRIZE_LIST)
	public String getPrizeBrowseExportAsyncProcess(
			BCcDataId aSalesmanId,
			Integer aPrizeAvailableYear,
			Boolean aActive,
			BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createPrizeBrowseExport(getSessionUser(), aSalesmanId, aPrizeAvailableYear, aActive, aFilter, processTask));

		return pId;
	}

	private BCcDataId createPrizeBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesmanId,
			Integer aPrizeAvailableYear,
			Boolean aActive,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {
					Set<BCcDataId> salesmanIdSet = aSalesmanId != null
							? systemCoreService.resolveGroupedSalesmanIdSet(aSessionUser.getCurrentDepartmentId(), aSalesmanId)
							: null;
					return getDaoManager().getPrizeDAO().getPrizeItemList(
							aSessionUser.getCurrentDepartmentId(),
							salesmanIdSet,
							aPrizeAvailableYear,
							aActive,
							filter);
				}));

		return exportDocId;
	}

	private Integer resolveYear(
			BCiSessionUser aSessionUser,
			Integer aYear) {

		Integer year = aYear;

		if (year == null) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			year = BCsDateTimeUtils.createYearOfDate(
					currentDate,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());
		}
		return year;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.VIEW_PRIZE_LIST)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePrizeDocumentList(BCcDataId aPrizeId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();

		BCcPrizeEO prizeEO = prizeDAO.getPrize(aPrizeId, LockMode.NONE);

		Collection<BCcPrizeDocumentEO> prizeDocumentCollection = prizeEO.getPrizeDocumentCollection();
		List<BCiKeyValueOTO<BCcDataId, String>> availablePrizeDocumentList = prizeDocumentCollection.stream()
				.sorted(Comparator.comparing(BCcPrizeDocumentEO::getCreateDate))
				.map(aPrizeDocumentEO -> prizeTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aPrizeDocumentEO.getDocument().getDocumentId(),
						BCsCommonUtils.formatShortDateAndTime(aPrizeDocumentEO.getCreateDate(), sessionUser.getCurrentTimeZone(),
								sessionUser.getCurrentLocale()) + "_" + aPrizeDocumentEO.getDocument().getDocumentName()))
				.collect(Collectors.toList());

		return availablePrizeDocumentList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.MODIFY_PRIZE, paramName = PRIZE_ID_PARAM_NAME)
	public BCiPrizeModificationDataOTO getPrizeModificationData(
			BCcDataId aPrizeId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();

		BCcPrizeEO prizeEO = prizeDAO.getPrize(aPrizeId, LockMode.NONE);

		BCnPermissionLevel prizeAssignationModificationPermissionLevel = prizeSecurityResolver.resolvePrizeSalesmanModificationPermissionLevel(
				sessionUser,
				aPrizeId);
		BCnPermissionLevel isPrizeRefusedModificationPermissionLevel = prizeSecurityResolver.resolveIsPrizeRefusedModificationPermissionLevel(
				sessionUser,
				aPrizeId);
		BCnPermissionLevel prizeCountModificationPermissionLevel = prizeSecurityResolver.resolvePrizeCountModificationPermissionLevel(
				sessionUser,
				aPrizeId);

		BCiPrizeModificationDataOTO prizeModificationDataOTO = prizeTOHelper.fillPrizeModificationDataOTO(
				new BCcgdPrizeModificationDataOTO(),
				prizeEO,
				prizeAssignationModificationPermissionLevel,
				isPrizeRefusedModificationPermissionLevel,
				prizeCountModificationPermissionLevel);

		return prizeModificationDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.MODIFY_PRIZE, paramName = "aPrizeITO.prizeId")
	public BCiPrizeModificationResultOTO modifyPrize(
			BCiPrizeITO aPrizeITO,
			BCcDataId aFilterSalesmanId,
			BCiDataFilterITO<?> aDataFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDataId prizeId = aPrizeITO.getPrizeId();
		BCcPrizeEO prizeEO = prizeDAO.getPrize(prizeId, LockMode.PESSIMISTIC_WRITE);

		boolean isRefusedFlagChanged =
				(prizeEO.getPrizeState() == BCnPrizeState.REFUSED && !aPrizeITO.isPrizeRefused())
						|| (prizeEO.getPrizeState() != BCnPrizeState.REFUSED && aPrizeITO.isPrizeRefused());
		boolean prizeCountChanged = !BCsObjectUtils.objectsEqual(prizeEO.getPrizeCount(), aPrizeITO.getPrizeCount());

		if (prizeCountChanged && isRefusedFlagChanged) {
			throw new IllegalStateException("Prize count and IsRefused flag cannot be changed at once");
		}

		BCcSalesmanEO salesmanEO = prizeEO.getSalesman();

		BCnPermissionLevel prizeSalesmanModificationPermissionLevel = prizeSecurityResolver.resolvePrizeSalesmanModificationPermissionLevel(
				sessionUser,
				prizeEO.getPrizeId());
		BCnPermissionLevel isPrizeRefusedModificationPermissionLevel = prizeSecurityResolver.resolveIsPrizeRefusedModificationPermissionLevel(
				sessionUser,
				prizeEO.getPrizeId());
		BCnPermissionLevel prizeCountModificationPermissionLevel = prizeSecurityResolver.resolvePrizeCountModificationPermissionLevel(
				sessionUser,
				prizeEO.getPrizeId());

		BCsCommonUtils.validateValue(
				aPrizeITO.getSalesmanId(),
				salesmanEO != null ? salesmanEO.getSalesmanId() : null,
				!BCcgMetadata.DSC_PRIZE_ENTITY.SALESMAN_ID_NULLABLE,
				prizeSalesmanModificationPermissionLevel,
				"salesman id");
		BCsCommonUtils.validateValue(
				aPrizeITO.isPrizeRefused(),
				prizeEO.getPrizeState() == BCnPrizeState.REFUSED,
				!BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_STATE_NULLABLE,
				isPrizeRefusedModificationPermissionLevel,
				"prize state");
		BCsCommonUtils.validateValue(
				aPrizeITO.getPrizeCount(),
				prizeEO.getPrizeCount(),
				!BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_COUNT_NULLABLE,
				prizeCountModificationPermissionLevel,
				"prize state");

		if ((aPrizeITO.getSalesmanId() == null) != (aPrizeITO.getWonAt() == null)) {
			throw new IllegalArgumentException("Invalid salesman/won at values!");
		}

		if (aPrizeITO.getDocumentId() != null) {
			BCcDocumentEO document = resourceDAO.getDocument(aPrizeITO.getDocumentId());

			BCcPrizeDocumentEO prizeDocument = new BCcPrizeDocumentEO();
			prizeDocument.setPrize(prizeEO);
			prizeDocument.setDocument(document);
			prizeDAO.insertPrizeDocument(prizeDocument);
		}

		prizeEO.setActive(aPrizeITO.isActive());
		prizeEO.setDescription(aPrizeITO.getDescription());
		prizeEO.setChangeTimestamp(aPrizeITO.getChangeTimestamp());

		if (isRefusedFlagChanged) {
			prizeEO.setWonAt(aPrizeITO.getWonAt());
			if (aPrizeITO.isPrizeRefused()) {
				prizeCoreService.refusePrize(sessionUser, prizeId);
			}
			else {
				throw new IllegalArgumentException("Unsupported operation! Accepted prize can not be accepted again!");
			}
		}
		else if (prizeCountChanged
				|| !BCsObjectUtils.objectsEqual(aPrizeITO.getSalesmanId(), salesmanEO != null ? salesmanEO.getSalesmanId() : null)
				|| !BCsObjectUtils.objectsEqual(aPrizeITO.getWonAt(), prizeEO.getWonAt())) {
			prizeCoreService.modifyPrizeAssignation(
					sessionUser,
					prizeId,
					aPrizeITO.getSalesmanId(),
					aPrizeITO.getWonAt(),
					aPrizeITO.getPrizeCount());
		}

		prizeDAO.flush();

		Set<BCcDataId> salesmanIdSet = aFilterSalesmanId != null
				? systemCoreService.resolveGroupedSalesmanIdSet(sessionUser.getCurrentDepartmentId(), aFilterSalesmanId)
				: null;

		/* year/active is part of the data filter... */
		BCiRecordPositionInResultSetOTO prizePositionByFilter = prizeDAO.getPrizePositionByFilter(
				sessionUser.getCurrentDepartmentId(),
				prizeId,
				salesmanIdSet,
				null,
				null,
				aDataFilterITO);

		BCiPrizeModificationResultOTO prizeModificationResultOTO = prizeTOHelper.fillPrizeModificationResultOTO(
				new BCcgdPrizeModificationResultOTO(),
				prizePositionByFilter);

		return prizeModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.GENERATE_COMPETITION_PRIZES)
	public void generateCompetitionPrizes() {

		BCiDaoManager daoManager = getDaoManager();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();

		List<BCcCompetitionEO> competitionList = competitionDAO.getCompetitionList(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null,
				null,
				null);

		for (BCcCompetitionEO competitionEO : competitionList) {

			BCnCompetitionType competitionType = competitionEO.getCompetitionType();
			if (BCnCompetitionType.SALESMAN_TIP.equals(competitionType)) {
				continue;
			}

			BCcSalesCompetitionEO salesCompetitionEO = competitionDAO.getCompetition(
					BCcSalesCompetitionEO.class,
					competitionEO.getCompetitionId(),
					LockMode.NONE);
			if (salesCompetitionEO.isPrizeGenerationExecuted()) {
				continue;
			}

			BCiSalesCompetitionProvider competitionProvider = competitionProviders.getProvider(salesCompetitionEO.getCompetitionId());

			getTransactionalConcurrencyMediator().execute(
					() -> {
						competitionProvider.generatePrizes();
						BCcSalesCompetitionEO salesCompetitionEOl = competitionDAO.getCompetition(
								BCcSalesCompetitionEO.class,
								competitionEO.getCompetitionId(),
								LockMode.NONE);
						boolean isEvaluationOver = competitionProvider.resolveIsEvaluationOver();
						if (isEvaluationOver) {
							salesCompetitionEOl.setPrizeGenerationExecuted(true);
						}
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Prize generation"
			);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.IMPORT_PRIZES)
	public String getImportPrizesAsyncProcess(BCcDataId aDocumentId) {

		BCiSessionUser sessionUser = getSessionUser();

		String pId = getTransactionalAsyncProcessExecutor().<Void>createAsyncProcessTask(
				processTask -> prizeCoreService.importPrizes(sessionUser, aDocumentId, processTask));

		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.ACCEPT_PRIZES)
	public void acceptPrizes() {

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();
		final BCiSessionUser sessionUser = getSessionUser();
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		AtomicReference<BCcDataId> prizeIdReference = new AtomicReference<>();

		List<BCcPrizeEO> prizeList = prizeDAO.getPrizeList(BCnPrizeState.NEW, null, currentDate);
		for (BCcPrizeEO prizeEO : prizeList) {
			prizeIdReference.set(prizeEO.getPrizeId());
			getTransactionalConcurrencyMediator().execute(
					() -> prizeCoreService.acceptPrize(
							sessionUser,
							prizeIdReference.get()),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Accept Prizes"
			);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PRIZE_SECURITY_ACTION.UPDATE_PRIZES_TAXATION)
	public void updatePrizesTaxation() {

		BCiSessionUser sessionUser = getSessionUser();
		prizeCoreService.updatePrizesTaxation(sessionUser);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<Integer> getAvailableYearList() {

		BCiSessionUser sessionUser = getSessionUser();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Integer year = BCsDateTimeUtils.createYearOfDate(
				currentDate,
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());

		List<Integer> yearList = IntStream.range(2017, year + 1).boxed().collect(Collectors.toList());
		return yearList;
	}

}
