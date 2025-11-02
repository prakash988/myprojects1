package com.bcpraha.prj.sdsc.pl.controller.main;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.common.view.BCnLayoutType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p>
 * Title: {@link BCcMainJsonController}
 * </p>
 * <p>
 * Description: Main Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 19.11.2018 16:45
 */
@Controller
@RequestMapping(value = "/main")
public class BCcMainJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	/**
	 * Reads the the view configuration for a requested view type
	 *
	 * @param aModelMap model map
	 * @param aViewType identifier of the view
	 */
	@RequestMapping(value = "/readViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readViewConfiguration(
			ModelMap aModelMap, @RequestParam(value = "viewType") BCnViewType aViewType) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(aViewType);

//		if (BCnViewType.TMP_FILTER.equals(aViewType)) {
//			viewConfiguration = createTmpFilterViewConfiguration();
//		}
//		else {
//			throw new BCxInvalidDataException("main/readViewConfiguration: Unsupported viewType: " + aViewType);
//		}

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Helper function for test purposes
	 *
	 * @return view configuration
	 */
	private BCigdViewConfigurationOTO createTmpFilterViewConfiguration() {
		BCigdWidgetConfigurationOTO widgetConfiguration;
		List<BCiWidgetConfigurationOTO> widgetConfigurationList;
		BCigdColumnConfigurationOTO columnConfiguration;
		List<BCiColumnConfigurationOTO> columnConfigurationList;
		BCigdLayoutConfigurationOTO layoutConfiguration;
		List<BCiLayoutConfigurationOTO> layoutMap = new ArrayList<>();

		//SMALL
		widgetConfigurationList = new ArrayList<>();
		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_QUERY);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_RESULT_A);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_RESULT_B);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		columnConfigurationList = new ArrayList<>();
		columnConfiguration = new BCcgdColumnConfigurationOTO();
		columnConfiguration.setColSpan(3);
		columnConfiguration.setFlex(false);
		columnConfiguration.setWidgetConfigurationList(widgetConfigurationList);
		columnConfigurationList.add(columnConfiguration);

		layoutConfiguration = new BCcgdLayoutConfigurationOTO();
		layoutConfiguration.setLayoutType(BCnLayoutType.SMALL);
		layoutConfiguration.setColumnConfigurationList(columnConfigurationList);
		layoutMap.add(layoutConfiguration);

		//MEDIUM
		widgetConfigurationList = new ArrayList<>();
		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_QUERY);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_FAVORITES);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		columnConfigurationList = new ArrayList<>();
		columnConfiguration = new BCcgdColumnConfigurationOTO();
		columnConfiguration.setColSpan(3);
		columnConfiguration.setFlex(false);
		columnConfiguration.setWidgetConfigurationList(widgetConfigurationList);
		columnConfigurationList.add(columnConfiguration);

		widgetConfigurationList = new ArrayList<>();
		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_RESULT_A);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_RESULT_B);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		columnConfiguration = new BCcgdColumnConfigurationOTO();
		columnConfiguration.setColSpan(3);
		columnConfiguration.setFlex(false);
		columnConfiguration.setWidgetConfigurationList(widgetConfigurationList);
		columnConfigurationList.add(columnConfiguration);

		layoutConfiguration = new BCcgdLayoutConfigurationOTO();
		layoutConfiguration.setLayoutType(BCnLayoutType.MEDIUM);
		layoutConfiguration.setColumnConfigurationList(columnConfigurationList);

		layoutMap.add(layoutConfiguration);

		//LARGE
		widgetConfigurationList = new ArrayList<>();
		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_RESULT_A);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_RESULT_B);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		columnConfigurationList = new ArrayList<>();
		columnConfiguration = new BCcgdColumnConfigurationOTO();
		columnConfiguration.setColSpan(6);
		columnConfiguration.setFlex(false);
		columnConfiguration.setWidgetConfigurationList(widgetConfigurationList);
		columnConfigurationList.add(columnConfiguration);

		widgetConfigurationList = new ArrayList<>();
		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_QUERY);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_FAVORITES);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		columnConfiguration = new BCcgdColumnConfigurationOTO();
		columnConfiguration.setFlex(false);
		columnConfiguration.setColSpan(3);
		columnConfiguration.setWidgetConfigurationList(widgetConfigurationList);
		columnConfigurationList.add(columnConfiguration);

		layoutConfiguration = new BCcgdLayoutConfigurationOTO();
		layoutConfiguration.setLayoutType(BCnLayoutType.LARGE);
		layoutConfiguration.setColumnConfigurationList(columnConfigurationList);
		layoutMap.add(layoutConfiguration);

		//EXTRA LARGE
		widgetConfigurationList = new ArrayList<>();
		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_RESULT_A);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_RESULT_B);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		columnConfigurationList = new ArrayList<>();
		columnConfiguration = new BCcgdColumnConfigurationOTO();
		columnConfiguration.setColSpan(9);
		columnConfiguration.setFlex(false);
		columnConfiguration.setWidgetConfigurationList(widgetConfigurationList);
		columnConfigurationList.add(columnConfiguration);

		widgetConfigurationList = new ArrayList<>();
		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_QUERY);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		widgetConfiguration = new BCcgdWidgetConfigurationOTO();
		widgetConfiguration.setWidgetType(BCnWidgetType.TMP_FILTER_FAVORITES);
		widgetConfiguration.setWidgetContextData(null);
		widgetConfigurationList.add(widgetConfiguration);

		columnConfiguration = new BCcgdColumnConfigurationOTO();
		columnConfiguration.setColSpan(3);
		columnConfiguration.setFlex(false);
		columnConfiguration.setWidgetConfigurationList(widgetConfigurationList);
		columnConfigurationList.add(columnConfiguration);

		layoutConfiguration = new BCcgdLayoutConfigurationOTO();
		layoutConfiguration.setLayoutType(BCnLayoutType.EXTRA_LARGE);
		layoutConfiguration.setColumnConfigurationList(columnConfigurationList);
		layoutMap.add(layoutConfiguration);

		BCigdViewConfigurationOTO viewConfiguration = new BCcgdViewConfigurationOTO();
		viewConfiguration.setViewType(BCnViewType.TMP_FILTER);
		viewConfiguration.setLayoutConfigurationList(layoutMap);

		return viewConfiguration;
	}
}
