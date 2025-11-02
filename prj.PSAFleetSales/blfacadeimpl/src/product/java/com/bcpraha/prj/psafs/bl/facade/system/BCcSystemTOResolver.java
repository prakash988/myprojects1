package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService.BCiPasswordInfo;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdSystemMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCcgdKamSalesAreaReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCcgdKamSalesAreaReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportItemOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemMessageUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcZipSalesAreaEO;

/**
 * <p>
 * Title: {@link BCcSystemTOResolver}
 * </p>
 * <p>
 * Description: System TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 25. 1. 2014 18:40:00
 */
@Service
public class BCcSystemTOResolver extends BCcCommonTOResolver implements BCiSystemTOResolver {

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Autowired
	private BCiSecurityCoreService securityCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> findUsers(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCnUserRole[] aUserRoles,
			Boolean aActive,
			BCnSalesAreaResponsibilityType[] aSalesAreaResponsibilityTypes,
			String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcUserEO> recordList = systemDAO.resolveUserList(
				aMandantId,
				aDealerIds,
				aUserRoles,
				aActive,
				aSalesAreaResponsibilityTypes,
				null,
				null,
				null,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> userList = new ArrayList<>();
		for (BCcUserEO userEO : recordList) {
			BCiKeyValueOTO<BCcDataId, String> userOTO = systemTOHelper.createUserOTO(userEO);

			userList.add(userOTO);
		}

		return userList;
	}

	@Override
	public BCnUserRole resolveUserRole(BCcDataId aMandantId, BCcUserEO aUserEO) {

		BCnUserRole currentUserRole = systemCoreService.resolveUserRole(aMandantId, aUserEO.getUserId());
		return currentUserRole;
	}

	@Override
	public String generateUniqueLoginName(String aBaseLoginName) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		String loginName = aBaseLoginName;
		int affix = 0;

		for (BCcUserEO userEO = systemDAO.findUser(loginName, true); userEO != null; userEO = systemDAO.findUser(loginName, true)) {
			loginName = aBaseLoginName + "_" + (++affix);
		}

		return loginName;
	}

	@Override
	public boolean resolveUserRoleExists(BCcDataId aMandantId, BCcUserEO aUserEO, BCnUserRole... aUserRoles) {

		boolean userRoleExists = systemCoreService.resolveUserRoleExists(aMandantId, aUserEO.getUserId(), aUserRoles);
		return userRoleExists;
	}

	@Override
	public void changeUserPassword(BCcUserEO aUserEO, String aPassword) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerUserEO> customerUserList = customerDAO.resolveCustomerUserList(null, aUserEO.getUserId());

