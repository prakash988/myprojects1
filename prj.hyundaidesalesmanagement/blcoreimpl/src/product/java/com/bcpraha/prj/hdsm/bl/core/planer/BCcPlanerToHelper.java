package com.bcpraha.prj.hdsm.bl.core.planer;

import java.text.DateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.scheduler.BCcgdEventOTO;
import com.bcpraha.common.common.scheduler.BCcgdTimeLineOTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;
import com.bcpraha.common.common.scheduler.BCiTimeLineOTO;
import com.bcpraha.common.common.scheduler.BCigdEventOTO;
import com.bcpraha.common.common.scheduler.BCigdTimeLineOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventColor;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnStichtagPeriodeErgebnisQuelle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerStichtagmessgunWithAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerStichtagmessungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerStichtagmessgunWithAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerStichtagmessungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdAktuelleReportStichtagDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportStichtagDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAusnahmegenehmigungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeEO;

/**
 * <p>
 * Title: {@link BCcPlanerToHelper}
 * </p>
 * <p>
 * Description: Planer to helper. Help fill data in TO objects.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/26/2019 7:43 AM
 */
public class BCcPlanerToHelper extends BCcCommonTOHelper implements BCiPlanerToHelper {

	@Override
	public BCiEventOTO fillEvent(String aName, Date aDateFrom, Date aDateTill, String aColor) {
		BCigdEventOTO event = new BCcgdEventOTO();
		event.setColor(aColor);
		event.setStartDate(aDateFrom);
		event.setEndDate(aDateTill);
		event.setTitle(aName);
		return event;
	}

	@Override
	public BCiEventOTO fillEvent(String aName, Date aDateFrom, Date aDateTill, BCnPlanerEventColor aColor) {
		BCigdEventOTO event = new BCcgdEventOTO();
		event.setColor(aColor.getColorText());
		event.setStartDate(aDateFrom);
		event.setEndDate(aDateTill);
		event.setTitle(aName);
		return event;
	}

	@Override
	public BCiPlanerAusnahmegenehmigungEventOTO fillAusnahmegenehmigungEvent(
			Long aId,
			String aName,
			Date aDateFrom,
			Date aDateTill,
			BCnPlanerEventColor aColor) {
		BCigdPlanerAusnahmegenehmigungEventOTO event = new BCcgdPlanerAusnahmegenehmigungEventOTO();
		event.setIdAusnahmegenehmigung(aId);
		event.setColor(aColor.getColorText());
		event.setStartDate(aDateFrom);
		event.setEndDate(aDateTill);
		event.setTitle(aName);
		return event;
	}

	/**
	 * Fill Stichtag gmessung event
	 * @param aStichtag stichtag date
	 * @param aName name
	 * @param aDateFrom date from
	 * @param aDateTill date till
	 * @param aColor color
	 * @return BciEventOTO
	 */
	protected BCiEventOTO fillStichtagmessungEvent(Date aStichtag, String aName, Date aDateFrom, Date aDateTill, String aColor) {
		BCigdPlanerStichtagmessungEventOTO event = new BCcgdPlanerStichtagmessungEventOTO();
		event.setStichtag(aStichtag);
		event.setColor(aColor);
		event.setStartDate(aDateFrom);
		event.setEndDate(aDateTill);
		event.setTitle(aName);
		return event;
	}

	/**
	 * Fill stichtag messung with ausnahmegenehmigung Event
	 *
	 * @param aStichtag date
	 * @param aIdAusnahmegenehmigung id Ausnahmegenehmigung
	 * @param aName name
	 * @param aDateFrom date from
	 * @param aDateTill date till
	 * @param aColor color
	 * @return BCiEventOTO
	 */
	protected BCiEventOTO fillStichtagmessungWithAusnahmegenehmigungEvent(
			Date aStichtag,
			Long aIdAusnahmegenehmigung,
			String aName,
			Date aDateFrom,
			Date aDateTill,
			String aColor) {
		BCigdPlanerStichtagmessgunWithAusnahmegenehmigungEventOTO event = new BCcgdPlanerStichtagmessgunWithAusnahmegenehmigungEventOTO();
		event.setStichtag(aStichtag);
		event.setIdAusnahmegenehmigung(aIdAusnahmegenehmigung);
		event.setColor(aColor);
		event.setStartDate(aDateFrom);
		event.setEndDate(aDateTill);
		event.setTitle(aName);
		return event;
	}

