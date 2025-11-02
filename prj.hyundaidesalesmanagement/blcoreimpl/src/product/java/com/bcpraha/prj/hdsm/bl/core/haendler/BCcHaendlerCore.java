package com.bcpraha.prj.hdsm.bl.core.haendler;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.bcpraha.prj.hdsm.common.to.anfrage.BCiHaendlerWithNameShortInfoOTO;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.common.util.grid.enums.BCnListItemState;
import com.bcpraha.prj.hdsm.bl.common.BCcDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnEmailRegistrationType;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCsHaendlerConsts;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSession;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerDetailBasisdatenOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerDetailEmailBenachrichtigungOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerDetailHeaderOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerEmailRegistrationItemOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailBasisdatenOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailEmailBenachrichtigungITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailEmailBenachrichtigungOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailHeaderOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerEmailRegistrationItemITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerEmailRegistrationItemOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiModifyJvzITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdPlanerHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiEmailRegistrationDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerJvzDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcEmailRegistrationEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcEmailRegistrationTypEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerArtEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerVertragEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungHistorieEO;

/**
 * <p>
 * Title: {@link BCcHaendlerCore}
 * </p>
 * <p>
 * Description: Common core
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/15/2019 8:25 AM
 */
@Service
public class BCcHaendlerCore implements BCiHaendlerCore {

	@AutowiredLogger
	private final Logger log = null;

	@Autowired
	private BCiHaendlerSecurityResolver haendlerSecurityResolver;

	@Autowired
	private BCiSession session;

	@Autowired
	private BCiHaendlerDAO haendlerDAO;

	@Autowired
	private BCiHaendlerJvzDAO jvzDAO;

	@Autowired
	private BCcHaendlerTOHelper haendlerTOHelper;

	@Autowired
	private BCiBenutzerDAO benutzerDAO;

	@Autowired
	private BCiEmailRegistrationDAO emailRegistrationDAO;

	@Autowired
	private BCiHaendlerDAO haendlerDao;

	@Override
	public BCcHaendlerEO getHaendler(Long aIdHaendler) {
		return haendlerDAO.getHaendler(aIdHaendler);
	}

	@Override
	public Integer getHaendlerJvzEinstufungOrJvz(Long aIdHaendler, Integer aJahr, BCnJvzType aJvzType) {
		Integer jvzEinstufung = getJvzEinstufung(aIdHaendler, aJahr, aJvzType);

		if (jvzEinstufung != null) {
			return jvzEinstufung;
		}

		return getJvz(aIdHaendler, aJahr);
	}

	@Override
	public Integer getJvzEinstufung(Long aIdHaendler, Integer aJahr, BCnJvzType aJvzType) {
		Long idHauptHaendler = getHauptIdHaendler(aJahr, aIdHaendler);

		BCcHaendlerJvzEinstufungEO jvzEinstufungEO = jvzDAO.getJvzEinstufung(idHauptHaendler, aJahr);
		// Check if JVZ einstufung exist
		if (jvzEinstufungEO != null) {
			if (BCnJvzType.LW == aJvzType && jvzEinstufungEO.getJvzEinstufungLw() != null) {
				return jvzEinstufungEO.getJvzEinstufungLw();
			}
			else if (BCnJvzType.VFW == aJvzType && jvzEinstufungEO.getJvzEinstufungVfw() != null) {
				return jvzEinstufungEO.getJvzEinstufungVfw();
			}
			else if (BCnJvzType.VB == aJvzType && jvzEinstufungEO.getJvzEinstufungVb() != null) {
				return jvzEinstufungEO.getJvzEinstufungVb();
			}
		}
		return null;
	}

	@Override
	public Integer getJvz(Long aIdHaendler, Integer aJahr) {
		Long idHauptHaendler = getHauptIdHaendler(aJahr, aIdHaendler);
		BCcHaendlerJvzEO jvzEO = jvzDAO.getJvz(idHauptHaendler, aJahr);
		if (jvzEO != null) {
			return jvzEO.getJvz();
		}
		return null;
	}