		BCiPasswordInfo passwordInfo;
		if (customerUserList.isEmpty()) {
			passwordInfo = securityCoreService.encryptPassword(aPassword);
		}
		else {
			passwordInfo = customerCoreService.encryptCustomerUserPassword(aUserEO.getUserId(), aPassword, () -> {
				throw BCsExceptionFactory.localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.SYSTEM_FACADE_PASSWORFORCUSTOMERUSERALREADYUSED),
						null,
						BCnMessageType.WARNING);
			});
		}

		aUserEO.setPassword(passwordInfo.getEncryptedPassword());
		aUserEO.setPasswordEncryptionType(passwordInfo.getEncryptionType());
	}

	@Override
	public List<BCiFinancingTypeOTO> resolveFinancingTypeList() {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcFinancingTypeEO> financingTypeList = systemDAO.getFinancingTypeList();

		List<BCiFinancingTypeOTO> financingTypeOTOList = new ArrayList<>(financingTypeList.size());
		for (BCcFinancingTypeEO financingTypeEO : financingTypeList) {
			BCigdFinancingTypeOTO financingTypeOTO = systemTOHelper.fillFinancingTypeOTO(new BCcgdFinancingTypeOTO(), financingTypeEO);
			financingTypeOTOList.add(financingTypeOTO);
		}

		return financingTypeOTOList;
	}

	@Override
	public BCiSystemMessageOTO resolveSystemMessage(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		List<BCcSystemMessageEO> systemMessageList = systemDAO.getSystemMessageList(aSessionUser.getCurrentMandantId(), true);
		if (systemMessageList.isEmpty()) {
			return null;
		}

		BCiSystemMessageOTO systemMessageOTO = null;

		for (BCcSystemMessageEO systemMessageEO : systemMessageList) {
			BCcUserSystemMessageEO userSystemMessageEO = systemDAO.findUserSystemMessage(
					systemMessageEO.getSystemMessageId(),
					aSessionUser.getUserId());
			if (userSystemMessageEO != null) {
				continue;
			}

			Collection<BCcSystemMessageUserRoleEO> systemMessageUserRoleCollection = systemMessageEO.getSystemMessageUserRoleCollection();
			if (!systemMessageUserRoleCollection.isEmpty()) {
				boolean found = false;
				for (BCcSystemMessageUserRoleEO systemMessageUserRoleEO : systemMessageUserRoleCollection) {
					BCcUserRoleDefinitionEO userRoleDefinitionEO = systemMessageUserRoleEO.getUserRoleDefinition();
					if (BCsObjectUtils.objectsEqual(currentUserRole, userRoleDefinitionEO.getUserRole())) {
						found = true;
						break;
					}
				}
				if (!found) {
					continue;
				}
			}

			if (systemMessageOTO != null) {
				throw new IllegalStateException("Only one system message can be active!");
			}

			systemMessageOTO = systemTOHelper.fillSystemMessageOTO(new BCcgdSystemMessageOTO(), systemMessageEO);
		}

		return systemMessageOTO;
	}

	@Override
	public BCiKamSalesAreaReportDataOTO resolveKamSalesAreaReportData(BCiSessionUser aSessionUser) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnMandant currentMandant = systemDAO.getMandant(aSessionUser.getCurrentMandantId()).getMandant();
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(aSessionUser.getCurrentMandantId(), false, false, true);

		List<BCiKamSalesAreaReportItemOTO> kamSalesAreaReportItemList = new ArrayList<>();

		for (BCcSalesAreaEO salesAreaEO : salesAreaList) {
			String zipAssigmentRule = resolveZipAssigmentRule(salesAreaEO.getZipSalesAreaCollection());

			if (zipAssigmentRule == null) {
				continue;
			}

			BCiKamSalesAreaReportItemOTO kamSalesAreaReportItemOTO = systemTOHelper.fillKamSalesAreaReportItemOTO(
					new BCcgdKamSalesAreaReportItemOTO(),
					zipAssigmentRule,
					salesAreaEO);

			kamSalesAreaReportItemList.add(kamSalesAreaReportItemOTO);
		}

		BCiKamSalesAreaReportDataOTO kamSalesAreaReportDataOTO = systemTOHelper.fillKamSalesAreaReportDataOTO(
				new BCcgdKamSalesAreaReportDataOTO(),
				kamSalesAreaReportItemList,
				currentMandant,
				currentDate);

		return kamSalesAreaReportDataOTO;
	}

	private String resolveZipAssigmentRule(Collection<BCcZipSalesAreaEO> aZipSalesAreaCollection) {
		if (aZipSalesAreaCollection.isEmpty()) {
			return null;
		}

		StringBuilder sb = new StringBuilder();
		AtomicBoolean includeAdditionalText = new AtomicBoolean(false);

		aZipSalesAreaCollection.stream()
				.sorted(Comparator.comparing(BCcZipSalesAreaEO::isIncluded).reversed())
				.sorted(Comparator.comparing(BCcZipSalesAreaEO::getZipRule))
				.forEach(aZipSalesAreaEO -> {
					String zipRule = aZipSalesAreaEO.getZipRule();
					if (zipRule == null) {
						return;
					}
					if (includeAdditionalText.get()) {
						String additionText = aZipSalesAreaEO.isIncluded()
								? BCsLocalizator.getText(BCrgPSAFSBundle.SYSTEM_FACADE_ZIPSALESAREAISINCLUDED)
								: BCsLocalizator.getText(BCrgPSAFSBundle.SYSTEM_FACADE_ZIPSALESAREAISNOTINCLUDED);
						sb.append(additionText).append(" ");
					}
					else {
						includeAdditionalText.set(true);
					}
					sb.append(StringUtils.rightPad(zipRule, 5, "x")).append(" ");
				});

		return sb.toString();
	}
}
