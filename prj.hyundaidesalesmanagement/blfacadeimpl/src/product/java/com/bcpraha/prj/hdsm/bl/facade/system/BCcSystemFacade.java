package com.bcpraha.prj.hdsm.bl.facade.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.lib.customers.common.quartz.bl.common.metadata.BCcgdQuartzSecurityMetadata;
import com.bcpraha.lib.customers.common.quartz.bl.facade.job.BCiQuartzTOResolver;
import com.bcpraha.lib.customers.common.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.customers.common.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.lib.customers.common.quartz.bl.facade.to.job.BCiQuartzJobITO;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.core.system.BCiQuartzJobSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.system.BCiSystemTOHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.system.BCcgdDatenverarbeitungDatenstandOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiDatenverarbeitungDatenstandOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCigdDatenverarbeitungDatenstandOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.dao.datenverarbeitung.BCiDatenverarbeitungDAO;
import com.bcpraha.prj.hdsm.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcVDatenstandEO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcUserSystemMessageEO;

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

	@Autowired
	private BCiDatenverarbeitungDAO datenverarbeitungDAO;

	@Autowired
	private BCiSystemTOHelper systemTOHelper;

	@Autowired
	private BCiQuartzTOResolver quartzTOResolver;

	@Autowired
	private BCiQuartzJobSecurityResolver quartzJobSecurityResolver;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void confirmSystemMessage(Long aSystemMessageId) {

		BCiSessionBenutzer sessionUser = getSessionBenutzer();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiBenutzerDAO benutzerDAO = daoManager.getBenutzerDAO();

		BCcSystemMessageEO systemMessageEO = systemDAO.getSystemMessage(aSystemMessageId);

		BCcUserSystemMessageEO userSystemMessageEO = systemDAO.findUserSystemMessage(aSystemMessageId, sessionUser.getIdBenutzer());
		if (userSystemMessageEO != null) {
			return;
		}

		BCcBenutzerEO userEO = benutzerDAO.getBenutzer(sessionUser.getIdBenutzer());

		userSystemMessageEO = new BCcUserSystemMessageEO();
		userSystemMessageEO.setSystemMessage(systemMessageEO);
		userSystemMessageEO.setUser(userEO);
		userSystemMessageEO.setConfirmedAt(BCsDateTimeUtils.createCurrentDate());

		systemDAO.insertUserSystemMessage(userSystemMessageEO);
	}

	/* HPTASK ladislav.nagy 26.05.2020 10:40 sometimes the following method fails at start of the application with the following error. Analyse and correct it.
	* Error creating bean with name 'scopedTarget.hdsmSession': Scope 'session' is not active for the current thread; consider defining a scoped proxy for this bean if you intend to refer to it from a singleton; nested exception is java.lang.IllegalStateException: No HttpSession
org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'scopedTarget.hdsmSession': Scope 'session' is not active for the current thread; consider defining a scoped proxy for this bean if you intend to refer to it from a singleton; nested exception is java.lang.IllegalStateException: No HttpSession
	at org.springframework.beans.factory.support.AbstractBeanFactory.doGetBean(AbstractBeanFactory.java:357) ~[spring-beans-5.0.3.RELEASE.jar:5.0.3.RELEASE]
	at org.springframework.beans.factory.support.AbstractBeanFactory.getBean(AbstractBeanFactory.java:200) ~[spring-beans-5.0.3.RELEASE.jar:5.0.3.RELEASE]
	at org.springframework.aop.target.SimpleBeanTargetSource.getTarget(SimpleBeanTargetSource.java:35) ~[spring-aop-5.0.3.RELEASE.jar:5.0.3.RELEASE]
	at org.springframework.aop.framework.JdkDynamicAopProxy.invoke(JdkDynamicAopProxy.java:193) ~[spring-aop-5.0.3.RELEASE.jar:5.0.3.RELEASE]
	at com.sun.proxy.$Proxy140.getSessionBenutzer(Unknown Source) ~[na:na]
	at com.bcpraha.prj.hdsm.bl.facade.session.BCcSessionFacade.resolveMainAccessRights(BCcSessionFacade.java:650) ~[prj.HyundaiDeSalesManagement.blfacadeimpl-1.0.0-SNAPSHOT.jar:na]
	at com.bcpraha.prj.hdsm.bl.facade.session.BCcSessionFacade.getBenutzerSessionInfo(BCcSessionFacade.java:462) ~[prj.HyundaiDeSalesManagement.blfacadeimpl-1.0.0-SNAPSHOT.jar:na]
  ...
	at com.bcpraha.prj.hdsm.bl.facade.common.BCcAccessFacadeAroundAspect$1.execute(BCcAccessFacadeAroundAspect.java:68) ~[prj.HyundaiDeSalesMana
	* */

	@Transactional(readOnly = true)
	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiDatenverarbeitungDatenstandOTO getDatenstand() {

		BCcVDatenstandEO e = datenverarbeitungDAO.getCurrentDatenstandEO();

		BCigdDatenverarbeitungDatenstandOTO result = new BCcgdDatenverarbeitungDatenstandOTO();
		result.setLastImportedDatenstand(e == null ? null : e.getDatumLastImportedDatenstand());
		result.setTimestampWhenLastImportedDatenstandWasPreparedForImportByHmdIt(e == null ? null : e.getDatumLastImportedDatenstandWasPreparedByIt());
		result.setTimestampWhenLastImportedDatenstandWasImportedForTheFirstTime(e == null ? null : e.getDatumLastImportedDatenstandWasImported());
		result.setNewerNotImportedDatenstand(e == null ? null : e.getDatumNewerDatenstand());
		result.setTimestampWhenNewerNotImportedDatenstandWasPreparedForImportByHmdIt(e == null ? null : e.getDatumNewerDatenstandWasPreparedByIt());
		result.setShowInformationABoutNewerNotImportedDatenstandDirectlyInTheHeader(
				(!getSessionBenutzer().getCurrentBenutzerRole().isHaendlerBenutzerRolle())
						&& (result.getNewerNotImportedDatenstand() != null));

		return result;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.VIEW_QUARTZ_JOB_LIST)
	public BCiQuartzJobBrowseViewOTO getQuartzJobBrowseView() {
		BCiQuartzJobBrowseViewOTO quartzJobBrowseView = quartzTOResolver.getQuartzJobBrowseView(
				(aDataId, aSecurityAction) -> quartzJobSecurityResolver.resolvePermissionLevel(getSessionBenutzer(), aDataId, aSecurityAction));
		return quartzJobBrowseView;
	}

	@Override
	@Transactional(readOnly = true)
	//@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.VIEW_QUARTZ_JOB, paramName = "aQuartzJobId")
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.VIEW_QUARTZ_JOB)
	public BCiQuartzJobDetailOTO getQuartzJobDetail(BCcDataId aQuartzJobId) {
		BCiQuartzJobDetailOTO quartzJobDetailOTO = quartzTOResolver.getQuartzJobDetail(
				aQuartzJobId,
				(aDataId, aSecurityAction) -> quartzJobSecurityResolver.resolvePermissionLevel(getSessionBenutzer(), aDataId, aSecurityAction));

		return quartzJobDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	//@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.MODIFY_QUARTZ_JOB, paramName = "aQuartzJobITO.quartzJobId")
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.MODIFY_QUARTZ_JOB)
	public void modifyQuartJob(BCiQuartzJobITO aQuartzJobITO) {
		quartzTOResolver.modifyQuartzJob(aQuartzJobITO);
	}

	@Override
	@Transactional(readOnly = true)

	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.EXECUTE_QUARTZ_JOB)
	public void executeQuartJob(BCcDataId aQuartzJobId) {
		quartzTOResolver.executeQuartzJob(aQuartzJobId);
	}

}