	@Override
	public Long getHauptIdHaendler(int aJahr, Long aIdHaendler) {
		BCcHaendlerEO aHaendlerEO = haendlerDAO.getHaendler(aIdHaendler);
		BCcHaendlerInHaendlerGruppeEO haendlerGruppe = aHaendlerEO.getHaendlerGruppeForYear(aJahr);
		BCcHaendlerEO haendlerHauptStatistikEO = null;

		if (haendlerGruppe != null) {
			haendlerHauptStatistikEO = haendlerGruppe.getHaendlerHauptStatistik();
		}

		// Check which id haendler should be use for JVZ
		return haendlerHauptStatistikEO != null ? haendlerHauptStatistikEO.getIdHaendler() : -1L;
	}

	@Override
	public List<Long> getHaendlerListOfHaendlerInTheSameHaendlerGrp(Integer aJahr, Long aIdHaendler) {
		/* HPTASK Stefan Felber 08.10 08:16:40 This will fail if Haendler is in two groups in two different years  */
		Long hauptHaendlerID = getHauptIdHaendler(aJahr, aIdHaendler);

		List<Long> idHaendlerList = new ArrayList<>();

		// get all haendler for haendler gruppe if is part of gruppe
		if (hauptHaendlerID != -1) {
			idHaendlerList.addAll(haendlerDAO.getHaendlerGrpEntityList(
					hauptHaendlerID,
					aJahr).stream().map(BCcHaendlerInHaendlerGruppeEO::getIdHaendler).collect(
					Collectors.toList()));
		}

		// if haupt haendler doesn't exist use request haendler
		hauptHaendlerID = hauptHaendlerID == -1 ? aIdHaendler : hauptHaendlerID;

		// if list of haendler for bestellung is empty add haendler id
		if (idHaendlerList.isEmpty()) {
			idHaendlerList.add(hauptHaendlerID);
		}

		return idHaendlerList;
	}

	@Override
	public boolean getIsPartOfHaendlerGruppe(Integer aJahr, Long aIdHaendler) {
		List<Long> haendlerGruppeList = getHaendlerListOfHaendlerInTheSameHaendlerGrp(aJahr, aIdHaendler);
		return haendlerGruppeList != null && haendlerGruppeList.size() > 1;
	}