	/**
	 * Increment by seven days
	 *
	 * @param aDate date
	 * @param aSdf date format
	 * @return Date
	 * @throws ParseException throw parse exception in case of wrong string format
	 */
	protected Date incrementBySevenDays(String aDate, DateFormat aSdf) throws ParseException {
		Calendar c = Calendar.getInstance();
		c.setTime(aSdf.parse(aDate));
		c.add(Calendar.DATE, 6);
		return c.getTime();
	}

	@Override
	public List<BCiPlanerStichtagmessungOTO> fillPlanerStichtagMessungList(List<BCcPlanerStichtagPeriodeEO> aPlanerStichtagPeriodList) {
		List<BCiPlanerStichtagmessungOTO> stichtagmessungOTOList = new ArrayList<>();

		aPlanerStichtagPeriodList.forEach(stichtagPeriod -> {
			Date datum = stichtagPeriod.getStichtagDatum();

			BCigdPlanerStichtagmessungOTO stichtagmessungOTO1 = new BCcgdPlanerStichtagmessungOTO();
			stichtagmessungOTO1.setStichtagDatum(datum);
			stichtagmessungOTO1.setZeitraum(getMonatFromDate(datum).getText());
			stichtagmessungOTO1.setIdStichtagmessung(stichtagPeriod.getId());
			stichtagmessungOTOList.add(stichtagmessungOTO1);
		});

		return stichtagmessungOTOList;
	}

	@Override
	public BCiPlanerAusnahmegenehmigungOTO fillAusnahmegenehmigung(BCcPlanerAusnahmegenehmigungEO aAusnahmegenehmigungEO) {

		BCigdPlanerAusnahmegenehmigungOTO ausnahmegenehmigungOTO = new BCcgdPlanerAusnahmegenehmigungOTO();
		ausnahmegenehmigungOTO.setIdAusnahmegenehmigung(aAusnahmegenehmigungEO.getId());
		ausnahmegenehmigungOTO.setIdModellSet(aAusnahmegenehmigungEO.getModellSet() == null ? null : aAusnahmegenehmigungEO.getModellSet().getId());
		ausnahmegenehmigungOTO.setIdAnfrage(aAusnahmegenehmigungEO.getKulanz() == null ? null : aAusnahmegenehmigungEO.getKulanz().getIdKulanz());
		ausnahmegenehmigungOTO.setModellSetVon(BCsCommonUtils.getStartingTimeOfTheDay(aAusnahmegenehmigungEO.getModellSetDatumVon()));
		ausnahmegenehmigungOTO.setModellSetBis(BCsCommonUtils.getMidNight(aAusnahmegenehmigungEO.getModellSetDatumBis()));
		ausnahmegenehmigungOTO.setModellSetAnzahlFzg(aAusnahmegenehmigungEO.getModellSetAnzahlFahrzeuge());
		ausnahmegenehmigungOTO.setBegruendung(aAusnahmegenehmigungEO.getBegruendung());
		ausnahmegenehmigungOTO.setErstelltAm(aAusnahmegenehmigungEO.getChangeTimestamp() == null ? null : new Date(aAusnahmegenehmigungEO.getChangeTimestamp()));
		ausnahmegenehmigungOTO.setErstelltDurch(
				aAusnahmegenehmigungEO.getChangeUser() == null ? null	: aAusnahmegenehmigungEO.getChangeUser().getVorName() + " " + aAusnahmegenehmigungEO.getChangeUser().getNachName());

		BCigdPlanerStichtagmessungOTO planerStichtagmessung = new BCcgdPlanerStichtagmessungOTO();

		BCcPlanerStichtagPeriodeEO aPlanerStichtagPeriodeEO = aAusnahmegenehmigungEO.getPlanerStichtagPeriode();
		if (aPlanerStichtagPeriodeEO != null) {
			planerStichtagmessung.setIdStichtagmessung(aPlanerStichtagPeriodeEO.getId());
			planerStichtagmessung.setStichtagDatum(aPlanerStichtagPeriodeEO.getStichtagDatum());
			planerStichtagmessung.setZeitraum(getMonatFromDate(aPlanerStichtagPeriodeEO.getStichtagDatum()).getText());
		} else {
			planerStichtagmessung.setIdStichtagmessung(null);
			planerStichtagmessung.setStichtagDatum(null);
			planerStichtagmessung.setZeitraum(null);
		}

		ausnahmegenehmigungOTO.setStichtagmessungVon(planerStichtagmessung);
		ausnahmegenehmigungOTO.setStichtagmessungBis(planerStichtagmessung);

		if (aAusnahmegenehmigungEO.getModellSet() != null) {
			ausnahmegenehmigungOTO.setType(BCnAusnahmegenehmigungType.MODELLSET);
		}	else {
			ausnahmegenehmigungOTO.setType(BCnAusnahmegenehmigungType.STICHTAGMESSUNG);
		}

		return ausnahmegenehmigungOTO;
	}

