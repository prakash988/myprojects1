package com.bcpraha.prj.psafs.pl.controller.news;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnNewsGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.news.BCiNewsFacade;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCcgdChangedNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCcgdNewNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsOverviewOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcNewsJsonController}
 * </p>
 * <p>
 * Description: Dealer specific controller handlers.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 468 $
 * @date 3.2.2013 23:51:50
 */
@Controller
@RequestMapping(value = "/news")
public class BCcNewsJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiNewsFacade newsFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* NEWS BROWSE */

	/**
	 * Read news.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readNewsBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readNewsBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {
		BCiNewsBrowseViewOTO newsBrowseView = newsFacade.getNewsBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, newsBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 */
	@RequestMapping(value = "/readNewsBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readNewsBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode) {

		BCnNewsGridViewType viewType = BCnNewsGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		newsFacade.modifyNewsGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read news data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readNewsBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readNewsBrowseExport(ModelMap aModelMap, @Valid BCcgdPsafsExportDataFilterITO aDataFilter, BindingResult aBindingResult) {

		String processId = this.newsFacade.getNewsBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Get news detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aNewsId data ID identifying a required news
	 */
	@RequestMapping(value = "/readNewsDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerDetail(ModelMap aModelMap, @RequestParam("newsId") BCcDataId aNewsId) {
		BCiNewsDetailOTO newsDetail = this.newsFacade.getNewsDetail(aNewsId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, newsDetail);
	}

	/**
	 * Get news detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readNewNewsTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerDetail(ModelMap aModelMap) {
		BCiNewsDetailOTO newsDetail = this.newsFacade.getNewsDetailForNewNews();
		getJsonSerializer().fillConvertedBasicData(aModelMap, newsDetail);
	}

	/**
	 * Get news portlet data.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readNewsPortletData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readNewsPortletData(ModelMap aModelMap) {
		BCiNewsOverviewOTO newsOverview = this.newsFacade.getNewsOverview();
		getJsonSerializer().fillConvertedBasicData(aModelMap, newsOverview);
	}

	/**
	 * Get list of available user roles.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableUserRoleList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableUserRoleList(ModelMap aModelMap) {
		List<BCnUserRole> userRoleList = this.newsFacade.getAvailableUserRoleList();
		getJsonSerializer().fillConvertedList(aModelMap, userRoleList);
	}

	/**
	 * Modify an actual news.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedNews data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateNews" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void updateNews(ModelMap aModelMap, @Valid BCcgdChangedNewsITO aChangedNews, BindingResult aBindingResult) {
		this.newsFacade.modifyNews(aChangedNews);
	}

	/**
	 * Create a new news.
	 *
	 * @param aModelMap map with output data
	 * @param aNewNews data to be created
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createNews" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void createNew(ModelMap aModelMap, @Valid BCcgdNewNewsITO aNewNews, BindingResult aBindingResult) {
		BCcDataId dataId = this.newsFacade.createNews(aNewNews);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "id", dataId.getValue());
	}

	/**
	 * Delete news by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aNewsId data ID identifying a required news
	 */
	@RequestMapping(value = "/deleteNews" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteNews(ModelMap aModelMap, @RequestParam("newsId") BCcDataId aNewsId) {
		this.newsFacade.deleteNews(aNewsId);
	}

	/**
	 * Verify news document download
	 *
	 * @param aModelMap model map
	 * @param aNewsId news ID
	 */
	@RequestMapping(value = "/verifyNewsDocumentDownload" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void verifyNewsDocumentDownload(ModelMap aModelMap, @RequestParam("newsId") BCcDataId aNewsId) {
		BCcDataId newsDocumentId = newsFacade.getNewsDocumentId(aNewsId);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "docId", newsDocumentId.getValue());
	}

}