	@Override
	public BCiHaendlerBasicInfoData getHaendlerBasicInfoData(
			Long aIdHaendler,
			Integer aJahr,
			Date aCalculationDate,
			BCnModellSetGruppe aModellSetGruppeTyp,
			Boolean aIstPoolingAktiv) {
		BCcHaendlerEO aHaendlerEO = haendlerDAO.getHaendler(aIdHaendler);

		BCnPermissionLevel jvzViewHistoryPermissionLevel =
				jvzDAO.getJvzEinstufungHistoryCount(aIdHaendler) > 0 ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;

		BCcHaendlerInHaendlerGruppeEO haendlerGruppe = aHaendlerEO.getHaendlerGruppeForYear(aJahr);

		List<BCcHaendlerInHaendlerGruppeEO> haendlerGruppeEOList = new ArrayList<>();
		List<BCcHaendlerInHaendlerGruppeEO> haendlerGruppePoolingEOList = new ArrayList<>();
		Integer jvzPooling = null;

		if (haendlerGruppe != null) {
			Long hauptHaendlerId =
					haendlerGruppe.getHaendlerHauptStatistik() != null ? haendlerGruppe.getHaendlerHauptStatistik().getIdHaendler() : null;
			haendlerGruppeEOList = haendlerDAO.getHaendlerGrpEntityList(hauptHaendlerId, aJahr);

			if (Boolean.TRUE.equals(aIstPoolingAktiv) && aModellSetGruppeTyp != null && haendlerGruppe.getHaendlerHauptPooling() != null) {
				Long hauptHaendlerPoolingId =
						haendlerGruppe.getHaendlerHauptPooling() != null ? haendlerGruppe.getHaendlerHauptPooling().getIdHaendler() : null;
				haendlerGruppePoolingEOList = haendlerDAO.getHaendlerGrpPoolingEntityList(hauptHaendlerPoolingId, aJahr);
				jvzPooling = 0;

				//sum(coalesce(xhje.JVZ_EINSTUFUNG_LW, xhj.JVZ, 0))
				for (BCcHaendlerInHaendlerGruppeEO poolingHIHG : haendlerGruppePoolingEOList) {
					BCcHaendlerJvzEO jvzHaendlerEO = jvzDAO.getJvz(poolingHIHG.getIdHaendler(), aJahr);
					BCcHaendlerJvzEinstufungEO jvzEinstufungEO = jvzDAO.getJvzEinstufung(poolingHIHG.getIdHaendler(), aJahr);

					jvzPooling += getJvzPoolingForHaendler(aModellSetGruppeTyp, jvzHaendlerEO, jvzEinstufungEO);
				}
			}
		}

		// Check which id haendler should be use for JVZ
		Long idHaendlerForJvz = getHauptIdHaendler(aJahr, aIdHaendler);

		BCcHaendlerEO hauptHaendler = haendlerDAO.getHaendler(idHaendlerForJvz);
		BCcHaendlerJvzEO jvzHaendlerEO = jvzDAO.getJvz(idHaendlerForJvz, aJahr);
		BCcHaendlerJvzEinstufungEO jvzEinstufungEO = jvzDAO.getJvzEinstufung(idHaendlerForJvz, aJahr);

		// Get Elektro Vertrag period
		BCiDatePeriod haendlerElektroVertragPeriod = getHaendlerVertragPeriod(
				hauptHaendler,
				BCsHaendlerConsts.ELEKTRO_FAHRZEUGE_HAENDLER_VERTRAG_ART_ID);

		// Resolve Elektro Vertrag symbol
		Boolean elektroVertragSymbol = Boolean.FALSE;
		if (hasValidVertrag(haendlerElektroVertragPeriod, aJahr, aCalculationDate)) {
			elektroVertragSymbol = Boolean.TRUE;
		}

		return new BCcHaendlerBasicInfoData(
				aJahr,
				jvzViewHistoryPermissionLevel,
				aHaendlerEO,
				hauptHaendler,
				haendlerGruppeEOList,
				jvzHaendlerEO,
				jvzEinstufungEO,
				haendlerElektroVertragPeriod,
				elektroVertragSymbol,
				jvzPooling);
	}

	private Integer getJvzPoolingForHaendler(
			BCnModellSetGruppe aModellSetGruppeTyp,
			BCcHaendlerJvzEO aJvzHaendlerEO,
			BCcHaendlerJvzEinstufungEO aJvzEinstufungEO) {
		// coalesce(xhje.JVZ_EINSTUFUNG_LW, xhj.JVZ, 0)
		/* NPTASK ladislav.nagy 19.10.2021 22:04  Should we support FBC-VFW here? */
		if (aJvzEinstufungEO != null &&
				((BCnModellSetGruppe.LW.equals(aModellSetGruppeTyp) && aJvzEinstufungEO.getJvzEinstufungLw() != null) ||
						((BCnModellSetGruppe.VFW.equals(aModellSetGruppeTyp) || BCnModellSetGruppe.FBC_VFW.equals(aModellSetGruppeTyp))
								&& aJvzEinstufungEO.getJvzEinstufungVfw() != null))
		) {
			return BCnModellSetGruppe.LW.equals(aModellSetGruppeTyp)
					? aJvzEinstufungEO.getJvzEinstufungLw() == null
					? 0
					: aJvzEinstufungEO.getJvzEinstufungLw()
					: aJvzEinstufungEO.getJvzEinstufungVfw() == null
							? 0
							: aJvzEinstufungEO.getJvzEinstufungVfw();
		}

		if (aJvzHaendlerEO != null) {
			return aJvzHaendlerEO.getJvz() == null ? 0 : aJvzHaendlerEO.getJvz();
		}

		return 0;
	}

