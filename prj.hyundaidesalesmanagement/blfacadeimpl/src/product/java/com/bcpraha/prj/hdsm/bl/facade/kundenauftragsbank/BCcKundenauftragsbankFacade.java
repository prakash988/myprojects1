package com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnKundenauftragsbankFahrzeugeGridViewType;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankPreselectionType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.bl.core.admin.BCiAdminTOHelper;
import com.bcpraha.prj.hdsm.bl.core.common.BCiRegionDistrictCore;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerBasicInfoData;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank.BCiKundenauftragsbankSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank.BCiKundenauftragsbankTOHelper;
import com.bcpraha.prj.hdsm.bl.core.reportarchiv.BCiReportArchivCore;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank.job.BCcKundenauftragsbankFahrzeugService;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank.BCiKundenauftragsbankCore;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.kundenauftragsbank.BCiKundenauftragsbankDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

import javax.validation.constraints.NotNull;


/**
 * <p>
 * Title: {@link BCcKundenauftragsbankFacade}
 * </p>
 * <p>
 * Description: BCcKundenauftragsbankFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 02.11.2022 15:35
 */

@Transactional
@Service
public class BCcKundenauftragsbankFacade extends BCcCommonFacade implements BCiKundenauftragsbankFacade {

    @Autowired
    private BCiReportArchivCore reportArchivCore;

    @Autowired
    private BCiDocumentCore documentCore;

    @Autowired
    private BCiKundenauftragsbankTOHelper kundenauftragsbankTOHelper;

    @Autowired
    private BCiAdminTOHelper adminTOHelper;

    @Autowired
    private BCiHaendlerCore haendlerCore;

    @Autowired
    private BCiRegionDistrictCore regionDistrictCore;

    @Autowired
    private BCiHaendlerTOHelper haendlerTOHelper;

    @Autowired
    private BCiKundenauftragsbankSecurityResolver securityResolver;

    @Autowired
    private BCiDaoManager daoManager;

    @Autowired
    private BCiKundenauftragsbankCore kundenauftragsbankCore;

    @Autowired
    private BCcKundenauftragbankService kundenauftragsbankService;

    @Autowired
    private BCcKundenauftragsbankFahrzeugService kundenauftragsbankFahrzeugService;

    @Autowired
    private BCcKundenauftragsbankFahrzeugBrowseExportService kundenauftragsbankFahrzeugBrowseExportService;

    @Autowired
    private BCiKundenauftragsbankTOHelper toHelper;

    protected static final String REPORT_SPACE_FOR_NAME_REGION = "  ";
    protected static final String REPORT_SPACE_FOR_NAME_DISTRIKT = "   ";
    protected static final String REPORT_SPACE_FOR_NAME_HAENDLER = "     ";
    protected static final String REPORT_SPACE_FOR_NAME_GROUP_MODEL = "       ";
    protected static final String REPORT_SPACE_FOR_NAME_MODELL = "        ";
    private String distrikt;

    @Override
    @Transactional(readOnly = true)
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public BCiKundenauftragsbankFahrzeugeBrowseViewOTO getKundenauftragsbankFahrzeugeBrowseView(
            BCiDataFilterITO<?> aDataFilter,
            BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj) {

        BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
        BCiKundenauftragsbankDAO kabDao = daoManager.geKundenauftragsbankDAO();

        List<BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO> items = kabDao.getKundenauftragsbankFahrzeugeItemList(aDataFilter, aFilterObj,false);
        Long itemCount = kabDao.getKundenauftragsbankFahrzeugeItemCount(aDataFilter, aFilterObj);

        BCnPermissionLevel kundenauftragsbankFahrzeugeListExportPermissionLevel = securityResolver.resolveKundenauftragsbankViewingPermissionLevel(
                sessionBenutzer);

        return toHelper.fillBrowseViewOTO(
                new BCcgdKundenauftragsbankFahrzeugeBrowseViewOTO(),
                items,
                itemCount,
                kundenauftragsbankFahrzeugeListExportPermissionLevel);
    }

