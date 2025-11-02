package com.bcpraha.prj.hdsm.bl.core.anfrage;

import static com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils.createDummyResourceKey;
import static com.bcpraha.common.util.common.BCsExceptionFactory.illegalStateException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import java.io.ByteArrayInputStream;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.common.BCsObjectUtils;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvRegexReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;

import com.bcpraha.common.util.grid.enums.BCnListItemState;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageBezugType;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.common.BCnTrueFalseUndefined;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.bl.core.system.reportschablone.BCiReportSchabloneCore;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonEmpfaengerItemITO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.*;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.bl.common.common.BCnCommentRecipientType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.common.BCsRechtHelper;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonCommentItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonEmpfaengerItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonCommentItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonEmpfaengerItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCigdCommonCommentItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCigdCommonEmpfaengerItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCigdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageDAO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.eo.meinefzg.BCcVBdMeineFahrzeugeEO;
import com.bcpraha.prj.hdsm.dal.eo.system.reportschablone.BCcReportSchabloneEO;

/**
 * <p>
 * Title: {@link BCcAnfrageCore}
 * </p>
 * <p>
 * Description: AnfrageCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 16:57
 */
@Service
public class BCcAnfrageCore implements BCiAnfrageCore {

	@Autowired
	private BCiAnfrageDAO anfrageDAO;

	@Autowired
	private BCiAnfrageTOHelper anfrageTOHelper;

	@Autowired
	private BCiKulanzquoteTOHelper kulanzquoteTOHelper;

	@Autowired
	private BCiBenutzerDAO benutzerDAO;

	@Autowired
	BCiAnfrageAnlassSecurityResolver anfrageAnlassSecurityResolver;

	@Autowired
	private BCiReportSchabloneCore reportSchabloneCore;


	@Override
	public BCigdKulanzquoteBrowseViewOTO getKulanzquoteBrowseData(
			BCiDataFilterITO<?> aDataFilter,
			BCiSessionBenutzer aSessionBenutzer,
			Integer aJahr) {
		List<BCiKulanzquoteBrowseViewItemOTO> items = anfrageDAO.getKulanzquoteItemList(aDataFilter, aJahr);
		Long itemCount = anfrageDAO.getKulanzquoteItemCount(aDataFilter);
		return kulanzquoteTOHelper.fillBrowseOTO(new BCcgdKulanzquoteBrowseViewOTO(), items, itemCount);
	}

	@Override
	public BCigdAnfrageBrowseViewOTO getBrowseData(
			BCiDataFilterITO<?> aDataFilter,
			BCiSessionBenutzer aSessionBenutzer) {
		Long idBenutzer = benutzerDAO.getBenutzerRolle(aSessionBenutzer.getCurrentBenutzerRole()).getIdRolle();
		List<BCiAnfrageBrowseViewItemOTO> browseItemList = anfrageDAO.getBrowseItemList(aDataFilter, idBenutzer);
		//	BCnPermissionLevel modifyPermissionLevel = anfrageAnlassSecurityResolver.resolveAnfrageAnlassModifyPermissionLevel(aSessionBenutzer);

		Long totalCount = anfrageDAO.getBrowseTotalCountOfItems(aDataFilter, idBenutzer);

		return anfrageTOHelper.fillBrowseOTO(new BCcgdAnfrageBrowseViewOTO(), browseItemList, totalCount);
	}

	@Override
	public List<BCiCommonString4ComboOTO> getAnfrageTypList4Combo() {
		return this.anfrageDAO.getKulanzTypList4Combo();
	}

	@Override
	public Long getBrowseItemListCount(BCiDataFilterITO<?> aDataFilter, BCiSessionBenutzer aSessionBenutzer) {
		Long idBenutzer = benutzerDAO.getBenutzerRolle(aSessionBenutzer.getCurrentBenutzerRole()).getIdRolle();
		Long totalCount = anfrageDAO.getBrowseTotalCountOfItems(aDataFilter, idBenutzer);
		return totalCount;
	}

	@Override
	public BCcKulanzEO getAnfrageFullEntity(Long aIdAnfrage) {
		return anfrageDAO.getAnfrageFullEntity(aIdAnfrage);
	}

	@Override
	public List<BCiAnfrageCommentItemOTO> getBemerkungList(Long aIdAnfrage, BCiSessionBenutzer aSessionBenutzer) {
		List<BCcKulanzBemerkungEO> kulanzComments = this.anfrageDAO.getKulanzBemerkungList(
				aIdAnfrage,
				aSessionBenutzer.getCurrentBenutzerRole().equals(
						BCnBenutzerRolle.DEALER));
 		var commentList = getBemerkungList(kulanzComments, aIdAnfrage, aSessionBenutzer);
		List<BCiAnfrageCommentItemOTO> result = new ArrayList<>(kulanzComments.size());
		for (BCiCommonCommentItemOTO cc : commentList) {
			BCigdAnfrageCommentItemOTO resultItem = new BCcgdAnfrageCommentItemOTO();
			BeanUtils.copyProperties(cc, resultItem);

			var kbE = kulanzComments.stream().filter(x -> x.getIdKulanzBemerkung().equals(cc.getIdBemerkung())).findFirst();
			kbE.ifPresent(item -> resultItem.setIstGesperrt(item.getIstGesperrt()));
			result.add(resultItem);
		}

		return result;
	}

	@Override
	public Long getLatestIdKulanzBemerkung(Long aIdAnfrage) {
		return this.anfrageDAO.getLatestIdKulanzBemerkung(aIdAnfrage);
	}

	@Override
	public List<BCiAnfrageHistorieItemOTO> getAnfrageHistoryList(BCiAnfrageBasicInfoRequestITO aRequest) {
		return this.anfrageDAO.getAnfrageHistoryList(aRequest);
	}

	private BCiCommonEmpfaengerItemOTO createCommonEmpfaengerItemOto(final Long aId, final String aText, final Boolean aIsRead) {
		BCigdCommonEmpfaengerItemOTO item = new BCcgdCommonEmpfaengerItemOTO();
		item.setId(aId);
		item.setText(aText);
		item.setIsRead(aIsRead);

		return item;
	}