	@Override
	public BCigdHaendlerBasicInfoOTO getHaendlerBasicInfoOTO(
			BCigdHaendlerBasicInfoOTO aHaendlerBasicInfoOTO,
			Long aIdHaendler,
			Integer aJahr,
			Date aCalculationDate,
			BCnModellSetGruppe aModellSetGruppeTyp,
			Boolean aIstPoolingAktiv,
			BCnPermissionLevel aJvzEinstufungModificationPermissionLevel) {
		BCiHaendlerBasicInfoData haendlerBasicInfo = getHaendlerBasicInfoData(
				aIdHaendler,
				aJahr,
				aCalculationDate,
				aModellSetGruppeTyp,
				aIstPoolingAktiv);

		return haendlerTOHelper.fillHaendlerBasicInfoOTO(
				aHaendlerBasicInfoOTO,
				haendlerBasicInfo.getJahr(),
				haendlerBasicInfo.getHaendlerEO(),
				haendlerBasicInfo.getJvzHaendlerEO(),
				haendlerBasicInfo.getJvzEinstufungEO(),
				haendlerBasicInfo.getHaendlerGruppeEOList(),
				aJvzEinstufungModificationPermissionLevel,
				haendlerBasicInfo.getJvzViewHistoryPermissionLevel(),
				haendlerBasicInfo.getElektroVertragSymbol(),
				haendlerBasicInfo.getJvzPooling(),
				aIstPoolingAktiv);
	}

	@Override
	public void modifyJvzEinstufung(BCiModifyJvzITO aModifyJvzITO) {

		BCcHaendlerJvzEinstufungEO jvzEinstufung = jvzDAO.getJvzEinstufung(
				aModifyJvzITO.getIdHaendler(),
				aModifyJvzITO.getJahr());

		if (jvzEinstufung == null) {
			jvzEinstufung = new BCcHaendlerJvzEinstufungEO();
		}

		jvzEinstufung.setIdHaendler(aModifyJvzITO.getIdHaendler());
		jvzEinstufung.setBegruendung(aModifyJvzITO.getBegruendung());

		// Fill JVZ einstufung values
		Integer jvzEinstufungLW = aModifyJvzITO.getJvzEinstufungLw() != null ? aModifyJvzITO.getJvzEinstufungLw().intValue() : null;
		Integer jvzEinstufungVFW = aModifyJvzITO.getJvzEinstufungVfw() != null ? aModifyJvzITO.getJvzEinstufungVfw().intValue() : null;
		Integer jvzEinstufungVb = aModifyJvzITO.getJvzEinstufungVb() != null ? aModifyJvzITO.getJvzEinstufungVb().intValue() : null;

		// Change JVZ EINSTUFUNG
		jvzEinstufung.setJvzEinstufungLw(jvzEinstufungLW);
		jvzEinstufung.setJvzEinstufungVfw(jvzEinstufungVFW);
		jvzEinstufung.setJvzEinstufungVb(jvzEinstufungVb);

		// Insert/update jvz einstufung
		jvzEinstufung.setJahr(aModifyJvzITO.getJahr());
		jvzDAO.insertJvzEinstufung(jvzEinstufung);

		// Create JVZ EINSTUFUNG HISTORY EO
		BCcHaendlerJvzEinstufungHistorieEO newJvzEinstufungHistoryEO = new BCcHaendlerJvzEinstufungHistorieEO();

		newJvzEinstufungHistoryEO.setIdHaendler(aModifyJvzITO.getIdHaendler());
		newJvzEinstufungHistoryEO.setBegruendung(aModifyJvzITO.getBegruendung());
		newJvzEinstufungHistoryEO.setJvzEinstufungLw(jvzEinstufungLW);
		newJvzEinstufungHistoryEO.setJvzEinstufungVfw(jvzEinstufungVFW);
		newJvzEinstufungHistoryEO.setJvzEinstufungVb(jvzEinstufungVb);

		// ADD new value in jvz einstufung history table
		newJvzEinstufungHistoryEO.setJahr(aModifyJvzITO.getJahr());
		jvzDAO.insertJvzEinstufungHistory(newJvzEinstufungHistoryEO);
	}