    @Override
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public String getKundenauftragsbankFahrzeugeBrowseExportAsyncProcess(
            BCiExportDataFilterITO<?> aFilter,
            BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj) {
        return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createKundenauftragsbankFahrzeugeBrowseExport(
                aFilter,
                aProcessTask,
                aFilterObj));
    }

    /**
     * @param aFilter      data filter
     * @param aProcessTask process task writable object of asynchronous process
     * @return identifier of stored export document
     */
    private Long createKundenauftragsbankFahrzeugeBrowseExport(
            BCiExportDataFilterITO<?> aFilter,
            BCcProcessTask<Long> aProcessTask,
            BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj) {
        final BCiKundenauftragsbankDAO kabDao = daoManager.geKundenauftragsbankDAO();


        List<Object[]> reportObjectList = new ArrayList<>();
        var data = kabDao.getKundenauftragsbankFahrzeugeItemList(aFilter, aFilterObj,true);

        for(var dataItem: data) {
            reportObjectList.add(getKundenauftragsbankFahrzeugBrowseExportObjectArray(dataItem));
        }

        Map<Integer,String> header = new HashMap<>();
        Integer count =1;
        for(var item: aFilter.getExportedFields()){
            header.put(count++,item.getName());
        }

        var report = new BCcgdKundenauftragsbankFahrzeugeBrowseExportOTO();

        report.setBrowseExportData(reportObjectList);
        report.setHeader(header);
        var date = Calendar.getInstance().getTime();
        report.setReportErstellt(date);

        Long docId = getDataReportExecutor().generateReport(
            kundenauftragsbankFahrzeugBrowseExportService,
            aProcessTask,
            () -> report);

        return docId;
    }

    private Object[] getKundenauftragsbankFahrzeugBrowseExportObjectArray(BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO aReportItem) {
        Object[] rptObjArr = new Object[19];
        int index = 0;

        rptObjArr[index++] = aReportItem.getDistrikt();
        rptObjArr[index++] = aReportItem.getHdlNr();
        rptObjArr[index++] = aReportItem.getHauptHdlNr();
        rptObjArr[index++] = aReportItem.getHdlName();
        rptObjArr[index++] = aReportItem.getProduktionsstatus();
        rptObjArr[index++] = aReportItem.getGeplantesErstzulassungsdatum();
        rptObjArr[index++] = aReportItem.getBestellNr();
        rptObjArr[index++] = aReportItem.getFscCode();
        rptObjArr[index++] = aReportItem.getModell();
        rptObjArr[index++] = aReportItem.getModellbezeichnung();
        rptObjArr[index++] = aReportItem.getFarbe();
        rptObjArr[index++] = aReportItem.getFgn();
        rptObjArr[index++] = aReportItem.getEndkundenName();
        rptObjArr[index++] = aReportItem.getKdVertragsdatum();
        rptObjArr[index++] = aReportItem.getKdVertragsart();
        rptObjArr[index++] = aReportItem.getFakturiertAm();
        rptObjArr[index++] = aReportItem.getAnkunftHdlAm();
        rptObjArr[index++] = aReportItem.getStandtageSeitFakturierung();
        rptObjArr[index++] = aReportItem.getStandtageSeitLieferung();
//        rptObjArr[index++] = aReportItem.getZulassungDatum();
//        rptObjArr[index++] = aReportItem.getZulassungErfasstAm();
//        rptObjArr[index++] = aReportItem.getZulassungstyp();
//        rptObjArr[index++] = aReportItem.getZulassungHdlNr();

        return rptObjArr;
    }

    @Override
    @Transactional
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public BCiKundenauftragsbankOTO getData(Date aDate) {
        BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
        return kundenauftragsbankCore.getData(aDate, sessionBenutzer.getCurrentIdHaendler(), null, null, false, false);
    }

    @Override
    @Transactional
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public BCiKundenauftragsbankOTO getDataForExport(Date aDate) {
        BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
        return kundenauftragsbankCore.getDataForExport(aDate, sessionBenutzer);
    }

    @Override
    @Transactional(readOnly = true)
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public BCiKundenauftragsbankBasicInfoOTO getBasicInfo() {
        BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
        return kundenauftragsbankCore.getBasicInfo(getViewLastColumns(sessionBenutzer));
    }

    @Override
    @Transactional
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public String createKundenauftragsbankReportAsync(@NotNull Date aDate, Boolean aIsWithModellSetWerk) {

        BCcgdKundenauftragsbankReportOTO dataForReport = getDataForKundenauftragsbankReport(aDate, aIsWithModellSetWerk);

        return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
                BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createKundenauftragsbankReportAsync(
                dataForReport,
                aProcessTask));
    }

    @Override
    @Transactional
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public int createKundenauftragsbankFahrzeugeExportAsync() {
        BCiKundenauftragsbankFahrzeugeReportOTO dataForReport = getDataForKundenauftragsbankFahrzeugeReport();
        var exportSze = dataForReport.getKundenauftragsbankFahrzeugeReportData().size();

        getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
                BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createKABFahrzeugeExportAsync(
                dataForReport,
                aProcessTask));

        return exportSze;

    }

    private boolean getViewLastColumns(BCiSessionBenutzer aSessionBenutzer)
    {
        return !aSessionBenutzer.getCurrentBenutzerRole().isHaendlerBenutzerRolle();
    }

	private BCiKundenauftragsbankFahrzeugeReportOTO getDataForKundenauftragsbankFahrzeugeReport() {
		var dataForExport = kundenauftragsbankCore.getDataForFahrzeugeExport();
		BCcgdKundenauftragsbankFahrzeugeReportOTO result = new BCcgdKundenauftragsbankFahrzeugeReportOTO();
		var date = Calendar.getInstance().getTime();
		result.setReportErstellt(date);
		List<Object[]> reportObjectList = new ArrayList<>();
		for (var item : dataForExport) {
			var itemObj = getKundenauftragsbankFahrzeugReportObjectArray(item);
			reportObjectList.add(itemObj);
		}
		result.setKundenauftragsbankFahrzeugeReportData(reportObjectList);
		return result;
	}

    private BCcgdKundenauftragsbankReportOTO getDataForKundenauftragsbankReport(Date aDate, Boolean aIsWithModellSetWerk) {
        BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
        var dataForExport = kundenauftragsbankCore.getDataForExport(aDate, sessionBenutzer);

        BCcgdKundenauftragsbankReportOTO reportData = new BCcgdKundenauftragsbankReportOTO();
        reportData.setReportErstellt(aDate);
        reportData.setIdHaendler(sessionBenutzer.getCurrentIdHaendler());
        reportData.setLast3MonthsNames(dataForExport.getLast3MonthsNames());
        reportData.setViewLastColumns(getViewLastColumns(sessionBenutzer));
        List<Object[]> reportObjectList = new ArrayList<>();

        for (var item : dataForExport.getData()) {
            var itemObj = getKundenauftragsbankReportObjectArray(item);

            if (!aIsWithModellSetWerk && item.getModellSetWerk() != null) {
                continue;
            }

            reportObjectList.add(itemObj);
        }

        reportData.setKundenauftragsbankReportData(reportObjectList);

        return reportData;
    }

    String getSpaceForName(BCnKundenauftragsbankNodeTyp aNodeType) {
        switch (aNodeType) {
            case REGION:
                return REPORT_SPACE_FOR_NAME_REGION;
            case DISTRIKT:
                return REPORT_SPACE_FOR_NAME_DISTRIKT;
            case HAENDLER:
                return REPORT_SPACE_FOR_NAME_HAENDLER;
            case MODEL:
                return REPORT_SPACE_FOR_NAME_MODELL;
            case GROUP_MODEL:
                return REPORT_SPACE_FOR_NAME_GROUP_MODEL;
            default:
                return "";
        }
    }

    private Object[] getKundenauftragsbankFahrzeugReportObjectArray(BCiKundenauftragsbankFahrzeugeItemOTO aReportItem) {
        Object[] rptObjArr = new Object[23];
        int index = 0;

        rptObjArr[index++] = aReportItem.getColumnName();
        rptObjArr[index++] = aReportItem.getHauptHaendlerNummer();
        rptObjArr[index++] = aReportItem.getRegionName();
        rptObjArr[index++] = aReportItem.getDistrictCode();
        rptObjArr[index++] = aReportItem.getFGN();
        rptObjArr[index++] = aReportItem.getHaendlerNummer();
        rptObjArr[index++] = aReportItem.getHaendlerName();
        rptObjArr[index++] = aReportItem.getBestellungNummer();
        rptObjArr[index++] = aReportItem.getFSCCode();
        rptObjArr[index++] = aReportItem.getModellName();
        rptObjArr[index++] = aReportItem.getModellBezeichnung();
        rptObjArr[index++] = aReportItem.getModelSetWork();
        rptObjArr[index++] = aReportItem.getFarbeNameAussen();
        rptObjArr[index++] = aReportItem.getEndkundeName();
        rptObjArr[index++] = aReportItem.getKundenvertragdatum();
        rptObjArr[index++] = aReportItem.getKundenvertragArt();
        rptObjArr[index++] = aReportItem.getHaendlerNummerAlsZulassung();
        rptObjArr[index++] = aReportItem.getPlanZulassungdatum();
        rptObjArr[index++] = aReportItem.getStatus();
        rptObjArr[index++] = aReportItem.getVerkaufstypName();
        rptObjArr[index++] = aReportItem.getFakturaDatum();
        rptObjArr[index++] = aReportItem.getAnkunftHaendlerDatum();
        rptObjArr[index++] = aReportItem.getStandtageSeitFaktura();

        return rptObjArr;
    }

    private Object[] getKundenauftragsbankReportObjectArray(BCiKundenauftragsbankItemTO aReportItem) {
        Object[] rptObjArr = new Object[20];
        int index = 0;

        rptObjArr[index++] = getSpaceForName(aReportItem.getNodeTyp()) + aReportItem.getName();

        rptObjArr[index++] = aReportItem.getRegion();
        rptObjArr[index++] = aReportItem.getDistrikt();
        rptObjArr[index++] = aReportItem.getHaendler();
        rptObjArr[index++] = aReportItem.getModellset();

        rptObjArr[index++] = aReportItem.getNwImHaendlerbestandFakturiertBestaetigt();
        rptObjArr[index++] = aReportItem.getNwImHaendlerbestandFakturiert();
        rptObjArr[index++] = aReportItem.getNwImHmdLager();
        rptObjArr[index++] = aReportItem.getNwImTransit();
        rptObjArr[index++] = aReportItem.getNwInProduction();

        rptObjArr[index++] = aReportItem.getKundenauftragsbestand();
        rptObjArr[index++] = aReportItem.getVfwImHaendlerbestand();

        rptObjArr[index++] = aReportItem.getKundenauftragsbankTotal();
        rptObjArr[index++] = aReportItem.getKundenauftragsreichweite();

        rptObjArr[index++] = aReportItem.getEzZielMonat1();
        rptObjArr[index++] = aReportItem.getEzZielMonat2();
        rptObjArr[index++] = aReportItem.getEzZielMonat3();

        rptObjArr[index++] = aReportItem.getEndkundenzulassungsziel();
        rptObjArr[index++] = aReportItem.getNodeTyp().getItemCode();
        rptObjArr[index++] = aReportItem.getModellSetWerk() == null ? "" : aReportItem.getModellSetWerk().getItemCode();

        return rptObjArr;
    }

    private Long createKundenauftragsbankReportAsync(
            BCcgdKundenauftragsbankReportOTO dataForReport,
            BCcProcessTask<Long> aProcessTask) {

        Long docId = getDataReportExecutor().generateReport(
                kundenauftragsbankService,
                aProcessTask,
                () -> dataForReport);
        return docId;

    }

    private Long createKABFahrzeugeExportAsync(
            BCiKundenauftragsbankFahrzeugeReportOTO dataForReport,
            BCcProcessTask<Long> aProcessTask) {

        long startTime = System.currentTimeMillis();

        Long docId = getDataReportExecutor().generateReport(
                kundenauftragsbankFahrzeugService,
                aProcessTask,
                () -> dataForReport);

        long dauer = System.currentTimeMillis() - startTime;

        // Datenstand (last import end datum) for Report data
        Date datenstand = kundenauftragsbankCore.getLastDatenverarbeitungForExportKABFahrzeugePrgCode();
        if(datenstand!=null)
        reportArchivCore.createReportArchiv(
                docId,
                BCnReportTyp.KAB_FAHRZEUGE,
                datenstand,
                dauer,
            LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")),
                "Tag",
                documentCore.getTemporalDocHandlingCommand());
        return docId;
    }
    //---------

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public List<BCiRegionOTO> getRegionList() {
        List<BCiRegionOTO> regionList = new ArrayList<>();
        List<BCcRegionEO> availableRegionList = regionDistrictCore.getAvailableRegionList();
        availableRegionList.forEach(region -> regionList.add(adminTOHelper.fillRegionOTO(new BCcgdRegionOTO(), region)));
        regionList.sort(Comparator.comparing(BCiRegionTO::getName));
        return regionList;
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public List<BCiDistriktOTO> getDistriktList() {
        List<BCiDistriktOTO> distriktList = new ArrayList<>();
        List<BCcDistriktEO> availableDistriktList = regionDistrictCore.getAvailableDistriktList();
        availableDistriktList.forEach(distrikt -> distriktList.add(adminTOHelper.fillDistrictOTO(new BCcgdDistriktOTO(), distrikt)));
        distriktList.sort(Comparator.comparing(BCiDistriktTO::getCode));
        return distriktList;
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public List<BCiHaendlerShortInfoOTO> getHaendlerListByCriteria(
            String aSearchedHaendler,
            BCnKundenauftragsbankPortletFilteringEntity aFilteringEntity) {

        int jahr = Calendar.getInstance().get(Calendar.YEAR);
        Date today = new Date();
        List<BCcHaendlerEO> haendlerListByCriteria = new ArrayList<>();

        BCnBenutzerRolle currentBenutzerRole = getSessionBenutzer().getCurrentBenutzerRole();

        if (BCnBenutzerRolle.DEALER == currentBenutzerRole) {

            // Get haupt haendler from haendler basic info.
            BCiHaendlerBasicInfoData haendlerBasicInfoData = haendlerCore.getHaendlerBasicInfoData(
                    getSessionBenutzer().getCurrentIdHaendler(),
                    jahr,
                    today,
                    null,
                    false);
            BCcHaendlerEO hauptHaendler = haendlerBasicInfoData.getHauptHaendler();

            // If user is logged in as dealer
            if (BCnKundenauftragsbankPortletFilteringEntity.HAENDLER == aFilteringEntity) {
                haendlerListByCriteria = getDaoManager().getHaendlerDAO().findHaendlerListByCriteria(
                        jahr,
                        aSearchedHaendler,
                        hauptHaendler.getIdHaendler());
            }
        } else {

            haendlerListByCriteria = getDaoManager().getHaendlerDAO().findHaendlerListByCriteria(jahr, aSearchedHaendler);

        }

        List<BCiHaendlerShortInfoOTO> haendlerShortInfoOTOS = new ArrayList<>();
        haendlerListByCriteria.forEach(haendlerEO ->
                haendlerShortInfoOTOS.add(haendlerTOHelper.fillHaendlerShortList(new BCcgdHaendlerShortInfoOTO(), haendlerEO))
        );
        return haendlerShortInfoOTOS;
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public BCnKundenauftragsbankFahrzeugeGridViewType modifyViewType(BCnKundenauftragsbankFahrzeugeGridViewType aViewType) {
        if (getSessionBenutzer().getCurrentIdHaendler()!=null)
        {
            return BCnKundenauftragsbankFahrzeugeGridViewType.DEALER;
        }

        return aViewType;
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public BCiKundenauftragsbankPortletBasicInfoOTO getPortletBasicInfo() {
        Date today = new Date();
        BCnBenutzerRolle currentBenutzerRole = getSessionBenutzer().getCurrentBenutzerRole();
        LinkedList<BCnKundenauftragsbankPortletFilteringEntity> listAllowedFilteringEntities = kundenauftragsbankTOHelper.fillAllowedFilteringEntitiesForUserRolle(
                new LinkedList<>(),
                currentBenutzerRole);
        LinkedList<BCiKeyValueOTO<String, String>> filteringEntities = kundenauftragsbankTOHelper.convertAllowedFilteringEntitiesForUserRolle(
                new LinkedList<>(),
                listAllowedFilteringEntities);

        BCnPermissionLevel firstComponentPermission = BCnPermissionLevel.ENABLED;
        List<BCigdKeyValueOTO<BCnKundenauftragsbankPortletFilteringEntity, BCnPermissionLevel>> secondComponentPermissions = new ArrayList<>();
        kundenauftragsbankTOHelper.fillSecondComponentPermissions(secondComponentPermissions, listAllowedFilteringEntities);

        BCnKundenauftragsbankPortletFilteringEntity defaultValueForFirstComponent;
        BCigdKeyValueOTO<String, String> defaultValueForSecondComponent = null;

        switch (currentBenutzerRole) {
            case DISTRICT_DIRECTOR:
                /////////////////////////////////////////////////////////
                // Processing for DL = DISTRICT_DIRECTOR
                /////////////////////////////////////////////////////////

                // First component default value is Distrikt
                defaultValueForFirstComponent = BCnKundenauftragsbankPortletFilteringEntity.DISTRIKT;

                // Second component default value is Distrikt that the user is responsible for.
                // In the case he is responsible for more than 1 district, the system preselects the district with the lowest code
                List<BCcBenutzerVerantwortlichFuerDistriktEO> allBenutzerDistrikt = regionDistrictCore.findAllBenutzerDistrikt(
                        getSessionBenutzer().getIdBenutzer());
                List<BCiDistriktOTO> distriktOTOList = new ArrayList<>();
                allBenutzerDistrikt.forEach(distrikt -> distriktOTOList.add(adminTOHelper.fillDistrictOTO(new BCcgdDistriktOTO(), distrikt)));
                distriktOTOList.sort(Comparator.comparing(BCiDistriktTO::getIdDistrikt));
                Iterator<BCiDistriktOTO> iteratorDistrikt = distriktOTOList.iterator();
                if (iteratorDistrikt.hasNext()) {
                    BCiDistriktOTO distrikt = iteratorDistrikt.next();
                    defaultValueForSecondComponent = new BCcgdKeyValueOTO<>();
                    defaultValueForSecondComponent.setId(String.valueOf(distrikt.getIdDistrikt()));
                    defaultValueForSecondComponent.setText(distrikt.getCode());
                }
                break;
            case REGION_DIRECTOR:
                /////////////////////////////////////////////////////////
                // Processing for RGL = REGION_DIRECTOR
                /////////////////////////////////////////////////////////

                // First component default value is Region
                defaultValueForFirstComponent = BCnKundenauftragsbankPortletFilteringEntity.REGION;

                // Second component default value is Region that the user is responsible for.
                // In the case he is responsible for more than 1 district, the system preselects the district with the lowest code
                List<BCcBenutzerVerantwortlichFuerRegionEO> allBenutzerRegion = regionDistrictCore.findAllBenutzerRegion(
                        getSessionBenutzer().getIdBenutzer());
                List<BCiRegionOTO> regionOTOList = new ArrayList<>();
                allBenutzerRegion.forEach(region -> regionOTOList.add(adminTOHelper.fillRegionOTO(new BCcgdRegionOTO(), region)));
                regionOTOList.sort(Comparator.comparing(BCiRegionTO::getIdRegion));
                Iterator<BCiRegionOTO> iteratorRegion = regionOTOList.iterator();
                if (iteratorRegion.hasNext()) {
                    BCiRegionOTO region = iteratorRegion.next();
                    defaultValueForSecondComponent = new BCcgdKeyValueOTO<>();
                    defaultValueForSecondComponent.setId(String.valueOf(region.getIdRegion()));
                    defaultValueForSecondComponent.setText(region.getName());
                }
                break;
            case INTERNAL_DEPARTMENTS_READ_ONLY:
            case INTERNAL_DEPARTMENTS_ADMIN:
            case INTERNAL_DEPARTMENTS_PRAEMIEN:
            case SYS_ADM:
                /////////////////////////////////////////////////////////
                // Processing users with role of the category "HMD"
                /////////////////////////////////////////////////////////

                // First component default value is Haendlernetz gesamt
                defaultValueForFirstComponent = BCnKundenauftragsbankPortletFilteringEntity.HAENDLERNETZ_GESAMT;

                break;
            case DEALER:

                // Get list of Haendler in gruppe
                int jahr = Calendar.getInstance().get(Calendar.YEAR);
                List<Long> haendlerList = haendlerCore.getHaendlerListOfHaendlerInTheSameHaendlerGrp(
                        jahr,
                        getSessionBenutzer().getCurrentIdHaendler());

                if (haendlerList.size() > 1) {
                    // -----------------------------------------
                    // Is member of the Haendler Gruppe
                    // -----------------------------------------

//				secondComponentPermissions.forEach(entry -> {
//					if (entry.getId() == BCnKundenauftragsbankPortletFilteringEntity.HAENDLER_GRUPPE) {
//						entry.setText(BCnPermissionLevel.HIDDEN);
//					}
//				});

                    // First component default value is Haendler
                    defaultValueForFirstComponent = BCnKundenauftragsbankPortletFilteringEntity.HAENDLER;

                    // Second component is per default the dealer number of the logged in user
                    BCiHaendlerBasicInfoData haendlerBasicInfoData = haendlerCore.getHaendlerBasicInfoData(
                            getSessionBenutzer().getCurrentIdHaendler(),
                            jahr,
                            today,
                            null,
                            false);
                    defaultValueForSecondComponent = new BCcgdKeyValueOTO<>();
                    defaultValueForSecondComponent.setId(haendlerBasicInfoData.getHaendlerEO().getNummer());
                    defaultValueForSecondComponent.setText(null);

                } else {
                    // -----------------------------------------
                    // Is not member of the Haendler Gruppe
                    // -----------------------------------------

                    firstComponentPermission = BCnPermissionLevel.HIDDEN;
                    secondComponentPermissions = new ArrayList<>(); // return empty list

                    defaultValueForFirstComponent = null;
                    defaultValueForSecondComponent = null;
                }
                break;
            default:
                throw BCsExceptionFactory.illegalArgumentException("Unsupported Benutzer Rolle", null);
        }

        return kundenauftragsbankTOHelper.fillPortletBasicInfo(
                new BCcgdKundenauftragsbankPortletBasicInfoOTO(),
                firstComponentPermission,
                new ArrayList<>(secondComponentPermissions),
                defaultValueForFirstComponent,
                defaultValueForSecondComponent,
                filteringEntities);
    }

    @Override
    @Authorize(actionName = BCcgdActionSecurityMetadata.KUNDENAUFTRAGSBANK_SECURITY_ACTION.VIEW_KUNDENAUFTRAGSBANK_LIST)
    public BCiKundenauftragsbankPortletDataOTO getPortletData(
            BCnKundenauftragsbankPortletFilteringEntity aFilteringEntity,
            String aSecondComponentValue) {

        BCcgdKundenauftragsbankPortletDataOTO portletDataOTO = new BCcgdKundenauftragsbankPortletDataOTO();
        List<BCiKundenauftragsbankPortletDataRowOTO> rows = new ArrayList<>();

        var date = new Date();
        Long idRegion = null;
        Long idDistrikt = null;
        Long idHaendler = null;
        boolean isHaendlernetzGesamt = false;

        if (getSessionBenutzer().getCurrentIdHaendler() != null) {
            aFilteringEntity = BCnKundenauftragsbankPortletFilteringEntity.HAENDLER;
            idHaendler = getSessionBenutzer().getCurrentIdHaendler();
        } else {
            if (aFilteringEntity.equals(BCnKundenauftragsbankPortletFilteringEntity.HAENDLER)) {
                idHaendler = Long.parseLong(aSecondComponentValue);
            }
        }

        switch (aFilteringEntity) {
            case HAENDLERNETZ_GESAMT:
                isHaendlernetzGesamt = true;
                break;
            case DISTRIKT:
                idDistrikt = Long.parseLong(aSecondComponentValue);
                break;
            case REGION:
                idRegion = Long.parseLong(aSecondComponentValue);
                break;
        }

        var data = kundenauftragsbankCore.getData(date, idHaendler, idRegion, idDistrikt, isHaendlernetzGesamt, true);

        for (BCnKundenauftragsbankPreselectionType preselection : BCnKundenauftragsbankPreselectionType.values()) {
            rows.add(countPortletRow(data, preselection));
        }
        portletDataOTO.setRows(rows);
        return portletDataOTO;
    }

    private BCiKundenauftragsbankPortletDataRowOTO countPortletRow(
            BCiKundenauftragsbankOTO aData,
            BCnKundenauftragsbankPreselectionType aPreselection) {

        BCigdKundenauftragsbankPortletDataRowOTO o = new BCcgdKundenauftragsbankPortletDataRowOTO();

        o.setLabel(BCsLocalizator.getText(aPreselection.getLocalizationKey()));
        o.setBold(aPreselection.isBold());
        o.setAddLineAfter(aPreselection.addLineAfter());

        if (CollectionUtils.isEmpty(aData.getData())) {
            o.setValue("0");
        } else {
            switch (aPreselection) {
                case ENDKUNDENZULASSUNGSZIEL:
                    o.setValue(String.valueOf(aData.getData().get(0).getEndkundenzulassungsziel()));
                    break;
                case KUNDENAUFTRAGSREICHWEITE:
                    o.setValue(String.valueOf(aData.getData().get(0).getKundenauftragsreichweite()));
                    break;
                case NW_IN_PRODUKTION:
                    o.setValue(String.valueOf(aData.getData().get(0).getNwInProduction()));
                    break;
                case NW_IM_TRANSIT:
                    o.setValue(String.valueOf(aData.getData().get(0).getNwImTransit()));
                    break;
                case NW_IM_HMD_LAGER:
                    o.setValue(String.valueOf(aData.getData().get(0).getNwImHmdLager()));
                    break;
                case NW_IM_HAENDLERBESTAND_FAKTURIERT:
                    o.setValue(String.valueOf(aData.getData().get(0).getNwImHaendlerbestandFakturiert()));
                    break;
                case NW_IM_HAENDLERBESTAND_FAKTURIERT_BESTAETIGT:
                    o.setValue(String.valueOf(aData.getData().get(0).getNwImHaendlerbestandFakturiertBestaetigt()));
                    break;
                case VFW_IM_HAENDLERBESTAND:
                    o.setValue(String.valueOf(aData.getData().get(0).getVfwImHaendlerbestand()));
                    break;
                case KUNDENAUFTRAGSBANK_TOTAL:
                    o.setValue(String.valueOf(aData.getData().get(0).getKundenauftragsbankTotal()));
                    break;
            }
        }

        return o;
    }

}