	private List<BCiCommonCommentItemOTO> getBemerkungList(
			List<BCcKulanzBemerkungEO> aAnfrageComments,
			Long aIdKulanz,
			BCiSessionBenutzer aSessionBenutzer) {

		List<BCiCommonCommentItemOTO> result = new ArrayList<>(aAnfrageComments.size());

		if (CollectionUtils.isEmpty(aAnfrageComments)) {
			return result;
		}

		Long maxIdBemerkung = 0L;

		if (aIdKulanz != null)
			maxIdBemerkung = this.getLatestIdKulanzBemerkung(aIdKulanz);

		//boolean isEmpfaengerListeEnabled = BCnPermissionLevel.ENABLED.equals(this.rechtCore.resolvePermissionLevel(BCsStringUtils.join(BCcgRechtMetadata.COMMON.MODULE_NAME, BCcgRechtMetadata.COMMON.DEFINE_COMMENT_RECIPIENT)).getPermissionLevel());

		for (BCcKulanzBemerkungEO kulanzBemerkungEntity : aAnfrageComments) {
			List<BCcKulanzBemerkungFuerEO> kulanzBemerkungFuerList = kulanzBemerkungEntity.getKulanzBemerkungFuer();
			List<BCiCommonEmpfaengerItemOTO> empfaengerList = new ArrayList<>(kulanzBemerkungFuerList.size());
			Boolean isReadByCurrentUserGroup = null;
			Boolean isReadByAllUserGroups = null;
			BCnCommentRecipientType recipientType;
			//if (isEmpfaengerListeEnabled) {
			if (!CollectionUtils.isEmpty(kulanzBemerkungFuerList)) {

				for (BCcKulanzBemerkungFuerEO kulanzBemerkungFuerEntity : kulanzBemerkungFuerList) {
					if (aSessionBenutzer.getCurrentBenutzerRole().compareTo(kulanzBemerkungFuerEntity.getBenutzerGrp().getBenutzerRolle()) == 0) {
						isReadByCurrentUserGroup = kulanzBemerkungFuerEntity.getIstGelesen();
					}
					if (isReadByAllUserGroups == null) {
						isReadByAllUserGroups = kulanzBemerkungFuerEntity.getIstGelesen();
					}
					else {
						isReadByAllUserGroups &= kulanzBemerkungFuerEntity.getIstGelesen();
					}

					empfaengerList.add(this.createCommonEmpfaengerItemOto(
							kulanzBemerkungFuerEntity.getBenutzerGrp().getIdRolle(),
							kulanzBemerkungFuerEntity.getBenutzerGrp().getBezeichnung(),
							kulanzBemerkungFuerEntity.getIstGelesen()));
				}

				recipientType = BCnCommentRecipientType.BEMERKUNG_FUER_EMPFAENGER;
			}
			else {
				recipientType = BCnCommentRecipientType.BEMERKUNG_NUR_FUER_MICH;
			}
			//}

			boolean isCreateUser = kulanzBemerkungEntity.getCreateUser() != null
					&& aSessionBenutzer.getIdBenutzer().equals(kulanzBemerkungEntity.getCreateUser().getIdBenutzer());

			BCnPermissionLevel modificationPermission = this.resolveDeleteUpdateCommentPermission(
					kulanzBemerkungEntity.getIdKulanzBemerkung(),
					maxIdBemerkung,
					kulanzBemerkungEntity.getCreateUserId(),
					kulanzBemerkungEntity.getDatum(),
					aSessionBenutzer.getIdBenutzer());

			result.add(this.createCommonCommentItemOto(
					kulanzBemerkungEntity.getBemerkung(),
					kulanzBemerkungEntity.getBenutzerGrp().getBezeichnung(),
					kulanzBemerkungEntity.getChangeTimestamp(),
					getBenutzerFullName(kulanzBemerkungEntity.getCreateUser()),
					kulanzBemerkungEntity.getDatum(),
					empfaengerList,
					kulanzBemerkungEntity.getIdKulanzBemerkung(),
					kulanzBemerkungEntity.getDokument() != null ? this.createLongAndStringOTO(
							kulanzBemerkungEntity.getDokument().getIdDokument(),
							kulanzBemerkungEntity.getDokument().getDokName()) : null,
					isReadByCurrentUserGroup,
					isReadByAllUserGroups,
					modificationPermission,
					kulanzBemerkungEntity.getWerKannSehen(),
					aSessionBenutzer.getCurrentIdHaendler() == null && isCreateUser ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
					recipientType,
					BCnPermissionLevel.ENABLED,
					null));

		}
		return result;
	}

	private String getBenutzerFullName(BCcBenutzerEO aBenutzer) {
		return StringUtils.trimAllWhitespace(aBenutzer.getNachName() + " " + aBenutzer.getVorName());
	}

	private BCiCommonLongAndStringOTO createLongAndStringOTO(Long aId, String aText) {
		BCigdCommonLongAndStringOTO itemTO = new BCcgdCommonLongAndStringOTO();
		itemTO.setId(aId);
		itemTO.setText(aText);
		return itemTO;
	}

	private BCnPermissionLevel resolveDeleteUpdateCommentPermission(
			final Long aIdBemerkung,
			final Long aMaxIdBemerkung,
			final Long aIdCreateUser,
			final Date aDatum,
			final Long aCurrentUserId) {

		if (aIdCreateUser.compareTo(aCurrentUserId) != 0) {
			return BCnPermissionLevel.DISABLED;
		}

		Date now = new Date();
		long difference = (now.getTime() - aDatum.getTime()) / DateUtils.MILLIS_PER_HOUR;

		// we can delete just the comment that was created within the last 24 hours
		if (difference > BCsDateUtils.HOURS_PER_DAY) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aMaxIdBemerkung.compareTo(aIdBemerkung) > 0) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	private BCiCommonCommentItemOTO createCommonCommentItemOto(
			final String aBemerkung,
			final String aBenutzerGrpName,
			final Long aChangeTimestamp,
			final String aCreateUserFullName,
			final Date aDatum,
			final List<BCiCommonEmpfaengerItemOTO> aEmpfaengerList,
			final Long aIdBemerkung,
			final BCiCommonLongAndStringOTO aDokument,
			final Boolean aIstGelesen,
			final Boolean aIstGelesenAlle,
			final BCnPermissionLevel aModificationRight,
			final BCnAdminInternAllClassification aWerKannSehen,
			final BCnPermissionLevel aEmpfaengerModificationRight,
			final BCnCommentRecipientType aRecipientType,
			final BCnPermissionLevel aDownloadDocumentRight,
			final Long aIdParent) {

		BCigdCommonCommentItemOTO item = new BCcgdCommonCommentItemOTO();

		item.setBemerkung(aBemerkung);
		item.setBenutzerGrpName(aBenutzerGrpName);
		item.setChangeTimestamp(aChangeTimestamp);
		item.setCreateUserFullName(aCreateUserFullName);
		item.setDatum(aDatum);
		item.setEmpfaengerList(aEmpfaengerList);
		item.setIdBemerkung(aIdBemerkung);
		item.setDocument(aDokument);
		item.setIstGelesen(aIstGelesen);
		item.setIstGelesenAlle(aIstGelesenAlle);
		item.setModificationRight(BCsRechtHelper.createRechtItem(aModificationRight));
		item.setEmpfaengerModificationRight(BCsRechtHelper.createRechtItem(aEmpfaengerModificationRight));
		item.setWerKannSehen(aWerKannSehen);
		item.setRecipientType(aRecipientType);
		item.setDownloadDocumentRight(BCsRechtHelper.createRechtItem(aDownloadDocumentRight));
		item.setIdParent(aIdParent);

		return item;
	}

	@Override
	public List<Integer> getKulanzQuoteJahrCombo() {
		var result = this.anfrageDAO.getKulanzQuoteJahrCombo();

		Calendar cal = Calendar.getInstance();
		cal.setTime(BCsDateTimeUtils.createCurrentDate());
		int currentYear = cal.get(Calendar.YEAR);

		var existCurrentYearInList = result.stream().anyMatch(y -> y.equals(currentYear));

		if (!existCurrentYearInList) {
			result.add(currentYear);
		}

		return result;

	}

	@Override
	public BCnPermissionLevel getBemerkungEmpfaengerModificationRight(boolean aIstHaendler) {
		return getBemerkungEmpfaengerModificationRight(true, aIstHaendler);
	}

