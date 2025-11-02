package com.bcpraha.prj.psafs.bl.facade.sales;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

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
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSalesAnalysisGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.sales.BCiSalesAnalysisItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.sales.BCiSalesCoreService;
import com.bcpraha.prj.psafs.bl.core.sales.BCiSalesSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCcgdSaleCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCcgdSalesAnalysisBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCcgdSalesDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCiSaleCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCiSalesAnalysisBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCiSalesDetailOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.sales.BCiSalesDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcSalesFacade}
 * </p>
 * <p>
 * Description: sales analysis facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/23/2021 12:14 PM
 */
@Service
public class BCcSalesFacade extends BCcCommonFacade implements BCiSalesFacade {

	private static final String SALE_ID_PARAM_NAME = "aSaleId";

	private static final Integer MAXIMUM_SALES_TO_UPDATE = 1000;

	@Autowired
	private BCiSalesSecurityResolver salesSecurityResolver;

	@Autowired
	private BCiSalesCoreService salesCoreService;

	@Autowired
	private BCiBonusCoreService bonusCoreService;

	@Autowired
	private BCcSalesTOHelper salesTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.UPDATE_SALES)
	public void updateSales(boolean aUpdateAllSales) {

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(BCnExternalSystemType.CRONOS.getItemCode());
		List<BCcExternalSystemConfigurationEO> externalSystemConfigurationList = externalSystemDAO.getExternalSystemConfigurationList(
				externalSystemEO.getExternalSystemId(), null, null, null, null);

		List<BCcDataId> marketMandantIdList = externalSystemConfigurationList.stream().filter(BCcExternalSystemConfigurationEO::isExternalSystemSupported)
				.map(BCcExternalSystemConfigurationEO::getMarketMandant)
				.map(BCcMarketMandantEO::getMarketMandantId).collect(Collectors.toList());

		getParallelStreamProvider().executeParallelOperations(marketMandantIdList, aMarketMandantId -> {
			AtomicReference<BCcDataId> lastDataIdReference = new AtomicReference<>(null);
			boolean availableData = true;
			while (availableData) {

				StringBuilder sb = new StringBuilder();

				BCcDataId lastDataId = getTransactionalOptimisticConcurrencyMediator().execute(
						() -> salesCoreService.updateSales(
								aMarketMandantId,
								aUpdateAllSales ? null : true,
								false,
								lastDataIdReference.get(),
								100,
								sb),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Sales data update");

				if (sb.length() > 0) {
					getLog().warn("Sales data update for the market mandant [" + aMarketMandantId + "] :" + sb);
				}

				availableData = lastDataId != null;
				lastDataIdReference.set(lastDataId);

			}
		}, aMarketMandantId -> "Sales data update for the market mandant [" + aMarketMandantId + "] ");

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALES_ANALYSIS_LIST)
	public BCiSalesAnalysisBrowseViewOTO getSalesAnalysisBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();

		BCiGeneralMarketMandantSecurityCondition salesSecurityCondition = salesSecurityResolver.resolveSalesSecurityCondition(
				sessionUser,
				false);

		BCiMarketMandantCondition marketMandantCondition = salesSecurityCondition.getMarketMandantCondition();

		List<BCiSalesAnalysisItemOTO> salesAnalysisItemList = salesDAO.getSalesAnalysisItemList(
				marketMandantCondition,
				aDataFilter);
		Long salesAnalysisCount = salesDAO.getSalesAnalysisItemCount(marketMandantCondition, aDataFilter);

		BCnPermissionLevel salesAnalysisListExportPermissionLevel = salesSecurityResolver.resolveSalesAnalysisListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel selectedSalesDataUpdatingPermissionLevel = salesSecurityResolver.resolveSelectedSalesDataUpdatingPermissionLevel(
				sessionUser);

		BCiSalesAnalysisBrowseViewOTO salesAnalysisBrowseViewOTO = salesTOHelper.fillSalesAnalysisBrowseViewOTO(
				new BCcgdSalesAnalysisBrowseViewOTO(),
				salesAnalysisItemList,
				salesAnalysisCount,
				salesAnalysisListExportPermissionLevel,
				selectedSalesDataUpdatingPermissionLevel);

		return salesAnalysisBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALES_ANALYSIS_LIST)
	public BCiGridConfigurationOTO modifySalesAnalysisGridConfiguration(
			BCnSalesAnalysisGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = createPromoCodeGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	private Set<String> createPromoCodeGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> fields = new HashSet<>();

		appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				fields,
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.MANDANT);

		return fields;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.EXPORT_SALES_ANALYSIS_LIST)
	public String getSalesAnalysisBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createSalesAnalysisBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createSalesAnalysisBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSalesDAO salesDAO = getDaoManager().getSalesDAO();

		BCiGeneralMarketMandantSecurityCondition salesSecurityCondition = salesSecurityResolver.resolveSalesSecurityCondition(
				sessionUser,
				false);
		BCiMarketMandantCondition marketMandantCondition = salesSecurityCondition.getMarketMandantCondition();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> salesDAO.getSalesAnalysisItemList(marketMandantCondition, dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALES, paramName = SALE_ID_PARAM_NAME)
	public BCiSalesDetailOTO getSalesDetail(BCcDataId aSaleId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();

		BCcSaleEO saleEO = salesDAO.getSale(aSaleId, LockMode.NONE);

		List<BCiSaleCarModelOptionItemOTO> salesCarModelOptionItemList = saleEO.getSaleCarModelOptionCollection().stream()
				.map(e -> salesTOHelper.fillSalesCarModelOptionItemOTO(new BCcgdSaleCarModelOptionItemOTO(), e))
				.collect(Collectors.toList());

		BCiSalesDetailOTO salesDetailOTO = salesTOHelper.fillSalesDetailOTO(
				new BCcgdSalesDetailOTO(),
				saleEO,
				salesCarModelOptionItemList);

		return salesDetailOTO;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.UPDATE_SELECTED_SALES_DATA)
	public String getUpdateSelectedSalesDataAsyncProcess(BCiDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> updateSalesData(
						sessionUser,
						aFilter,
						aProcessTask));

		return pId;
	}

	private void updateSalesData(BCiSessionUser aSessionUser, BCiDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCiGeneralMarketMandantSecurityCondition salesSecurityCondition = salesSecurityResolver.resolveSalesSecurityCondition(
				aSessionUser,
				true);

		int count = BCsCommonUtils.coalesce(
				salesDAO.getSalesAnalysisItemCount(salesSecurityCondition.getMarketMandantCondition(), aFilter),
				0L).intValue();
		if (count > MAXIMUM_SALES_TO_UPDATE) {
			throw BCsExceptionFactory.localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.SALES_FASADE_MAXIMUMSALESTOUPDATE, MAXIMUM_SALES_TO_UPDATE),
					BCnMessageType.WARNING);
		}

		List<BCcDataId> salesAnalysisIdList = salesDAO.getSalesAnalysisIdList(salesSecurityCondition.getMarketMandantCondition(), aFilter);

		salesAnalysisIdList.forEach(saleId -> salesCoreService.updateSale(saleId, true));
		salesDAO.flush();

		List<BCcDataId> bonusIdList = bonusDAO.getBonusIdList(null, null, null, null, null, null, null, salesAnalysisIdList, null, null);
		bonusIdList.forEach(bonusId -> bonusCoreService.updateBonusPayments(bonusId));

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition salesSecurityCondition = salesSecurityResolver.resolveSalesSecurityCondition(
				sessionUser,
				false);
		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				salesSecurityCondition.getMarketMandantCondition(),
				true);
		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition salesSecurityCondition = salesSecurityResolver.resolveSalesSecurityCondition(
				sessionUser,
				false);
		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				salesSecurityCondition.getMarketMandantCondition(),
				null);
		return availableMandantList;
	}

}