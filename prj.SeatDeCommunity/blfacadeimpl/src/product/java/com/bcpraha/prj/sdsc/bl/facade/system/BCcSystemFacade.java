package com.bcpraha.prj.sdsc.bl.facade.system;

import java.util.Calendar;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.core.extsys.dwh.BCiExternalDwhProvider;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCcgdSalesmanContextSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSalesmanContextSelectionDataOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSystemMessageEO;

/**
 * <p>
 * Title: {@link BCcSystemFacade}
 * </p>
 * <p>
 * Description: System facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 658 $
 * @date 7.2.2013 16:41:25
 */
@Service
public class BCcSystemFacade extends BCcCommonFacade implements BCiSystemFacade {

	private static final Set<String> EXCLUDED_LOGIN_NAME_SET = Stream.of("SYSTEM_JOB", "JOB").collect(Collectors.toSet());

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Autowired
	private BCiExternalDwhProvider externalDwhProvider;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.VIEW_SALESMAN_CONTEXT_SELECTION)
	public BCiSalesmanContextSelectionDataOTO getSalesmanContextSelectionData(BCcDataId aCompetitionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		BCcDataId salesmanId = sessionUser.getCurrentEmulatedSalesmanId();
		BCcSalesmanEO salesmanEO = salesmanId != null ? salesmanDAO.getSalesman(salesmanId, LockMode.NONE) : null;

		BCcSalesmanGroupDefinitionEO salesmanGroupDefinitionEO = null;
		if (aCompetitionId != null && salesmanEO != null) {
			salesmanGroupDefinitionEO = salesCompetitionDAO.findSalesmanGroupDefinition(aCompetitionId, salesmanEO.getSalesmanId());
		}

		BCiSalesmanContextSelectionDataOTO salesmanContextSelectionDataOTO = systemTOHelper.fillSalesmanContextSelectionDataOTO(
				new BCcgdSalesmanContextSelectionDataOTO(),
				salesmanEO,
				salesmanGroupDefinitionEO);

		return salesmanContextSelectionDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.UPDATE_USER_STATE)
	public void updateUsersState() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcUserEO> userList = systemDAO.getUserList(null, null, null, BCnUserState.ACTIVE, BCnUserState.INACTIVE);
		for (BCcUserEO userEO : userList) {
			if (isUserExcluded(sessionUser, userEO)) {
				continue;
			}

			BCcExternalDwhUserEO externalUserEO = systemDAO.findExternalUser(userEO.getPortalUserId());
			BCnUserState userState =
					externalUserEO == null ? BCnUserState.INACTIVE : externalUserEO.isActive() ? BCnUserState.ACTIVE : BCnUserState.INACTIVE;

			getTransactionalConcurrencyMediator().execute(
					() -> systemCoreService.modifyUserState(
							sessionUser,
							userEO.getUserId(),
							userState),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"User state update"
			);
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.WITHDRAW_INACTIVE_USER)
	public void withdrawInactiveUsers(int aInactiveMaxDayCount) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		calendar.add(Calendar.DATE, -aInactiveMaxDayCount);

		List<BCcUserEO> userList = systemDAO.getUserList(null, null, calendar.getTime(), BCnUserState.INACTIVE);

		for (BCcUserEO userEO : userList) {
			if (isUserExcluded(sessionUser, userEO)) {
				continue;
			}

			getTransactionalConcurrencyMediator().execute(
					() -> systemCoreService.modifyUserState(
							sessionUser,
							userEO.getUserId(),
							BCnUserState.WITHDRAWN),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"User state state set to withdrawn"
			);
		}
	}

	private boolean isUserExcluded(BCiSessionUser aSessionUser, BCcUserEO aUserEO) {
		return BCsObjectUtils.objectsEqual(aUserEO.getUserId(), aSessionUser.getUserId())
				|| EXCLUDED_LOGIN_NAME_SET.contains(StringUtils.upperCase(
				aUserEO.getLoginName()));
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void confirmSystemMessage(BCcDataId aSystemMessageId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiSessionUser sessionUser = getSessionUser();

		BCcSystemMessageEO systemMessageEO = systemDAO.getSystemMessage(aSystemMessageId, LockMode.NONE);
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCcUserSystemMessageEO userSystemMessageEO = systemDAO.findUserSystemMessage(aSystemMessageId, userEO.getUserId());
		if (userSystemMessageEO != null) {
			return;
		}

		BCcUserSystemMessageEO newUserSystemMessageEO = new BCcUserSystemMessageEO();
		newUserSystemMessageEO.setSystemMessage(systemMessageEO);
		newUserSystemMessageEO.setUser(userEO);
		newUserSystemMessageEO.setConfirmDate(BCsDateTimeUtils.createCurrentDate());

		systemDAO.insertUserSystemMessage(newUserSystemMessageEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public String getApplicationUrl(BCnApplicationModule aApplicationModule) {
		BCnDepartment department = getSessionUser().getCurrentDepartment();
		String url = applicationLinkProvider.getApplicationLink(aApplicationModule, department);
		return url;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSalesmanList(
			String aSearchPattern, boolean aOnlyActive) {

		List<BCiKeyValueOTO<BCcDataId, String>> salesmanList = systemTOResolver.getSalesmanList(aSearchPattern, aOnlyActive, null);

		return salesmanList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableRegionList(String aSearchPattern) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcRegionEO> regionList = systemDAO.getRegionList(aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> list = regionList.stream()
				.sorted(Comparator.comparing(BCcRegionEO::getRegionName))
				.map(e -> systemTOHelper.fillRegionKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableDistrictList(String aSearchPattern) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcDistrictEO> districtList = systemDAO.getDistrictList(aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> list = districtList.stream()
				.sorted(Comparator.comparing(BCcDistrictEO::getDistrictName))
				.map(e -> systemTOHelper.fillDistrictKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return list;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.UPDATE_SALESMAN_DATA)
	public void updateSalesmanData() {
		systemCoreService.updateSalesmanData();
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.IMPORT_DEALER_DATA)
	public void importDealerData() {
		externalDwhProvider.importDealerData();
	}
}
