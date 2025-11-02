package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFExportTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

import java.util.Date;
import java.util.List;
@PlTO
public interface BCiRFReportOTO extends BCiOutputDataObject {

    int getJahr();

    BCnMonat getMonat();

    Long getDistriktId();

    String getDistriktName();

    String getMonatStchtag();

    BCnRFExportTyp getRFExportTyp();

    Long getIdStichtag();

    Date getReportErstellt();

    List<Object[]> getUebersichtReportData();

    List<List<Object[]>> getErfassungListReportData();

    List<String> getModellSetNameList();

}
