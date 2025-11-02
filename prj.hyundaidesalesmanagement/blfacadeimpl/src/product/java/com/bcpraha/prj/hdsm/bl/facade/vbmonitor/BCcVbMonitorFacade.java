package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVbMonitorGridViewType;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.core.vbmonitor.BCiVbMonitorCore;
import com.bcpraha.prj.hdsm.bl.core.vbmonitor.BCiVbMonitorSecurityResolver;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorModifyJvzITO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorRequestITO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCigdVbMonitorBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCigdVbMonitorBrowseOTO;

/**
 * <p>
 * Title: {@link BCcVbMonitorFacade}
 * </p>
 * <p>
 * Description: VbMonitor facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/15/2019 2:57 PM
 */
@Service
public class BCcVbMonitorFacade extends BCcCommonFacade implements BCiVbMonitorFacade {

	@Autowired
	private BCiVbMonitorCore vbMonitorCore;

	@Autowired
	private BCiHaendlerCore haendlerCore;

	/**
	 * VB-Monitor security resolver
	 */
	@Autowired
	protected BCiVbMonitorSecurityResolver vbMonitorSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VB_MONITOR_SECURITY_ACTION.VIEW_VB_MONITOR_LIST)
	public BCiVbMonitorBrowseOTO getVbMonitorBrowseDataOTO(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionBenutzer sessionUser = getSessionBenutzer();
		BCnPermissionLevel vbMonitorBrowseListExportPermission = vbMonitorSecurityResolver.resolveVbMonitorBrowseListExportPermissionLevel(sessionUser);

		BCigdVbMonitorBrowseOTO vbMonitorBrowseOTO = vbMonitorCore.resolveVbMonitorBrowseOTO(aDataFilter);
		vbMonitorBrowseOTO.setVbMonitorListExportPermissionLevel(vbMonitorBrowseListExportPermission);
		return vbMonitorBrowseOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VB_MONITOR_SECURITY_ACTION.VIEW_VB_MONITOR_LIST)
	public BCiGridConfigurationOTO modifyVbMonitorGridConfiguration(
			BCnVbMonitorGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		if (BCnVbMonitorGridViewType.DEFAULT.equals(aViewType)) {
			BCcFilterBinaryCondition<Boolean> isVbMessung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST_VB_MESSUNG,
					BCnComparisonOperator.EQUALS,
					true);
			logicalNode.getChildList().add(isVbMessung);
		}

		return aGridConfiguration;
	}

	/**
	 * Gets VB-Monitor Browse export. Run async task.
	 *
	 * @param aFilter data filter
	 * @return ID of document
	 */
	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VB_MONITOR_SECURITY_ACTION.EXPORT_VB_MONITOR_LIST)
	public String getVbMonitorBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createVbMonitorBrowseExport(
				aFilter,
				aProcessTask));
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.VB_MONITOR_SECURITY_ACTION.VIEW_VB_MONITOR_LIST)
	public List<BCiKeyValueOTO<Long, String>> getHaendlerArtList() {
		return haendlerCore.getHaendlerArtList();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VB_MONITOR_SECURITY_ACTION.VIEW_IHRE_EINSTUFUNG)
	public BCiOutputDataObject getVbMonitorData(@Valid @ValidTO BCiVbMonitorRequestITO aVbMonitorRequestITO) {

		Integer jahr = aVbMonitorRequestITO.getJahr();
		long idHaendler = haendlerCore.getHauptIdHaendler(jahr, aVbMonitorRequestITO.getIdHaendler());

		// Check if we can return data
		Date today = new Date();
		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(idHaendler, today, BCnJvzType.VB)) {
			return vbMonitorCore.calculateStufe(today, jahr, idHaendler);
		} else {
			BCigdMessageOTO aMessageOTO = new BCcgdMessageOTO();
			aMessageOTO.setMessageType(BCnMessageType.INFO);
			aMessageOTO.setText(BCsLocalizator.getText(BCrgHDSMBundle.FUR_DEN_AUSGEWAHLTEN_HANDLER_UND_DAS_AUSGEWAHLTE_KALENDERJA2));
			return aMessageOTO;
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VB_MONITOR_SECURITY_ACTION.VIEW_IHRE_EINSTUFUNG)
	public BCiVbMonitorBasicInfoOTO getVbMonitorBasicInfo(BCiVbMonitorRequestITO aRequest) {
		Integer requestedJahr = aRequest.getJahr();
		Long requestIdHaendler = aRequest.getIdHaendler();
		Date today = new Date(); // we expect that VB monitor shows data for current date

		// Resolve permission levels
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCnPermissionLevel jvzEinstufungModificationPermissionLevel = vbMonitorSecurityResolver.resolveVbMonitorModifyJvzPermissionLevel(sessionBenutzer);

		BCigdHaendlerBasicInfoOTO haendlerBasicInfoOTO = haendlerCore.getHaendlerBasicInfoOTO(new BCcgdHaendlerBasicInfoOTO(), requestIdHaendler, requestedJahr, today, null, false, jvzEinstufungModificationPermissionLevel);
		//haendlerBasicInfoOTO.setJvzEinstufungModificationPermissionLevel(jvzEinstufungModificationPermissionLevel);

		BCigdVbMonitorBasicInfoOTO vbMonitorBasicInfoOTO = new BCcgdVbMonitorBasicInfoOTO();
		vbMonitorBasicInfoOTO.setHaendlerBasicInfo(haendlerBasicInfoOTO);
		return vbMonitorBasicInfoOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VB_MONITOR_SECURITY_ACTION.VIEW_IHRE_EINSTUFUNG)
	public void modifyVbMonitorJvzEinstufung(BCiVbMonitorModifyJvzITO aVbMonitorModifyJvzITO) {
		haendlerCore.modifyJvzEinstufung(aVbMonitorModifyJvzITO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VB_MONITOR_SECURITY_ACTION.MODIFY_JVZ)
	public List<Integer> getSupportedJahre() {
		return vbMonitorCore.getSupportedJahre();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VB_MONITOR_SECURITY_ACTION.VIEW_IHRE_EINSTUFUNG)
	public List<BCiVbMonitorJvzEinstufungHistorieOTO> getVbMonitorJvzEinstufungHistorie(
			Long aIdHaendler, Integer aJahr) {
		return (List<BCiVbMonitorJvzEinstufungHistorieOTO>)(List<?>) haendlerCore.getJvzEinstufungHistorie(aIdHaendler, aJahr);
	}


	// ----------------------------------------------------------------------------------------------
	// Internal routines
	// ----------------------------------------------------------------------------------------------

	/**
	 * Create VB- Monitor browse export
	 *
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private Long createVbMonitorBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask) {
		return getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				//(BCiSimpleExportDataCommand) vbMonitorCore::getVbMonitorBrowseItemList
				new BCiExportDataCommand<BCiExportDataFilterITO<?>>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilter) {
						return vbMonitorCore.getVbMonitorBrowseItemList(aExportDataFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilter) {
						return getDaoManager().getVbMonitorDAO().getVbMonitorBrowseTotalCountOfHaendler(aExportDataFilter);
					}
				}
		);
	}

}