	@Override
	public List<BCiJvzEinstufungHistorieOTO> getJvzEinstufungHistorie(Long aIdHaendler, Integer aJahr) {

		List<BCiJvzEinstufungHistorieOTO> jvzEinstufungHistoryList = new ArrayList<>();
		List<BCcHaendlerJvzEinstufungHistorieEO> jvzEinstufungHistoryEOList = jvzDAO.getJvzEinstufungHistory(
				aIdHaendler,
				aJahr);

		for (BCcHaendlerJvzEinstufungHistorieEO jvzEinstufungHistoryEO : jvzEinstufungHistoryEOList) {
			BCcBenutzerEO benutzerEO = null;
			if (jvzEinstufungHistoryEO.getChangeUserId() != null) {
				benutzerEO = benutzerDAO.getBenutzer(jvzEinstufungHistoryEO.getChangeUserId());
			}
			jvzEinstufungHistoryList.add(haendlerTOHelper.fillJvzEinstufungHistory(
					new BCcgdJvzEinstufungHistorieOTO(),
					jvzEinstufungHistoryEO,
					benutzerEO));
		}

		return jvzEinstufungHistoryList;
	}

	@Override
	public BCiDatePeriod getHaendlerVertragPeriod(BCcHaendlerEO aHaendlerEO, Long aHaendlerVertragArtId) {
		BCcHaendlerVertragEO haendlerVertragEO = aHaendlerEO.getHaendlerVertragList()
				.stream()
				.filter(hv -> hv.getVertragArtId().equals(aHaendlerVertragArtId)).findFirst().orElse(null);

		if (haendlerVertragEO != null) {
			return new BCcDatePeriod(haendlerVertragEO.getDatumBeginn(), haendlerVertragEO.getDatumEnde());
		}

		return null;
	}

