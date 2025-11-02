package com.bcpraha.prj.sdbp.pl.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.lib.customer.vwg.appmonitor.pl.BCnStatusRowType;
import com.bcpraha.lib.customer.vwg.appmonitor.pl.BCnStatusState;
import com.bcpraha.lib.customer.vwg.appmonitor.pl.controller.BCcAbstractAppMonitorController;
import com.bcpraha.lib.customer.vwg.appmonitor.pl.to.BCcStatusDataItemTO;
import com.bcpraha.lib.customer.vwg.appmonitor.pl.to.BCiStatusDataItemTO;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.facade.system.BCiSystemCheckFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCiSystemCheckItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCnSystemCheckGroupType;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCnSystemCheckState;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCnSystemCheckType;
import com.bcpraha.prj.sdbp.pl.common.BCsApplicationConfiguration;
import com.bcpraha.prj.sdbp.pl.to.system.BCigdSystemInfoOTO;

/**
 * <p>
 * Title: {@link BCcAppMonitorController}
 * </p>
 * <p>
 * Description: App monitor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 08.02.2022 11:00
 */
@Controller
public class BCcAppMonitorController extends BCcAbstractAppMonitorController {

	private static final String PARAM_SHOW_DETAILS = "show_details";

	@Autowired
	private BCiSystemCheckFacade systemCheckFacade;

	/**
	 * @param aShowDetails It indicates whether the details is shown or not
	 * @return the response body
	 * @throws Exception the exception
	 */
	@RequestMapping(value = "/status_servlet" + EXTENSION_TYPE, produces = "text/html;charset=UTF-8")
	@ResponseBody
	public String getServletData(@RequestParam(value = PARAM_SHOW_DETAILS, required = false) Boolean aShowDetails) throws Exception {
		return generateHtmlPage(Boolean.TRUE.equals(aShowDetails));
	}

	@Override
	public BCiStatusDataItemTO[] getProjectSpecificData(Boolean aShowDetails) {

		boolean showDetails = Boolean.TRUE.equals(aShowDetails);

		List<BCiSystemCheckItemOTO> systemCheckItemList = systemCheckFacade.getSystemCheckItemList(showDetails
				? null
				: Set.of(BCnSystemCheckType.DB_CONNECTION_CHECK));

		BCiSystemCheckItemOTO dbConnectionCheckItemOTO = systemCheckItemList.stream()
				.filter(e -> BCnSystemCheckType.DB_CONNECTION_CHECK.equals(e.getSystemCheckType()))
				.findAny()
				.orElseThrow(() -> new IllegalStateException("The DB connection check item was not found!"));

		List<BCiStatusDataItemTO> statusDataItemList = new ArrayList<>();

		statusDataItemList.add(new BCcStatusDataItemTO(
				BCnStatusRowType.SUMMARY,
				resolveStatusState(dbConnectionCheckItemOTO.getState()),
				null,
				null,
				null));

		if (showDetails) {

			Locale locale = BCsCommonConsts.DEFAULT_LOCALE;

			BCnSystemCheckGroupType currentSystemCheckGroupType = null;
			for (BCiSystemCheckItemOTO systemCheckItemOTO : systemCheckItemList) {
				BCnSystemCheckType systemCheckType = systemCheckItemOTO.getSystemCheckType();
				if (!BCsObjectUtils.objectsEqual(currentSystemCheckGroupType, systemCheckType.getSystemCheckGroupType())) {
					currentSystemCheckGroupType = systemCheckType.getSystemCheckGroupType();

					statusDataItemList.add(new BCcStatusDataItemTO(
							BCnStatusRowType.TITLE,
							BCnStatusState.INFO,
							BCsLocalizator.getText(currentSystemCheckGroupType.getLocalizationKey(), locale),
							null,
							null));
				}

				statusDataItemList.add(new BCcStatusDataItemTO(
						BCnStatusRowType.DATA,
						resolveStatusState(systemCheckItemOTO.getState()),
						BCsLocalizator.getText(systemCheckType.getLocalizationKey(), locale),
						systemCheckItemOTO.getValue(),
						systemCheckItemOTO.getComment()));
			}
		}

		return statusDataItemList.toArray(BCiStatusDataItemTO[]::new);
	}

	private static BCnStatusState resolveStatusState(BCnSystemCheckState aState) {
		switch (aState) {
		case OK:
			return BCnStatusState.OK;
		case ERROR:
			return BCnStatusState.ERROR;
		case WARN:
			return BCnStatusState.WARN;
		case INFO:
			return BCnStatusState.INFO;
		case SKIPPED:
			return BCnStatusState.SKIPPED;

		default:
			throw new IllegalStateException("Uknown state [" + aState + "]!");
		}

	}

	@Override
	public String getIdInfo() {
		return BCsApplicationConfiguration.getApplicationId();
	}

	@Override
	public String getNameInfo() {
		return "Budgetplaner II";
	}

	@Override
	public String getVersionInfo() {
		BCigdSystemInfoOTO version = BCsApplicationConfiguration.getVersionInfo();
		return version.getApplicationVersion() + " (Build-Date: " + new SimpleDateFormat("yyyy-MM-dd").format(version.getBuildDate()) + ")";
	}
}
