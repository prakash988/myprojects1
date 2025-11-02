package com.bcpraha.prj.hdsm.dal.dao;

import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageAnlassDAO;
import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageDAO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerSessionDAO;
import com.bcpraha.prj.hdsm.dal.dao.bestellung.BCiBestellungDAO;
import com.bcpraha.prj.hdsm.dal.dao.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateDAO;
import com.bcpraha.prj.hdsm.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerJvzDAO;
import com.bcpraha.prj.hdsm.dal.dao.kundenauftragsbank.BCiKundenauftragsbankDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiPlanerStichtagDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner.BCiFbcVfwPlanerBrowseDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner.BCiLwPlanerBrowseDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner.lwplaner2019.BCiLwPlaner2019DAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner.lwplaner2020.BCiLwPlaner2020DAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwfillialen.BCiVfwFillialenPlanerBrowseDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.BCiVfwPlanerBrowseDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.vfwplaner2019.BCiVfwPlaner2019DAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.vfwplaner2020.BCiVfwPlaner2020DAO;
import com.bcpraha.prj.hdsm.dal.dao.reportarchiv.BCiReportArchivDAO;
import com.bcpraha.prj.hdsm.dal.dao.retailforecasting.BCiRetailForecastingDAO;
import com.bcpraha.prj.hdsm.dal.dao.system.BCiRegionDistrictDAO;
import com.bcpraha.prj.hdsm.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.hdsm.dal.dao.vbmonitor.BCiVbMonitorDAO;
import com.bcpraha.prj.hdsm.dal.penetrationsRate.BCiPenetrationsRateDAO;
import com.bcpraha.prj.hdsm.dal.system.BCiDokumentDAO;

/**
 * <p>
 * Title: {@link BCiDaoManager}
 * </p>
 * <p>
 * Description: DAO manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 1.2.2013 20:27:24
 */
public interface BCiDaoManager {

	/**
	 * @return AnfrageDAO
	 */
	BCiAnfrageDAO getAnfrageDAO();

	/**
	 * @return AnfrageAnlassDAO
	 */
	BCiAnfrageAnlassDAO getAnfrageAnlassDAO();

	/**
	 * @return RetailForecastingDAO
	 */
	BCiRetailForecastingDAO getRetailForecastingDAO();

	/**
	 * Gets system DAO
	 *
	 * @return system DAO
	 */
	BCiSystemDAO getSystemDAO();

	/**
	 * Gets Benutzer DAO
	 *
	 * @return Benutzer DAO
	 */
	BCiBenutzerDAO getBenutzerDAO();

	/**
	 * Gets Benutzer session DAO
	 *
	 * @return Benutzer session DAO
	 */
	BCiBenutzerSessionDAO getBenutzerSessionDAO();

	/**
	 * Gets region and district DAO
	 *
	 * @return region and district DAO
	 */
	BCiRegionDistrictDAO getRegionDistriktDAO();

	/**
	 * Gets external system DAO
	 *
	 * @return external system DAO
	 */
	BCiExternalSystemDAO getExternalSystemDAO();

	/**
	 * Gets dokument DAO
	 *
	 * @return resource DAO
	 */
	BCiDokumentDAO getDokumentDAO();

	/**
	 * Gets Kundenauftragsbank DAO
	 *
	 * @return haendler DAO
	 */
	BCiKundenauftragsbankDAO geKundenauftragsbankDAO();

	/**
	 * Gets haendler DAO
	 *
	 * @return haendler DAO
	 */
	BCiHaendlerDAO getHaendlerDAO();

	/**
	 * Gets Planer DAO
	 *
	 * @return Planer DAO
	 */
	BCiCommonPlanerDAO getPlanerDAO();

	/**
	 * Gets Bestellung DAO
	 *
	 * @return Bestellung DAO
	 */
	BCiBestellungDAO getBestellungDAO();

	/**
	 * Gets JVZ DAO
	 *
	 * @return JVZ DAO
	 */
	BCiHaendlerJvzDAO getJvzDAO();

	/**
	 * Gets LW Planer DAO
	 *
	 * @return LW Planer DAO
	 */
	BCiLwPlaner2019DAO getLwPlaner2019DAO();

	/**
	 * Gets LW Planer DAO
	 *
	 * @return LW Planer DAO
	 */
	BCiLwPlaner2020DAO getLwPlaner2020DAO();

	/**
	 * Gets VFW Planer DAO
	 *
	 * @return VFW Planer DAO
	 */
	BCiVfwPlaner2019DAO getVfwPlaner2019DAO();

	/**
	 * Gets VFW Planer DAO
	 *
	 * @return VFW Planer DAO
	 */
	BCiVfwPlaner2020DAO getVfwPlaner2020DAO();

	/**
	 * Gets Planer Stichtag DAO
	 *
	 * @return Planer Stichtag DAO
	 */
	BCiPlanerStichtagDAO getPlanerStichtagDAO();

	/**
	 * Gets VB-Monitor DAO
	 *
	 * @return VB-Monitor DAO
	 */
	BCiVbMonitorDAO getVbMonitorDAO();

	/**
	 * Gets Report Archiv DAO
	 *
	 * @return Report Archiv DAO
	 */
	BCiReportArchivDAO getReportArchivDAO();

	BCiLwPlanerBrowseDAO getLwPlanerBrowseDAO();

	BCiVfwPlanerBrowseDAO getVfwPlanerBrowseDAO();

	BCiVfwFillialenPlanerBrowseDAO getVfwFillialenPlanerBrowseDAO();

	BCiFbcVfwPlanerBrowseDAO getFbcPlanerBrowseDAO();

	/**
	 * BluelinkAktivierungsrate DAO
	 *
	 * @return DAO
	 */
	BCiBluelinkAktivierungsrateDAO geBluelinkAktivierungsrateDAO();

	BCiPenetrationsRateDAO gePenetrationsRateDAO();

}