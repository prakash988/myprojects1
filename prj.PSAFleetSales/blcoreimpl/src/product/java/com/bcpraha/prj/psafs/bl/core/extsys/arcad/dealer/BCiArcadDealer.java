package com.bcpraha.prj.psafs.bl.core.extsys.arcad.dealer;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiArcadDealer}
 * </p>
 * <p>
 * Description: The Arcad dealer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 3. 12. 2013 9:24:30
 */
@CSVContainer(delimiter = ';')
public interface BCiArcadDealer {

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "HDL_NR")
	String getHdlNr();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "ID_HAUPTHAENDLER")
	String getIdHaupthaendler();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "ID_VERMITTLUNGSGEBER")
	String getIdVermittlungsgeber();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = {
			"NAME", "HNAME"
	})
	String getName();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "STRASSE")
	BCiArcadDealerStreet getStrasse();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "PLZ")
	String getPlz();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "ORT")
	String getOrt();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "LAND")
	String getLand();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "TEL1")
	String getTel1();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "FAX")
	String getFax();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "EMAIL")
	String getEmail();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "WWW")
	String getWww();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "VERTRAG")
	String getVertrag();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "STATUS")
	String getStatus();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "RD_NR")
	String getRdNr();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "DIST_NR")
	String getDistNr();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "START_DATUM", metadata = "dd.MM.yyyy")
	Date getStartDatum();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "KUEND_DATUM", metadata = "dd.MM.yyyy")
	Date getKuendDatum();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "EIGENE_FILIALE")
	Boolean getEigeneFiliale();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "TEIL_GW")
	Boolean getTeilGw();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "NW_STANDORT")
	Boolean getNwStandort();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "S_STANDORT")
	Boolean getsStandort();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "ET_STANDORT")
	Boolean getEtStandort();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "GW_STANDORT")
	Boolean getGwStandort();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "UMTRECHTS")
	Float getUmtrechts();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "UMTHOCH")
	Float getUmthocht();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "HDL_NR_RRDI")
	String getHldrNrRrdi();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "UST_ID")
	String getUstId();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "HR_NR")
	String getHrNr();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "RENT")
	String getRent();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "PROF")
	String getProf();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "EPROF")
	String getEprof();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "IST_V")
	Character getIstV();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "IST_S")
	Character getIstS();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "IST_P")
	Character getIstP();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = {
			"XID_SITE_GEO", "ID_SITE_GEO"
	})
	String getIdSiteGeo();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "IST_VERMITTLER")
	Boolean getIstVermittler();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "Nature")
	String getNature();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "TGEBIET")
	String getTgebiet();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "SGEBIET")
	String getSgebiet();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "SUCHBEGRIFF")
	String getSuchbegriff();
}