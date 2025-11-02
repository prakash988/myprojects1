package com.bcpraha.prj.hdsm.dal.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
 * Title: {@link BCcDaoManager}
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
 * @date 1.2.2013 20:27:47
 */
@Service
public class BCcDaoManager implements BCiDaoManager {

	@Autowired
	private BCiSystemDAO systemDAO;

	@Autowired
	private BCiAnfrageDAO anfrageDAO;

	@Autowired
	private BCiAnfrageAnlassDAO anfrageAnlassDAO;

	@Autowired
	private BCiBenutzerDAO benutzerDAO;

	@Autowired
	private BCiBenutzerSessionDAO benutzerSessionDAO;

	@Autowired
	private BCiRegionDistrictDAO benutzerRegionDistrictDAO;

	@Autowired
	private BCiExternalSystemDAO externalSystemDAO;

	@Autowired
	private BCiDokumentDAO documentDAO;

	@Autowired
	private BCiHaendlerDAO haendlerDAO;

	@Autowired
	private BCiKundenauftragsbankDAO kundenauftragsbankDAO;

	@Autowired
	private BCiCommonPlanerDAO planerDAO;

	@Autowired
	private BCiBestellungDAO bestellungDAO;

	@Autowired
	private BCiHaendlerJvzDAO jvzDAO;

	@Autowired
	private BCiLwPlaner2019DAO lwPlaner2019DAO;

	@Autowired
	private BCiLwPlaner2020DAO lwPlaner2020DAO;

	@Autowired
	private BCiVfwPlaner2019DAO vfwPlaner2019DAO;

	@Autowired
	private BCiVfwPlaner2020DAO vfwPlaner2020DAO;

	@Autowired
	private BCiPlanerStichtagDAO planerStichtagDAO;

	@Autowired
	private BCiVbMonitorDAO vbMonitorDAO;

	@Autowired
	private BCiReportArchivDAO reportArchivDAO;

	@Autowired
	private BCiLwPlanerBrowseDAO lwPlanerBrowseDAO;

	@Autowired
	private BCiVfwPlanerBrowseDAO vfwPlanerBrowseDAO;

	@Autowired
	private BCiVfwFillialenPlanerBrowseDAO vfwFillialenPlanerBrowseDAO;

	@Autowired
	private BCiFbcVfwPlanerBrowseDAO fbcPlanerBrowseDAO;

	@Autowired
	private BCiRetailForecastingDAO retailForecastingDAO;

	@Autowired
	private BCiBluelinkAktivierungsrateDAO bluelinkAktivierungsrateDAO;

	@Autowired
	private BCiPenetrationsRateDAO penetrationsRateDAO;

	/**
	 * Constructs {@link BCcDaoManager}
	 */
	public BCcDaoManager() {
		super();
	}

	@Override
	public BCiAnfrageDAO getAnfrageDAO() {
		return anfrageDAO;
	}

	@Override
	public BCiAnfrageAnlassDAO getAnfrageAnlassDAO() {
		return anfrageAnlassDAO;
	}

	@Override
	public BCiRetailForecastingDAO getRetailForecastingDAO() {
		return retailForecastingDAO;
	}

	@Override
	public BCiSystemDAO getSystemDAO() {
		return systemDAO;
	}

	@Override
	public BCiBenutzerDAO getBenutzerDAO() {
		return benutzerDAO;
	}

	@Override
	public BCiBenutzerSessionDAO getBenutzerSessionDAO() {
		return benutzerSessionDAO;
	}

	@Override
	public BCiRegionDistrictDAO getRegionDistriktDAO() {
		return benutzerRegionDistrictDAO;
	}

	@Override
	public BCiExternalSystemDAO getExternalSystemDAO() {
		return externalSystemDAO;
	}

	@Override
	public BCiDokumentDAO getDokumentDAO() {
		return documentDAO;
	}

	@Override
	public BCiHaendlerDAO getHaendlerDAO() {
		return haendlerDAO;
	}

	@Override
	public BCiKundenauftragsbankDAO geKundenauftragsbankDAO() {
		return kundenauftragsbankDAO;
	}

	@Override
	public BCiCommonPlanerDAO getPlanerDAO() {
		return planerDAO;
	}

	@Override
	public BCiBestellungDAO getBestellungDAO() {
		return bestellungDAO;
	}

	@Override
	public BCiHaendlerJvzDAO getJvzDAO() {
		return jvzDAO;
	}

	@Override
	public BCiLwPlaner2019DAO getLwPlaner2019DAO() {
		return lwPlaner2019DAO;
	}

	@Override
	public BCiVfwPlaner2019DAO getVfwPlaner2019DAO() {
		return vfwPlaner2019DAO;
	}

	@Override
	public BCiPlanerStichtagDAO getPlanerStichtagDAO() {
		return planerStichtagDAO;
	}

	@Override
	public BCiVbMonitorDAO getVbMonitorDAO() {
		return vbMonitorDAO;
	}

	@Override
	public BCiReportArchivDAO getReportArchivDAO() {
		return reportArchivDAO;
	}

	@Override
	public BCiLwPlaner2020DAO getLwPlaner2020DAO() {
		return lwPlaner2020DAO;
	}

	@Override
	public BCiVfwPlaner2020DAO getVfwPlaner2020DAO() {
		return vfwPlaner2020DAO;
	}

	@Override
	public BCiLwPlanerBrowseDAO getLwPlanerBrowseDAO() {
		return lwPlanerBrowseDAO;
	}

	@Override
	public BCiVfwPlanerBrowseDAO getVfwPlanerBrowseDAO() {
		return vfwPlanerBrowseDAO;
	}

	@Override
	public BCiVfwFillialenPlanerBrowseDAO getVfwFillialenPlanerBrowseDAO() {
		return vfwFillialenPlanerBrowseDAO;
	}

	@Override
	public BCiFbcVfwPlanerBrowseDAO getFbcPlanerBrowseDAO() { return fbcPlanerBrowseDAO; }

	/**
	 * BluelinkAktivierungsrate DAO
	 *
	 * @return DAO
	 */
	@Override
	public BCiBluelinkAktivierungsrateDAO geBluelinkAktivierungsrateDAO() {
		return bluelinkAktivierungsrateDAO;
	}

	@Override
	public BCiPenetrationsRateDAO gePenetrationsRateDAO() {
		return penetrationsRateDAO;
	}
}