	@Override
	public boolean hasValidVertrag(BCiDatePeriod aVertragPeriod, int aJahr, Date aCalculationDate) {
		if (aVertragPeriod != null) {
			Calendar cal = Calendar.getInstance();
			cal.setTime(aCalculationDate);
			if (aJahr == cal.get(Calendar.YEAR)) {
				if (aVertragPeriod.isInPeriod(aCalculationDate)) {
					return true;
				}
			}
			else {
				if (aVertragPeriod.isPeriodAtLeastOneDayInYear(aJahr)) {
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public List<BCiKeyValueOTO<Long, String>> getHaendlerArtList() {
		List<BCcHaendlerArtEO> haendlerArts = haendlerDAO.getHaendlerArtList();
		return haendlerTOHelper.transformHaendlerArtList(haendlerArts);
	}

	@Override
	public boolean isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(Long aIdHaendler, Date aDatum, BCnJvzType aJvzType) {
		return haendlerDAO.isHaendlerNeuwagenVertragAktivAndJvzDefined(aIdHaendler, aDatum, aJvzType);
	}

	@Override
	public boolean isNeuwagenBussinesCenterVertragOfMainHaendlerAktivAndJvzDefined(Long aIdHaendler, Date aDatum, BCnJvzType aJvzType) {
		return haendlerDAO.isHaendlerNeuwagenBussinesCenterVertragAktivAndJvzDefined(aIdHaendler, aDatum, aJvzType);
	}

	@Override
	public List<BCiPlanerHaendlerBasicInfoOTO> getPlanerHaendlerBasicInfoList(
			Integer aJahr,
			Date aCalculationDate,
			BCnJvzType aJvzType,
			Long aIdHaendler) {
		List<BCiPlanerHaendlerBasicInfoOTO> list = new ArrayList<>();
		List<BCcHaendlerEO> haendlerList = haendlerDAO.getNeuwagenAktivAndJvzDefinedHaendlerEOList(aCalculationDate, aJvzType, aIdHaendler);

		for (BCcHaendlerEO haendlerEO : haendlerList) {
			BCcgdPlanerHaendlerBasicInfoOTO haendler = new BCcgdPlanerHaendlerBasicInfoOTO();

			Long idHaendler = haendlerEO.getIdHaendler();
			Integer jvz = getJvz(idHaendler, aJahr);
			Integer jvzEinstufung = getJvzEinstufung(idHaendler, aJahr, aJvzType);
			// Find region
			BCcDistriktEO haendlerDistrikt = haendlerEO.getDistrikt();
			String region = null;
			if (haendlerDistrikt != null && haendlerDistrikt.getRegion() != null) {
				region = haendlerDistrikt.getRegion().getName();
			}
			boolean isPartOfHaendlerGruppe = getIsPartOfHaendlerGruppe(aJahr, idHaendler);

			haendler.setIdHaendler(haendlerEO.getIdHaendler());
			haendler.setHaendlerName(haendlerEO.getName1());
			haendler.setHaendlerNummer(haendlerEO.getNummer());
			haendler.setDistrikt(haendlerEO.getDistrikt().getCodeName());
			haendler.setOrt(haendlerEO.getOrt());
			haendler.setHaendlerGruppe(isPartOfHaendlerGruppe);
			haendler.setRegion(region);
			haendler.setJvz(jvz);
			haendler.setJvzEinstufung(jvzEinstufung);
			haendler.setExistVertragOfTypeBusinessCenter(this.getExistVertragOfTypeBusinessCenter(haendlerEO, aCalculationDate));

 			list.add(haendler);
		}

		return list;
	}

	@Override
	public BCiHaendlerDetailHeaderOTO getHaendlerDetailHeader(Long aIdHaendler) {
		BCcFilterLogicalNode logicalNode = BCsFilterUtils.createAnd();

		BCcFilterBinaryCondition<Long> idHaendlerCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.ID_HAENDLER,
				BCnComparisonOperator.EQUALS,
				aIdHaendler);

		logicalNode.getChildList().add(idHaendlerCondition);

		final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter(logicalNode);

		List<BCiHaendlerBrowseViewItemOTO> items = haendlerDAO.getHaendlerItemList(dataFilterITO);
		BCiHaendlerBrowseViewItemOTO item = items.size() > 0 ? items.get(0) : null;

		BCcgdHaendlerDetailHeaderOTO ret = new BCcgdHaendlerDetailHeaderOTO();
		if (item != null) {
			ret.setDistrikt(item.getDistrikt());
			ret.setHaendlerName(item.getHaendlerName());
			ret.setHaendlerNummer(item.getHaendlerNummer());
			ret.setHauptHaendlerName(item.getHauptHaendlerName());
			ret.setHauptHaendlerNummer(item.getHauptHaendlerNummer());
			ret.setIdHaendler(item.getIdHaendler());
			ret.setRegion(item.getRegion());
			ret.setHauptPoolingHaendlerNummer(item.getHauptPoolingHaendlerNummer());
			ret.setHauptPoolingHaendlerName(item.getHauptPoolingHaendlerName());

			return ret;
		}

		throw new IllegalStateException("Unknown haendler.");
	}

	@Override
	public BCiHaendlerDetailBasisdatenOTO getHaendlerDetailBasisdaten(Long aIdHaendler) {
		BCcFilterLogicalNode logicalNode = BCsFilterUtils.createAnd();

		BCcFilterBinaryCondition<Long> idHaendlerCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.ID_HAENDLER,
				BCnComparisonOperator.EQUALS,
				aIdHaendler);

		logicalNode.getChildList().add(idHaendlerCondition);

		final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter(logicalNode);

		List<BCiHaendlerBrowseViewItemOTO> items = haendlerDAO.getHaendlerItemList(dataFilterITO);
		BCiHaendlerBrowseViewItemOTO item = items.size() > 0 ? items.get(0) : null;

		BCcHaendlerEO haendlerEO = haendlerDAO.getHaendler(aIdHaendler);
		BCcgdHaendlerDetailBasisdatenOTO ret = new BCcgdHaendlerDetailBasisdatenOTO();

		if (item != null && haendlerEO != null) {
			ret.setIdHaendler(item.getIdHaendler());
			ret.setHaendlerName(item.getHaendlerName());
			ret.setHaendlerArt(item.getHaendlerArt());
			ret.setHaendlerName2(haendlerEO.getName2());
			ret.setHaendlerName3(haendlerEO.getName3());
			ret.setHaendlerOrt(item.getHaendlerOrt());
			ret.setSalesEroffnung(item.getSalesEroffnung());
			ret.setSalesKuendigung(item.getSalesKuendigung());
			ret.setSapNummer(haendlerEO.getSapNummer());

			return ret;
		}

		throw new IllegalStateException("Unknown haendler.");
	}

	@Override
	public BCiHaendlerDetailEmailBenachrichtigungOTO getHaendlerDetailEmailBenachrichtigung(Long aIdHaendler) {
		BCcgdHaendlerDetailEmailBenachrichtigungOTO ret = new BCcgdHaendlerDetailEmailBenachrichtigungOTO();

		List<BCiHaendlerEmailRegistrationItemOTO> aHaendlerEmailRegistrationList = new ArrayList<>();
		List<BCcEmailRegistrationEO> aHaendlerEmailRegistrationEOList = emailRegistrationDAO.getHaendlerEmailRegistration(aIdHaendler);

		for (BCcEmailRegistrationEO entity : aHaendlerEmailRegistrationEOList) {
			BCcgdHaendlerEmailRegistrationItemOTO email = new BCcgdHaendlerEmailRegistrationItemOTO();
			email.setEmail(entity.getEmail());
			email.setIdEmailRegistration(entity.getIdEmailRegistration());
			email.setIdHaendler(entity.getIdHaendler());
			email.setObjectState(BCnListItemState.UNCHANGED);
			aHaendlerEmailRegistrationList.add(email);
		}

		ret.setIdHaendler(aIdHaendler);
		ret.setHaendlerEmailRegistrationList(aHaendlerEmailRegistrationList);
		ret.setEmailBenachrichtigungModificationPermissionLevel(
				haendlerSecurityResolver.resolveHaendlerEmailBenachrichtigungModificationPermissionLevel(
						session.getSessionBenutzer(),
						aIdHaendler));

		return ret;
	}

	@Override
	public void modifyHaendlerEmailBenachrichtigung(BCiHaendlerDetailEmailBenachrichtigungITO aChangedHaendlerITO) {
		List<BCiHaendlerEmailRegistrationItemITO> emailList = aChangedHaendlerITO.getHaendlerEmailRegistrationList();

		if (emailList != null) {
			for (BCiHaendlerEmailRegistrationItemITO item : emailList) {
				switch (item.getObjectState()) {
				case DELETED:
					BCcEmailRegistrationEO emailRegistrationEO = emailRegistrationDAO.getEmailRegistration(item.getIdEmailRegistration());
					emailRegistrationDAO.deleteEmailRegistration(emailRegistrationEO);
					break;
				case INSERTED:
					BCcEmailRegistrationEO newEmailRegistrationEO = new BCcEmailRegistrationEO();
					newEmailRegistrationEO.setIdHaendler(aChangedHaendlerITO.getIdHaendler());
					BCcEmailRegistrationTypEO emailTypeEO = emailRegistrationDAO.getEmailRegistrationTypByCode(BCnEmailRegistrationType.HDL_E_BENACHRICHTIGUNG);
					newEmailRegistrationEO.setEmailRegistrationTyp(emailTypeEO);
					newEmailRegistrationEO.setEmail(item.getEmail());
					emailRegistrationDAO.insertEmailRegistration(newEmailRegistrationEO);
					break;
				case UPDATED:
					BCcEmailRegistrationEO updateEmailRegistrationEO = emailRegistrationDAO.getEmailRegistration(item.getIdEmailRegistration());
					updateEmailRegistrationEO.setEmail(item.getEmail());
					emailRegistrationDAO.updateEmailRegistration(updateEmailRegistrationEO);
					break;
				}
			}
		}
	}

	@Override
	public List<String> getHaendlerEmailRegiostrationEmail(Long aIdHaendler) {
		return this.emailRegistrationDAO.getHaendlerEmailRegistrationEmail(aIdHaendler);
	}

	@Override
	public List<String> getHaendlerEmailRegistrationGruppeEmail(Long aIdHaendler, int aJahr) {
		return this.emailRegistrationDAO.getHaendlerEmailRegistrationGruppeEmail(aIdHaendler, aJahr);
	}

	@Override
	public Boolean getIsHauptPoolingOrNotInPoolButHauptDealerGroupOrSingleDealer(Long aIdHaendler, int aJahr, Boolean aIstPoolingAktive) {
		Boolean result = false;
		/*
		 * (Pooling is activated and it is Haupt-Pooling-Händler)
		 * OR (the dealer isn't in a Pool AND (It is Haupt-Händler of a dealer group OR It is a Single dealer))
		 */
		BCcHaendlerEO aHaendlerEO = haendlerDAO.getHaendler(aIdHaendler);
		BCcHaendlerInHaendlerGruppeEO haendlerInHaendlerGruppe = aHaendlerEO.getHaendlerGruppeForYear(aJahr);

		if (haendlerInHaendlerGruppe != null) {
			Boolean isInActivePool = Boolean.TRUE.equals(aIstPoolingAktive) && haendlerInHaendlerGruppe.getIdHaendlerAlsHauptPooling() != null;
			Boolean isHauptPoolingHaendler = isInActivePool && aIdHaendler.equals(haendlerInHaendlerGruppe.getIdHaendlerAlsHauptPooling());
			Boolean isHauptDealerGroupOrSingleDealer = aIdHaendler.equals(haendlerInHaendlerGruppe.getIdHaendlerAlsHauptStatistik());

			log.info(
					"DEBUGGING 07.07.2021: isInActivePool = " + Boolean.toString(isInActivePool) + ", isHauptPoolingHaendler = " + Boolean.toString(
							isHauptPoolingHaendler)
							+ "isHauptDealerGroupOrSingleDealer = " + Boolean.toString(isHauptDealerGroupOrSingleDealer));

			return (isInActivePool && isHauptPoolingHaendler) || (Boolean.FALSE.equals(isInActivePool) && isHauptDealerGroupOrSingleDealer);
		}
		else {
			log.info("DEBUGGING 07.07.2021: No haendlerInHaendlerGruppe found (year = " + Integer.toString(aJahr) + ")");
		}

		return result;
	}

	@Override
	public Boolean getExistVertragOfTypeBusinessCenter(BCcHaendlerEO aHaendlerEO, Date aCalculationDate) {
		if (aHaendlerEO == null || aHaendlerEO.getHaendlerVertragList().size() == 0) {
			return false;
		}

		// check if   haendler has business_center vetrag for aCalculationDate
		//+ "AND ( hv.datumEnde IS NULL OR hv.datumEnde >= :datum) AND hv.datumBeginn <= :datum "
		List<BCcHaendlerVertragEO> vetragBussinesList = aHaendlerEO.getHaendlerVertragList().stream()
				.filter(v -> v.getVertragArtId().equals(BCsHaendlerConsts.BUSINESS_CENTER_HAENDLER_VERTRAG_ART_ID)
						&& (v.getDatumEnde() == null || v.getDatumEnde().compareTo(aCalculationDate) >= 0)
						&& (v.getDatumBeginn() != null && v.getDatumBeginn().compareTo(aCalculationDate) <= 0)
				).collect(Collectors.toList());

		return vetragBussinesList.size() > 0;
	}

	@Override
	public List<BCiHaendlerWithNameShortInfoOTO> getHaendlerWithNameShortInfoAccLike(String aHaendlerLike, boolean aGebitRegionRestriction, Long aIdHandler) {
		return this.haendlerDao.getHaendlerWithNameShortInfoListAccLike(
				aHaendlerLike, aGebitRegionRestriction,
				aGebitRegionRestriction,
				aIdHandler);
	}


}