	/**
	 * @return BCnMonat
	 */
	private BCnMonat getMonatFromDate(Date aDatum) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(aDatum);
		int monat = cal.get(Calendar.MONTH) + 1;
		return BCnMonat.findItemByMonatId(monat);
	}

//	@Override
//	public BCiPortletBasicInfoOTO fillPortletBasicInfo(
//			BCigdPortletBasicInfoOTO aPortletBasicInfoOTO,
//			Date aCalculationDate,
//			List<Integer> aSupportedJahre,
//			BCnPermissionLevel aSearchHaendlerPermissionLevel
//	) {
//		aPortletBasicInfoOTO.setSearchHaendlerPermissionLevel(aSearchHaendlerPermissionLevel);
//		aPortletBasicInfoOTO.setSupportedJahre(aSupportedJahre);
//		aPortletBasicInfoOTO.setCalculationDate(aCalculationDate);
//		return aPortletBasicInfoOTO;
//	}

	@Override
	public List<BCiTimeLineOTO> getTimeLines(String aText, Date aDatum) {
		BCigdTimeLineOTO timeLineOTO = new BCcgdTimeLineOTO();
		timeLineOTO.setDate(aDatum);
		timeLineOTO.setText(aText);
		return Arrays.asList(timeLineOTO);
	}

	@Override
	public BCiPlanerResourceOTO getEmptyResources(String aText) {
		BCigdPlanerResourceOTO emptyResource = new BCcgdPlanerResourceOTO();
		emptyResource.setName(aText);
		emptyResource.setEvents(new ArrayList<>());
		return emptyResource;
	}

	@Override
	public BCiReportHaendlerOTO fillReportHaendlerOTO(
			BCcgdReportHaendlerOTO aBCcgdReportHaendlerOTO,
			BCcHaendlerEO aHaendlerEO,
			boolean aIsPartOfHaendlerGruppe,
			String aRegion,
			Integer aJvz,
			Integer aJvzEinstufung,
			List<BCiHaendlerReportStateOTO> aLagerwagenPerStichtag,
			int aAnzahlMonatErfuellt,
			int aAnzahlMonatNichtErfuellt,
			List<BCiHaendlerReportStateOTO> aLwAktuelle,
			int aAnzahlFehlenderFahrzeugeGesampt,
			int aZusaetzlichZuErsetzenForAllmodellSet,
			int aAktuellGewerteteLw,
			int aAktuelleGrau,
			int aAktuelleRot,
			Integer aMindstbestand,
			Boolean aLwRichtlinieErfuellt,
			int aAusnahmegenehmigungenInsgesamt) {

		aBCcgdReportHaendlerOTO.setHaendlerName(aHaendlerEO.getName1());
		aBCcgdReportHaendlerOTO.setHaendlerNummer(aHaendlerEO.getNummer());
		aBCcgdReportHaendlerOTO.setDistrikt(aHaendlerEO.getDistrikt().getCodeName());
		aBCcgdReportHaendlerOTO.setHaendlerGruppe(aIsPartOfHaendlerGruppe);
		aBCcgdReportHaendlerOTO.setOrt(aHaendlerEO.getOrt());
		aBCcgdReportHaendlerOTO.setRegion(aRegion);
		aBCcgdReportHaendlerOTO.setJvz(aJvz);
		aBCcgdReportHaendlerOTO.setJvzEinstufung(aJvzEinstufung);
		aBCcgdReportHaendlerOTO.setLagerwagenPerStichtagList(aLagerwagenPerStichtag);
		aBCcgdReportHaendlerOTO.setAnzahlMonatErfuellt(aAnzahlMonatErfuellt);
		aBCcgdReportHaendlerOTO.setAnzahlMonatNichtErfuellt(aAnzahlMonatNichtErfuellt);
		aBCcgdReportHaendlerOTO.setLagerwagenAktuelle(aLwAktuelle);
		aBCcgdReportHaendlerOTO.setAktuellGewerteteLw(aAktuellGewerteteLw);
		aBCcgdReportHaendlerOTO.setAktuellGrau(aAktuelleGrau);
		aBCcgdReportHaendlerOTO.setAktuellRot(aAktuelleRot);
		aBCcgdReportHaendlerOTO.setMindestbestand(aMindstbestand);
		aBCcgdReportHaendlerOTO.setLwRichtlinieErfuellt(aLwRichtlinieErfuellt);
		aBCcgdReportHaendlerOTO.setAusnahmegenehmigungenInsgesamt(aAusnahmegenehmigungenInsgesamt);
		aBCcgdReportHaendlerOTO.setAnzahlFehlenderFahrzeugeInGesamt(aAnzahlFehlenderFahrzeugeGesampt);
		aBCcgdReportHaendlerOTO.setZusaetzlichZuErsetzenInGesamt(0); // filled be template formula
		aBCcgdReportHaendlerOTO.setExistVertragOfTypeBusinessCenter(false);
		return  aBCcgdReportHaendlerOTO;
	}

	@Override
	public BCiHaendlerReportStateOTO fillHaendlerReportState(
			BCcgdHaendlerReportStateOTO aBCcgdHaendlerReportState,
			BCnStichtagPeriodeErgebnisQuelle aErgebnisQuelle,
			Boolean aStichtagPeriodeErgebnisDataEmpty,
			int aAnzahlFehlenderFahrzeuge,
			int aAnzahlZusaetzlichZuErsetzen,
			boolean aAusnahmegenehmigungUsed) {
		aBCcgdHaendlerReportState.setErgebnisQuelle(aErgebnisQuelle);
		aBCcgdHaendlerReportState.setAnzahlFehlenderFahrzeuge(aAnzahlFehlenderFahrzeuge);
		aBCcgdHaendlerReportState.setZusaetzlichZuErsetzen(aAnzahlZusaetzlichZuErsetzen);
		aBCcgdHaendlerReportState.setAusnahmegenehmigungUsed(aAusnahmegenehmigungUsed);
		aBCcgdHaendlerReportState.setStichtagPeriodeErgebnisDataEmpty(aStichtagPeriodeErgebnisDataEmpty);
		return aBCcgdHaendlerReportState;
	}

	@Override
	public BCiLwPlanerReportOTO fillLwPlanerReportOTO(
			BCcgdLwPlanerReportOTO aLwPlanerReportOTO,
			Integer aJahr,
			Date aCalculationDate,
			List<BCiReportHaendlerOTO> aReportHaendlerOTOList,
			Date aErstellt,
			Date aDatenstand) {
		aLwPlanerReportOTO.setJahr(aJahr);
		aLwPlanerReportOTO.setCalculationDate(aCalculationDate);
		aLwPlanerReportOTO.setDatenstand(aDatenstand);
		aLwPlanerReportOTO.setReportErstellt(aErstellt);
		aLwPlanerReportOTO.setReportHaendlerList(aReportHaendlerOTOList);
		return aLwPlanerReportOTO;
	}

	@Override
	public BCiAktuelleReportStichtagDataOTO fillAktuelleReportStichtagDataOTO(
			List<BCiHaendlerReportStateOTO> aLagerwagenPerStichtag,
			int aAnzahlMonatErfuellt,
			int aAnzahlMonatNichtErfuellt,
			int aMindestbestand) {
		BCcgdAktuelleReportStichtagDataOTO aktuelleReportStichtagDataOTO = new BCcgdAktuelleReportStichtagDataOTO();
		aktuelleReportStichtagDataOTO.setLagerwagenPerStichtag(aLagerwagenPerStichtag);
		aktuelleReportStichtagDataOTO.setAnzahlMonatErfuellt(aAnzahlMonatErfuellt);
		aktuelleReportStichtagDataOTO.setAnzahlMonatNichtErfuellt(aAnzahlMonatNichtErfuellt);
		aktuelleReportStichtagDataOTO.setMindestbestand(aMindestbestand);
		return aktuelleReportStichtagDataOTO;
	}
}