	private BCnPermissionLevel getBemerkungEmpfaengerModificationRight(boolean aIsCreateUser, boolean aIstHaendler) {
		return !aIstHaendler && aIsCreateUser ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCcKulanzEinzelfreigabeEO getFreigabeEntity(final Long aIdKulanzEinzelfreigabe) {
		return this.anfrageDAO.getFreigabeEntity(aIdKulanzEinzelfreigabe);
	}

	@Override
	public void updateKulanzEinzelfreigabe(BCcKulanzEinzelfreigabeEO aFreigabeEntity) {
		anfrageDAO.updateKulanzEinzelfreigabe(aFreigabeEntity);
	}

	@Override
	public List<BCiAnfrageFreigabeItemOTO> getFreigabeList(BCcKulanzEO aKulanzEntity, Boolean aIsDefaultRequired, BCcKulanzAnlassEO aKulanzAnlassEntity, BCiSessionBenutzer aSessionBenutzer) {
		List<BCcKulanzEinzelfreigabeEO> freigabeList;

		// default Freigabe for the new Kulanz
		List<BCcRolleEO> defaultEinzelfreigabeList = aKulanzAnlassEntity.getKulanzAnlassEinzelfreigabeList();
		if ((aKulanzEntity.getIdKulanz() == null) || aIsDefaultRequired) {
			freigabeList = new ArrayList<>();
			if (!CollectionUtils.isEmpty(defaultEinzelfreigabeList)) {
				for (BCcRolleEO defaultBenutzerGrp : defaultEinzelfreigabeList) {
					BCcKulanzEinzelfreigabeEO einzelfreigabeEntity = new BCcKulanzEinzelfreigabeEO();
					einzelfreigabeEntity.setBenutzerGrp(defaultBenutzerGrp);
					einzelfreigabeEntity.setEinzelfreigabe(BCnTrueFalseUndefined.UNDEFINED);

					freigabeList.add(einzelfreigabeEntity);
				}

			}
		} else {
			freigabeList = this.anfrageDAO.getFreigabeList(aKulanzEntity.getIdKulanz());
		}

		List<BCiAnfrageFreigabeItemOTO> result = new ArrayList<>(freigabeList.size());

		for (BCcKulanzEinzelfreigabeEO freigabeEntity : freigabeList) {
			BCigdAnfrageFreigabeItemOTO freigabeItem = new BCcgdAnfrageFreigabeItemOTO();

			// *********************************************
			// deletion / edit of BenutzerGrp is enabled only for Kulanz in status "In Bearbeitung" and only if the item does
			// not belong to the default set of Einzelfreigaben required by Kulanz-Anlass
			if (BCnAnfrageStatus.IN_BEARBEITUNG.equals(aKulanzEntity.getStatus())
					&& (CollectionUtils.isEmpty(defaultEinzelfreigabeList)
					|| defaultEinzelfreigabeList.stream().noneMatch(defaultEinzelfreigabe ->
					defaultEinzelfreigabe.getIdRolle().compareTo(freigabeEntity.getBenutzerGrp().getIdRolle()) == 0))) {

				freigabeItem.setDeleteEditEinzelfreigabeRight(BCnPermissionLevel.ENABLED);
			} else {
				freigabeItem.setDeleteEditEinzelfreigabeRight(BCnPermissionLevel.DISABLED);
			}

			// *********************************************
			freigabeItem.setModifyDecisionRight(BCnPermissionLevel.DISABLED);

			// Set when the current user is allowed to modify value Einzelfreigabe
			if (BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(aKulanzEntity.getStatus())
					&& ((aSessionBenutzer.getCurrentBenutzerRole().equals(freigabeEntity.getBenutzerGrp().getBenutzerRolle()))
					//|| this.isAdminUser(aSessionBenutzer)
			)) {

				freigabeItem.setModifyDecisionRight(BCnPermissionLevel.ENABLED);
			}

			// *********************************************
			freigabeItem.setIdBenutzerAlsErfasstVon(
					freigabeEntity.getBenutzerAlsErfasstVon() != null ? freigabeEntity.getBenutzerAlsErfasstVon().getIdBenutzer()
							: null);
			freigabeItem.setBenutzerAlsErfasstVon(
					freigabeEntity.getBenutzerAlsErfasstVon() != null ? freigabeEntity.getBenutzerAlsErfasstVon().getVorName()
							: null);
			freigabeItem.setBenutzerGrp(createLongAndStringOTO(
					freigabeEntity.getBenutzerGrp().getIdRolle(),
					freigabeEntity.getBenutzerGrp().getItemName()));
			freigabeItem.setDatumErfasstAm(freigabeEntity.getDatumErfasstAm());
			freigabeItem.setEinzelfreigabe(freigabeEntity.getEinzelfreigabe());
			freigabeItem.setIdAnfrageEinzelfreigabe(freigabeEntity.getIdKulanzEinzelfreigabe());
			freigabeItem.setChangeTimestamp(freigabeEntity.getChangeTimestamp());


			result.add(freigabeItem);
		}

		return result;
	}

	@Override
	public boolean isFreigabeAvailableFor(
			long aIdKulanz, List<BCnTrueFalseUndefined> aEinzelFrgabeList, boolean aIsAll) {
		if (aIsAll && aEinzelFrgabeList.size() > 1)
			throw BCsExceptionFactory.illegalArgumentException("All operation cannot be performed with multiple item in aEinzelFrgabeList", null);

		return anfrageDAO.isFreigabeAvailableFor(aIdKulanz, aEinzelFrgabeList, aIsAll);
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getExistingAnfrageForCombo(String aAnfrageLike) {
		return anfrageDAO.getExistingAnfrageForCombo(aAnfrageLike);
	}

	@Override
	public List<BCiAnfrageAnlassComboOTO> getAnlassList4Combo(Long aIdBenutzerGrp, BCnAnfrageTypProgramCode aAnfrageTyp) {
		return anfrageDAO.getAnlassListCombo(aIdBenutzerGrp, aAnfrageTyp);
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getBenutzerGrpList4Combo(BCnBenutzerRolle... aUserRoles) {
		List<BCnBenutzerRolle> userRoleCodes = new ArrayList<>(aUserRoles.length);

		Collections.addAll(userRoleCodes, aUserRoles);

		List<BCiCommonLongAndStringOTO> result = this.benutzerDAO.getBenutzerGrpList4Combo(userRoleCodes);

		return result;
	}

	@Override
	public String getAnfrageNumber(){
		Integer year = Calendar.getInstance().get(Calendar.YEAR);
		Long kulanzNumber;
		synchronized (this) {
			kulanzNumber = this.anfrageDAO.getAnfrageNumberPostfix(year);
		}

		String result = year + "-" + org.apache.commons.lang3.StringUtils.leftPad(kulanzNumber.toString(), 6, '0');
		return result;
	}

	@Override
	public Long insertKulanz(final BCcKulanzEO aKulanzEntity) {
		return this.anfrageDAO.insertKulanz(aKulanzEntity);
	}

	@Override
	public BCcKulanzEO getAnfrageEntity(final Long aIdKulanz) {
		return this.anfrageDAO.getAnfrageEntity(aIdKulanz);
	}

	@Override
	public Long insertComment(final BCcKulanzBemerkungEO aKulanzBemerkungEntity) {
		Long id = this.anfrageDAO.insertKulanzComment(aKulanzBemerkungEntity);
		this.updateKulanzNeueBemerkung(aKulanzBemerkungEntity);
		return id;
	}

	/**
	 * Update info in {@link BCcKulanzNeueBemerkungEO} table about the not-read comments.
	 *
	 * @param aKulanzBemerkungEntity entity of the Kulanz comment that is being changed (CRUD operations)
	 */
	private void updateKulanzNeueBemerkung(final BCcKulanzBemerkungEO aKulanzBemerkungEntity) {
		BCcKulanzEO kulanz = aKulanzBemerkungEntity.getKulanz();

		if (aKulanzBemerkungEntity.getKulanzBemerkungFuer() != null) {
			for (BCcKulanzBemerkungFuerEO bemerkungFuer : aKulanzBemerkungEntity.getKulanzBemerkungFuer()) {

				if (this.anfrageDAO.getIsBemerkungZuLesen(kulanz.getIdKulanz(), bemerkungFuer.getBenutzerGrp().getIdRolle())) {
					BCcKulanzNeueBemerkungEO item = this.anfrageDAO.getKulanzNeueBemerkung(kulanz, bemerkungFuer.getBenutzerGrp());

					if (item == null) {
						item = new BCcKulanzNeueBemerkungEO();
						item.setBenutzerGrp(bemerkungFuer.getBenutzerGrp());
						item.setKulanz(kulanz);

						this.anfrageDAO.insertKulanzNeueBemerkung(item);
					}
				}
			}
		}

		this.anfrageDAO.deleteKulanzNeueBemerkung(kulanz);
	}


	@Override
	public boolean isAdminUser( BCiSessionBenutzer aSessionBenutzer) {

		return aSessionBenutzer.getCurrentBenutzerRole().equals(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN) ||
				aSessionBenutzer.getCurrentBenutzerRole().equals(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_PRAEMIEN);

	}

	@Override
	public List<BCcKulanzTypEO> getAnfrageTypEntityList() {
		return this.anfrageDAO.getAnfrageTypEntityList();
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getListOfWorkflowBenutzerGrpIdAndName() {
		return this.benutzerDAO.getListOfWorkflowBenutzerGrpIdAndName();
	}

	@Override
	public BCcKulanzBemerkungEO getKulanzBemerkung(Long aIdKulanzBemerkung) {
		return this.anfrageDAO.getKulanzBemerkung(aIdKulanzBemerkung);
	}

	@Override
	public void deleteKulanzBemerkung(BCcKulanzBemerkungEO aKulanzBemerkungEntity) {
		this.anfrageDAO.deleteKulanzBemerkung(aKulanzBemerkungEntity);
		this.updateKulanzNeueBemerkung(aKulanzBemerkungEntity);
	}

	@Override
	public BCcRolleEO getBenutzerGrp(Long aIdBenutzerGrp) {
		return this.benutzerDAO.getBenutzerGrp(aIdBenutzerGrp);
	}

	@Override
	public void checkDeleteUpdateCommentAllowed(
			final Long aIdBemerkung,
			final Long aIdParent,
			final Long aIdCreateUser,
			final Date aDatum,
			final BCiMaxCommentIdLoaderCommand aCommand,
			final BCiSessionBenutzer aSessionBenutzer) {

		if (aIdCreateUser.compareTo(aSessionBenutzer.getIdBenutzer()) != 0) {
			throw localizableException(
					BCsLocalizator.getText(createDummyResourceKey("$$Attempt to delete/update comment that was not created by the current user|The comment can be deleted/created just by the create user.##")),
					null,
					BCnMessageType.WARNING);

		}

		Date now = new Date();
		long difference = (now.getTime() - aDatum.getTime()) / DateUtils.MILLIS_PER_HOUR;

		// we can delete just the comment that was created within the last 24 hours
		if (difference > BCsDateUtils.HOURS_PER_DAY) {
			throw localizableException(
					BCsLocalizator.getText(createDummyResourceKey("$$Attempt to delete/update comment later than 24 hours|The comment cannot be deleted/updated after 24 hours.|The comment can be deleted/updated within 24 hours after the creation.##")),
					null,
					BCnMessageType.WARNING);
		}

		Long maxIdBemerkung = aCommand.getMaxIdBemerkung(aIdParent);

		if (maxIdBemerkung.compareTo(aIdBemerkung) > 0) {
			throw localizableException(
					BCsLocalizator.getText(createDummyResourceKey("$$common.exc.notNewestCommentDeleteUpdate.text||Attempt to delete/update the not newest comment - there is also some newest comment created|The comment cannot be deleted/updated if there is some newer one created.##")),
					null,
					BCnMessageType.WARNING);
		}
	}

	@Override
	public void updateKulanzBemerkung(BCcKulanzBemerkungEO aKulanzBemerkung) {
		this.updateKulanzNeueBemerkung(aKulanzBemerkung);
	}

	@Override
	public BCcRolleEO getBenutzerGrp(BCnBenutzerRolle aRole) {
		return benutzerDAO.getBenutzerGrp(aRole);
	}

	@Override
	public BCcRolleEO getBenutzerRolle(BCnBenutzerRolle aBenutzerRolle) {
		return benutzerDAO.getBenutzerRolle(aBenutzerRolle);
	}

	@Override
	public List<BCcKulanzBemerkungEO> getBemerkungEntityList(final Long aIdKulanz,boolean aIstHaendler) {
		return this.anfrageDAO.getKulanzBemerkungList(aIdKulanz, aIstHaendler);
	}

	@Override
	public void updateKulanz(final BCcKulanzEO aKulanzEntity) {
		this.anfrageDAO.updateKulanz(aKulanzEntity);
	}

	@Override
	public BCcKulanzEinzelfreigabeEO findFreigabeEntity(final BCcKulanzEO aKulanzEntity, final BCiAnfrageFreigabeItemITO aFreigabeItemITO) {
		BCcKulanzEinzelfreigabeEO einzelfreigabe = aKulanzEntity.getKulanzEinzelfreigabeList().stream().filter(einzelfreigabeEntity -> Objects.equals(
				einzelfreigabeEntity.getIdKulanzEinzelfreigabe(),
				aFreigabeItemITO.getIdAnfrageEinzelfreigabe())).findFirst().orElse(null);

		if (einzelfreigabe == null) {
			throw illegalStateException("Anfrage Einzelfreigabe was not found in list.", null);
		}
		return einzelfreigabe;
	}

	@Override
	public void updateEinzelfreigabeValue(
			final BCnAnfrageStatus aAnfrageStatus,
			final BCcKulanzEinzelfreigabeEO aFreigabeEntity,
			final BCnTrueFalseUndefined aEinzelfreigabe,
			final Long aIdBenutzer,
			final Long aChangeTimestamp) {

		if (BCnAnfrageStatus.FERTIG_ZUR_FREIGABE.equals(aAnfrageStatus)) {
			aFreigabeEntity.setEinzelfreigabe(aEinzelfreigabe);
			aFreigabeEntity.setBenutzerAlsErfasstVon(benutzerDAO.getBenutzer(aIdBenutzer));
			aFreigabeEntity.setDatumErfasstAm(Calendar.getInstance().getTime());
			aFreigabeEntity.setChangeTimestamp(aChangeTimestamp);
		} else {

			throw localizableException(
					BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$You can change the Freigabe value only in the status In Fertig zur Freigabe.##")),
					null,
					BCnMessageType.WARNING);
		}
	}


	@Override
	public String getOffeneFreigabeText(final BCcKulanzEO aKulanzEntity) {
		List<String> freigabeList = new ArrayList<>();

		for (int i = 0; i < aKulanzEntity.getKulanzEinzelfreigabeList().size(); i++) {
			BCcKulanzEinzelfreigabeEO freigabe = aKulanzEntity.getKulanzEinzelfreigabeList().get(i);

			if (BCnTrueFalseUndefined.UNDEFINED.equals(freigabe.getEinzelfreigabe())) {
				freigabeList.add(freigabe.getBenutzerGrp().getBezeichnung());
			}
		}

		String result = org.apache.commons.lang3.StringUtils.join(freigabeList, ";");

		if (org.springframework.util.StringUtils.hasText(result)) {
			result = ";" + result + ";;";
		} else {
			result = null;
		}

		return result;
	}

	/**
	 * @param aIsKulanzUnique  IsKulanzUnique
	 * @param aKulanzDuplicityList KulanzDuplicityList
	 * @return AnfrageUniquenessInfoOTO
	 */
	public static BCiAnfrageUniquenessInfoOTO initializeKulanzUniquenessInfoOto(
			final Boolean aIsKulanzUnique,
			final List<String> aKulanzDuplicityList) {

		BCigdAnfrageUniquenessInfoOTO item = new BCcgdAnfrageUniquenessInfoOTO();

		item.setIsAnfrageUnique(aIsKulanzUnique);
		item.setAnfrageDuplicityList(aKulanzDuplicityList);

		return item;
	}

	@Override
	public BCiAnfrageUniquenessInfoOTO checkKulanzDuplicity(final BCiAnfrageSaveInfoITO aData, final BCcKulanzEO aKulanzEO) {
		if (!BCnAnfrageStatus.IN_BEARBEITUNG.equals(aKulanzEO.getStatus())) {
			return initializeKulanzUniquenessInfoOto(true, Collections.emptyList());
		}

		List<String> duplicityList = new ArrayList<>();
		List<BCiAnfrageBezugItemTO> bezugList;
		List<BCcKulanzEO> duplicatedKulanzen;

		if (CollectionUtils.isEmpty(aData.getBezugList())) {
			bezugList = BCsObjectUtils.castObject(this.getBezugList(aData.getIdAnfrage(), aKulanzEO));
		} else {
			List<BCiAnfrageBezugItemITO> bezugListIto = aData.getBezugList().stream().filter(bezugItem -> !BCnListItemState.DELETED.equals(
					bezugItem.getObjectState())
					&& !BCnListItemState.UNCHANGED.equals(bezugItem.getObjectState())
			).collect(
					Collectors.toList());
			bezugList = BCsObjectUtils.castObject(bezugListIto);
		}

		for (BCiAnfrageBezugItemTO bezugItem : bezugList) {
			switch (aKulanzEO.getKulanzAnlass().getKulanzTyp().getProgramCode()) {
			case SONSTIGE:
				break;
			case PRAEMIENANTRAG:
				BCiAnfrageBezugPramienAntragCheckTO pramienAntragItem=anfrageTOHelper.initializeBezugVorgangCheckTo(bezugItem.getFgn(),aKulanzEO.getHaendler().getIdHaendler());
           duplicatedKulanzen = this.anfrageDAO.getDifferentAnfrageWithSameBezugPramienAntragOrNull(pramienAntragItem,aKulanzEO);
				if (!CollectionUtils.isEmpty(duplicatedKulanzen)) {
					String bezugDescription = resolveBezugParams(
							aKulanzEO.getKulanzAnlass().getKulanzTyp().getProgramCode(),
							null, null,
							bezugItem.getFgn());
					for (BCcKulanzEO kulanzDuplicityEntity : duplicatedKulanzen) {
						duplicityList.add(kulanzDuplicityEntity.getNummer() + ": " + bezugDescription);
					}
				}
				break;

			case VFW_HALTUNG:
				BCiAnfrageBezugVfwCheckTO vfwItem = anfrageTOHelper.initializeBezugVfwCheckTo(bezugItem.getJahr(), bezugItem.getModellSetName());

				duplicatedKulanzen = this.anfrageDAO.getDifferentAnfrageWithSameBezugVfwOrNull(vfwItem, aKulanzEO);
				if (!CollectionUtils.isEmpty(duplicatedKulanzen)) {
				String bezugDescription = resolveBezugParams(
							aKulanzEO.getKulanzAnlass().getKulanzTyp().getProgramCode(),
						vfwItem.getJahr(), vfwItem.getModellSetName(),
							null);

					for (BCcKulanzEO kulanzDuplicityEntity : duplicatedKulanzen) {
						duplicityList.add(kulanzDuplicityEntity.getNummer() + ": " + bezugDescription);
					}
				}
				break;

			case LW_HALTUNG:
				BCiAnfrageBezugLwCheckTO LwItem = anfrageTOHelper.initializeBezugLwCheckTo(bezugItem.getJahr(), bezugItem.getModellSetName());

				duplicatedKulanzen = this.anfrageDAO.getDifferentAnfrageWithSameBezugLwOrNull(LwItem, aKulanzEO);
				if (!CollectionUtils.isEmpty(duplicatedKulanzen)) {
					String bezugDescription = resolveBezugParams(
							aKulanzEO.getKulanzAnlass().getKulanzTyp().getProgramCode(),
							LwItem.getJahr(), LwItem.getModellSetName(),
							null);

					for (BCcKulanzEO kulanzDuplicityEntity : duplicatedKulanzen) {
						duplicityList.add(kulanzDuplicityEntity.getNummer() + ": " + bezugDescription);
					}
				}
				break;


			default:
				throw illegalStateException("Unsupported type.", null);
			}
	}
		return initializeKulanzUniquenessInfoOto(duplicityList.isEmpty(), duplicityList);
	}


	@Override
	public List<BCiCommonEmpfaengerItemOTO> restrictEmpfaengerList(
			final List<BCiCommonEmpfaengerItemITO> aEmpfaengerList,
			final BCnBenutzerRolle... aUserRole) {

		List<String> userRoleCodes = new ArrayList<>(aUserRole.length);
		for (BCnBenutzerRolle userRole : aUserRole) {
			userRoleCodes.add(userRole.getItemCode());
		}

		List<BCiCommonEmpfaengerItemOTO> resultList = new ArrayList<>();
		List<BCcRolleEO> userRoleIds = this.benutzerDAO.getBenutzerRolleDefinition().stream().filter(u-> userRoleCodes.contains(u.getItemCode())).collect(
				Collectors.toList());

		for (BCiCommonEmpfaengerItemITO empfaengerItem : aEmpfaengerList) {
			Optional<BCcRolleEO> benutzerRolle = userRoleIds.stream().filter(x->x.getIdRolle().equals(empfaengerItem.getId())).findFirst();
			if(benutzerRolle.isPresent()){
				BCcRolleEO userGroup = benutzerRolle.get();
				resultList.add(this.createCommonEmpfaengerItemOto(userGroup.getIdRolle(),userGroup.getBezeichnung(),empfaengerItem.getIsRead()));
			}
		}

		return resultList;
	}

	@Override
	public BCiDocumentOTO getSampleDocument4Import(BCcKulanzEO aKulanzEntity) {
		if (!BCnAnfrageTypProgramCode.PRAEMIENANTRAG.equals(aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode())){

			throw localizableException("Unsupported Kulanz-Type for import", null, BCnMessageType.WARNING);
		}
		BCcReportSchabloneEO reportSchabloneEO = this.reportSchabloneCore.getReportSchabloneEO(BCnReportSchabloneProgramCode.KULANZ_BEZUG_IMPORT);
		BCigdDocumentOTO resultDocument = new BCcgdDocumentOTO();
		 BCcDokumentEO aDokumentEntity = 	reportSchabloneEO.getDokument();
		resultDocument.setDocumentData(aDokumentEntity.getDokDatei());
		resultDocument.setDocumentExtension(aDokumentEntity.getErweiterung());
		resultDocument.setDocumentName(aDokumentEntity.getDokName());
		return resultDocument;
	}

	@Override
	public BCiAnfrageBezugImportInfoOTO importBezuege(BCcDokumentEO aDocument, BCcKulanzEO aKulanzEO) {

		List<String> infoList = new ArrayList<>();

		BCcCsvAnnotationTranslateMappingStrategy<BCcAnfrageBezugCsvItem> mapper = new BCcCsvAnnotationTranslateMappingStrategy<>(
				BCcAnfrageBezugCsvItem.class);
		BCiCsvParser<BCiAnfrageBezugCsvItem, BCcAnfrageBezugCsvItem> csvParser = new BCcCsvParser<>(mapper);

		csvParser.setCharset(StandardCharsets.ISO_8859_1);
		csvParser.setReaderClass(BCcCsvRegexReader.class);
		csvParser.inferDelimiter(BCcAnfrageBezugCsvItem.class);
		csvParser.setBarberCommand(String::trim);
		csvParser.setHeaderTemplate("VIN");
		csvParser.setValidateInputLineLength(true);

		List<BCiAnfrageBezugCsvItem> parsedData;
		try {
			parsedData = csvParser.parse(new ByteArrayInputStream(aDocument.getDokDatei()));
		}
		catch (Exception e) {
			String exceptionText = BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey(
					"kulanz.exc.importFailure.text|||Bezug list could not be imported due to the following exception: \""));
			exceptionText += " " + e.getLocalizedMessage();
			throw localizableException(exceptionText, e, BCnMessageType.WARNING);
		}

		if (csvParser.getFailedLineNumbers() != null && csvParser.getFailedLineNumbers().length > 0) {
			infoList.add(BCsLocalizator.getText(
					BCsResourceManagementUtils.createDummyResourceKey(
							"kulanz.exc.importRowFailure.text|||The following lines could not be parsed correctly: %s, cars from these lines are skipped."),
					org.apache.commons.lang3.StringUtils.join(csvParser.getFailedLineNumbers(), ", ")));
		}

		List<BCiAnfrageBezugItemOTO> bezugList = new ArrayList<>(parsedData.size());

		for (BCiAnfrageBezugCsvItem csvItem : parsedData) {
			try {
				if (csvItem.getFgn() != null) {
					BCcVBdMeineFahrzeugeEO vBdMeineFahrzeugeEO = anfrageDAO.getMeineFahrzeuge(csvItem.getFgn(),
							aKulanzEO.getHaendler().getIdHaendler());
					BCigdAnfrageBezugItemOTO itemOTO = new BCcgdAnfrageBezugItemOTO();
					itemOTO.setBezugDetail(resolveBezugParams(BCnAnfrageTypProgramCode.PRAEMIENANTRAG,
						null,null,
						vBdMeineFahrzeugeEO.getFgn()));
					itemOTO.setBezugType(resolveBezugType(aKulanzEO));
					itemOTO.setFgn(vBdMeineFahrzeugeEO.getFgn());
					itemOTO.setJahr(null);
					itemOTO.setIdAnfrageBezug(null);
					itemOTO.setModellSetName(null);
					itemOTO.setIdModellSet(null);
					itemOTO.setHaendlerNummer(aKulanzEO.getHaendler().getNummer());

					bezugList.add(itemOTO);
				}
				else {
					infoList.add(BCsLocalizator.getText(
							createDummyResourceKey("$$ The car %s could not be imported due to incomplete identifiers.##"),
							csvItem));
				}
			}
			catch (Exception exc) {
				infoList.add(csvItem + ": " + exc.getLocalizedMessage());
			}
		}

		BCigdAnfrageBezugImportInfoOTO result = new BCcgdAnfrageBezugImportInfoOTO();

		result.setBezugList(bezugList);
		result.setInfoMessageList(infoList);

		return result;
	}

	@Override
	public BCiAnfrageBezugItemOTO getAnfrageBezugItemInclVerification(BCiAnfrageBezugRequestITO aBezugRequest, BCcKulanzEO aKulanzEntity) {
		this.checkBezugCorrectness(aKulanzEntity, aBezugRequest);
		BCcVBdMeineFahrzeugeEO meinFahrZeugueEntity = null;
		if (aBezugRequest.getFgn() != null) {
			meinFahrZeugueEntity = this.anfrageDAO.getMeineFahrzeuge(aBezugRequest.getFgn(), aBezugRequest.getIdHaendler());
		}
		BCigdAnfrageBezugItemOTO result = new BCcgdAnfrageBezugItemOTO();
		result.setIdModellSet(aBezugRequest.getIdModellSet());
		result.setModellSetName(aBezugRequest.getModellSetName());
		result.setBezugType(this.resolveBezugType(aKulanzEntity));
		result.setIdAnfrageBezug(aBezugRequest.getIdAnfrageBezug());
		result.setFgn(meinFahrZeugueEntity != null ? meinFahrZeugueEntity.getFgn() : null);
		result.setJahr(aBezugRequest.getJahr());
		result.setHaendlerNummer(aKulanzEntity.getHaendler().getNummer());
		result.setBezugDetail(this.resolveBezugParams(aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode(),
				result.getJahr()
	,result.getModellSetName(),
				result.getFgn()));
		return result;
	}

	@Override
	public void processBezuege(BCcKulanzEO aKulanzEntity, List<BCiAnfrageBezugItemITO> aBezugList) {
		if (!CollectionUtils.isEmpty(aBezugList)) {
			for (BCiAnfrageBezugItemITO bezugItemITO : aBezugList) {
				this.checkBezugCorrectness(aKulanzEntity, bezugItemITO);

				switch (bezugItemITO.getObjectState()) {
				case INSERTED:
					this.insertBezug(aKulanzEntity, bezugItemITO);
					break;
				case UPDATED:
					this.updateBezug(aKulanzEntity, bezugItemITO);
					break;
				case DELETED:
					this.deleteBezug(aKulanzEntity, bezugItemITO);
					break;
				case UNCHANGED: break;
				default:
					throw illegalStateException("Unsupported state.", null);
				}
			}
		}

		checkBezugDuplicity(aKulanzEntity);
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getKulanzList4VfwCombo(Integer aJahr, Long... aIdHaendler) {
		List<BCiAnfrageInfo4ComboOTO> anfrageList;
		anfrageList = this.anfrageDAO.getKulanzList4VfwCombo(aJahr,  aIdHaendler);

		List<BCiCommonLongAndStringOTO> result = this.resolveList4Combo(anfrageList);
		return result;
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getModellSetList4VfwCombo(Long aIdAnfrage) {
		List<BCiCommonLongAndStringOTO> result;
		result = this.anfrageDAO.getModellSetList4VfwCombo(aIdAnfrage);

		return result;
	}

	/**
	 * @param aList list from DAL
	 * @return processed list for PL (it is not possible to connect the Anfrage number with Anlass in
	 * SQL when these fields don't belong to one table - so it means that the sqlProjection
	 * cannot be used because Hibernate doesn't support adding of the alias name to the SQL
	 * projection)
	 */
	private List<BCiCommonLongAndStringOTO> resolveList4Combo(final List<BCiAnfrageInfo4ComboOTO> aList) {
		if (aList == null) {
			return null;
		}

		List<BCiCommonLongAndStringOTO> result = new ArrayList<>(aList.size());
		for (BCiAnfrageInfo4ComboOTO kulanzInfo : aList) {
			result.add(this.createLongAndStringOTO(
					kulanzInfo.getIdAnfrage(),
					kulanzInfo.getNummer() + " " + kulanzInfo.getAnlassBezeichnung()));
		}

		return result;
	}

	/**
	 * Checks whether there are some duplicities in the Kulanz Bezug items
	 *
	 * @param aKulanzEntity Kulanz entity to be checked
	 */
	private void checkBezugDuplicity(final BCcKulanzEO aKulanzEntity) {
		if (!CollectionUtils.isEmpty(aKulanzEntity.getKulanzBezugPramienAntragSet())) {
			List<BCiAnfrageBezugPramienAntragCheckTO> pramienBezugList = new ArrayList<>(aKulanzEntity.getKulanzBezugPramienAntragSet().size());
			for (BCcKulanzBezugPramienantragEO praemienBezug : aKulanzEntity.getKulanzBezugPramienAntragSet()) {
				BCiAnfrageBezugPramienAntragCheckTO prItem = anfrageTOHelper.initializeBezugVorgangCheckTo(
						praemienBezug.getFgn(), aKulanzEntity.getHaendler().getIdHaendler());

				if (pramienBezugList.contains(prItem)) {
					throw localizableException(
							BCsLocalizator.getText(
									BCsResourceManagementUtils.createDummyResourceKey("$$kulanz.exc.premienBezug.text##"),
									praemienBezug.getHandler(),
									praemienBezug.getFgn()),
							null,
							BCnMessageType.WARNING);
				}

				pramienBezugList.add(prItem);
			}
		}
		if (!CollectionUtils.isEmpty(aKulanzEntity.getKulanzBezugLwSet())) {
			List<BCiAnfrageBezugLwCheckTO> lwBezugList = new ArrayList<>(aKulanzEntity.getKulanzBezugLwSet().size());

			for (BCcKulanzBezugLwEO lwBezug : aKulanzEntity.getKulanzBezugLwSet()) {
				BCiAnfrageBezugLwCheckTO lwItem = anfrageTOHelper.initializeBezugLwCheckTo(lwBezug.getJahr(), lwBezug.getModellSet().getName());

				if (lwBezugList.contains(lwItem)) {
					throw localizableException(
							BCsLocalizator.getText(
									BCsResourceManagementUtils.createDummyResourceKey("$$kulanz.exc.lwBezug.text##"),
									lwBezug.getJahr()
									,
									lwBezug.getModellSet()),
							null,
							BCnMessageType.WARNING);
				}

				lwBezugList.add(lwItem);
			}

		}
		if (!CollectionUtils.isEmpty(aKulanzEntity.getKulanzBezugVfwSet())) {
			List<BCiAnfrageBezugVfwCheckTO> vfwBezugList = new ArrayList<>(aKulanzEntity.getKulanzBezugVfwSet().size());

			for (BCcKulanzBezugVfwEO vfwBezug : aKulanzEntity.getKulanzBezugVfwSet()) {
				BCiAnfrageBezugVfwCheckTO vfwItem = anfrageTOHelper.initializeBezugVfwCheckTo(
						vfwBezug.getJahr(),
						vfwBezug.getModellSet().getName());

				if (vfwBezugList.contains(vfwItem)) {
					throw localizableException(
							BCsLocalizator.getText(
									BCsResourceManagementUtils.createDummyResourceKey("$$kulanz.exc.vfwBezug.text##"),
									vfwBezug.getJahr(),
									vfwBezug.getModellSet()),
							null,
							BCnMessageType.WARNING);
				}

				vfwBezugList.add(vfwItem);
			}
		}
	}
		/**
		 * @param aKulanzEntity Kulanz entity to be enhanced
		 * @param aBezugItem Bezug item from PL to be re-mapped into the entity and added into the parent
		 * 		this option has no influence on other Bezug types
		 */
		private void insertBezug (
		final BCcKulanzEO aKulanzEntity,
		final BCiAnfrageBezugItemITO aBezugItem){
			switch (aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode()) {
			case PRAEMIENANTRAG:
				BCcKulanzBezugPramienantragEO kulanzBezugPramienantragEO = new BCcKulanzBezugPramienantragEO();
				kulanzBezugPramienantragEO.setHandler(aKulanzEntity.getHaendler());
				kulanzBezugPramienantragEO.setKulanz(aKulanzEntity);
				kulanzBezugPramienantragEO.setFgn(aBezugItem.getFgn());
				aKulanzEntity.getKulanzBezugPramienAntragSet().add(kulanzBezugPramienantragEO);
				break;
			case LW_HALTUNG:
				BCcKulanzBezugLwEO kulanzBezugLwEO = new BCcKulanzBezugLwEO();
				kulanzBezugLwEO.setJahr(aBezugItem.getJahr());
				kulanzBezugLwEO.setKulanz(aKulanzEntity);
				kulanzBezugLwEO.setModellSet(anfrageDAO.getModellSetInfo(aBezugItem.getModellSetName(),aBezugItem.getJahr(),BCnModellSetGruppe.LW.getItemCode()));
				aKulanzEntity.getKulanzBezugLwSet().add(kulanzBezugLwEO);
				break;
			case VFW_HALTUNG:
				BCcKulanzBezugVfwEO kulanzBezugVfwEO = new BCcKulanzBezugVfwEO();
				kulanzBezugVfwEO.setJahr(aBezugItem.getJahr());
				kulanzBezugVfwEO.setModellSet(anfrageDAO.getModellSetInfo(aBezugItem.getModellSetName(),aBezugItem.getJahr(),BCnModellSetGruppe.VFW.getItemCode()));
				kulanzBezugVfwEO.setKulanz(aKulanzEntity);
				aKulanzEntity.getKulanzBezugVfwSet().add(kulanzBezugVfwEO);
				break;
			default:
				throw illegalStateException("Unsupported type.", null);
			}
		}

		/**
	 * @param aKulanzEntity Kulanz entity as a parent
	 * @param aBezugItem Bezug item to be updated in the parent
	 * 		this option has no influence on other Bezug types
	 */
	private void updateBezug(
			final BCcKulanzEO aKulanzEntity,
			final BCiAnfrageBezugItemITO aBezugItem) {
		switch (aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode()) {
		case PRAEMIENANTRAG:
			BCcKulanzBezugPramienantragEO kulanzBezugPramienantragEO = null;
			for (BCcKulanzBezugPramienantragEO bezugEntity : aKulanzEntity.getKulanzBezugPramienAntragSet()) {
				if (bezugEntity.getIdKulanzBezugPramienantrag().compareTo(aBezugItem.getIdAnfrageBezug()) == 0) {
					kulanzBezugPramienantragEO = bezugEntity;
					break;
				}
			}

			if (kulanzBezugPramienantragEO == null) {
				throw illegalStateException("Premienantrag Bezug not found in parent.", null);
			}

			kulanzBezugPramienantragEO.setKulanz(aKulanzEntity);
			kulanzBezugPramienantragEO.setHandler(aKulanzEntity.getHaendler());
			break;
		case LW_HALTUNG:
			BCcKulanzBezugLwEO lwEO = null;
			for (BCcKulanzBezugLwEO bezugEntity : aKulanzEntity.getKulanzBezugLwSet()) {
				if (bezugEntity.getIdKulanzBezugVW().compareTo(aBezugItem.getIdAnfrageBezug()) == 0) {
					lwEO = bezugEntity;
					break;
				}
			}

			if (lwEO == null) {
				throw illegalStateException("Lw Bezug not found in parent.", null);
			}

			lwEO.setJahr(aBezugItem.getJahr());
			lwEO.setKulanz(aKulanzEntity);
			lwEO.setModellSet(lwEO.getModellSet());
			break;
		case VFW_HALTUNG:
			BCcKulanzBezugVfwEO vfwItem = null;
			for (BCcKulanzBezugVfwEO bezugEntity : aKulanzEntity.getKulanzBezugVfwSet()) {
				if (bezugEntity.getIdKulanzBezugVFW().compareTo(aBezugItem.getIdAnfrageBezug()) == 0) {
					vfwItem = bezugEntity;
					break;
				}
			}

			if (vfwItem == null) {
				throw illegalStateException("VFW Bezug not found in parent.", null);
			}

			vfwItem.setJahr(aBezugItem.getJahr());
			vfwItem.setKulanz(aKulanzEntity);
			vfwItem.setModellSet(vfwItem.getModellSet());
			break;
		default:
			throw illegalStateException("Unsupported type.", null);
		}
	}

	/**
	 * @param aKulanzEntity Kulanz entity as parent
	 * @param aBezugItem Bezug item to be removed from parent
	 */
	private void deleteBezug(final BCcKulanzEO aKulanzEntity, final BCiAnfrageBezugItemITO aBezugItem) {
		switch (aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode()) {
		case PRAEMIENANTRAG:
			Optional<BCcKulanzBezugPramienantragEO> kulanzBezugPramienantragEO = aKulanzEntity.getKulanzBezugPramienAntragSet().stream().filter(x-> x.getIdKulanzBezugPramienantrag().equals(aBezugItem.getIdAnfrageBezug())).findFirst();
			if (kulanzBezugPramienantragEO.isPresent()) {
				aKulanzEntity.getKulanzBezugPramienAntragSet().remove(kulanzBezugPramienantragEO.get());
			}
			else {
				throw illegalStateException("Bezug not found in parent.", null);
			}
			break;
		case LW_HALTUNG:
			Optional<BCcKulanzBezugLwEO> lwEO =  aKulanzEntity.getKulanzBezugLwSet().stream().filter(x-> x.getIdKulanzBezugVW().equals(aBezugItem.getIdAnfrageBezug())).findFirst();
			if (lwEO.isPresent()) {
				aKulanzEntity.getKulanzBezugLwSet().remove(lwEO.get());
			}
			else {
				throw illegalStateException("Bezug not found in parent.", null);
			}
			break;
		case VFW_HALTUNG:
			Optional<BCcKulanzBezugVfwEO> vfwEO = aKulanzEntity.getKulanzBezugVfwSet().stream().filter(x-> x.getIdKulanzBezugVFW().equals(aBezugItem.getIdAnfrageBezug())).findFirst();
			if (vfwEO.isPresent()) {
				aKulanzEntity.getKulanzBezugVfwSet().remove(vfwEO.get());
			}
			else {
				throw illegalStateException("Bezug not found in parent.", null);
			}
			break;
		default:
			throw illegalStateException("Unsupported type.", null);
		}
	}

	private void checkBezugCorrectness(final BCcKulanzEO aKulanzEntity, final BCiAnfrageBezugItemITO aBezugItem) {
		boolean correctState = false;
		switch (aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode()) {
		case PRAEMIENANTRAG:
			if (aBezugItem.getFgn() != null
					&& anfrageDAO.getMeineFahrzeuge(aBezugItem.getFgn(),
					(aKulanzEntity.getHaendler()!= null? aKulanzEntity.getHaendler().getIdHaendler(): null)) != null) {
				correctState = true;
			}
			break;
		case SONSTIGE:
			break;
		case LW_HALTUNG:
			if (aBezugItem.getModellSetName() != null && aBezugItem.getJahr() != null && anfrageDAO.getModellSetInfo(aBezugItem.getModellSetName(),
					aBezugItem.getJahr(), BCnModellSetGruppe.LW.getItemCode()) != null) {
				correctState = true;
			}
			break;

		case VFW_HALTUNG:
			if (aBezugItem.getModellSetName() != null && aBezugItem.getJahr() != null && anfrageDAO.getModellSetInfo(aBezugItem.getModellSetName(),
					aBezugItem.getJahr(), BCnModellSetGruppe.VFW.getItemCode()) != null) {
				correctState = true;
			}
			break;
		default:
			throw illegalStateException("Unsupported type.", null);
		}
		if (!correctState) {
			throw localizableException(
					BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey(
							"$$Some requested values of the Bezug are not given although they are requested. Please, check the Bezug settings.##")),
					null,
					BCnMessageType.WARNING);
		}
	}

	private String resolveBezugParams(
			final BCnAnfrageTypProgramCode aAnfrageTyp,
			final Integer aJahr,
			final String aModellSetName,
			final String aFgn) {

		StringBuilder builder = new StringBuilder();

		switch (aAnfrageTyp) {
		case PRAEMIENANTRAG:
			builder.append(aFgn);
			break;
		case LW_HALTUNG:
		case VFW_HALTUNG:
			builder.append(aJahr);
			builder.append(" / ");
			builder.append(aModellSetName);
			break;
		default:
			break;
		}
		return builder.toString();
	}

	private BCnAnfrageBezugType resolveBezugType(final BCcKulanzEO aKulanzEntity) {

		if (BCnAnfrageTypProgramCode.VFW_HALTUNG.equals(aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode())) {
			return BCnAnfrageBezugType.VFW;
		}
		if (BCnAnfrageTypProgramCode.LW_HALTUNG.equals(aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode())) {
			return BCnAnfrageBezugType.LW;
		}
		if (BCnAnfrageTypProgramCode.PRAEMIENANTRAG.equals(aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode())) {
			return BCnAnfrageBezugType.PRAEMIENANTRAG;
		}
		throw illegalStateException("Unknown Bezug type.", null);
	}

	@Override
	public List<BCiAnfrageBezugItemOTO> getBezugList(final Long aIdKulanz, final BCcKulanzEO aKulanzEntity) {

		List<BCcVKulanzBezugEO> kulanzBezugList = this.anfrageDAO.getKulanzBezugList(aIdKulanz);
		List<BCiAnfrageBezugItemOTO> result = new ArrayList<>(kulanzBezugList.size());

		for (BCcVKulanzBezugEO bezugEntity : kulanzBezugList) {
			BCigdAnfrageBezugItemOTO item = new BCcgdAnfrageBezugItemOTO();
			item.setBezugDetail(this.resolveBezugParams(
					aKulanzEntity.getKulanzAnlass().getKulanzTyp().getProgramCode(),
					bezugEntity.getJahr(),
					bezugEntity.getModellSetName(),
					bezugEntity.getFgn()));
			item.setBezugType(this.resolveBezugType(aKulanzEntity));
			item.setIdAnfrageBezug(bezugEntity.getIdKulanzBezug());
			item.setJahr(bezugEntity.getJahr());
			item.setIdModellSet(bezugEntity.getIdModellSet());
			item.setModellSetName(bezugEntity.getModellSetName());
			item.setFgn(bezugEntity.getFgn());
			item.setHaendlerNummer(aKulanzEntity.getHaendler().getNummer());
			item.setModellSetName(bezugEntity.getModellSetName());
			item.setIdModellSet(bezugEntity.getIdModellSet());

			result.add(item);
		}
		return result;
	}
}
